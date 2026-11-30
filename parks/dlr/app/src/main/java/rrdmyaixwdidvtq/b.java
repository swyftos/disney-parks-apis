package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.TrafficStats;
import jq0.z0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\tJ\u0013\u0010\f\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/datacollection/core/NetDataUsageLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "getConnectionType", "()Ljava/lang/String;", "getConnectionTypeAb23", "getConnectionTypeBl23", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetDataUsageLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetDataUsageLogsProvider.kt\ncom/inmobile/sse/datacollection/core/NetDataUsageLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,78:1\n50#2,4:79\n*S KotlinDebug\n*F\n+ 1 NetDataUsageLogsProvider.kt\ncom/inmobile/sse/datacollection/core/NetDataUsageLogsProvider\n*L\n23#1:79,4\n*E\n"})
public final class b extends jq0.d<JsonArray> {
    public static int i = 91;
    public static int j = 0;
    public static int k = 1;
    public static int l = 2;

    @NotNull
    private final Context h;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<JsonObjectBuilder, Unit> {
        public a() {
            super(1);
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 0;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 17;
        }

        public final void a(@NotNull JsonObjectBuilder jsonObjectBuilder) {
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
            JsonElementBuildersKt.put(jsonObjectBuilder, "connection_type", b.k(b.this));
            int i = ((i() + h()) * i()) % f();
            g();
            int i2 = i();
            int iH = (i2 * (h() + i2)) % f();
            JsonElementBuildersKt.put(jsonObjectBuilder, "bytes_sent", String.valueOf(TrafficStats.getTotalTxBytes()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "bytes_received", String.valueOf(TrafficStats.getTotalRxBytes()));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((JsonObjectBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context) {
        super(rrdmyaixwdidvtq.a.C0013a.a.r(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.h = context;
    }

    private final String i() {
        int i2 = i;
        int i3 = k;
        int i4 = l;
        if (((i2 + i3) * i2) % i4 != 0) {
            if (((i3 + i2) * i2) % i4 != j) {
                i = m();
                j = m();
            }
            i = 92;
            j = m();
        }
        return j();
    }

    @SuppressLint({"MissingPermission"})
    private final String j() {
        NetworkCapabilities networkCapabilities;
        int i2 = i;
        if ((i2 * (n() + i2)) % l != 0) {
            i = 43;
            j = m();
        }
        if (z0.e(this.h, "android.permission.ACCESS_NETWORK_STATE")) {
            Object systemService = this.h.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                if (true == networkCapabilities.hasTransport(1)) {
                    return "NETWORK_STATE_WIFI";
                }
                if (true == networkCapabilities.hasTransport(0)) {
                    int i3 = i;
                    if ((i3 * (k + i3)) % l() != 0) {
                        i = 50;
                        j = 45;
                    }
                    return "NETWORK_STATE_MOBILE";
                }
                if (true == networkCapabilities.hasTransport(3)) {
                    return "NETWORK_STATE_ETHERNET";
                }
            }
        }
        return "NETWORK_STATE_DISABLED";
    }

    public static final /* synthetic */ String k(b bVar) {
        int i2 = i;
        int i3 = k;
        int i4 = l;
        if (((i2 + i3) * i2) % i4 != j) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                i = m();
                j = m();
            }
            i = m();
            j = 35;
        }
        return bVar.i();
    }

    public static int l() {
        return 2;
    }

    public static int m() {
        return 54;
    }

    public static int n() {
        return 1;
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super JsonArray> continuation) {
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        a aVar = new a();
        int i2 = i;
        int i3 = k;
        int i4 = l;
        if (((i2 + i3) * i2) % i4 != j) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                i = m();
                j = 95;
            }
            i = m();
            j = m();
        }
        JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, aVar);
        return jsonArrayBuilder.build();
    }
}
