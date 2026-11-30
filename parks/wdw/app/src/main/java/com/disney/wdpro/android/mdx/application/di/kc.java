package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;

/* JADX INFO: loaded from: classes32.dex */
public final class kc implements jm0.e<com.disney.wdpro.facilityui.fragments.t3> {
    private final jm0.j<MobileOrderCopyProvider> copyProvider;
    private final cc module;
    private final jm0.j<OppAnalyticsHelper> oppAnalyticsHelperProvider;

    private kc(cc ccVar, jm0.j<OppAnalyticsHelper> jVar, jm0.j<MobileOrderCopyProvider> jVar2) {
        this.module = ccVar;
        this.oppAnalyticsHelperProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static kc a(cc ccVar, jm0.j<OppAnalyticsHelper> jVar, jm0.j<MobileOrderCopyProvider> jVar2) {
        return new kc(ccVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.fragments.t3 c(cc ccVar, im0.a<OppAnalyticsHelper> aVar, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return (com.disney.wdpro.facilityui.fragments.t3) jm0.i.e(ccVar.l(aVar, mobileOrderCopyProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.t3 get() {
        return c(this.module, jm0.d.c(this.oppAnalyticsHelperProvider), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
