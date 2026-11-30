package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.flutter.park.das.DasEligibilityProvider;
import com.disney.wdpro.ma.das.api.DasApi;

/* JADX INFO: loaded from: classes32.dex */
public final class i implements jm0.e<DasEligibilityProvider> {
    private final jm0.j<DasApi> dasApiProvider;
    private final d module;

    private i(d dVar, jm0.j<DasApi> jVar) {
        this.module = dVar;
        this.dasApiProvider = jVar;
    }

    public static i a(d dVar, jm0.j<DasApi> jVar) {
        return new i(dVar, jVar);
    }

    public static DasEligibilityProvider c(d dVar, DasApi dasApi) {
        return (DasEligibilityProvider) jm0.i.e(dVar.e(dasApi));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DasEligibilityProvider get() {
        return c(this.module, (DasApi) this.dasApiProvider.get());
    }
}
