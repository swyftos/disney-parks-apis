package rrdmyaixwdidvtq;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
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
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u0011\u0010\f\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/inmobile/sse/datacollection/core/BluetoothInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getScanMode", "", "scanMode", "", "getState", "state", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBluetoothInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BluetoothInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BluetoothInfoLogsProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,88:1\n31#2:89\n27#3,4:90\n*S KotlinDebug\n*F\n+ 1 BluetoothInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BluetoothInfoLogsProvider\n*L\n42#1:89\n44#1:90,4\n*E\n"})
public final class C0435 extends AbstractC0306<JsonArray> {

    /* JADX INFO: renamed from: Ѻ047A047AѺѺѺѺ, reason: contains not printable characters */
    public static int f3396047A047A = 0;

    /* JADX INFO: renamed from: ѺѺ047A047AѺѺѺ, reason: contains not printable characters */
    public static int f3397047A047A = 2;

    /* JADX INFO: renamed from: ѺѺ047AѺѺѺѺ, reason: contains not printable characters */
    public static int f3398047A = 86;

    /* JADX INFO: renamed from: ѺѺѺ047AѺѺѺ, reason: contains not printable characters */
    public static int f3399047A = 1;

    /* JADX INFO: renamed from: й043904390439й0439й, reason: contains not printable characters */
    private final Context f34000439043904390439;

    public C0435(Context appContext) {
        Context context;
        C0331 c0331;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C0347<JsonArray> c0347M9263045404540454 = C0291.C0292.f272904630463.m9263045404540454();
        if (Build.VERSION.SDK_INT >= 31) {
            c0331 = new C0331(appContext, 0, CollectionsKt.listOf((Object[]) new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"}), null, 10, null);
            context = appContext;
        } else {
            context = appContext;
            c0331 = new C0331(context, 0, CollectionsKt.listOf((Object[]) new String[]{"android.permission.BLUETOOTH_ADMIN", "android.permission.BLUETOOTH"}), null, 10, null);
        }
        super(c0347M9263045404540454, c0331);
        this.f34000439043904390439 = context;
    }

    /* JADX INFO: renamed from: Х04250425Х0425ХХ, reason: contains not printable characters */
    private final String m9959042504250425(int i) {
        if (i == 0) {
            return "DISCONNECTED";
        }
        if (i == 1) {
            int i2 = f3398047A;
            if (((f3399047A + i2) * i2) % m9962047A047A() != f3396047A047A) {
                f3398047A = 90;
                f3396047A047A = 84;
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
                int i3 = f3398047A;
                if (((f3399047A + i3) * i3) % m9962047A047A() != m9963047A()) {
                    f3398047A = 71;
                    f3396047A047A = 2;
                }
                return "OTHER";
        }
    }

    /* JADX INFO: renamed from: ХХ0425Х0425ХХ, reason: contains not printable characters */
    private final String m996004250425(int i) {
        String str;
        int i2 = 20;
        if (i != 20) {
            if (i == 21) {
                return "CONNECTABLE";
            }
            if (i != 23) {
                return "OTHER";
            }
            int i3 = f3398047A;
            str = "CONNECTABLE_DISCOVERABLE";
            if ((i3 * (f3399047A + i3)) % f3397047A047A != 0) {
            }
            return str;
        }
        str = "NONE";
        if (((m9961047A047A047A() + f3399047A) * m9961047A047A047A()) % f3397047A047A == f3396047A047A) {
            return "NONE";
        }
        i2 = 54;
        f3398047A = i2;
        f3396047A047A = m9961047A047A047A();
        return str;
    }

    /* JADX INFO: renamed from: Ѻ047A047A047AѺѺѺ, reason: contains not printable characters */
    public static int m9961047A047A047A() {
        return 42;
    }

    /* JADX INFO: renamed from: Ѻ047AѺ047AѺѺѺ, reason: contains not printable characters */
    public static int m9962047A047A() {
        return 2;
    }

    /* JADX INFO: renamed from: ѺѺѺѺ047AѺѺ, reason: contains not printable characters */
    public static int m9963047A() {
        return 0;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0306
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo92910464046404640464(Continuation<? super JsonArray> continuation) {
        BluetoothManager bluetoothManager = (BluetoothManager) ContextCompat.getSystemService(this.f34000439043904390439, BluetoothManager.class);
        JsonObject jsonObjectBuild = null;
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        if (adapter != null) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "name", adapter.getName());
            JsonElementBuildersKt.put(jsonObjectBuilder, "state", m9959042504250425(adapter.getState()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "scan_mode", m996004250425(adapter.getScanMode()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_enabled", C0312.m9375043B043B043B043B(adapter.isEnabled()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_discovering", C0312.m9375043B043B043B043B(adapter.isDiscovering()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "paired_devices", adapter.getBondedDevices().toString());
            int i = f3398047A;
            if ((i * (f3399047A + i)) % f3397047A047A != 0) {
                f3398047A = 82;
                f3396047A047A = m9961047A047A047A();
            }
            jsonObjectBuild = jsonObjectBuilder.build();
        }
        if (jsonObjectBuild == null) {
            return new JsonArray(CollectionsKt.emptyList());
        }
        JsonArray jsonArray = new JsonArray(CollectionsKt.listOf(jsonObjectBuild));
        int i2 = f3398047A;
        if (((f3399047A + i2) * i2) % m9962047A047A() != f3396047A047A) {
            f3398047A = 30;
            f3396047A047A = 11;
        }
        return jsonArray;
    }
}
