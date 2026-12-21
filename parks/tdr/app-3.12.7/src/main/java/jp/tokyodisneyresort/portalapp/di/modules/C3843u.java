package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.DeviceTokenService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideDeviceTokenServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3843u implements p022b7.d<DeviceTokenService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38308a;

    public C3843u(p139k7.b<Retrofit> bVar) {
        this.f38308a = bVar;
    }

    public static C3843u a(p139k7.b<Retrofit> bVar) {
        return new C3843u(bVar);
    }

    public static DeviceTokenService c(Retrofit retrofit) {
        return (DeviceTokenService) p022b7.g.e(C3664a.f38095a.t(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DeviceTokenService get() {
        return c(this.f38308a.get());
    }
}
