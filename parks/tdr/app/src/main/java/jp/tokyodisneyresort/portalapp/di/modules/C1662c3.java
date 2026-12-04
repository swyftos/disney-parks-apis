package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderConflictScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderConflictActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderConflictScreenModule_ProvideMobileOrderConflictScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1662c3 implements p015f7.d<MobileOrderConflictScreenStore> {
    private final C1653b3 a;
    private final p042o7.b<MobileOrderConflictActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1662c3(C1653b3 c1653b3, p042o7.b<MobileOrderConflictActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1653b3;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1662c3 a(C1653b3 c1653b3, p042o7.b<MobileOrderConflictActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1662c3(c1653b3, bVar, bVar2);
    }

    public static MobileOrderConflictScreenStore c(C1653b3 c1653b3, MobileOrderConflictActivity mobileOrderConflictActivity, androidx.lifecycle.K.b bVar) {
        return (MobileOrderConflictScreenStore) p015f7.g.e(c1653b3.a(mobileOrderConflictActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderConflictScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
