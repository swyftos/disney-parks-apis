package jp.tokyodisneyresort.portalapp.di.modules;

import C8.C0748g;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassCancelScreenModule_ProvideAsyncFastPassCancelScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class P1 implements p022b7.d<p283v8.r<C0748g>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O1 f37959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<FastPassCancelScreenStoreWrapper> f37960b;

    public P1(O1 o10, p139k7.b<FastPassCancelScreenStoreWrapper> bVar) {
        this.f37959a = o10;
        this.f37960b = bVar;
    }

    public static P1 a(O1 o10, p139k7.b<FastPassCancelScreenStoreWrapper> bVar) {
        return new P1(o10, bVar);
    }

    public static p283v8.r<C0748g> c(O1 o10, FastPassCancelScreenStoreWrapper fastPassCancelScreenStoreWrapper) {
        return (p283v8.r) p022b7.g.e(o10.a(fastPassCancelScreenStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<C0748g> get() {
        return c(this.f37959a, this.f37960b.get());
    }
}
