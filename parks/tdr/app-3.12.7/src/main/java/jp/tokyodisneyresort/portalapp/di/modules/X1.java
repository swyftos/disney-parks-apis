package jp.tokyodisneyresort.portalapp.di.modules;

import C8.C0752k;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassInfoScreenModule_ProvideAsyncFastPassInfoScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class X1 implements p022b7.d<p283v8.r<C0752k>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W1 f38054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<FastPassInfoScreenStoreWrapper> f38055b;

    public X1(W1 w10, p139k7.b<FastPassInfoScreenStoreWrapper> bVar) {
        this.f38054a = w10;
        this.f38055b = bVar;
    }

    public static X1 a(W1 w10, p139k7.b<FastPassInfoScreenStoreWrapper> bVar) {
        return new X1(w10, bVar);
    }

    public static p283v8.r<C0752k> c(W1 w10, FastPassInfoScreenStoreWrapper fastPassInfoScreenStoreWrapper) {
        return (p283v8.r) p022b7.g.e(w10.a(fastPassInfoScreenStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<C0752k> get() {
        return c(this.f38054a, this.f38055b.get());
    }
}
