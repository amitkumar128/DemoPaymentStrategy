package com.amit.recyclerviewpagination.presentation.viewmodel.paymentviewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amit.recyclerviewpagination.domain.paymentmethod.PaymentMethod
import com.amit.recyclerviewpagination.domain.paymentresult.PaymentResult
import com.amit.recyclerviewpagination.domain.usecase.MakePaymentUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class PaymentViewModel @Inject constructor(
    private val makePaymentUseCase: MakePaymentUseCase
) : ViewModel(){

    private val _status = MutableStateFlow<PaymentResult?>(null)
    val status:  StateFlow<PaymentResult?> = _status

    fun handlePayments(amount: Double, currency: String,method: PaymentMethod){
        viewModelScope.launch {
            _status.value = PaymentResult.Pending("txn-${System.currentTimeMillis()}")
            val result = makePaymentUseCase(amount,currency, method)
            _status.value = result
        }
    }
}