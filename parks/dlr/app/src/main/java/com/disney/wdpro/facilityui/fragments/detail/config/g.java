package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<ro.l> facilityDetailScreenConfigsWrapperProvider;

    private g(tk0.j<ro.l> jVar) {
        this.facilityDetailScreenConfigsWrapperProvider = jVar;
    }

    public static g a(tk0.j<ro.l> jVar) {
        return new g(jVar);
    }

    public static f c(ro.l lVar) {
        return new f(lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((ro.l) this.facilityDetailScreenConfigsWrapperProvider.get());
    }
}
