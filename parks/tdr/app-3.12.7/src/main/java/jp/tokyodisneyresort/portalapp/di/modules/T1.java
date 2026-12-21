package jp.tokyodisneyresort.portalapp.di.modules;

import C8.FastPassDetailScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassDetailScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassDetailScreenModule_ProvideAsyncFastPassDetailScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T1 implements p022b7.d<p283v8.r<FastPassDetailScreen>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S1 f38003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<FastPassDetailScreenStoreWrapper> f38004b;

    public T1(S1 s10, p139k7.b<FastPassDetailScreenStoreWrapper> bVar) {
        this.f38003a = s10;
        this.f38004b = bVar;
    }

    public static T1 a(S1 s10, p139k7.b<FastPassDetailScreenStoreWrapper> bVar) {
        return new T1(s10, bVar);
    }

    public static p283v8.r<FastPassDetailScreen> c(S1 s10, FastPassDetailScreenStoreWrapper fastPassDetailScreenStoreWrapper) {
        return (p283v8.r) p022b7.g.e(s10.a(fastPassDetailScreenStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<FastPassDetailScreen> get() {
        return c(this.f38003a, this.f38004b.get());
    }
}
