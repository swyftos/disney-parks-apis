package com.disney.wdpro.fnb.commons.hybrid.presentation;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class h implements tk0.e<g> {
    private final j<k> analyticsHelperProvider;

    private h(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static h a(j<k> jVar) {
        return new h(jVar);
    }

    public static g c(k kVar) {
        return new g(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((k) this.analyticsHelperProvider.get());
    }
}
