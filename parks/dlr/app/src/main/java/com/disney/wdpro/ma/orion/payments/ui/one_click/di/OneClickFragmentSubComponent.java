package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickPaymentFragment;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OneClickFragmentSubComponent;", MAAnalyticsSList.EMPTY, "inject", MAAnalyticsSList.EMPTY, "oneClickFragment", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickPaymentFragment;", "Builder", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OneClickFragmentSubComponent {

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OneClickFragmentSubComponent$Builder;", MAAnalyticsSList.EMPTY, "viewsModule", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OrionOneClickPaymentViewsModule;", "paymentFragmentModule", "fragmentModule", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OrionOneClickPaymentFragmentModule;", "build", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OneClickFragmentSubComponent;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        OneClickFragmentSubComponent build();

        @NotNull
        Builder paymentFragmentModule(@NotNull OrionOneClickPaymentFragmentModule fragmentModule);

        @NotNull
        Builder viewsModule(@NotNull OrionOneClickPaymentViewsModule viewsModule);
    }

    void inject(@NotNull OrionOneClickPaymentFragment oneClickFragment);
}
