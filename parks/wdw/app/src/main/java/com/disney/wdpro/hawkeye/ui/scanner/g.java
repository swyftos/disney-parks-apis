package com.disney.wdpro.hawkeye.ui.scanner;

import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<f> {
    private final j<vy.a> analyticsHelperProvider;
    private final j<ws.a> nfcScanUseCaseProvider;

    private g(j<ws.a> jVar, j<vy.a> jVar2) {
        this.nfcScanUseCaseProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static g a(j<ws.a> jVar, j<vy.a> jVar2) {
        return new g(jVar, jVar2);
    }

    public static f c(ws.a aVar, vy.a aVar2) {
        return new f(aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((ws.a) this.nfcScanUseCaseProvider.get(), (vy.a) this.analyticsHelperProvider.get());
    }
}
