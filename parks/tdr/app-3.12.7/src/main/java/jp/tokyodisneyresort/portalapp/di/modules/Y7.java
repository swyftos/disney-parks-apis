package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: WinningEntryRequestDetailModule_ProvideWinningEntryRequestDetailActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Y7 implements p022b7.d<p296w8.T4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X7 f38076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p205p8.C> f38077b;

    public Y7(X7 x10, p139k7.b<p205p8.C> bVar) {
        this.f38076a = x10;
        this.f38077b = bVar;
    }

    public static Y7 a(X7 x10, p139k7.b<p205p8.C> bVar) {
        return new Y7(x10, bVar);
    }

    public static p296w8.T4 c(X7 x10, p205p8.C c10) {
        return (p296w8.T4) p022b7.g.e(x10.a(c10));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.T4 get() {
        return c(this.f38076a, this.f38077b.get());
    }
}
