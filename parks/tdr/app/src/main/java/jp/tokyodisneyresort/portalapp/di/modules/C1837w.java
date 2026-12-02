package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ETagOnlineCheckInService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideETagOnlineCheckInServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1837w implements p015f7.d<ETagOnlineCheckInService> {
    private final p042o7.b<Retrofit> a;

    public C1837w(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1837w a(p042o7.b<Retrofit> bVar) {
        return new C1837w(bVar);
    }

    public static ETagOnlineCheckInService c(Retrofit retrofit) {
        return (ETagOnlineCheckInService) p015f7.g.e(C1640a.a.v(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ETagOnlineCheckInService get() {
        return c(this.a.get());
    }
}
