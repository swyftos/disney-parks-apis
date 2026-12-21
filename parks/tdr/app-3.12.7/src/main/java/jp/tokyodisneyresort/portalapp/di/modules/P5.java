package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvideTicketSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class P5 implements p022b7.d<p309x8.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E5 f37962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p296w8.Q3> f37963b;

    public P5(E5 e10, p139k7.b<p296w8.Q3> bVar) {
        this.f37962a = e10;
        this.f37963b = bVar;
    }

    public static P5 a(E5 e10, p139k7.b<p296w8.Q3> bVar) {
        return new P5(e10, bVar);
    }

    public static p309x8.b c(E5 e10, p296w8.Q3 q10) {
        return (p309x8.b) p022b7.g.e(e10.f(q10));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p309x8.b get() {
        return c(this.f37962a, this.f37963b.get());
    }
}
