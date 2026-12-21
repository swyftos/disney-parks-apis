package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoModule_ProvideEntryRequestScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3729h1 implements p022b7.d<EntryRequestInfoScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3702e1 f38168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<EntryRequestInfoActivity> f38169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38170c;

    public C3729h1(C3702e1 c3702e1, p139k7.b<EntryRequestInfoActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38168a = c3702e1;
        this.f38169b = bVar;
        this.f38170c = bVar2;
    }

    public static C3729h1 a(C3702e1 c3702e1, p139k7.b<EntryRequestInfoActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3729h1(c3702e1, bVar, bVar2);
    }

    public static EntryRequestInfoScreenStore c(C3702e1 c3702e1, EntryRequestInfoActivity entryRequestInfoActivity, androidx.lifecycle.K.b bVar) {
        return (EntryRequestInfoScreenStore) p022b7.g.e(c3702e1.c(entryRequestInfoActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryRequestInfoScreenStore get() {
        return c(this.f38168a, this.f38169b.get(), this.f38170c.get());
    }
}
