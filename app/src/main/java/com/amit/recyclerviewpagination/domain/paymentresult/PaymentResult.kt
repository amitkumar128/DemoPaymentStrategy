package com.amit.recyclerviewpagination.domain.paymentresult

sealed class PaymentResult {
    data class Success(val transactionId: String) : PaymentResult()
    data class Failed(val errorMessage: String) : PaymentResult()
    data class Pending(val transactionId: String) : PaymentResult()
    data class Cancelled(val transactionId: String) : PaymentResult()
}