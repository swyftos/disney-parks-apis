package com.disney.wdpro.fnb.commons.analytics.mobileorder.utils;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements tk0.e<b> {
    private final j<jp.c> parkContextServiceProvider;

    private c(j<jp.c> jVar) {
        this.parkContextServiceProvider = jVar;
    }

    public static c a(j<jp.c> jVar) {
        return new c(jVar);
    }

    public static b c(jp.c cVar) {
        return new b(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((jp.c) this.parkContextServiceProvider.get());
    }
}
