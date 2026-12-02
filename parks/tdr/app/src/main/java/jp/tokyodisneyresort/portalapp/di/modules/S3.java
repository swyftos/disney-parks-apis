package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NewsListScreenModule_ProvideNewsListScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class S3 implements p015f7.d<x8.T2> {
    private final R3 a;
    private final p042o7.b<d8.i> b;

    public S3(R3 r3, p042o7.b<d8.i> bVar) {
        this.a = r3;
        this.b = bVar;
    }

    public static S3 a(R3 r3, p042o7.b<d8.i> bVar) {
        return new S3(r3, bVar);
    }

    public static x8.T2 c(R3 r3, d8.i iVar) {
        return (x8.T2) p015f7.g.e(r3.a(iVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.T2 get() {
        return c(this.a, this.b.get());
    }
}
