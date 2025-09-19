package com.amit.recyclerviewpagination.data.repository

import com.amit.recyclerviewpagination.domain.paymentmethod.PaymentMethod
import com.amit.recyclerviewpagination.domain.paymentresult.PaymentResult

interface PaymentRepository {
    suspend fun makePayment(amount: Double, currency: String, method: PaymentMethod): PaymentResult
}