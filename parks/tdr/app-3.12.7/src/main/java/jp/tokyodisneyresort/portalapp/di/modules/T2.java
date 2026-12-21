package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvidePlayTabScreenDelegateFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T2 implements p022b7.d<p271u9.q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2 f38005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p271u9.A> f38006b;

    public T2(E2 e10, p139k7.b<p271u9.A> bVar) {
        this.f38005a = e10;
        this.f38006b = bVar;
    }

    public static T2 a(E2 e10, p139k7.b<p271u9.A> bVar) {
        return new T2(e10, bVar);
    }

    public static p271u9.q c(E2 e10, p271u9.A a10) {
        return (p271u9.q) p022b7.g.e(e10.o(a10));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p271u9.q get() {
        return c(this.f38005a, this.f38006b.get());
    }
}
