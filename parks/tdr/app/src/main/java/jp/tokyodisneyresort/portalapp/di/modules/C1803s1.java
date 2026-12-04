package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestScreenModule_ProvideEntryRequestScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1803s1 implements p015f7.d<EntryRequestScreenStore> {
    private final C1714i1 a;
    private final p042o7.b<EntryRequestActivity> b;
    private final p042o7.b<E8.a> c;

    public C1803s1(C1714i1 c1714i1, p042o7.b<EntryRequestActivity> bVar, p042o7.b<E8.a> bVar2) {
        this.a = c1714i1;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1803s1 a(C1714i1 c1714i1, p042o7.b<EntryRequestActivity> bVar, p042o7.b<E8.a> bVar2) {
        return new C1803s1(c1714i1, bVar, bVar2);
    }

    public static EntryRequestScreenStore c(C1714i1 c1714i1, EntryRequestActivity entryRequestActivity, E8.a aVar) {
        return (EntryRequestScreenStore) p015f7.g.e(c1714i1.b(entryRequestActivity, aVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryRequestScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
