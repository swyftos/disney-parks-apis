package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestPreConfirmFragment;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestPreConfirmScreenModule_ProvideEntryRequestPreConfirmScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3747j1 implements p022b7.d<EntryRequestPreConfirmScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3738i1 f38187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<EntryRequestPreConfirmFragment> f38188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<D8.b> f38189c;

    public C3747j1(C3738i1 c3738i1, p139k7.b<EntryRequestPreConfirmFragment> bVar, p139k7.b<D8.b> bVar2) {
        this.f38187a = c3738i1;
        this.f38188b = bVar;
        this.f38189c = bVar2;
    }

    public static C3747j1 a(C3738i1 c3738i1, p139k7.b<EntryRequestPreConfirmFragment> bVar, p139k7.b<D8.b> bVar2) {
        return new C3747j1(c3738i1, bVar, bVar2);
    }

    public static EntryRequestPreConfirmScreenStore c(C3738i1 c3738i1, EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, D8.b bVar) {
        return (EntryRequestPreConfirmScreenStore) p022b7.g.e(c3738i1.a(entryRequestPreConfirmFragment, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryRequestPreConfirmScreenStore get() {
        return c(this.f38187a, this.f38188b.get(), this.f38189c.get());
    }
}
