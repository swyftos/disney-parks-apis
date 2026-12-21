package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.TrafficStats;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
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

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰνΰΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0003J\b\u0010\t\u001a\u00020\u0007H\u0003J\u0011\u0010\n\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/inmobile/sse/datacollection/core/NetDataUsageLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getConnectionType", "", "getConnectionTypeAb23", "getConnectionTypeBl23", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nNetDataUsageLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetDataUsageLogsProvider.kt\ncom/inmobile/sse/datacollection/core/NetDataUsageLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,78:1\n50#2,4:79\n*S KotlinDebug\n*F\n+ 1 NetDataUsageLogsProvider.kt\ncom/inmobile/sse/datacollection/core/NetDataUsageLogsProvider\n*L\n23#1:79,4\n*E\n"})
public final class C0062 extends AbstractC0073<JsonArray> {

    /* JADX INFO: renamed from: њ045A045Aњ045A045Aњ, reason: contains not printable characters */
    public static int f87045A045A045A045A = 1;

    /* JADX INFO: renamed from: њ045Aњњ045A045Aњ, reason: contains not printable characters */
    public static int f88045A045A045A = 91;

    /* JADX INFO: renamed from: њњ045Aњ045A045Aњ, reason: contains not printable characters */
    public static int f89045A045A045A = 0;

    /* JADX INFO: renamed from: њњњ045A045A045Aњ, reason: contains not printable characters */
    public static int f90045A045A045A = 2;

    /* JADX INFO: renamed from: ч04470447чч04470447, reason: contains not printable characters */
    private final Context f910447044704470447;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰνΰΰΰ$ΰνΰνΰΰΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0063 extends Lambda implements Function1<JsonObjectBuilder, Unit> {
        public C0063() {
            super(1);
        }

        /* JADX INFO: renamed from: њ045A045Aњњњ045A, reason: contains not printable characters */
        public static int m1962045A045A045A() {
            return 2;
        }

        /* JADX INFO: renamed from: њ045Aњњњњ045A, reason: contains not printable characters */
        public static int m1963045A045A() {
            return 0;
        }

        /* JADX INFO: renamed from: њњ045Aњњњ045A, reason: contains not printable characters */
        public static int m1964045A045A() {
            return 1;
        }

        /* JADX INFO: renamed from: њњњњњњ045A, reason: contains not printable characters */
        public static int m1965045A() {
            return 17;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19660425042504250425((JsonObjectBuilder) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Х04250425ХХ04250425, reason: contains not printable characters */
        public final void m19660425042504250425(JsonObjectBuilder jsonObjectBuilder) {
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
            JsonElementBuildersKt.put(jsonObjectBuilder, "connection_type", C0062.m1957042504250425(C0062.this));
            int iM1965045A = ((m1965045A() + m1964045A045A()) * m1965045A()) % m1962045A045A045A();
            m1963045A045A();
            int iM1965045A2 = m1965045A();
            int iM1964045A045A = (iM1965045A2 * (m1964045A045A() + iM1965045A2)) % m1962045A045A045A();
            JsonElementBuildersKt.put(jsonObjectBuilder, "bytes_sent", String.valueOf(TrafficStats.getTotalTxBytes()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "bytes_received", String.valueOf(TrafficStats.getTotalRxBytes()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0062(Context context) {
        super(C0058.C0059.f6604630463.m194104540454(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.f910447044704470447 = context;
    }

    /* JADX INFO: renamed from: Х0425Х0425Х04250425, reason: contains not printable characters */
    private final String m19550425042504250425() {
        int i = f88045A045A045A;
        int i2 = f87045A045A045A045A;
        int i3 = f90045A045A045A;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f89045A045A045A) {
                f88045A045A045A = m1959045A045A045A045A();
                f89045A045A045A = m1959045A045A045A045A();
            }
            f88045A045A045A = 92;
            f89045A045A045A = m1959045A045A045A045A();
        }
        return m19560425042504250425();
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: ХХ04250425Х04250425, reason: contains not printable characters */
    private final String m19560425042504250425() {
        NetworkCapabilities networkCapabilities;
        int i = f88045A045A045A;
        if ((i * (m1960045A045A045A045A() + i)) % f90045A045A045A != 0) {
            f88045A045A045A = 43;
            f89045A045A045A = m1959045A045A045A045A();
        }
        if (C0441.m3749047F(this.f910447044704470447, "android.permission.ACCESS_NETWORK_STATE")) {
            Object systemService = this.f910447044704470447.getSystemService(AnalyticsConstants.CONNECTIVITY);
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                if (true == networkCapabilities.hasTransport(1)) {
                    return "NETWORK_STATE_WIFI";
                }
                if (true == networkCapabilities.hasTransport(0)) {
                    int i2 = f88045A045A045A;
                    if ((i2 * (f87045A045A045A045A + i2)) % m1958045A045A045A045A045A() != 0) {
                        f88045A045A045A = 50;
                        f89045A045A045A = 45;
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

    /* JADX INFO: renamed from: ХХХ0425Х04250425, reason: contains not printable characters */
    public static final /* synthetic */ String m1957042504250425(C0062 c0062) {
        int i = f88045A045A045A;
        int i2 = f87045A045A045A045A;
        int i3 = f90045A045A045A;
        if (((i + i2) * i) % i3 != f89045A045A045A) {
            if ((i * (i2 + i)) % i3 != 0) {
                f88045A045A045A = m1959045A045A045A045A();
                f89045A045A045A = m1959045A045A045A045A();
            }
            f88045A045A045A = m1959045A045A045A045A();
            f89045A045A045A = 35;
        }
        return c0062.m19550425042504250425();
    }

    /* JADX INFO: renamed from: њ045A045A045A045A045Aњ, reason: contains not printable characters */
    public static int m1958045A045A045A045A045A() {
        return 2;
    }

    /* JADX INFO: renamed from: њ045Aњ045A045A045Aњ, reason: contains not printable characters */
    public static int m1959045A045A045A045A() {
        return 54;
    }

    /* JADX INFO: renamed from: њњ045A045A045A045Aњ, reason: contains not printable characters */
    public static int m1960045A045A045A045A() {
        return 1;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0073
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ, reason: contains not printable characters */
    public Object mo19610464046404640464(Continuation<? super JsonArray> continuation) {
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        C0063 c0063 = new C0063();
        int i = f88045A045A045A;
        int i2 = f87045A045A045A045A;
        int i3 = f90045A045A045A;
        if (((i + i2) * i) % i3 != f89045A045A045A) {
            if ((i * (i2 + i)) % i3 != 0) {
                f88045A045A045A = m1959045A045A045A045A();
                f89045A045A045A = 95;
            }
            f88045A045A045A = m1959045A045A045A045A();
            f89045A045A045A = m1959045A045A045A045A();
        }
        JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, c0063);
        return jsonArrayBuilder.build();
    }
}
