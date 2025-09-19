package com.amit.recyclerviewpagination.domain.respository

import com.amit.recyclerviewpagination.domain.paymentresult.PaymentResult

interface PaymentStrategy {

    suspend fun pay(amount: Double, currency:String): PaymentResult
}