package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;

/* JADX INFO: compiled from: BrazeRoutingScreenModule_ProvideBrazeRoutingScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I0 implements p015f7.d<x8.o> {
    private final H0 a;
    private final p042o7.b<BrazeRoutingActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public I0(H0 h0, p042o7.b<BrazeRoutingActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = h0;
        this.b = bVar;
        this.c = bVar2;
    }

    public static I0 a(H0 h0, p042o7.b<BrazeRoutingActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new I0(h0, bVar, bVar2);
    }

    public static x8.o c(H0 h0, BrazeRoutingActivity brazeRoutingActivity, androidx.lifecycle.K.b bVar) {
        return (x8.o) p015f7.g.e(h0.a(brazeRoutingActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.o get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
