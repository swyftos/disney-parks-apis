package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<e> {
    private final jm0.j<gp.l> facilityDetailScreenConfigsWrapperProvider;

    private f(jm0.j<gp.l> jVar) {
        this.facilityDetailScreenConfigsWrapperProvider = jVar;
    }

    public static f a(jm0.j<gp.l> jVar) {
        return new f(jVar);
    }

    public static e c(gp.l lVar) {
        return new e(lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((gp.l) this.facilityDetailScreenConfigsWrapperProvider.get());
    }
}
