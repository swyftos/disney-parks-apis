package com.disney.wdpro.hawkeye.ui.scanner;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<f> {
    private final j<iy.a> analyticsHelperProvider;
    private final j<js.a> nfcScanUseCaseProvider;

    private g(j<js.a> jVar, j<iy.a> jVar2) {
        this.nfcScanUseCaseProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static g a(j<js.a> jVar, j<iy.a> jVar2) {
        return new g(jVar, jVar2);
    }

    public static f c(js.a aVar, iy.a aVar2) {
        return new f(aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((js.a) this.nfcScanUseCaseProvider.get(), (iy.a) this.analyticsHelperProvider.get());
    }
}
