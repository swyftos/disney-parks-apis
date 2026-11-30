package com.disney.wdpro.ma.orion.ui.pam.payments_modal.di;

import com.disney.wdpro.ma.orion.pam.payments.di.OrionPamAddPaymentFragmentSubComponent;
import com.disney.wdpro.ma.orion.pam.payments.di.OrionPamDimensionsModule;
import com.disney.wdpro.ma.orion.pam.payments.di.OrionPamPaymentAssetViewModule;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.pam.payments.ui.di.OrionPamPaymentsActivityDependencyInjector;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di.OrionPamOneClickFragmentSubComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u000eJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/di/OrionPamPaymentsActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/di/OrionPamPaymentsActivityDependencyInjector;", "orionPamOneClickUiSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/di/OrionPamOneClickFragmentSubComponent$Builder;", "getOrionPamOneClickUiSubComponentBuilder", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/di/OrionPamOneClickFragmentSubComponent$Builder;", "orionPamAddPaymentBuilder", "Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamAddPaymentFragmentSubComponent$Builder;", "getOrionPamAddPaymentBuilder", "()Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamAddPaymentFragmentSubComponent$Builder;", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity;", "Builder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamPaymentsActivitySubComponent extends OrionPamPaymentsActivityDependencyInjector {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/di/OrionPamPaymentsActivitySubComponent$Builder;", "", "assetViewModule", "Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamPaymentAssetViewModule;", "orionPamPaymentsDimensionsModule", "dimensionsModule", "Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamDimensionsModule;", "activityModule", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/di/OrionPamPaymentsActivityModule;", "build", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/di/OrionPamPaymentsActivitySubComponent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        Builder activityModule(@NotNull OrionPamPaymentsActivityModule activityModule);

        @NotNull
        Builder assetViewModule(@NotNull OrionPamPaymentAssetViewModule assetViewModule);

        @NotNull
        OrionPamPaymentsActivitySubComponent build();

        @NotNull
        Builder orionPamPaymentsDimensionsModule(@NotNull OrionPamDimensionsModule dimensionsModule);
    }

    @NotNull
    OrionPamAddPaymentFragmentSubComponent.Builder getOrionPamAddPaymentBuilder();

    @NotNull
    OrionPamOneClickFragmentSubComponent.Builder getOrionPamOneClickUiSubComponentBuilder();

    void inject(@NotNull OrionPamPaymentsSheetActivity activity);
}
