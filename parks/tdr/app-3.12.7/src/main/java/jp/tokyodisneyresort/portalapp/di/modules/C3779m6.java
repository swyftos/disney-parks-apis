package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.m6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule_ProvideFacilityDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3779m6 implements p022b7.d<FacilityDetailScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3689c6 f38211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<RefactoredFastPassScreenStore> f38212b;

    public C3779m6(C3689c6 c3689c6, p139k7.b<RefactoredFastPassScreenStore> bVar) {
        this.f38211a = c3689c6;
        this.f38212b = bVar;
    }

    public static C3779m6 a(C3689c6 c3689c6, p139k7.b<RefactoredFastPassScreenStore> bVar) {
        return new C3779m6(c3689c6, bVar);
    }

    public static FacilityDetailScreenStore c(C3689c6 c3689c6, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        return (FacilityDetailScreenStore) p022b7.g.e(c3689c6.c(refactoredFastPassScreenStore));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilityDetailScreenStore get() {
        return c(this.f38211a, this.f38212b.get());
    }
}
