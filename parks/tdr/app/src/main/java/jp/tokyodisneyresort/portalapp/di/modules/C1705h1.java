package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestPreConfirmFragment;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestPreConfirmScreenModule_ProvideEntryRequestPreConfirmScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1705h1 implements p015f7.d<EntryRequestPreConfirmScreenStore> {
    private final C1696g1 a;
    private final p042o7.b<EntryRequestPreConfirmFragment> b;
    private final p042o7.b<E8.b> c;

    public C1705h1(C1696g1 c1696g1, p042o7.b<EntryRequestPreConfirmFragment> bVar, p042o7.b<E8.b> bVar2) {
        this.a = c1696g1;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1705h1 a(C1696g1 c1696g1, p042o7.b<EntryRequestPreConfirmFragment> bVar, p042o7.b<E8.b> bVar2) {
        return new C1705h1(c1696g1, bVar, bVar2);
    }

    public static EntryRequestPreConfirmScreenStore c(C1696g1 c1696g1, EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, E8.b bVar) {
        return (EntryRequestPreConfirmScreenStore) p015f7.g.e(c1696g1.a(entryRequestPreConfirmFragment, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryRequestPreConfirmScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
