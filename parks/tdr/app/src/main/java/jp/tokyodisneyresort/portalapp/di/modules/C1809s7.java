package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTimeSelectFragment;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StandbyPassTimeSelectScreenModule_ProvideStandbyPassTimeSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1809s7 implements p015f7.d<ContentTimeSelectScreenStore> {
    private final C1800r7 a;
    private final p042o7.b<StandbyPassTimeSelectFragment> b;
    private final p042o7.b<E8.b> c;

    public C1809s7(C1800r7 c1800r7, p042o7.b<StandbyPassTimeSelectFragment> bVar, p042o7.b<E8.b> bVar2) {
        this.a = c1800r7;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1809s7 a(C1800r7 c1800r7, p042o7.b<StandbyPassTimeSelectFragment> bVar, p042o7.b<E8.b> bVar2) {
        return new C1809s7(c1800r7, bVar, bVar2);
    }

    public static ContentTimeSelectScreenStore c(C1800r7 c1800r7, StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, E8.b bVar) {
        return (ContentTimeSelectScreenStore) p015f7.g.e(c1800r7.a(standbyPassTimeSelectFragment, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContentTimeSelectScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
