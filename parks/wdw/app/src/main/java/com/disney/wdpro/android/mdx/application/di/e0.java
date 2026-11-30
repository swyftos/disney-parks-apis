package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class e0 implements jm0.e<SpecialEventCommerceConfiguration> {
    private final jm0.j<w.a> commerceConfigurationProvider;
    private final w module;

    private e0(w wVar, jm0.j<w.a> jVar) {
        this.module = wVar;
        this.commerceConfigurationProvider = jVar;
    }

    public static e0 a(w wVar, jm0.j<w.a> jVar) {
        return new e0(wVar, jVar);
    }

    public static SpecialEventCommerceConfiguration c(w wVar, Object obj) {
        return (SpecialEventCommerceConfiguration) jm0.i.e(wVar.h((w.a) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SpecialEventCommerceConfiguration get() {
        return c(this.module, this.commerceConfigurationProvider.get());
    }
}
