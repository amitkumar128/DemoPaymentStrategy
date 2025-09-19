package com.amit.recyclerviewpagination.presentation.ui.dropdownmenu

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.amit.recyclerviewpagination.domain.paymentmethod.PaymentMethod

@Composable
fun DropdownMenuDemo(
    selectedMethod: PaymentMethod,
    onSelect: (PaymentMethod) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    val methods = listOf(
        PaymentMethod.UPI,
        PaymentMethod.GooglePAY,
        PaymentMethod.PhonePay,
        PaymentMethod.BHIM
    )

    Box {
        Button(onClick = { expanded = true }) {

            Text("Selected: ${selectedMethod.javaClass.simpleName}")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }) {

            methods.forEach { method ->
                DropdownMenuItem(
                    text = { Text(method.javaClass.simpleName) },
                    onClick = {
                        onSelect(method)
                        expanded = false
                    })
            }
        }
    }

}