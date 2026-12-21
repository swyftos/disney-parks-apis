package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: TpsTicketSelectModule_ProvideTicketSelectScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G7 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D7 f37849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f37850b;

    public G7(D7 d10, p139k7.b<p283v8.d> bVar) {
        this.f37849a = d10;
        this.f37850b = bVar;
    }

    public static G7 a(D7 d10, p139k7.b<p283v8.d> bVar) {
        return new G7(d10, bVar);
    }

    public static androidx.p013lifecycle.I c(D7 d10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(d10.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f37849a, this.f37850b.get());
    }
}
