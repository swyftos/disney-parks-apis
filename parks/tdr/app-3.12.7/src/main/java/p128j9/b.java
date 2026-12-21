package p128j9;

import K8.Z;
import Ka.l;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Build;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5733n;
import p337za.G;

/* JADX INFO: compiled from: Bluetooth.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lj9/b;", "", "Landroid/content/Context;", "", "checkBluetoothPermission", "(Landroid/content/Context;)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: Bluetooth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static boolean b(b bVar, Context receiver) {
            C4448t.f(receiver, "$receiver");
            if (Build.VERSION.SDK_INT >= 31) {
                return C5733n.k(receiver, "android.permission.BLUETOOTH_ADVERTISE");
            }
            return true;
        }

        public static Z c(b bVar, final Context context) {
            C4448t.f(context, "context");
            return Z.INSTANCE.b(new l() { // from class: j9.a
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return b.a.d(context, (Z.a) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G d(Context context, Z.a build) {
            C4448t.f(build, "$this$build");
            build.f(context.getString(R$string.label_radio_node_enabling_bluetooth_promotion_dialog_description));
            build.c(true);
            return G.f62060a;
        }

        public static boolean e(b bVar, Context receiver) {
            BluetoothAdapter adapter;
            C4448t.f(receiver, "$receiver");
            Object systemService = receiver.getSystemService("bluetooth");
            BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
            if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) {
                return false;
            }
            return adapter.isEnabled();
        }
    }
}
