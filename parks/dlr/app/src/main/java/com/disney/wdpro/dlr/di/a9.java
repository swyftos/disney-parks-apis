package com.disney.wdpro.dlr.di;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class a9 implements tk0.e<com.disney.wdpro.facilityui.fragments.r3> {
    private final tk0.j<MobileOrderCopyProvider> copyProvider;
    private final r8 module;
    private final tk0.j<OppAnalyticsHelper> oppAnalyticsHelperProvider;

    private a9(r8 r8Var, tk0.j<OppAnalyticsHelper> jVar, tk0.j<MobileOrderCopyProvider> jVar2) {
        this.module = r8Var;
        this.oppAnalyticsHelperProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static a9 a(r8 r8Var, tk0.j<OppAnalyticsHelper> jVar, tk0.j<MobileOrderCopyProvider> jVar2) {
        return new a9(r8Var, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.fragments.r3 c(r8 r8Var, sk0.a<OppAnalyticsHelper> aVar, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return (com.disney.wdpro.facilityui.fragments.r3) tk0.i.e(r8Var.l(aVar, mobileOrderCopyProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.r3 get() {
        return c(this.module, tk0.d.c(this.oppAnalyticsHelperProvider), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
