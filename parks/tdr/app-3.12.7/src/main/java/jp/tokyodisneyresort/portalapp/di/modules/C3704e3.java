package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderConflictScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderConflictActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderConflictScreenModule_ProvideMobileOrderConflictScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3704e3 implements p022b7.d<MobileOrderConflictScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3695d3 f38145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<MobileOrderConflictActivity> f38146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38147c;

    public C3704e3(C3695d3 c3695d3, p139k7.b<MobileOrderConflictActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38145a = c3695d3;
        this.f38146b = bVar;
        this.f38147c = bVar2;
    }

    public static C3704e3 a(C3695d3 c3695d3, p139k7.b<MobileOrderConflictActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3704e3(c3695d3, bVar, bVar2);
    }

    public static MobileOrderConflictScreenStore c(C3695d3 c3695d3, MobileOrderConflictActivity mobileOrderConflictActivity, androidx.lifecycle.K.b bVar) {
        return (MobileOrderConflictScreenStore) p022b7.g.e(c3695d3.a(mobileOrderConflictActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderConflictScreenStore get() {
        return c(this.f38145a, this.f38146b.get(), this.f38147c.get());
    }
}
