package com.disney.wdpro.sag.purchases.di;

import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class PastPurchasesModule_ProvidePastOrdersEventRecorderFactory implements e<MobileCheckoutPastOrdersEventRecorder> {
    private final j<MobileCheckoutPastOrdersEventRecorderImpl> implProvider;
    private final PastPurchasesModule module;

    private PastPurchasesModule_ProvidePastOrdersEventRecorderFactory(PastPurchasesModule pastPurchasesModule, j<MobileCheckoutPastOrdersEventRecorderImpl> jVar) {
        this.module = pastPurchasesModule;
        this.implProvider = jVar;
    }

    public static PastPurchasesModule_ProvidePastOrdersEventRecorderFactory create(PastPurchasesModule pastPurchasesModule, j<MobileCheckoutPastOrdersEventRecorderImpl> jVar) {
        return new PastPurchasesModule_ProvidePastOrdersEventRecorderFactory(pastPurchasesModule, jVar);
    }

    public static MobileCheckoutPastOrdersEventRecorder providePastOrdersEventRecorder(PastPurchasesModule pastPurchasesModule, MobileCheckoutPastOrdersEventRecorderImpl mobileCheckoutPastOrdersEventRecorderImpl) {
        return (MobileCheckoutPastOrdersEventRecorder) i.e(pastPurchasesModule.providePastOrdersEventRecorder(mobileCheckoutPastOrdersEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutPastOrdersEventRecorder m178get() {
        return providePastOrdersEventRecorder(this.module, (MobileCheckoutPastOrdersEventRecorderImpl) this.implProvider.get());
    }
}
