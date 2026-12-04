package p029k9;

import Ka.l;
import L8.Y;
import U7.C1936n;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Build;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: Bluetooth.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lk9/b;", "", "Landroid/content/Context;", "", "checkBluetoothPermission", "(Landroid/content/Context;)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: Bluetooth.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        public static boolean b(b bVar, Context receiver) {
            C1346t.f(receiver, "$receiver");
            if (Build.VERSION.SDK_INT >= 31) {
                return C1936n.l(receiver, "android.permission.BLUETOOTH_ADVERTISE");
            }
            return true;
        }

        public static Y c(b bVar, final Context context) {
            C1346t.f(context, "context");
            return Y.INSTANCE.b(new l() { // from class: k9.a
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return b.a.d(context, (Y.a) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G d(Context context, Y.a build) {
            C1346t.f(build, "$this$build");
            build.f(context.getString(R.string.label_radio_node_enabling_bluetooth_promotion_dialog_description));
            build.c(true);
            return G.a;
        }

        public static boolean e(b bVar, Context receiver) {
            BluetoothAdapter adapter;
            C1346t.f(receiver, "$receiver");
            Object systemService = receiver.getSystemService("bluetooth");
            BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
            if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) {
                return false;
            }
            return adapter.isEnabled();
        }
    }
}
