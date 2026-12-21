package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: UserSettingsScreenModule_ProvideUserSettingsScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U7 implements p022b7.d<p296w8.R4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T7 f38020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p036c8.i> f38021b;

    public U7(T7 t10, p139k7.b<p036c8.i> bVar) {
        this.f38020a = t10;
        this.f38021b = bVar;
    }

    public static U7 a(T7 t10, p139k7.b<p036c8.i> bVar) {
        return new U7(t10, bVar);
    }

    public static p296w8.R4 c(T7 t10, p036c8.i iVar) {
        return (p296w8.R4) p022b7.g.e(t10.a(iVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.R4 get() {
        return c(this.f38020a, this.f38021b.get());
    }
}
