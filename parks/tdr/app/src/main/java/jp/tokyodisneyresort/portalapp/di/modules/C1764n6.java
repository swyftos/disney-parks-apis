package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.n6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule_ProvideFastPassScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1764n6 implements p015f7.d<RefactoredFastPassScreenStore> {
    private final C1647a6 a;
    private final p042o7.b<RefactoredFastPassActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1764n6(C1647a6 c1647a6, p042o7.b<RefactoredFastPassActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1647a6;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1764n6 a(C1647a6 c1647a6, p042o7.b<RefactoredFastPassActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1764n6(c1647a6, bVar, bVar2);
    }

    public static RefactoredFastPassScreenStore c(C1647a6 c1647a6, RefactoredFastPassActivity refactoredFastPassActivity, androidx.lifecycle.K.b bVar) {
        return (RefactoredFastPassScreenStore) p015f7.g.e(c1647a6.f(refactoredFastPassActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RefactoredFastPassScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
