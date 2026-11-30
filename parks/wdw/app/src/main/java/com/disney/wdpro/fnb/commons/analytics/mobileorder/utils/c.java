package com.disney.wdpro.fnb.commons.analytics.mobileorder.utils;

import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements jm0.e<b> {
    private final j<zp.c> parkContextServiceProvider;

    private c(j<zp.c> jVar) {
        this.parkContextServiceProvider = jVar;
    }

    public static c a(j<zp.c> jVar) {
        return new c(jVar);
    }

    public static b c(zp.c cVar) {
        return new b(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((zp.c) this.parkContextServiceProvider.get());
    }
}
