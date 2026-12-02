package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.LastModifiedOnlineCheckInService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideLastModifiedOnlineCheckInServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E implements p015f7.d<LastModifiedOnlineCheckInService> {
    private final p042o7.b<Retrofit> a;

    public E(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static E a(p042o7.b<Retrofit> bVar) {
        return new E(bVar);
    }

    public static LastModifiedOnlineCheckInService c(Retrofit retrofit) {
        return (LastModifiedOnlineCheckInService) p015f7.g.e(C1640a.a.D(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LastModifiedOnlineCheckInService get() {
        return c(this.a.get());
    }
}
