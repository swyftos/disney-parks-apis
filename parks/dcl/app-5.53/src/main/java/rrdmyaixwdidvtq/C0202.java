package rrdmyaixwdidvtq;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.μμϑμμμϑ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u0011\u0010\f\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/inmobile/sse/datacollection/core/BluetoothInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getScanMode", "", "scanMode", "", "getState", "state", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nBluetoothInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BluetoothInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BluetoothInfoLogsProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,88:1\n31#2:89\n27#3,4:90\n*S KotlinDebug\n*F\n+ 1 BluetoothInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BluetoothInfoLogsProvider\n*L\n42#1:89\n44#1:90,4\n*E\n"})
public final class C0202 extends AbstractC0073<JsonArray> {

    /* JADX INFO: renamed from: Ѻ047A047AѺѺѺѺ, reason: contains not printable characters */
    public static int f733047A047A = 0;

    /* JADX INFO: renamed from: ѺѺ047A047AѺѺѺ, reason: contains not printable characters */
    public static int f734047A047A = 2;

    /* JADX INFO: renamed from: ѺѺ047AѺѺѺѺ, reason: contains not printable characters */
    public static int f735047A = 86;

    /* JADX INFO: renamed from: ѺѺѺ047AѺѺѺ, reason: contains not printable characters */
    public static int f736047A = 1;

    /* JADX INFO: renamed from: й043904390439й0439й, reason: contains not printable characters */
    private final Context f7370439043904390439;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0202(Context context) {
        super(C0058.C0059.f6604630463.m1933045404540454(), new C0098(context, 0, CollectionsKt.listOf(new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"}), null, 10, null));
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.f7370439043904390439 = context;
    }

    /* JADX INFO: renamed from: Х04250425Х0425ХХ, reason: contains not printable characters */
    private final String m2629042504250425(int i) {
        if (i == 0) {
            return "DISCONNECTED";
        }
        if (i == 1) {
            int i2 = f735047A;
            if (((f736047A + i2) * i2) % m2632047A047A() != f733047A047A) {
                f735047A = 90;
                f733047A047A = 84;
            }
            return "CONNECTING";
        }
        if (i == 2) {
            return "CONNECTED";
        }
        if (i == 3) {
            return "DISCONNECTING";
        }
        switch (i) {
            case 10:
                return "OFF";
            case 11:
                return "TURNING ON";
            case 12:
                return "ON";
            case 13:
                return "TURNING OFF";
            default:
                int i3 = f735047A;
                if (((f736047A + i3) * i3) % m2632047A047A() != m2633047A()) {
                    f735047A = 71;
                    f733047A047A = 2;
                }
                return "OTHER";
        }
    }

    /* JADX INFO: renamed from: ХХ0425Х0425ХХ, reason: contains not printable characters */
    private final String m263004250425(int i) {
        String str;
        int i2 = 20;
        if (i != 20) {
            if (i == 21) {
                return "CONNECTABLE";
            }
            if (i != 23) {
                return "OTHER";
            }
            int i3 = f735047A;
            str = "CONNECTABLE_DISCOVERABLE";
            if ((i3 * (f736047A + i3)) % f734047A047A != 0) {
            }
            return str;
        }
        str = "NONE";
        if (((m2631047A047A047A() + f736047A) * m2631047A047A047A()) % f734047A047A == f733047A047A) {
            return "NONE";
        }
        i2 = 54;
        f735047A = i2;
        f733047A047A = m2631047A047A047A();
        return str;
    }

    /* JADX INFO: renamed from: Ѻ047A047A047AѺѺѺ, reason: contains not printable characters */
    public static int m2631047A047A047A() {
        return 42;
    }

    /* JADX INFO: renamed from: Ѻ047AѺ047AѺѺѺ, reason: contains not printable characters */
    public static int m2632047A047A() {
        return 2;
    }

    /* JADX INFO: renamed from: ѺѺѺѺ047AѺѺ, reason: contains not printable characters */
    public static int m2633047A() {
        return 0;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0073
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo19610464046404640464(Continuation<? super JsonArray> continuation) {
        BluetoothManager bluetoothManager = (BluetoothManager) ContextCompat.getSystemService(this.f7370439043904390439, BluetoothManager.class);
        JsonObject jsonObjectBuild = null;
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        if (adapter != null) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, AppMeasurementSdk.ConditionalUserProperty.NAME, adapter.getName());
            JsonElementBuildersKt.put(jsonObjectBuilder, "state", m2629042504250425(adapter.getState()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "scan_mode", m263004250425(adapter.getScanMode()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_enabled", C0079.m2045043B043B043B043B(adapter.isEnabled()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_discovering", C0079.m2045043B043B043B043B(adapter.isDiscovering()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "paired_devices", adapter.getBondedDevices().toString());
            int i = f735047A;
            if ((i * (f736047A + i)) % f734047A047A != 0) {
                f735047A = 82;
                f733047A047A = m2631047A047A047A();
            }
            jsonObjectBuild = jsonObjectBuilder.build();
        }
        if (jsonObjectBuild == null) {
            return new JsonArray(CollectionsKt.emptyList());
        }
        JsonArray jsonArray = new JsonArray(CollectionsKt.listOf(jsonObjectBuild));
        int i2 = f735047A;
        if (((f736047A + i2) * i2) % m2632047A047A() != f733047A047A) {
            f735047A = 30;
            f733047A047A = 11;
        }
        return jsonArray;
    }
}
