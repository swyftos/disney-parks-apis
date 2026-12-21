package jp.tokyodisneyresort.portalapp.di.modules;

import C8.FastPassNonStandardDetailScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassNonStandardDetailModule_ProvideAsyncFastPassNonStandardDetailScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3676b2 implements p022b7.d<p283v8.r<FastPassNonStandardDetailScreen>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3667a2 f38111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<FastPassNonStandardDetailScreenStoreWrapper> f38112b;

    public C3676b2(C3667a2 c3667a2, p139k7.b<FastPassNonStandardDetailScreenStoreWrapper> bVar) {
        this.f38111a = c3667a2;
        this.f38112b = bVar;
    }

    public static C3676b2 a(C3667a2 c3667a2, p139k7.b<FastPassNonStandardDetailScreenStoreWrapper> bVar) {
        return new C3676b2(c3667a2, bVar);
    }

    public static p283v8.r<FastPassNonStandardDetailScreen> c(C3667a2 c3667a2, FastPassNonStandardDetailScreenStoreWrapper fastPassNonStandardDetailScreenStoreWrapper) {
        return (p283v8.r) p022b7.g.e(c3667a2.a(fastPassNonStandardDetailScreenStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<FastPassNonStandardDetailScreen> get() {
        return c(this.f38111a, this.f38112b.get());
    }
}
