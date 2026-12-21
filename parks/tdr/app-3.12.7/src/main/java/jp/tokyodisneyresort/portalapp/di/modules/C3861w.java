package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ETagOnlineCheckInService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideETagOnlineCheckInServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3861w implements p022b7.d<ETagOnlineCheckInService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38340a;

    public C3861w(p139k7.b<Retrofit> bVar) {
        this.f38340a = bVar;
    }

    public static C3861w a(p139k7.b<Retrofit> bVar) {
        return new C3861w(bVar);
    }

    public static ETagOnlineCheckInService c(Retrofit retrofit) {
        return (ETagOnlineCheckInService) p022b7.g.e(C3664a.f38095a.v(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ETagOnlineCheckInService get() {
        return c(this.f38340a.get());
    }
}
