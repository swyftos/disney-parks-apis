package V7;

import jp.tokyodisneyresort.portalapp.domain.apis.DeviceTokenService;
import p015f7.d;

/* JADX INFO: compiled from: DeviceTokenLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b implements d<a> {
    private final p042o7.b<DeviceTokenService> a;

    public b(p042o7.b<DeviceTokenService> bVar) {
        this.a = bVar;
    }

    public static b a(p042o7.b<DeviceTokenService> bVar) {
        return new b(bVar);
    }

    public static a c(DeviceTokenService deviceTokenService) {
        return new a(deviceTokenService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.a.get());
    }
}
