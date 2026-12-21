package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestScreenModule_ProvideEntryRequestScreenViewModelFactoryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3854v1 implements p022b7.d<D8.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3756k1 f38327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<EntryRequestActivity> f38328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38329c;

    public C3854v1(C3756k1 c3756k1, p139k7.b<EntryRequestActivity> bVar, p139k7.b<p283v8.d> bVar2) {
        this.f38327a = c3756k1;
        this.f38328b = bVar;
        this.f38329c = bVar2;
    }

    public static C3854v1 a(C3756k1 c3756k1, p139k7.b<EntryRequestActivity> bVar, p139k7.b<p283v8.d> bVar2) {
        return new C3854v1(c3756k1, bVar, bVar2);
    }

    public static D8.a c(C3756k1 c3756k1, EntryRequestActivity entryRequestActivity, p283v8.d dVar) {
        return (D8.a) p022b7.g.e(c3756k1.c(entryRequestActivity, dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public D8.a get() {
        return c(this.f38327a, this.f38328b.get(), this.f38329c.get());
    }
}
