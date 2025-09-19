package com.amit.recyclerviewpagination.domain.usecase

import com.amit.recyclerviewpagination.data.repository.PaymentRepository
import com.amit.recyclerviewpagination.domain.paymentmethod.PaymentMethod
import com.amit.recyclerviewpagination.domain.paymentresult.PaymentResult
import javax.inject.Inject

class MakePaymentUseCase @Inject constructor(
    private val repository: PaymentRepository
) {

    suspend operator fun invoke(amount: Double, currency: String, method: PaymentMethod): PaymentResult {
        return repository.makePayment(amount, currency, method)
    }
}