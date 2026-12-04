package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.OnlineCheckInService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideOnlineCheckInServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J implements p015f7.d<OnlineCheckInService> {
    private final p042o7.b<Retrofit> a;

    public J(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static J a(p042o7.b<Retrofit> bVar) {
        return new J(bVar);
    }

    public static OnlineCheckInService c(Retrofit retrofit) {
        return (OnlineCheckInService) p015f7.g.e(C1640a.a.I(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OnlineCheckInService get() {
        return c(this.a.get());
    }
}
