package com.disney.wdpro.ma.orion.ui.payments_modal.v2;

import com.disney.wdpro.ma.orion.payments.di.OrionPaymentAssetViewModule;
import com.disney.wdpro.ma.orion.payments.di.OrionPaymentsDimensionsModule;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.payments.ui.di.OrionPaymentsActivityDependencyInjector;
import com.disney.wdpro.ma.orion.payments.ui.one_click.di.OneClickFragmentSubComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\nJ\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2PaymentsActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/payments/ui/di/OrionPaymentsActivityDependencyInjector;", "oneClickUiSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OneClickFragmentSubComponent$Builder;", "getOneClickUiSubComponentBuilder", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OneClickFragmentSubComponent$Builder;", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity;", "Builder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionV2PaymentsActivitySubComponent extends OrionPaymentsActivityDependencyInjector {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2PaymentsActivitySubComponent$Builder;", "", "assetViewModule", "Lcom/disney/wdpro/ma/orion/payments/di/OrionPaymentAssetViewModule;", "orionPaymentsDimensionsModule", "dimensionsModule", "Lcom/disney/wdpro/ma/orion/payments/di/OrionPaymentsDimensionsModule;", "activityModule", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2PaymentsActivityModule;", "build", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2PaymentsActivitySubComponent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        Builder activityModule(@NotNull OrionV2PaymentsActivityModule activityModule);

        @NotNull
        Builder assetViewModule(@NotNull OrionPaymentAssetViewModule assetViewModule);

        @NotNull
        OrionV2PaymentsActivitySubComponent build();

        @NotNull
        Builder orionPaymentsDimensionsModule(@NotNull OrionPaymentsDimensionsModule dimensionsModule);
    }

    @NotNull
    OneClickFragmentSubComponent.Builder getOneClickUiSubComponentBuilder();

    void inject(@NotNull OrionPaymentsSheetActivity activity);
}
