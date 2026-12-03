package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule_ProvideContentTimeSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1728j6 implements p015f7.d<ContentTimeSelectScreenShareStore> {
    private final C1647a6 a;
    private final p042o7.b<RefactoredFastPassScreenStore> b;

    public C1728j6(C1647a6 c1647a6, p042o7.b<RefactoredFastPassScreenStore> bVar) {
        this.a = c1647a6;
        this.b = bVar;
    }

    public static C1728j6 a(C1647a6 c1647a6, p042o7.b<RefactoredFastPassScreenStore> bVar) {
        return new C1728j6(c1647a6, bVar);
    }

    public static ContentTimeSelectScreenShareStore c(C1647a6 c1647a6, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        return (ContentTimeSelectScreenShareStore) p015f7.g.e(c1647a6.b(refactoredFastPassScreenStore));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContentTimeSelectScreenShareStore get() {
        return c(this.a, this.b.get());
    }
}
