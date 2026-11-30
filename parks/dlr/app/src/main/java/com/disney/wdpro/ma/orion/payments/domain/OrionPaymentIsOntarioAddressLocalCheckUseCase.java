package com.disney.wdpro.ma.orion.payments.domain;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\tH\u0096B¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentIsOntarioAddressLocalCheckUseCase;", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentIsOntarioAddressUseCase;", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "guestCard", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "(Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentIsOntarioAddressLocalCheckUseCase implements OrionPaymentIsOntarioAddressUseCase {
    @Override // com.disney.wdpro.ma.orion.payments.domain.OrionPaymentIsOntarioAddressUseCase
    @Nullable
    public Object invoke(@NotNull BasicCardDetails basicCardDetails, @NotNull Continuation<? super Result<Boolean>> continuation) {
        Address billingAddress = basicCardDetails.getBillingAddress();
        if (billingAddress == null) {
            return new Result.Failure(new IllegalArgumentException("Couldn't check billing address of the credit card"));
        }
        return new Result.Success(Boxing.boxBoolean(billingAddress.getCountry().equals("CA") && billingAddress.getStateProvince().equals("ON")));
    }
}
