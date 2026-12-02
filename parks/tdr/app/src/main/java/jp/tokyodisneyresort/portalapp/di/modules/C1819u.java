package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.DeviceTokenService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideDeviceTokenServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1819u implements p015f7.d<DeviceTokenService> {
    private final p042o7.b<Retrofit> a;

    public C1819u(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1819u a(p042o7.b<Retrofit> bVar) {
        return new C1819u(bVar);
    }

    public static DeviceTokenService c(Retrofit retrofit) {
        return (DeviceTokenService) p015f7.g.e(C1640a.a.t(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DeviceTokenService get() {
        return c(this.a.get());
    }
}
