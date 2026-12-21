package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5596t3;

/* JADX INFO: compiled from: NewsListScreenModule_ProvideNewsListScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U3 implements p022b7.d<C5596t3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T3 f38018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p036c8.i> f38019b;

    public U3(T3 t10, p139k7.b<p036c8.i> bVar) {
        this.f38018a = t10;
        this.f38019b = bVar;
    }

    public static U3 a(T3 t10, p139k7.b<p036c8.i> bVar) {
        return new U3(t10, bVar);
    }

    public static C5596t3 c(T3 t10, p036c8.i iVar) {
        return (C5596t3) p022b7.g.e(t10.a(iVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5596t3 get() {
        return c(this.f38018a, this.f38019b.get());
    }
}
