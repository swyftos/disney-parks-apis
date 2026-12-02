package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FutureMultiAssignScreenStore;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FutureMultiAssignModule_ProvideFutureMultiAssignScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1706h2 implements p015f7.d<FutureMultiAssignScreenStore> {
    private final C1688f2 a;
    private final p042o7.b<FutureMultiAssignActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1706h2(C1688f2 c1688f2, p042o7.b<FutureMultiAssignActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1688f2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1706h2 a(C1688f2 c1688f2, p042o7.b<FutureMultiAssignActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1706h2(c1688f2, bVar, bVar2);
    }

    public static FutureMultiAssignScreenStore c(C1688f2 c1688f2, FutureMultiAssignActivity futureMultiAssignActivity, androidx.lifecycle.K.b bVar) {
        return (FutureMultiAssignScreenStore) p015f7.g.e(c1688f2.b(futureMultiAssignActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FutureMultiAssignScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
