package rrdmyaixwdidvtq;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Build;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/datacollection/core/BluetoothInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "scanMode", "", "getScanMode", "(I)Ljava/lang/String;", "state", "getState", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBluetoothInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BluetoothInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BluetoothInfoLogsProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,88:1\n31#2:89\n27#3,4:90\n*S KotlinDebug\n*F\n+ 1 BluetoothInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BluetoothInfoLogsProvider\n*L\n42#1:89\n44#1:90,4\n*E\n"})
public final class u extends jq0.d<JsonArray> {
    public static int i = 86;
    public static int j = 0;
    public static int k = 1;
    public static int l = 2;

    @NotNull
    private final Context h;

    public u(@NotNull Context context) {
        Context context2;
        k kVar;
        Intrinsics.checkNotNullParameter(context, "appContext");
        jq0.o<JsonArray> oVarJ = a.C0013a.a.j();
        if (Build.VERSION.SDK_INT >= 31) {
            kVar = new k(context, 0, CollectionsKt.listOf(new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"}), null, 10, null);
            context2 = context;
        } else {
            context2 = context;
            kVar = new k(context2, 0, CollectionsKt.listOf(new String[]{"android.permission.BLUETOOTH_ADMIN", "android.permission.BLUETOOTH"}), null, 10, null);
        }
        super(oVarJ, kVar);
        this.h = context2;
    }

    private final String i(int i2) {
        if (i2 == 0) {
            return "DISCONNECTED";
        }
        if (i2 == 1) {
            int i3 = i;
            if (((k + i3) * i3) % l() != j) {
                i = 90;
                j = 84;
            }
            return "CONNECTING";
        }
        if (i2 == 2) {
            return "CONNECTED";
        }
        if (i2 == 3) {
            return "DISCONNECTING";
        }
        switch (i2) {
            case OppOrderState.SETTLEMENT_FAILED /* 10 */:
                return "OFF";
            case OppOrderState.NOT_COLLECTED /* 11 */:
                return "TURNING ON";
            case 12:
                return "ON";
            case 13:
                return "TURNING OFF";
            default:
                int i4 = i;
                if (((k + i4) * i4) % l() != m()) {
                    i = 71;
                    j = 2;
                }
                return "OTHER";
        }
    }

    private final String j(int i2) {
        String str;
        int i3 = 20;
        if (i2 != 20) {
            if (i2 == 21) {
                return "CONNECTABLE";
            }
            if (i2 != 23) {
                return "OTHER";
            }
            int i4 = i;
            str = "CONNECTABLE_DISCOVERABLE";
            if ((i4 * (k + i4)) % l != 0) {
            }
            return str;
        }
        str = "NONE";
        if (((k() + k) * k()) % l == j) {
            return "NONE";
        }
        i3 = 54;
        i = i3;
        j = k();
        return str;
    }

    public static int k() {
        return 42;
    }

    public static int l() {
        return 2;
    }

    public static int m() {
        return 0;
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super JsonArray> continuation) {
        BluetoothManager bluetoothManager = (BluetoothManager) androidx.core.content.a.getSystemService(this.h, BluetoothManager.class);
        JsonObject jsonObjectBuild = null;
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        if (adapter != null) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "name", adapter.getName());
            JsonElementBuildersKt.put(jsonObjectBuilder, "state", i(adapter.getState()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "scan_mode", j(adapter.getScanMode()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_enabled", jq0.h.c(adapter.isEnabled()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_discovering", jq0.h.c(adapter.isDiscovering()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "paired_devices", adapter.getBondedDevices().toString());
            int i2 = i;
            if ((i2 * (k + i2)) % l != 0) {
                i = 82;
                j = k();
            }
            jsonObjectBuild = jsonObjectBuilder.build();
        }
        if (jsonObjectBuild == null) {
            return new JsonArray(CollectionsKt.emptyList());
        }
        JsonArray jsonArray = new JsonArray(CollectionsKt.listOf(jsonObjectBuild));
        int i3 = i;
        if (((k + i3) * i3) % l() != j) {
            i = 30;
            j = 11;
        }
        return jsonArray;
    }
}
