package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenModule_ProvideContentTimeSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3831s5 implements p022b7.d<p322y8.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3715f5 f38287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p296w8.O3> f38288b;

    public C3831s5(C3715f5 c3715f5, p139k7.b<p296w8.O3> bVar) {
        this.f38287a = c3715f5;
        this.f38288b = bVar;
    }

    public static C3831s5 a(C3715f5 c3715f5, p139k7.b<p296w8.O3> bVar) {
        return new C3831s5(c3715f5, bVar);
    }

    public static p322y8.b c(C3715f5 c3715f5, p296w8.O3 o10) {
        return (p322y8.b) p022b7.g.e(c3715f5.a(o10));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p322y8.b get() {
        return c(this.f38287a, this.f38288b.get());
    }
}
