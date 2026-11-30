package com.disney.wdpro.ma.orion.pam.payments.domain;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentMethodRepository;", "", "getAllPaymentMethods", "", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPayments;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamPaymentMethodRepository {
    @Nullable
    Object getAllPaymentMethods(@NotNull Continuation<? super List<OrionPayments>> continuation);
}
