package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule_ProvideFacilityDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1737k6 implements p015f7.d<FacilityDetailScreenStore> {
    private final C1647a6 a;
    private final p042o7.b<RefactoredFastPassScreenStore> b;

    public C1737k6(C1647a6 c1647a6, p042o7.b<RefactoredFastPassScreenStore> bVar) {
        this.a = c1647a6;
        this.b = bVar;
    }

    public static C1737k6 a(C1647a6 c1647a6, p042o7.b<RefactoredFastPassScreenStore> bVar) {
        return new C1737k6(c1647a6, bVar);
    }

    public static FacilityDetailScreenStore c(C1647a6 c1647a6, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        return (FacilityDetailScreenStore) p015f7.g.e(c1647a6.c(refactoredFastPassScreenStore));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilityDetailScreenStore get() {
        return c(this.a, this.b.get());
    }
}
