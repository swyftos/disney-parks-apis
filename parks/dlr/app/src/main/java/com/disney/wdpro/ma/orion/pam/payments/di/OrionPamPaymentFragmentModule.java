package com.disney.wdpro.ma.orion.pam.payments.di;

import com.disney.wdpro.ma.orion.pam.payments.data.payment.OrionPamPaymentMethodRepositoryMock;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentMethodRepository;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentScreen;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\r\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamPaymentFragmentModule;", "", "<init>", "()V", "provideOrionPamPaymentRepository", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentMethodRepository;", "orionPamPaymentMethodRepositoryMock", "Lcom/disney/wdpro/ma/orion/pam/payments/data/payment/OrionPamPaymentMethodRepositoryMock;", "provideOrionPamPaymentRepository$orion_pam_payments_release", "analyticsCallingClass", "", "analyticsCallingClass$orion_pam_payments_release", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentFragmentModule {
    public static final int $stable = 0;

    @MACallingClass
    @NotNull
    public final String analyticsCallingClass$orion_pam_payments_release() {
        String simpleName = OrionAddPaymentScreen.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final OrionPamPaymentMethodRepository provideOrionPamPaymentRepository$orion_pam_payments_release(@NotNull OrionPamPaymentMethodRepositoryMock orionPamPaymentMethodRepositoryMock) {
        Intrinsics.checkNotNullParameter(orionPamPaymentMethodRepositoryMock, "orionPamPaymentMethodRepositoryMock");
        return orionPamPaymentMethodRepositoryMock;
    }
}
