package qe;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.baidu.platform.comapi.map.MapController;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class t extends BroadcastReceiver {
    private final EventChannel.EventSink a;
    private x b;

    public t(EventChannel.EventSink eventSink) {
        this.a = eventSink;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.location.PROVIDERS_CHANGED".equals(intent.getAction())) {
            LocationManager locationManager = (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG);
            boolean zIsProviderEnabled = locationManager.isProviderEnabled("gps");
            boolean zIsProviderEnabled2 = locationManager.isProviderEnabled("network");
            if (zIsProviderEnabled || zIsProviderEnabled2) {
                x xVar = this.b;
                if (xVar == null || xVar == x.disabled) {
                    x xVar2 = x.enabled;
                    this.b = xVar2;
                    this.a.success(Integer.valueOf(xVar2.ordinal()));
                    return;
                }
                return;
            }
            x xVar3 = this.b;
            if (xVar3 == null || xVar3 == x.enabled) {
                x xVar4 = x.disabled;
                this.b = xVar4;
                this.a.success(Integer.valueOf(xVar4.ordinal()));
            }
        }
    }
}
