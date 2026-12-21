package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ListModeStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListModeModule_ProvideListModeStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3891z2 implements p022b7.d<ListModeStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3864w2 f38388a;

    public C3891z2(C3864w2 c3864w2) {
        this.f38388a = c3864w2;
    }

    public static C3891z2 a(C3864w2 c3864w2) {
        return new C3891z2(c3864w2);
    }

    public static ListModeStoreWrapper c(C3864w2 c3864w2) {
        return (ListModeStoreWrapper) p022b7.g.e(c3864w2.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ListModeStoreWrapper get() {
        return c(this.f38388a);
    }
}
