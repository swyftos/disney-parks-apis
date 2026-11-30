package com.snap.camerakit.internal;

import android.content.Context;
import com.looksery.sdk.DeviceCompassTracker;
import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.Trackers;
import com.looksery.sdk.listener.GeoDataListener;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bz3 extends ec2 implements hx {
    public final /* synthetic */ Context b;
    public final /* synthetic */ zl4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz3(Context context, zl4 zl4Var) {
        super(1);
        this.b = context;
        this.c = zl4Var;
    }

    public static final void d(zl4 zl4Var) {
        vc0.j(zl4Var, "this$0");
        fu0.a.a("DefaultGeoDataProcessor", "try to request weather data", new Object[0]);
        zl4Var.a.a(ya3.a);
    }

    @Override // com.snap.camerakit.internal.hx
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        c((LSCoreManagerWrapper) obj);
        return u92.a;
    }

    public final void c(LSCoreManagerWrapper lSCoreManagerWrapper) {
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        vo3 vo3Var = new vo3(this.c);
        r90 r90Var = fu0.a;
        r90Var.a("DefaultGeoDataProcessor", "setDeviceLocationTracker: [" + vo3Var + ']', new Object[0]);
        lSCoreManagerWrapper.setDeviceLocationTracker(vo3Var);
        final zl4 zl4Var = this.c;
        GeoDataListener geoDataListener = new GeoDataListener() { // from class: com.snap.camerakit.internal.az3
            public final void requestGeoData() {
                bz3.d(zl4Var);
            }
        };
        r90Var.a("DefaultGeoDataProcessor", "setGeoDataListener: [" + geoDataListener + ']', new Object[0]);
        lSCoreManagerWrapper.setGeoDataListener(geoDataListener);
        DeviceCompassTracker deviceCompassTrackerDeviceCompass = Trackers.deviceCompass(this.b, vo3Var);
        r90Var.a("DefaultGeoDataProcessor", "setDeviceCompassTracker: [" + deviceCompassTrackerDeviceCompass + ']', new Object[0]);
        lSCoreManagerWrapper.setDeviceCompassTracker(deviceCompassTrackerDeviceCompass);
    }
}
