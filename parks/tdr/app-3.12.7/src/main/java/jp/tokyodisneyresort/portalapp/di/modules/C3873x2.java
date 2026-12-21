package jp.tokyodisneyresort.portalapp.di.modules;

import C8.C0758q;
import jp.tokyodisneyresort.portalapp.flux.stores.ListModeStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListModeModule_ProvideAsyncListModeDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3873x2 implements p022b7.d<p283v8.r<C0758q>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3864w2 f38353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<ListModeStoreWrapper> f38354b;

    public C3873x2(C3864w2 c3864w2, p139k7.b<ListModeStoreWrapper> bVar) {
        this.f38353a = c3864w2;
        this.f38354b = bVar;
    }

    public static C3873x2 a(C3864w2 c3864w2, p139k7.b<ListModeStoreWrapper> bVar) {
        return new C3873x2(c3864w2, bVar);
    }

    public static p283v8.r<C0758q> c(C3864w2 c3864w2, ListModeStoreWrapper listModeStoreWrapper) {
        return (p283v8.r) p022b7.g.e(c3864w2.a(listModeStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<C0758q> get() {
        return c(this.f38353a, this.f38354b.get());
    }
}
