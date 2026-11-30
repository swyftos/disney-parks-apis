package com.disney.wdpro.ma.orion.payments.ui.dpay.di;

import com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionDPayPaymentBtnFragment;
import com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/dpay/di/OrionDPayFragmentProviderModule;", MAAnalyticsSList.EMPTY, "<init>", "()V", "provideDPayFragment", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment;", "provideDPayFragment$orion_payments_release", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDPayFragmentProviderModule {
    @NotNull
    public final OrionPaymentBtnFragment provideDPayFragment$orion_payments_release() {
        return new OrionDPayPaymentBtnFragment();
    }
}
