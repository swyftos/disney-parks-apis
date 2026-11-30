package com.disney.wdpro.dash.couchbase;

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
import cn.f;
import cn.g;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.analytics.a;
import com.disney.wdpro.park.fragments.d;
import com.disney.wdpro.park.monitor.SpeedInfo;
import com.disney.wdpro.park.monitor.j;
import com.disney.wdpro.park.morescreen.c;
import com.disney.wdpro.paymentsui.utils.FinancialSettingsHelperKt;
import com.disney.wdpro.photopass_plus.PhotoPassPlusConstants;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 r2\u00020\u0001:\u0001sB[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010$J!\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010.\u001a\u00020-2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+H\u0002¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001d¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u001d¢\u0006\u0004\b2\u00101J\r\u00103\u001a\u00020\u001d¢\u0006\u0004\b3\u00101J\r\u00104\u001a\u00020\u001d¢\u0006\u0004\b4\u00101J\r\u00105\u001a\u00020\u001d¢\u0006\u0004\b5\u00101J\u0015\u00108\u001a\u00020\u001d2\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u001d¢\u0006\u0004\b:\u00101J\u001f\u0010=\u001a\u00020\u001d2\u0010\u0010<\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030+0;¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u001d¢\u0006\u0004\b?\u00101J\r\u0010@\u001a\u00020\u001d¢\u0006\u0004\b@\u00101J\u0015\u0010A\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\"2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020-2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\bG\u0010HJ\u001d\u0010K\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a¢\u0006\u0004\bM\u0010NR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010QR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010RR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010SR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010TR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010UR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010VR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010WR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010XR\"\u0010Y\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010_\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010\\\"\u0004\ba\u0010^R\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u0016\u0010f\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010ZR\u0016\u0010g\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010ZR\u0016\u0010h\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR(\u0010k\u001a\u0004\u0018\u00010\"2\b\u0010j\u001a\u0004\u0018\u00010\"8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR(\u0010o\u001a\u0004\u0018\u00010\u001b2\b\u0010j\u001a\u0004\u0018\u00010\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bo\u0010i\u001a\u0004\bp\u0010q¨\u0006t"}, d2 = {"Lcom/disney/wdpro/park/util/t;", "", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/park/monitor/j;", "speedTracker", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Ljava/util/UUID;", "appSessionID", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDatabase", "<init>", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/analytics/o;Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/park/monitor/j;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/facilityui/maps/r;Ljava/util/UUID;Lcom/disney/wdpro/dash/couchbase/w;)V", "Lcom/disney/wdpro/park/util/s;", "trigger", "", "", "additionalParameters", "", "y", "(Lcom/disney/wdpro/park/util/s;Ljava/util/Map;)V", "o", "(Landroid/content/Context;)Ljava/util/Map;", "", "m", "(Landroid/content/Context;)Ljava/lang/Float;", "", "currentAppVersionCode", t.LAST_RECORDED_VERSION_CODE, "Lcom/disney/wdpro/park/util/l;", "f", "(II)Lcom/disney/wdpro/park/util/l;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "cardViewItem", "", "p", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)Z", "u", "()V", "w", "g", "t", "c", "Lcom/disney/wdpro/park/util/f;", "cardType", "d", "(Lcom/disney/wdpro/park/util/f;)V", "e", "", "cards", "v", "(Ljava/util/List;)V", "q", "x", "A", "(Lcom/disney/wdpro/park/util/s;)V", "Landroid/content/Intent;", "intent", "h", "(Landroid/content/Intent;)F", "k", "(Landroid/content/Context;)Z", "Landroid/net/ConnectivityManager;", "connectivityManager", "l", "(Landroid/content/Context;Landroid/net/ConnectivityManager;)Ljava/lang/String;", "n", "()Ljava/util/Map;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/analytics/o;", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/park/monitor/j;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/facilityui/maps/r;", "Ljava/util/UUID;", "Lcom/disney/wdpro/dash/couchbase/w;", "tutorialWasDisplayed", "Z", "getTutorialWasDisplayed", "()Z", "s", "(Z)V", "launchedFromDeepLink", "getLaunchedFromDeepLink", "r", "Lcom/disney/wdpro/park/util/y;", "nextPlansTrackingState", "Lcom/disney/wdpro/park/util/y;", "lobOffersTrackingState", "lobOfferExists", "discardAppLoad", "cbDataSynced", "Ljava/lang/String;", "value", "lastKnownBatteryLevelPercentage", "Ljava/lang/Float;", "i", "()Ljava/lang/Float;", "lastKnownBatteryStatus", "j", "()Ljava/lang/String;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPerformanceTrackingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PerformanceTrackingUtil.kt\ncom/disney/wdpro/park/util/PerformanceTrackingUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,775:1\n1#2:776\n*E\n"})
public final class t {

    @NotNull
    public static final String CHARGED = "Charged";

    @NotNull
    public static final String CHARGING = "Charging";
    public static final int DEFAULT_APP_VERSION_CODE = -1;

    @NotNull
    public static final String DISCHARGING = "Discharging";

    @NotNull
    public static final String LAST_RECORDED_VERSION_CODE = "lastRecordedVersionCode";

    @NotNull
    public static final String NOT_CHARGING = "NotCharging";

    @NotNull
    public static final String UNKNOWN = "Unknown";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final UUID appSessionID;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private String cbDataSynced;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;
    private boolean discardAppLoad;

    @NotNull
    private final w finderDatabase;

    @Nullable
    private Float lastKnownBatteryLevelPercentage;

    @Nullable
    private String lastKnownBatteryStatus;
    private boolean launchedFromDeepLink;
    private boolean lobOfferExists;

    @NotNull
    private y lobOffersTrackingState;

    @NotNull
    private final l locationMonitor;

    @NotNull
    private final r mapConfiguration;

    @NotNull
    private y nextPlansTrackingState;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final j speedTracker;
    private boolean tutorialWasDisplayed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.util.t$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/util/t$a;", "", "<init>", "()V", "", "health", "", "a", "(I)Ljava/lang/String;", a.STATUS, "b", "subType", "c", "LAST_RECORDED_VERSION_CODE", "Ljava/lang/String;", "DEFAULT_APP_VERSION_CODE", "I", "CHARGING", "DISCHARGING", "CHARGED", "NOT_CHARGING", "UNKNOWN", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(int health) {
            switch (health) {
                case 1:
                    return "Unknown";
                case 2:
                    return "Good";
                case 3:
                    return "Overheat";
                case 4:
                    return "Dead";
                case com.disney.wdpro.park.feature_flags.a.START_WAIT_SECONDS /* 5 */:
                    return "OverVoltage";
                case 6:
                    return "UnspecifiedFailure";
                case 7:
                    return "Cold";
                default:
                    return "Unknown";
            }
        }

        @NotNull
        public final String b(int status) {
            if (status == 1) {
                return "Unknown";
            }
            if (status == 2) {
                return t.CHARGING;
            }
            if (status == 3) {
                return t.DISCHARGING;
            }
            if (status != 4) {
                return status != 5 ? "Unknown" : t.CHARGED;
            }
            return t.NOT_CHARGING;
        }

        @NotNull
        public final String c(int subType) {
            switch (subType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case com.disney.wdpro.park.feature_flags.a.START_WAIT_SECONDS /* 5 */:
                case 6:
                case 8:
                case 9:
                case d.UNLOCK_SECRET_COUNT /* 10 */:
                case 12:
                case PhotoPassPlusConstants.NUM_DAYS_VACATION_PHOTOS /* 14 */:
                case 15:
                case 17:
                    return "3G";
                case 13:
                    return "4G";
                case c.HEXADECIMAL_RADIX /* 16 */:
                case 19:
                default:
                    return "Unknown";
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
    public t(@NotNull n nVar, @NotNull k kVar, @NotNull o oVar, @NotNull Context context, @NotNull AuthenticationManager authenticationManager, @NotNull j jVar, @NotNull l lVar, @NotNull r rVar, @NotNull UUID uuid, @Named("finderDB") @NotNull w wVar) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(jVar, "speedTracker");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(uuid, "appSessionID");
        Intrinsics.checkNotNullParameter(wVar, "finderDatabase");
        this.parkAppConfiguration = nVar;
        this.analyticsHelper = kVar;
        this.crashHelper = oVar;
        this.context = context;
        this.authenticationManager = authenticationManager;
        this.speedTracker = jVar;
        this.locationMonitor = lVar;
        this.mapConfiguration = rVar;
        this.appSessionID = uuid;
        this.finderDatabase = wVar;
        y.c cVar = y.c.INSTANCE;
        this.nextPlansTrackingState = cVar;
        this.lobOffersTrackingState = cVar;
        this.cbDataSynced = "0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(t tVar, s sVar, Task task) {
        Intrinsics.checkNotNullParameter(task, "locationSettingsResponse");
        Location locationC = tVar.locationMonitor.c(false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (locationC != null) {
            linkedHashMap.put("horizontalAccuracy", Float.valueOf(locationC.getAccuracy()));
            linkedHashMap.put("isLocationPrecise", Boolean.valueOf(task.isSuccessful()));
        }
        tVar.y(sVar, linkedHashMap);
    }

    private final l f(int currentAppVersionCode, int lastRecordedVersionCode) {
        if (lastRecordedVersionCode == -1) {
            return l.b.INSTANCE;
        }
        if (lastRecordedVersionCode == currentAppVersionCode) {
            return l.d.INSTANCE;
        }
        if (lastRecordedVersionCode < currentAppVersionCode) {
            return l.c.INSTANCE;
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

    private final void y(s trigger, Map<String, ? extends Object> additionalParameters) {
        Intent intentRegisterReceiver = this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            Object systemService = this.context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            Location locationC = this.locationMonitor.c(false);
            float fH = h(intentRegisterReceiver);
            Boolean boolValueOf = networkCapabilities != null ? Boolean.valueOf(networkCapabilities.hasTransport(4)) : null;
            boolean zE = g.e(this.context, f.LOCATION);
            Companion companion = INSTANCE;
            Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("batteryState", companion.b(intentRegisterReceiver.getIntExtra(a.STATUS, -1))), TuplesKt.to("eventTrigger", trigger.getValue()), TuplesKt.to("lowPowerMode", Boolean.valueOf(k(this.context))), TuplesKt.to("networkType", l(this.context, connectivityManager)), TuplesKt.to("appSessionID", this.appSessionID.toString()), TuplesKt.to("batteryLevelPercentage", Float.valueOf(fH)), TuplesKt.to("batteryHealth", companion.a(intentRegisterReceiver.getIntExtra("health", -1))), TuplesKt.to("isLocationEnabled", Boolean.valueOf(zE))});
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
            if (trigger != s.FOREGROUNDING) {
                Float f = this.lastKnownBatteryLevelPercentage;
                Float fValueOf = f != null ? Float.valueOf(f.floatValue() - fH) : null;
                if (fValueOf != null) {
                    mapMutableMapOf.put("deltaBatteryPercentage", Float.valueOf(fValueOf.floatValue()));
                }
            }
            if (trigger != s.FOREGROUNDED) {
                mapMutableMapOf.put("VisitedScreens", "None");
            }
            this.crashHelper.setAttribute(a.ON_PROPERTY, a.UNKNOWN);
            if (locationC != null) {
                boolean zB = this.mapConfiguration.getDestinationPropertyBounds().b(new p(locationC.getLatitude(), locationC.getLongitude()));
                this.crashHelper.setAttribute(a.ON_PROPERTY, zB ? "true" : "false");
                mapMutableMapOf.put("isUserInPark", Boolean.valueOf(zB));
                if (zB) {
                    mapMutableMapOf.put("wifiLat", Double.valueOf(locationC.getLatitude()));
                    mapMutableMapOf.put("wifiLong", Double.valueOf(locationC.getLongitude()));
                }
                this.crashHelper.setAttribute("wifiLat", String.valueOf(locationC.getLatitude()));
                this.crashHelper.setAttribute("wifiLong", String.valueOf(locationC.getLongitude()));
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
                mapMutableMapOf.put(ExperienceConstants.SWID, userSwid);
            }
            if (trigger == s.APP_LAUNCH) {
                this.analyticsHelper.j("couchbaseDataSynced", "0");
                this.finderDatabase.w(new w.g() { // from class: com.disney.wdpro.park.util.r
                    public final void a(w.f fVar) {
                        t.z(this.a, fVar);
                    }
                });
            }
            mapMutableMapOf.put("couchbaseDataSynced", this.cbDataSynced);
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                this.analyticsHelper.j("guestUsesVPN", "1");
                mapMutableMapOf.put("guestUsesVPN", "1");
            } else {
                this.analyticsHelper.j("guestUsesVPN", "0");
                mapMutableMapOf.put("guestUsesVPN", "0");
            }
            this.crashHelper.recordCustomEvent("MobilePerformance", "EnergyState", mapMutableMapOf);
            this.lastKnownBatteryLevelPercentage = Float.valueOf(fH);
            this.lastKnownBatteryStatus = String.valueOf(mapMutableMapOf.get("batteryState"));
            this.analyticsHelper.j("battery.percentage", String.valueOf(this.lastKnownBatteryLevelPercentage));
            this.analyticsHelper.j("battery.status", this.lastKnownBatteryStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(t tVar, w.f fVar) {
        if (fVar == w.f.READY && Intrinsics.areEqual(tVar.cbDataSynced, "0")) {
            tVar.cbDataSynced = "1";
            tVar.analyticsHelper.j("couchbaseDataSynced", "1");
        }
    }

    public final void A(@NotNull final s trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        com.disney.wdpro.support.permissions.g.d(this.context).addOnCompleteListener(new OnCompleteListener() { // from class: com.disney.wdpro.park.util.q
            public final void onComplete(Task task) {
                t.B(this.a, trigger, task);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c() throws NoWhenBranchMatchedException {
        d(f.a.INSTANCE);
        d(f.b.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d(@NotNull f cardType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (Intrinsics.areEqual(cardType, f.b.INSTANCE)) {
            if (Intrinsics.areEqual(this.nextPlansTrackingState, y.b.INSTANCE)) {
                this.nextPlansTrackingState = y.c.INSTANCE;
            }
        } else {
            if (!Intrinsics.areEqual(cardType, f.a.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            if (Intrinsics.areEqual(this.lobOffersTrackingState, y.b.INSTANCE)) {
                this.lobOffersTrackingState = y.c.INSTANCE;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e() throws NoWhenBranchMatchedException {
        if (!Intrinsics.areEqual(this.lobOffersTrackingState, y.b.INSTANCE) || this.lobOfferExists) {
            return;
        }
        d(f.a.INSTANCE);
    }

    public final void g() {
        this.discardAppLoad = true;
    }

    public final float h(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return (intent.getIntExtra("level", -1) / intent.getIntExtra("scale", -1)) * 100;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Float getLastKnownBatteryLevelPercentage() {
        return this.lastKnownBatteryLevelPercentage;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getLastKnownBatteryStatus() {
        return this.lastKnownBatteryStatus;
    }

    public final boolean k(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isPowerSaveMode();
    }

    @NotNull
    public final String l(@NotNull Context context, @NotNull ConnectivityManager connectivityManager) {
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
            return "Unknown";
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        Object systemService = context.getSystemService(FinancialSettingsHelperKt.PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        int networkType = ((TelephonyManager) systemService).getNetworkType();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "Disconnected";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "WiFi";
        }
        return activeNetworkInfo.getType() == 0 ? INSTANCE.c(networkType) : "Unknown";
    }

    @NotNull
    public final Map<String, Object> n() {
        SpeedInfo speedInfoG = this.speedTracker.g();
        SpeedInfo speedInfoF = this.speedTracker.f();
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("wifiRawBytes", Long.valueOf(speedInfoG.getTotalBytes())), TuplesKt.to("wifiTimeInMs", Long.valueOf(speedInfoG.getTotalTimeInMs())), TuplesKt.to("avgWifiKbps", Double.valueOf(speedInfoG.getAverage())), TuplesKt.to("cellRawBytes", Long.valueOf(speedInfoF.getTotalBytes())), TuplesKt.to("cellTimeInMs", Long.valueOf(speedInfoF.getTotalTimeInMs())), TuplesKt.to("avgCellKbps", Double.valueOf(speedInfoF.getAverage()))});
        mapMutableMapOf.putAll(this.speedTracker.e());
        this.speedTracker.h();
        return mapMutableMapOf;
    }

    public final void q() {
        y.c cVar = y.c.INSTANCE;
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
            this.nextPlansTrackingState = y.c.INSTANCE;
        } else if (Intrinsics.areEqual(this.nextPlansTrackingState, y.c.INSTANCE)) {
            this.nextPlansTrackingState = y.b.INSTANCE;
            this.analyticsHelper.trackTimedActionStart("NextPlanCard", (Map) null);
        }
        if (Intrinsics.areEqual(this.lobOffersTrackingState, y.c.INSTANCE)) {
            this.lobOfferExists = false;
            this.analyticsHelper.trackTimedActionStart("LOBOffersCard", (Map) null);
            this.lobOffersTrackingState = y.b.INSTANCE;
        }
    }

    public final void u() {
        this.analyticsHelper.trackTimedActionStart("LoadTime", MapsKt.mapOf(TuplesKt.to("flag.tutorial", "0")));
        this.crashHelper.trackTimedActionStart("AppLoadTime", MapsKt.emptyMap());
        int iE = this.parkAppConfiguration.e();
        int iH = x.h(this.context, LAST_RECORDED_VERSION_CODE, -1);
        l lVarF = f(iE, iH);
        if (iH != iE) {
            x.o(this.context, LAST_RECORDED_VERSION_CODE, iE);
        }
        if (lVarF != null) {
            this.crashHelper.trackTimedActionUpdate("AppLoadTime", MapsKt.mapOf(TuplesKt.to("launchType", lVarF.getName())));
        }
    }

    public final void v(@NotNull List<? extends CardViewItem<?>> cards) {
        Object next;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Object obj = null;
        if (Intrinsics.areEqual(this.nextPlansTrackingState, y.b.INSTANCE)) {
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
                this.nextPlansTrackingState = y.a.INSTANCE;
            }
        }
        if (Intrinsics.areEqual(this.lobOffersTrackingState, y.b.INSTANCE)) {
            for (Object obj2 : cards) {
                if (p((CardViewItem) obj2)) {
                    obj = obj2;
                    break;
                }
            }
            if (((CardViewItem) obj) != null) {
                this.analyticsHelper.trackTimedActionEnd("LOBOffersCard");
                this.lobOffersTrackingState = y.a.INSTANCE;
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
        if (Intrinsics.areEqual(this.lobOffersTrackingState, y.b.INSTANCE)) {
            this.lobOfferExists = true;
        }
    }
}
