package K8;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5733n;

/* JADX INFO: compiled from: RideShotCoordination.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"LK8/f0;", "", "Landroid/content/Context;", "context", "", "getBluetoothEnabled", "(Landroid/content/Context;)Z", "getBluetoothAdvertisePermissionGranted", "getAccessLocationPermissionGranted", "getLocationEnable", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface f0 {

    /* JADX INFO: compiled from: RideShotCoordination.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static boolean a(f0 f0Var, Context context) {
            return C5733n.k(context, "android.permission.ACCESS_FINE_LOCATION");
        }

        private static boolean b(f0 f0Var, Context context) {
            if (Build.VERSION.SDK_INT >= 31) {
                return C5733n.k(context, "android.permission.BLUETOOTH_ADVERTISE");
            }
            return true;
        }

        private static boolean c(f0 f0Var, Context context) {
            BluetoothAdapter adapter;
            Object systemService = context.getSystemService("bluetooth");
            BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
            if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) {
                return false;
            }
            return adapter.isEnabled();
        }

        public static boolean d(f0 f0Var, Context context) {
            C4448t.f(context, "context");
            if (Build.VERSION.SDK_INT >= 31) {
                return c(f0Var, context) && b(f0Var, context) && jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.e();
            }
            return c(f0Var, context) && a(f0Var, context) && e(f0Var, context) && jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.e();
        }

        private static boolean e(f0 f0Var, Context context) {
            Object systemService = context.getSystemService("location");
            LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
            if (locationManager == null) {
                return false;
            }
            return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
        }
    }
}
