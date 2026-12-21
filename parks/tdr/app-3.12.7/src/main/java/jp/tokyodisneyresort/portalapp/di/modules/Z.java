package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.TpsTokenService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideTpsTokenServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z implements p022b7.d<TpsTokenService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38078a;

    public Z(p139k7.b<Retrofit> bVar) {
        this.f38078a = bVar;
    }

    public static Z a(p139k7.b<Retrofit> bVar) {
        return new Z(bVar);
    }

    public static TpsTokenService c(Retrofit retrofit) {
        return (TpsTokenService) p022b7.g.e(C3664a.f38095a.X(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TpsTokenService get() {
        return c(this.f38078a.get());
    }
}
