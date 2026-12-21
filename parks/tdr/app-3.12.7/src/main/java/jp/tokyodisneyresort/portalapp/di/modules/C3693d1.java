package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConfirmFragment;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestConfirmScreenModule_ProvideEntryRequestConfirmScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3693d1 implements p022b7.d<EntryRequestConfirmScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3684c1 f38132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<EntryRequestConfirmFragment> f38133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<D8.b> f38134c;

    public C3693d1(C3684c1 c3684c1, p139k7.b<EntryRequestConfirmFragment> bVar, p139k7.b<D8.b> bVar2) {
        this.f38132a = c3684c1;
        this.f38133b = bVar;
        this.f38134c = bVar2;
    }

    public static C3693d1 a(C3684c1 c3684c1, p139k7.b<EntryRequestConfirmFragment> bVar, p139k7.b<D8.b> bVar2) {
        return new C3693d1(c3684c1, bVar, bVar2);
    }

    public static EntryRequestConfirmScreenStore c(C3684c1 c3684c1, EntryRequestConfirmFragment entryRequestConfirmFragment, D8.b bVar) {
        return (EntryRequestConfirmScreenStore) p022b7.g.e(c3684c1.a(entryRequestConfirmFragment, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryRequestConfirmScreenStore get() {
        return c(this.f38132a, this.f38133b.get(), this.f38134c.get());
    }
}
