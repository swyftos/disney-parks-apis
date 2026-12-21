package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5590s3;

/* JADX INFO: compiled from: NewsDetailScreenModule_ProvideNewsDetailScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q3 implements p022b7.d<C5590s3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P3 f37969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p036c8.i> f37970b;

    public Q3(P3 p10, p139k7.b<p036c8.i> bVar) {
        this.f37969a = p10;
        this.f37970b = bVar;
    }

    public static Q3 a(P3 p10, p139k7.b<p036c8.i> bVar) {
        return new Q3(p10, bVar);
    }

    public static C5590s3 c(P3 p10, p036c8.i iVar) {
        return (C5590s3) p022b7.g.e(p10.a(iVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5590s3 get() {
        return c(this.f37969a, this.f37970b.get());
    }
}
