package com.disney.wdpro.ma.orion.pam.payments.di;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentScreen;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamAddPaymentFragmentSubComponent;", "", "inject", "", "addPaymentFragment", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentScreen;", "Builder", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamAddPaymentFragmentSubComponent {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamAddPaymentFragmentSubComponent$Builder;", "", "viewsModule", "Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamPaymentFragmentModule;", "build", "Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamAddPaymentFragmentSubComponent;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        OrionPamAddPaymentFragmentSubComponent build();

        @NotNull
        Builder viewsModule(@NotNull OrionPamPaymentFragmentModule viewsModule);
    }

    void inject(@NotNull OrionAddPaymentScreen addPaymentFragment);
}
