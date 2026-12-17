package com.kbminisplit.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import com.kbminisplit.ui.util.formatKg

/**
 * The app's one form primitive: a numeric text field with the right keyboard.
 *
 * Typing only ever happens outside a workout — in the Program editor or a weight
 * dialog — so this is deliberately plain.
 */
@Composable
fun NumberField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    decimal: Boolean = false,
    isError: Boolean = false,
    tag: String? = null,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        isError = isError,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (decimal) KeyboardType.Decimal else KeyboardType.Number,
        ),
        modifier = modifier
            .fillMaxWidth()
            .let { if (tag != null) it.testTag(tag) else it },
    )
}

/** Parses a user-typed number, tolerating a comma decimal separator. */
fun String.toWeightOrNull(): Double? {
    val cleaned = trim().replace(',', '.')
    if (cleaned.isEmpty()) return null
    return cleaned.toDoubleOrNull()?.takeIf { it >= 0.0 && it.isFinite() }
}

fun String.toCountOrNull(range: IntRange): Int? =
    trim().toIntOrNull()?.takeIf { it in range }

/** Shared decimal-weight prompt used by both the Tracker and Program editors. */
@Composable
fun WeightPromptDialog(
    title: String,
    label: String,
    initialValue: Double,
    onConfirm: (Double) -> Unit,
    onDismiss: () -> Unit,
    confirmLabel: String = "Save",
) {
    var text by remember(initialValue) { mutableStateOf(formatKg(initialValue)) }
    val value = text.toWeightOrNull()
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            NumberField(
                value = text,
                onValueChange = { text = it },
                label = label,
                decimal = true,
                isError = value == null,
            )
        },
        confirmButton = {
            TextButton(
                onClick = { value?.let(onConfirm) },
                enabled = value != null,
            ) {
                Text(confirmLabel)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}
