package com.disney.wdpro.ma.orion.pam.payments.data.payment;

import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentMethodRepository;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPayments;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/payment/OrionPamPaymentMethodRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentMethodRepository;", "<init>", "()V", "getAllPaymentMethods", "", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPayments;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentMethodRepositoryImpl implements OrionPamPaymentMethodRepository {
    public static final int $stable = 0;

    @Inject
    public OrionPamPaymentMethodRepositoryImpl() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentMethodRepository
    @Nullable
    public Object getAllPaymentMethods(@NotNull Continuation<? super List<OrionPayments>> continuation) throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
