package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTimeSelectFragment;

/* JADX INFO: compiled from: PremierAccessTimeSelectScreenModule_ProvidePremierAccessTimeSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class B5 implements p015f7.d<ContentTimeSelectScreenStore> {
    private final C1870z5 a;
    private final p042o7.b<PremierAccessTimeSelectFragment> b;
    private final p042o7.b<E8.b> c;

    public B5(C1870z5 c1870z5, p042o7.b<PremierAccessTimeSelectFragment> bVar, p042o7.b<E8.b> bVar2) {
        this.a = c1870z5;
        this.b = bVar;
        this.c = bVar2;
    }

    public static B5 a(C1870z5 c1870z5, p042o7.b<PremierAccessTimeSelectFragment> bVar, p042o7.b<E8.b> bVar2) {
        return new B5(c1870z5, bVar, bVar2);
    }

    public static ContentTimeSelectScreenStore c(C1870z5 c1870z5, PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, E8.b bVar) {
        return (ContentTimeSelectScreenStore) p015f7.g.e(c1870z5.b(premierAccessTimeSelectFragment, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContentTimeSelectScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
