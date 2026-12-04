package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoModule_ProvideEntryRequestScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1687f1 implements p015f7.d<EntryRequestInfoScreenStore> {
    private final C1660c1 a;
    private final p042o7.b<EntryRequestInfoActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1687f1(C1660c1 c1660c1, p042o7.b<EntryRequestInfoActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1660c1;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1687f1 a(C1660c1 c1660c1, p042o7.b<EntryRequestInfoActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1687f1(c1660c1, bVar, bVar2);
    }

    public static EntryRequestInfoScreenStore c(C1660c1 c1660c1, EntryRequestInfoActivity entryRequestInfoActivity, androidx.lifecycle.K.b bVar) {
        return (EntryRequestInfoScreenStore) p015f7.g.e(c1660c1.c(entryRequestInfoActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryRequestInfoScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
