package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConfirmFragment;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestConfirmScreenModule_ProvideEntryRequestConfirmScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1651b1 implements p015f7.d<EntryRequestConfirmScreenStore> {
    private final C1642a1 a;
    private final p042o7.b<EntryRequestConfirmFragment> b;
    private final p042o7.b<E8.b> c;

    public C1651b1(C1642a1 c1642a1, p042o7.b<EntryRequestConfirmFragment> bVar, p042o7.b<E8.b> bVar2) {
        this.a = c1642a1;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1651b1 a(C1642a1 c1642a1, p042o7.b<EntryRequestConfirmFragment> bVar, p042o7.b<E8.b> bVar2) {
        return new C1651b1(c1642a1, bVar, bVar2);
    }

    public static EntryRequestConfirmScreenStore c(C1642a1 c1642a1, EntryRequestConfirmFragment entryRequestConfirmFragment, E8.b bVar) {
        return (EntryRequestConfirmScreenStore) p015f7.g.e(c1642a1.a(entryRequestConfirmFragment, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryRequestConfirmScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
