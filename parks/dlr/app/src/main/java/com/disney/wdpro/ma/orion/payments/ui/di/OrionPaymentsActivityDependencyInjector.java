package com.disney.wdpro.ma.orion.payments.ui.di;

import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.payments.ui.one_click.di.OneClickFragmentSubComponent;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/di/OrionPaymentsActivityDependencyInjector;", MAAnalyticsSList.EMPTY, "oneClickUiSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OneClickFragmentSubComponent$Builder;", "getOneClickUiSubComponentBuilder", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OneClickFragmentSubComponent$Builder;", "inject", MAAnalyticsSList.EMPTY, "activity", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPaymentsActivityDependencyInjector {
    @NotNull
    OneClickFragmentSubComponent.Builder getOneClickUiSubComponentBuilder();

    void inject(@NotNull OrionPaymentsSheetActivity activity);
}
