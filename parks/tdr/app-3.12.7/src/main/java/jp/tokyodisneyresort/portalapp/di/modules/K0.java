package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import p296w8.C5563o;

/* JADX INFO: compiled from: BrazeRoutingScreenModule_ProvideBrazeRoutingScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K0 implements p022b7.d<C5563o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J0 f37886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<BrazeRoutingActivity> f37887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37888c;

    public K0(J0 j10, p139k7.b<BrazeRoutingActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37886a = j10;
        this.f37887b = bVar;
        this.f37888c = bVar2;
    }

    public static K0 a(J0 j10, p139k7.b<BrazeRoutingActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new K0(j10, bVar, bVar2);
    }

    public static C5563o c(J0 j10, BrazeRoutingActivity brazeRoutingActivity, androidx.lifecycle.K.b bVar) {
        return (C5563o) p022b7.g.e(j10.a(brazeRoutingActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5563o get() {
        return c(this.f37886a, this.f37887b.get(), this.f37888c.get());
    }
}
