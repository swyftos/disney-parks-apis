package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestScreenModule_ProvideEntryRequestScreenViewModelFactoryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1812t1 implements p015f7.d<E8.a> {
    private final C1714i1 a;
    private final p042o7.b<EntryRequestActivity> b;
    private final p042o7.b<w8.d> c;

    public C1812t1(C1714i1 c1714i1, p042o7.b<EntryRequestActivity> bVar, p042o7.b<w8.d> bVar2) {
        this.a = c1714i1;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1812t1 a(C1714i1 c1714i1, p042o7.b<EntryRequestActivity> bVar, p042o7.b<w8.d> bVar2) {
        return new C1812t1(c1714i1, bVar, bVar2);
    }

    public static E8.a c(C1714i1 c1714i1, EntryRequestActivity entryRequestActivity, w8.d dVar) {
        return (E8.a) p015f7.g.e(c1714i1.c(entryRequestActivity, dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public E8.a get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
