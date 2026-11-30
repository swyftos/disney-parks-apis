package com.disney.wdpro.ma.orion.pam.payments.ui.di;

import com.disney.wdpro.ma.orion.pam.payments.di.OrionPamAddPaymentFragmentSubComponent;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di.OrionPamOneClickFragmentSubComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/di/OrionPamPaymentsActivityDependencyInjector;", "", "orionPamOneClickUiSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/di/OrionPamOneClickFragmentSubComponent$Builder;", "getOrionPamOneClickUiSubComponentBuilder", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/di/OrionPamOneClickFragmentSubComponent$Builder;", "orionPamAddPaymentBuilder", "Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamAddPaymentFragmentSubComponent$Builder;", "getOrionPamAddPaymentBuilder", "()Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamAddPaymentFragmentSubComponent$Builder;", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamPaymentsActivityDependencyInjector {
    @NotNull
    OrionPamAddPaymentFragmentSubComponent.Builder getOrionPamAddPaymentBuilder();

    @NotNull
    OrionPamOneClickFragmentSubComponent.Builder getOrionPamOneClickUiSubComponentBuilder();

    void inject(@NotNull OrionPamPaymentsSheetActivity activity);
}
