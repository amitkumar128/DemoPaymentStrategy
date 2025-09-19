package com.amit.recyclerviewpagination.presentation.ui.paymentscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.amit.recyclerviewpagination.domain.paymentmethod.PaymentMethod
import com.amit.recyclerviewpagination.domain.paymentresult.PaymentResult
import com.amit.recyclerviewpagination.presentation.ui.dropdownmenu.DropdownMenuDemo
import com.amit.recyclerviewpagination.presentation.viewmodel.paymentviewmodel.PaymentViewModel

@Composable
fun PaymentScreen(viewModel: PaymentViewModel = hiltViewModel()) {

    val status by viewModel.status.collectAsState()
    var amount by remember { mutableStateOf("") }
    var currency by remember { mutableStateOf("INR") }
    var selectedMethod by remember { mutableStateOf<PaymentMethod>(PaymentMethod.UPI) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Make Payment", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") }
        )

        OutlinedTextField(
            value = currency,
            onValueChange = { currency = it },
            label = { Text("Currency") }
        )

        DropdownMenuDemo (selectedMethod) { method ->
            selectedMethod = method

        }

        Button(onClick = {
            if (amount.isNotEmpty()) {
                viewModel.handlePayments(amount.toDouble(), currency, selectedMethod)
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Pay with ${selectedMethod.javaClass.simpleName}")
        }

        Spacer(modifier = Modifier.height(20.dp))

        when (val result = status) {
            is PaymentResult.Success -> Text("✅  Success Txn: ${result.transactionId}")
            is PaymentResult.Failed -> Text("❌ Failed: ${result.errorMessage}")
            is PaymentResult.Pending -> Text("⌛ Pending: ${result.transactionId}")
            is PaymentResult.Cancelled -> Text("🚫  Cancelled: ${result.transactionId}")
            null -> {}
        }

    }
}