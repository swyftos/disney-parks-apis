package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FutureMultiAssignScreenStore;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FutureMultiAssignModule_ProvideFutureMultiAssignScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3748j2 implements p022b7.d<FutureMultiAssignScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3730h2 f38190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<FutureMultiAssignActivity> f38191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38192c;

    public C3748j2(C3730h2 c3730h2, p139k7.b<FutureMultiAssignActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38190a = c3730h2;
        this.f38191b = bVar;
        this.f38192c = bVar2;
    }

    public static C3748j2 a(C3730h2 c3730h2, p139k7.b<FutureMultiAssignActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3748j2(c3730h2, bVar, bVar2);
    }

    public static FutureMultiAssignScreenStore c(C3730h2 c3730h2, FutureMultiAssignActivity futureMultiAssignActivity, androidx.lifecycle.K.b bVar) {
        return (FutureMultiAssignScreenStore) p022b7.g.e(c3730h2.b(futureMultiAssignActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FutureMultiAssignScreenStore get() {
        return c(this.f38190a, this.f38191b.get(), this.f38192c.get());
    }
}
