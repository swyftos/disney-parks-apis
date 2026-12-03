package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.DeviceRegisterService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideDeviceRegisterServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1810t implements p015f7.d<DeviceRegisterService> {
    private final p042o7.b<Retrofit> a;

    public C1810t(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1810t a(p042o7.b<Retrofit> bVar) {
        return new C1810t(bVar);
    }

    public static DeviceRegisterService c(Retrofit retrofit) {
        return (DeviceRegisterService) p015f7.g.e(C1640a.a.s(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DeviceRegisterService get() {
        return c(this.a.get());
    }
}
