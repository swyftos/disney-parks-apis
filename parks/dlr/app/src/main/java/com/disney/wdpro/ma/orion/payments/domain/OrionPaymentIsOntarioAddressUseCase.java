package com.disney.wdpro.ma.orion.payments.domain;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦B¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentIsOntarioAddressUseCase;", MAAnalyticsSList.EMPTY, "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "guestCard", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "(Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPaymentIsOntarioAddressUseCase {
    @Nullable
    Object invoke(@NotNull BasicCardDetails basicCardDetails, @NotNull Continuation<? super Result<Boolean>> continuation);
}
