package V7;

import jp.tokyodisneyresort.portalapp.domain.apis.DeviceTokenService;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: DeviceTokenLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"LV7/a;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceTokenService;", "deviceTokenService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceTokenService;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceTokenService;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceTokenService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DeviceTokenService deviceTokenService;

    @p042o7.a
    public a(DeviceTokenService deviceTokenService) {
        t.f(deviceTokenService, "deviceTokenService");
        this.deviceTokenService = deviceTokenService;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DeviceTokenService getDeviceTokenService() {
        return this.deviceTokenService;
    }
}
