package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class c0 implements jm0.e<AdmissionOverviewConfiguration> {
    private final jm0.j<w.a> commerceConfigurationProvider;
    private final w module;

    private c0(w wVar, jm0.j<w.a> jVar) {
        this.module = wVar;
        this.commerceConfigurationProvider = jVar;
    }

    public static c0 a(w wVar, jm0.j<w.a> jVar) {
        return new c0(wVar, jVar);
    }

    public static AdmissionOverviewConfiguration c(w wVar, Object obj) {
        return (AdmissionOverviewConfiguration) jm0.i.e(wVar.f((w.a) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AdmissionOverviewConfiguration get() {
        return c(this.module, this.commerceConfigurationProvider.get());
    }
}
