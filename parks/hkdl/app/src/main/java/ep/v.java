package ep;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import bp.p;
import bp.x;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.model.FacilityAnalyticsNames;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o20.SpeedInfo;
import qm.j;
import qm.n;
import wo.f;
import wo.g;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 r2\u00020\u0001:\u0001sB[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010$J!\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010.\u001a\u00020-2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+H\u0002¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001d¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u001d¢\u0006\u0004\b2\u00101J\r\u00103\u001a\u00020\u001d¢\u0006\u0004\b3\u00101J\r\u00104\u001a\u00020\u001d¢\u0006\u0004\b4\u00101J\r\u00105\u001a\u00020\u001d¢\u0006\u0004\b5\u00101J\u0015\u00108\u001a\u00020\u001d2\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u001d¢\u0006\u0004\b:\u00101J\u001f\u0010=\u001a\u00020\u001d2\u0010\u0010<\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030+0;¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u001d¢\u0006\u0004\b?\u00101J\r\u0010@\u001a\u00020\u001d¢\u0006\u0004\b@\u00101J\u0015\u0010A\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\"2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020-2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\bG\u0010HJ\u001d\u0010K\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a¢\u0006\u0004\bM\u0010NR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010QR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010RR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010SR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010TR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010UR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010VR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010WR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010XR\"\u0010Y\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010_\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010\\\"\u0004\ba\u0010^R\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u0016\u0010f\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010ZR\u0016\u0010g\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010ZR\u0016\u0010h\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR(\u0010k\u001a\u0004\u0018\u00010\"2\b\u0010j\u001a\u0004\u0018\u00010\"8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR(\u0010o\u001a\u0004\u0018\u00010\u001b2\b\u0010j\u001a\u0004\u0018\u00010\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bo\u0010i\u001a\u0004\bp\u0010q¨\u0006t"}, d2 = {"Lb30/v;", "", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lqm/j;", "analyticsHelper", "Lqm/n;", "crashHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lo20/j;", "speedTracker", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Ljava/util/UUID;", "appSessionID", "Lep/w;", "finderDatabase", "<init>", "(Lcom/disney/wdpro/commons/n;Lqm/j;Lqm/n;Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lo20/j;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/facilityui/maps/r;Ljava/util/UUID;Lep/w;)V", "Lb30/u;", "trigger", "", "", "additionalParameters", "", "y", "(Lb30/u;Ljava/util/Map;)V", "o", "(Landroid/content/Context;)Ljava/util/Map;", "", "m", "(Landroid/content/Context;)Ljava/lang/Float;", "", "currentAppVersionCode", "lastRecordedVersionCode", "Lb30/n;", "f", "(II)Lb30/n;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "cardViewItem", "", "p", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)Z", "u", "()V", "w", "g", "t", "c", "Lb30/f;", "cardType", "d", "(Lb30/f;)V", "e", "", "cards", "v", "(Ljava/util/List;)V", "q", "x", "A", "(Lb30/u;)V", "Landroid/content/Intent;", "intent", "h", "(Landroid/content/Intent;)F", "k", "(Landroid/content/Context;)Z", "Landroid/net/ConnectivityManager;", "connectivityManager", "l", "(Landroid/content/Context;Landroid/net/ConnectivityManager;)Ljava/lang/String;", "n", "()Ljava/util/Map;", "Lcom/disney/wdpro/commons/n;", "Lqm/j;", "Lqm/n;", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lo20/j;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/facilityui/maps/r;", "Ljava/util/UUID;", "Lep/w;", "tutorialWasDisplayed", "Z", "getTutorialWasDisplayed", "()Z", "s", "(Z)V", "launchedFromDeepLink", "getLaunchedFromDeepLink", "r", "Lb30/a0;", "nextPlansTrackingState", "Lb30/a0;", "lobOffersTrackingState", "lobOfferExists", "discardAppLoad", "cbDataSynced", "Ljava/lang/String;", "value", "lastKnownBatteryLevelPercentage", "Ljava/lang/Float;", "i", "()Ljava/lang/Float;", "lastKnownBatteryStatus", "j", "()Ljava/lang/String;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPerformanceTrackingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PerformanceTrackingUtil.kt\ncom/disney/wdpro/park/util/PerformanceTrackingUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,775:1\n1#2:776\n*E\n"})
public final class v {
    private final j analyticsHelper;
    private final UUID appSessionID;
    private final AuthenticationManager authenticationManager;
    private String cbDataSynced;
    private final Context context;
    private final n crashHelper;
    private boolean discardAppLoad;
    private final w finderDatabase;
    private Float lastKnownBatteryLevelPercentage;
    private String lastKnownBatteryStatus;
    private boolean launchedFromDeepLink;
    private boolean lobOfferExists;
    private a0 lobOffersTrackingState;
    private final l locationMonitor;
    private final r mapConfiguration;
    private a0 nextPlansTrackingState;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private final o20.j speedTracker;
    private boolean tutorialWasDisplayed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: b30.v$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lb30/v$a;", "", "<init>", "()V", "", "health", "", "a", "(I)Ljava/lang/String;", "status", "b", "subType", "c", "LAST_RECORDED_VERSION_CODE", "Ljava/lang/String;", "DEFAULT_APP_VERSION_CODE", "I", "CHARGING", "DISCHARGING", "CHARGED", "NOT_CHARGING", "UNKNOWN", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(int health) {
            switch (health) {
                case MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE /* 1 */:
                    return FacilityAnalyticsNames.UNKNOWN;
                case 2:
                    return "Good";
                case ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION /* 3 */:
                    return "Overheat";
                case 4:
                    return "Dead";
                case 5:
                    return "OverVoltage";
                case 6:
                    return "UnspecifiedFailure";
                case 7:
                    return "Cold";
                default:
                    return FacilityAnalyticsNames.UNKNOWN;
            }
        }

        public final String b(int status) {
            if (status == 1) {
                return FacilityAnalyticsNames.UNKNOWN;
            }
            if (status == 2) {
                return "Charging";
            }
            if (status == 3) {
                return "Discharging";
            }
            if (status != 4) {
                return status != 5 ? FacilityAnalyticsNames.UNKNOWN : "Charged";
            }
            return "NotCharging";
        }

        public final String c(int subType) {
            switch (subType) {
                case MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE /* 1 */:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION /* 3 */:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return "3G";
                case 13:
                    return "4G";
                case 16:
                case 19:
                default:
                    return FacilityAnalyticsNames.UNKNOWN;
                case 18:
                    return "WiFi";
                case 20:
                    return "5G";
            }
        }

        private Companion() {
        }
    }

    @Inject
    public v(com.disney.wdpro.commons.n nVar, j jVar, n nVar2, Context context, AuthenticationManager authenticationManager, o20.j jVar2, l lVar, r rVar, UUID uuid, @Named("finderDB") w wVar) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar2, "crashHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(jVar2, "speedTracker");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(uuid, "appSessionID");
        Intrinsics.checkNotNullParameter(wVar, "finderDatabase");
        this.parkAppConfiguration = nVar;
        this.analyticsHelper = jVar;
        this.crashHelper = nVar2;
        this.context = context;
        this.authenticationManager = authenticationManager;
        this.speedTracker = jVar2;
        this.locationMonitor = lVar;
        this.mapConfiguration = rVar;
        this.appSessionID = uuid;
        this.finderDatabase = wVar;
        a0.c cVar = a0.c.INSTANCE;
        this.nextPlansTrackingState = cVar;
        this.lobOffersTrackingState = cVar;
        this.cbDataSynced = "0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(v vVar, u uVar, Task task) {
        Intrinsics.checkNotNullParameter(task, "locationSettingsResponse");
        Location locationB = vVar.locationMonitor.b(false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (locationB != null) {
            linkedHashMap.put("horizontalAccuracy", Float.valueOf(locationB.getAccuracy()));
            linkedHashMap.put("isLocationPrecise", Boolean.valueOf(task.isSuccessful()));
        }
        vVar.y(uVar, linkedHashMap);
    }

    private final n f(int currentAppVersionCode, int lastRecordedVersionCode) {
        if (lastRecordedVersionCode == -1) {
            return n.b.INSTANCE;
        }
        if (lastRecordedVersionCode == currentAppVersionCode) {
            return n.d.INSTANCE;
        }
        if (lastRecordedVersionCode < currentAppVersionCode) {
            return n.c.INSTANCE;
        }
        return null;
    }

    private final Float m(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (Settings.System.getInt(contentResolver, "screen_brightness_mode") != 0) {
                return null;
            }
            return Float.valueOf((Settings.System.getInt(contentResolver, "screen_brightness") / 255.0f) * 100);
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    private final Map<String, Object> o(Context context) {
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiInfo connectionInfo = ((WifiManager) systemService).getConnectionInfo();
        String ssid = connectionInfo.getSSID();
        if (ssid == null) {
            ssid = "";
        }
        Pair pair = TuplesKt.to("wifiSSID", ssid);
        String bssid = connectionInfo.getBSSID();
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, TuplesKt.to("wifiBSSID", bssid != null ? bssid : ""), TuplesKt.to("wifiRSSI", Integer.valueOf(connectionInfo.getRssi())), TuplesKt.to("wifiLinkSpeed", Integer.valueOf(connectionInfo.getLinkSpeed())), TuplesKt.to("wifiFrequency", Integer.valueOf(connectionInfo.getFrequency()))});
        mapMutableMapOf.put("rxLinkSpeedMbps", Integer.valueOf(connectionInfo.getRxLinkSpeedMbps()));
        mapMutableMapOf.put("txLinkSpeedMbps", Integer.valueOf(connectionInfo.getTxLinkSpeedMbps()));
        return mapMutableMapOf;
    }

    private final boolean p(CardViewItem<?> cardViewItem) {
        return cardViewItem.getCardItem().getModuleId() == CardItem.Module.OFFER_LOB_1 || cardViewItem.getCardItem().getModuleId() == CardItem.Module.OFFER_LOB_2;
    }

    private final void y(u trigger, Map<String, ? extends Object> additionalParameters) {
        Intent intentRegisterReceiver = this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            Object systemService = this.context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            Location locationB = this.locationMonitor.b(false);
            float fH = h(intentRegisterReceiver);
            Boolean boolValueOf = networkCapabilities != null ? Boolean.valueOf(networkCapabilities.hasTransport(4)) : null;
            boolean zC = g.c(this.context, f.LOCATION);
            Companion companion = INSTANCE;
            Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("batteryState", companion.b(intentRegisterReceiver.getIntExtra("status", -1))), TuplesKt.to("eventTrigger", trigger.getValue()), TuplesKt.to("lowPowerMode", Boolean.valueOf(k(this.context))), TuplesKt.to("networkType", l(this.context, connectivityManager)), TuplesKt.to("appSessionID", this.appSessionID.toString()), TuplesKt.to("batteryLevelPercentage", Float.valueOf(fH)), TuplesKt.to("batteryHealth", companion.a(intentRegisterReceiver.getIntExtra("health", -1))), TuplesKt.to("isLocationEnabled", Boolean.valueOf(zC))});
            mapMutableMapOf.putAll(additionalParameters);
            mapMutableMapOf.putAll(o(this.context));
            Map<String, Object> mapN = n();
            mapMutableMapOf.putAll(mapN);
            Object obj = mapN.get("wifiRawBytes");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
            if (((Long) obj).longValue() > 0) {
                Object obj2 = mapN.get("wifiRawBytes");
                Object obj3 = mapN.get("wifiTimeInMs");
                Objects.toString(obj2);
                Objects.toString(obj3);
            }
            Object obj4 = mapN.get("cellRawBytes");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Long");
            if (((Long) obj4).longValue() > 0) {
                Object obj5 = mapN.get("cellRawBytes");
                Object obj6 = mapN.get("cellTimeInMs");
                Objects.toString(obj5);
                Objects.toString(obj6);
            }
            if (trigger != u.FOREGROUNDING) {
                Float f = this.lastKnownBatteryLevelPercentage;
                Float fValueOf = f != null ? Float.valueOf(f.floatValue() - fH) : null;
                if (fValueOf != null) {
                    mapMutableMapOf.put("deltaBatteryPercentage", Float.valueOf(fValueOf.floatValue()));
                }
            }
            if (trigger != u.FOREGROUNDED) {
                mapMutableMapOf.put("VisitedScreens", "None");
            }
            this.crashHelper.setAttribute("onProperty", "unknown");
            if (locationB != null) {
                boolean zB = this.mapConfiguration.m().b(new p(locationB.getLatitude(), locationB.getLongitude()));
                this.crashHelper.setAttribute("onProperty", zB ? "true" : "false");
                mapMutableMapOf.put("isUserInPark", Boolean.valueOf(zB));
                if (zB) {
                    mapMutableMapOf.put("wifiLat", Double.valueOf(locationB.getLatitude()));
                    mapMutableMapOf.put("wifiLong", Double.valueOf(locationB.getLongitude()));
                }
                this.crashHelper.setAttribute("wifiLat", String.valueOf(locationB.getLatitude()));
                this.crashHelper.setAttribute("wifiLong", String.valueOf(locationB.getLongitude()));
            } else {
                this.crashHelper.removeAttribute("wifiLat");
                this.crashHelper.removeAttribute("wifiLong");
            }
            Float fM = m(this.context);
            if (fM != null) {
                mapMutableMapOf.put("brightnessLevelPercentage", Float.valueOf(fM.floatValue()));
            }
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid != null) {
                mapMutableMapOf.put("swid", userSwid);
            }
            if (trigger == u.APP_LAUNCH) {
                this.analyticsHelper.h("couchbaseDataSynced", "0");
                this.finderDatabase.w(new w.g() { // from class: b30.t
                    public final void a(w.f fVar) {
                        v.z(this.a, fVar);
                    }
                });
            }
            mapMutableMapOf.put("couchbaseDataSynced", this.cbDataSynced);
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                this.analyticsHelper.h("guestUsesVPN", "1");
                mapMutableMapOf.put("guestUsesVPN", "1");
            } else {
                this.analyticsHelper.h("guestUsesVPN", "0");
                mapMutableMapOf.put("guestUsesVPN", "0");
            }
            this.crashHelper.recordCustomEvent("MobilePerformance", "EnergyState", mapMutableMapOf);
            this.lastKnownBatteryLevelPercentage = Float.valueOf(fH);
            this.lastKnownBatteryStatus = String.valueOf(mapMutableMapOf.get("batteryState"));
            this.analyticsHelper.h("battery.percentage", String.valueOf(this.lastKnownBatteryLevelPercentage));
            this.analyticsHelper.h("battery.status", this.lastKnownBatteryStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(v vVar, w.f fVar) {
        if (fVar == w.f.READY && Intrinsics.areEqual(vVar.cbDataSynced, "0")) {
            vVar.cbDataSynced = "1";
            vVar.analyticsHelper.h("couchbaseDataSynced", "1");
        }
    }

    public final void A(final u trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        q80.g.d(this.context).addOnCompleteListener(new OnCompleteListener() { // from class: b30.s
            public final void onComplete(Task task) {
                v.B(this.a, trigger, task);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c() throws NoWhenBranchMatchedException {
        d(f.a.INSTANCE);
        d(f.b.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d(f cardType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (Intrinsics.areEqual(cardType, f.b.INSTANCE)) {
            if (Intrinsics.areEqual(this.nextPlansTrackingState, a0.b.INSTANCE)) {
                this.nextPlansTrackingState = a0.c.INSTANCE;
            }
        } else {
            if (!Intrinsics.areEqual(cardType, f.a.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            if (Intrinsics.areEqual(this.lobOffersTrackingState, a0.b.INSTANCE)) {
                this.lobOffersTrackingState = a0.c.INSTANCE;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e() throws NoWhenBranchMatchedException {
        if (!Intrinsics.areEqual(this.lobOffersTrackingState, a0.b.INSTANCE) || this.lobOfferExists) {
            return;
        }
        d(f.a.INSTANCE);
    }

    public final void g() {
        this.discardAppLoad = true;
    }

    public final float h(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return (intent.getIntExtra("level", -1) / intent.getIntExtra("scale", -1)) * 100;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Float getLastKnownBatteryLevelPercentage() {
        return this.lastKnownBatteryLevelPercentage;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getLastKnownBatteryStatus() {
        return this.lastKnownBatteryStatus;
    }

    public final boolean k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isPowerSaveMode();
    }

    public final String l(Context context, ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        if (Build.VERSION.SDK_INT > 29) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasTransport(0)) {
                    return "Cellular";
                }
                if (networkCapabilities.hasTransport(1)) {
                    return "WiFi";
                }
            }
            return FacilityAnalyticsNames.UNKNOWN;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        Object systemService = context.getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        int networkType = ((TelephonyManager) systemService).getNetworkType();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "Disconnected";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "WiFi";
        }
        return activeNetworkInfo.getType() == 0 ? INSTANCE.c(networkType) : FacilityAnalyticsNames.UNKNOWN;
    }

    public final Map<String, Object> n() {
        SpeedInfo speedInfoG = this.speedTracker.g();
        SpeedInfo speedInfoF = this.speedTracker.f();
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("wifiRawBytes", Long.valueOf(speedInfoG.getTotalBytes())), TuplesKt.to("wifiTimeInMs", Long.valueOf(speedInfoG.getTotalTimeInMs())), TuplesKt.to("avgWifiKbps", Double.valueOf(speedInfoG.getAverage())), TuplesKt.to("cellRawBytes", Long.valueOf(speedInfoF.getTotalBytes())), TuplesKt.to("cellTimeInMs", Long.valueOf(speedInfoF.getTotalTimeInMs())), TuplesKt.to("avgCellKbps", Double.valueOf(speedInfoF.getAverage()))});
        mapMutableMapOf.putAll(this.speedTracker.e());
        this.speedTracker.h();
        return mapMutableMapOf;
    }

    public final void q() {
        a0.c cVar = a0.c.INSTANCE;
        this.lobOffersTrackingState = cVar;
        this.nextPlansTrackingState = cVar;
    }

    public final void r(boolean z) {
        this.launchedFromDeepLink = z;
    }

    public final void s(boolean z) {
        this.tutorialWasDisplayed = z;
    }

    public final void t() {
        if (!this.authenticationManager.isUserAuthenticated()) {
            this.nextPlansTrackingState = a0.c.INSTANCE;
        } else if (Intrinsics.areEqual(this.nextPlansTrackingState, a0.c.INSTANCE)) {
            this.nextPlansTrackingState = a0.b.INSTANCE;
            this.analyticsHelper.trackTimedActionStart("NextPlanCard", (Map) null);
        }
        if (Intrinsics.areEqual(this.lobOffersTrackingState, a0.c.INSTANCE)) {
            this.lobOfferExists = false;
            this.analyticsHelper.trackTimedActionStart("LOBOffersCard", (Map) null);
            this.lobOffersTrackingState = a0.b.INSTANCE;
        }
    }

    public final void u() {
        this.analyticsHelper.trackTimedActionStart("LoadTime", MapsKt.mapOf(TuplesKt.to("flag.tutorial", "0")));
        this.crashHelper.trackTimedActionStart("AppLoadTime", MapsKt.emptyMap());
        int iE = this.parkAppConfiguration.e();
        int iH = x.h(this.context, "lastRecordedVersionCode", -1);
        n nVarF = f(iE, iH);
        if (iH != iE) {
            x.o(this.context, "lastRecordedVersionCode", iE);
        }
        if (nVarF != null) {
            this.crashHelper.trackTimedActionUpdate("AppLoadTime", MapsKt.mapOf(TuplesKt.to("launchType", nVarF.getName())));
        }
    }

    public final void v(List<? extends CardViewItem<?>> cards) {
        Object next;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Object obj = null;
        if (Intrinsics.areEqual(this.nextPlansTrackingState, a0.b.INSTANCE)) {
            Iterator<T> it = cards.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((CardViewItem) next).getCardItem().getModuleId() != CardItem.Module.NEXT_PLAN);
            if (((CardViewItem) next) != null) {
                this.analyticsHelper.trackTimedActionEnd("NextPlanCard");
                this.nextPlansTrackingState = a0.a.INSTANCE;
            }
        }
        if (Intrinsics.areEqual(this.lobOffersTrackingState, a0.b.INSTANCE)) {
            for (Object obj2 : cards) {
                if (p((CardViewItem) obj2)) {
                    obj = obj2;
                    break;
                }
            }
            if (((CardViewItem) obj) != null) {
                this.analyticsHelper.trackTimedActionEnd("LOBOffersCard");
                this.lobOffersTrackingState = a0.a.INSTANCE;
            }
        }
    }

    public final void w() {
        if (this.discardAppLoad || this.launchedFromDeepLink) {
            this.launchedFromDeepLink = false;
            this.discardAppLoad = true;
            return;
        }
        if (this.tutorialWasDisplayed) {
            this.crashHelper.trackTimedActionUpdate("LoadTimeSSO", MapsKt.mapOf(TuplesKt.to("flag.tutorial", "1")));
        } else {
            this.crashHelper.trackTimedActionUpdate("AppLoadTime", MapsKt.mapOf(new Pair[]{TuplesKt.to("authenticated", this.authenticationManager.isUserAuthenticated() ? "1" : "0"), TuplesKt.to("istutorialShown", "0"), TuplesKt.to("isdeepLink", this.launchedFromDeepLink ? "1" : "0")}));
        }
        this.analyticsHelper.trackTimedActionEnd("LoadTime");
        this.crashHelper.trackTimedActionEnd("AppLoadTime");
        this.launchedFromDeepLink = false;
        this.discardAppLoad = true;
    }

    public final void x() {
        if (Intrinsics.areEqual(this.lobOffersTrackingState, a0.b.INSTANCE)) {
            this.lobOfferExists = true;
        }
    }
}
