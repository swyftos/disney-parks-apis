package p005a4;

import U3.C1869d;
import Ua.C1878d;
import Ua.s;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Base64;
import com.disney.id.android.C2535d;
import com.disney.id.android.C2552p;
import com.disney.id.android.Guest;
import com.disney.id.android.InterfaceC2537f;
import com.disney.id.android.InterfaceC2539h;
import com.disney.id.android.InterfaceC2542k;
import com.disney.id.android.InterfaceC2550n;
import com.disney.id.android.MigrationInfo;
import com.disney.id.android.OneIDError;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.Token;
import com.disney.id.android.X;
import com.disney.id.android.Z;
import com.disney.id.android.tracker.TrackerEventKey;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.U;
import p314y0.e;

/* JADX INFO: compiled from: OneIDTracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0015\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001.B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b!\u0010\u001dJa\u0010+\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010(\u001a\u0004\u0018\u00010\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010,J=\u0010.\u001a\u00020-2\b\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b.\u0010/J=\u00100\u001a\u00020-2\b\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b0\u0010/JE\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020-2\u0006\u0010*\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b2\u00103J%\u00107\u001a\u00020\u00062\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010504H\u0016¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u00010\u000e2\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u0004\u0018\u00010-2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010;\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0000¢\u0006\u0004\b>\u0010\bJ#\u0010A\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u000e2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\t2\u0006\u0010@\u001a\u00020\u0018H\u0000¢\u0006\u0004\bC\u0010\u001bR\"\u0010J\u001a\u00020D8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b.\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010&\u001a\u00020K8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b!\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010W\u001a\u00020Q8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b+\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010^\u001a\u00020X8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001f\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010e\u001a\u00020_8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010l\u001a\u00020f8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010s\u001a\u00020m8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b2\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010z\u001a\u00020t8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010|R2\u0010\u0083\u0001\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000e0~8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\b<\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0005\b\u0082\u0001\u00108R\u0018\u0010\u0085\u0001\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0010\u0010\u0084\u0001R\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bA\u0010\u0084\u0001R\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\f\u0010\u0084\u0001R)\u0010\u008b\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0007\u0010\u0084\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0005\b\u008a\u0001\u0010\u001dR)\u0010\u008e\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0015\u0010\u0084\u0001\u001a\u0006\b\u008c\u0001\u0010\u0089\u0001\"\u0005\b\u008d\u0001\u0010\u001dR*\u0010\u0092\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u008f\u0001\u0010\u0084\u0001\u001a\u0006\b\u0090\u0001\u0010\u0089\u0001\"\u0005\b\u0091\u0001\u0010\u001d¨\u0006\u0093\u0001"}, d2 = {"La4/j;", "La4/n;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "Lza/G;", "n", "()V", "", "forceVersion", "externalRefreshToken", "m", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "La4/k;", "event", "k", "(La4/k;)V", "A", "", "disableThrottling", "o", "(La4/k;Z)V", "B", "Lcom/disney/id/android/OptionalConfigs;", "config", "q", "(Lcom/disney/id/android/OptionalConfigs;)Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "version", "d", "browser", "b", "conversationId", "addTransactionId", "La4/c;", "action", "swid", "category", "codes", "info", "problem", "c", "(Ljava/lang/String;ZLa4/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;Z)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "a", "(Ljava/lang/String;La4/c;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;)Lcom/disney/id/android/tracker/TrackerEventKey;", "f", "trackerEventKey", "g", "(Lcom/disney/id/android/tracker/TrackerEventKey;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "", "webEvent", "i", "(Ljava/util/Map;)V", "h", "(Lcom/disney/id/android/tracker/TrackerEventKey;)La4/k;", "actionName", "j", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/tracker/TrackerEventKey;", "C", "trackerEvent", "optionalConfig", "l", "(La4/k;Lcom/disney/id/android/OptionalConfigs;)V", "r", "LX3/a;", "LX3/a;", "w", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "z", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "La4/d;", "La4/d;", "u", "()La4/d;", "setEventQueue$OneID_release", "(La4/d;)V", "eventQueue", "Lcom/disney/id/android/n;", "Lcom/disney/id/android/n;", "x", "()Lcom/disney/id/android/n;", "setMigrationHandler$OneID_release", "(Lcom/disney/id/android/n;)V", "migrationHandler", "Lcom/disney/id/android/f;", "Lcom/disney/id/android/f;", "s", "()Lcom/disney/id/android/f;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/f;)V", "configHandler", "Lcom/disney/id/android/k;", "Lcom/disney/id/android/k;", "v", "()Lcom/disney/id/android/k;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/k;)V", "guestHandler", "Lcom/disney/id/android/X;", "Lcom/disney/id/android/X;", "y", "()Lcom/disney/id/android/X;", "setScalpConfigHandler$OneID_release", "(Lcom/disney/id/android/X;)V", "scalpConfigHandler", "Lcom/disney/id/android/h;", "Lcom/disney/id/android/h;", "t", "()Lcom/disney/id/android/h;", "setConn$OneID_release", "(Lcom/disney/id/android/h;)V", "conn", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPrefs", "", "Ljava/util/Map;", "getTrackerEventMap$OneID_release", "()Ljava/util/Map;", "setTrackerEventMap$OneID_release", "trackerEventMap", "Ljava/lang/String;", "mobileInstallId", "mobileLaunchID", "reportingValueBase64", "getReportingValueString$OneID_release", "()Ljava/lang/String;", "setReportingValueString$OneID_release", "reportingValueString", "getReportingSource$OneID_release", "setReportingSource$OneID_release", "reportingSource", "p", "getReportingContext$OneID_release", "setReportingContext$OneID_release", "reportingContext", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class j implements n {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f14717r = j.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @a
    public Z swid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @a
    public d eventQueue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @a
    public InterfaceC2550n migrationHandler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @a
    public InterfaceC2537f configHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @a
    public InterfaceC2542k guestHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @a
    public X scalpConfigHandler;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @a
    public InterfaceC2539h conn;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private SharedPreferences sharedPrefs;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Map<TrackerEventKey, k> trackerEventMap;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mobileInstallId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private String mobileLaunchID;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private String reportingValueBase64;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String reportingValueString;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String reportingSource;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String reportingContext;

    public j(Context appContext) {
        C4448t.f(appContext, "appContext");
        this.trackerEventMap = new ConcurrentHashMap();
        C1869d.a().t(this);
        SharedPreferences sharedPreferences = appContext.getSharedPreferences("OneIDTracker", 0);
        C4448t.e(sharedPreferences, "appContext.getSharedPref…EY, Context.MODE_PRIVATE)");
        this.sharedPrefs = sharedPreferences;
        MigrationInfo migrationInfoA = x().a();
        this.mobileLaunchID = UUID.randomUUID().toString();
        n();
        String info = migrationInfoA.getInfo();
        if (info != null) {
            n.a.d(this, null, false, c.f14682v0, z().get(), migrationInfoA.getCategory(), migrationInfoA.getCodes(), info, null, migrationInfoA.getProblem(), 131, null);
        }
    }

    private final void A(k event) {
        Token token$OneID_release;
        String detectedCountry;
        if (event.e() == null && (detectedCountry = y().getDetectedCountry()) != null) {
            event.p("detected_country", detectedCountry);
        }
        if (event.f() == null) {
            Guest guest = v().get();
            event.o((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getIdToken());
        }
    }

    private final void B(k event) {
        this.trackerEventMap.remove(event.h());
    }

    private final void k(k event) {
        String upperCase;
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).format(new Date(System.currentTimeMillis() - (SystemClock.elapsedRealtime() - event.getInitialElapsedTimeInMillis())));
        C4448t.e(str, "timestampFormat.format(Date(startTime))");
        event.p("timestamp", str);
        event.p("connection_type", t().d());
        C2535d c2535d = s().get();
        if (C2552p.c.STG == c2535d.getEnvironment()) {
            upperCase = "STAGE";
        } else {
            String string = c2535d.getEnvironment().toString();
            Locale ROOT = Locale.ROOT;
            C4448t.e(ROOT, "ROOT");
            upperCase = string.toUpperCase(ROOT);
            C4448t.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        }
        String detectedCountry = y().getDetectedCountry();
        if (detectedCountry != null) {
            event.p("detected_country", detectedCountry);
        }
        U u10 = U.f47262a;
        String str2 = String.format("%s-%s", Arrays.copyOf(new Object[]{c2535d.getClientId(), upperCase}, 2));
        C4448t.e(str2, "format(format, *args)");
        event.p("client_id", str2);
        String str3 = this.mobileInstallId;
        if (str3 == null) {
            C4448t.w("mobileInstallId");
            str3 = null;
        }
        event.p("mobile_install_id", str3);
        String str4 = this.mobileLaunchID;
        if (str4 != null) {
            event.p("mobile_launch_id", str4);
        }
    }

    private final String m(String forceVersion, String externalRefreshToken) {
        String str;
        if (forceVersion != null) {
            str = "forced(" + forceVersion + ")";
        } else {
            str = null;
        }
        return (externalRefreshToken == null || str != null) ? str : "externalsession(true)";
    }

    private final void n() {
        String str = null;
        String string = this.sharedPrefs.getString("install_id_key", null);
        if (string != null) {
            this.mobileInstallId = string;
            return;
        }
        String string2 = UUID.randomUUID().toString();
        C4448t.e(string2, "randomUUID().toString()");
        this.mobileInstallId = string2;
        SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
        String str2 = this.mobileInstallId;
        if (str2 == null) {
            C4448t.w("mobileInstallId");
        } else {
            str = str2;
        }
        editorEdit.putString("install_id_key", str);
        editorEdit.apply();
        n.a.d(this, null, false, c.f14676s0, z().get(), null, null, null, null, false, 499, null);
    }

    private final void o(k event, boolean disableThrottling) {
        A(event);
        if (event.i() || event.getThrottle().b() || disableThrottling) {
            u().b(event);
            B(event);
            C();
            return;
        }
        X3.a aVarW = w();
        String TAG = f14717r;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.c(aVarW, TAG, "**THROTTLED** " + ((Object) event.d().get("action_name")), null, 4, null);
        B(event);
    }

    static /* synthetic */ void p(j jVar, k kVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        jVar.o(kVar, z10);
    }

    private final String q(OptionalConfigs config) throws JSONException {
        JSONObject jSONObjectE = config.e();
        if (jSONObjectE.length() <= 0) {
            return null;
        }
        String string = jSONObjectE.toString();
        C4448t.e(string, "jsonObject.toString()");
        byte[] bytes = string.getBytes(C1878d.UTF_8);
        C4448t.e(bytes, "this as java.lang.String).getBytes(charset)");
        return Base64.encodeToString(bytes, 2);
    }

    public final void C() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<TrackerEventKey, k>> it = this.trackerEventMap.entrySet().iterator();
        while (it.hasNext()) {
            k value = it.next().getValue();
            long initialElapsedTimeInMillis = jElapsedRealtime - value.getInitialElapsedTimeInMillis();
            if (initialElapsedTimeInMillis > 60000) {
                value.d().put("process_time", String.valueOf(initialElapsedTimeInMillis));
                k.b(value, "LOGGING_CONTEXT_FAILURE", OneIDError.TIMED_OUT, null, 4, null);
                u().b(value);
                it.remove();
            }
        }
    }

    @Override // p005a4.n
    public TrackerEventKey a(String conversationId, c action, String swid, String info, OptionalConfigs config) {
        C4448t.f(action, "action");
        C4448t.f(swid, "swid");
        k kVar = new k(conversationId, false, action, swid, info, false, 32, null);
        k(kVar);
        l(kVar, config);
        TrackerEventKey trackerEventKeyH = kVar.h();
        this.trackerEventMap.put(trackerEventKeyH, kVar);
        return trackerEventKeyH;
    }

    @Override // p005a4.n
    public void b(String browser) {
        if (browser != null) {
            X3.a aVarW = w();
            String TAG = f14717r;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.c(aVarW, TAG, "WebView User Agent: " + browser, null, 4, null);
            u().a("browser", browser);
        }
    }

    @Override // p005a4.n
    public void c(String conversationId, boolean addTransactionId, c action, String swid, String category, String codes, String info, OptionalConfigs config, boolean problem) {
        C4448t.f(action, "action");
        C4448t.f(swid, "swid");
        k kVar = new k(conversationId, addTransactionId, action, swid, info, problem);
        k(kVar);
        l(kVar, config);
        k.b(kVar, codes, category, null, 4, null);
        p(this, kVar, false, 2, null);
    }

    @Override // p005a4.n
    public void d(String version) {
        if (version != null) {
            Locale ROOT = Locale.ROOT;
            C4448t.e(ROOT, "ROOT");
            String lowerCase = version.toLowerCase(ROOT);
            C4448t.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase != null) {
                d dVarU = u();
                if (s.L0(lowerCase, 'v', false, 2, null)) {
                    lowerCase = s.e1(lowerCase, 1);
                }
                dVarU.a("lightbox_version", lowerCase);
            }
        }
    }

    @Override // p005a4.n
    public void e(String forceVersion) {
        long j10 = this.sharedPrefs.getLong("init_event_last_fired_time_key", -1L);
        String externalRefreshToken = v().getExternalRefreshToken();
        if (j10 < 0 || 86400000 < System.currentTimeMillis() - j10 || externalRefreshToken != null) {
            n.a.d(this, null, false, c.f14677t, z().get(), null, null, m(forceVersion, externalRefreshToken), null, false, 435, null);
            this.sharedPrefs.edit().putLong("init_event_last_fired_time_key", System.currentTimeMillis()).apply();
        }
    }

    @Override // p005a4.n
    public TrackerEventKey f(String conversationId, c action, String swid, String info, OptionalConfigs config) {
        C4448t.f(action, "action");
        C4448t.f(swid, "swid");
        k kVar = new k(conversationId, true, action, swid, info, false, 32, null);
        k(kVar);
        l(kVar, config);
        TrackerEventKey trackerEventKeyH = kVar.h();
        this.trackerEventMap.put(trackerEventKeyH, kVar);
        return trackerEventKeyH;
    }

    @Override // p005a4.n
    public void g(TrackerEventKey trackerEventKey, boolean problem, String codes, String category, String info, boolean disableThrottling) {
        Token token$OneID_release;
        C4448t.f(trackerEventKey, "trackerEventKey");
        k kVar = this.trackerEventMap.get(trackerEventKey);
        if (kVar == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - kVar.getInitialElapsedTimeInMillis();
        kVar.a(codes, category, info);
        Guest guest = v().get();
        kVar.o((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getIdToken());
        kVar.d().put("problem", String.valueOf(problem));
        kVar.d().put("process_time", String.valueOf(jElapsedRealtime));
        if (disableThrottling || problem) {
            kVar.u("overridden (was " + kVar.l() + ")");
        }
        o(kVar, disableThrottling);
    }

    @Override // p005a4.n
    public k h(TrackerEventKey trackerEventKey) {
        C4448t.f(trackerEventKey, "trackerEventKey");
        return this.trackerEventMap.get(trackerEventKey);
    }

    @Override // p005a4.n
    public void i(Map<String, ? extends Object> webEvent) {
        Object value;
        String string;
        C4448t.f(webEvent, "webEvent");
        if (webEvent.isEmpty()) {
            X3.a aVarW = w();
            String TAG = f14717r;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.d(aVarW, TAG, "Dropping empty log event from web", null, 4, null);
            return;
        }
        Object obj = webEvent.get("action_name");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        if (s.i0(str)) {
            X3.a aVarW2 = w();
            String TAG2 = f14717r;
            C4448t.e(TAG2, "TAG");
            X3.a.C0149a.e(aVarW2, TAG2, "Dropping log event from web with no action name", null, 4, null);
            return;
        }
        String str2 = (String) webEvent.get("conversation_id");
        String str3 = str2 != null ? str2 : "";
        if (s.i0(str3)) {
            X3.a aVarW3 = w();
            String TAG3 = f14717r;
            C4448t.e(TAG3, "TAG");
            X3.a.C0149a.e(aVarW3, TAG3, "Dropping log event from web with no event ID's", null, 4, null);
            return;
        }
        k kVar = this.trackerEventMap.get(new TrackerEventKey(str3, str));
        if (kVar != null) {
            kVar.a((String) webEvent.get("error_codes"), (String) webEvent.get("error_category"), (String) webEvent.get("info"));
            Object obj2 = webEvent.get("process_time");
            double d10 = (obj2 == null || (string = obj2.toString()) == null) ? 0.0d : Double.parseDouble(string);
            String str4 = kVar.d().get("process_time");
            kVar.d().put("process_time", String.valueOf((str4 != null ? Long.parseLong(str4) : 0L) + ((long) d10)));
            if (webEvent.containsKey("success")) {
                kVar.d().put("success", String.valueOf(Boolean.parseBoolean(String.valueOf(webEvent.get("success")))));
            }
            for (Map.Entry<String, ? extends Object> entry : webEvent.entrySet()) {
                if (!C4448t.a("transaction_id", entry.getKey())) {
                    Map<String, String> mapD = kVar.d();
                    if (!mapD.containsKey(entry.getKey()) && (value = entry.getValue()) != null) {
                        String string2 = value.toString();
                        if (!s.i0(string2)) {
                            mapD.put(entry.getKey(), string2);
                        }
                    }
                }
            }
        } else {
            kVar = new k(webEvent);
            k(kVar);
            String str5 = kVar.d().get("anon");
            if (str5 != null ? Boolean.parseBoolean(str5) : false) {
                kVar.d().put("swid", z().get());
            }
        }
        p(this, kVar, false, 2, null);
    }

    @Override // p005a4.n
    public TrackerEventKey j(String conversationId, String actionName) {
        C4448t.f(conversationId, "conversationId");
        C4448t.f(actionName, "actionName");
        Map<TrackerEventKey, k> map = this.trackerEventMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TrackerEventKey, k> entry : map.entrySet()) {
            k value = entry.getValue();
            if (C4448t.a(value.c(), conversationId) && s.T(value.h().getActionName(), actionName, false, 2, null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (TrackerEventKey) C4423q.m0(linkedHashMap.keySet());
    }

    public final void l(k trackerEvent, OptionalConfigs optionalConfig) {
        C4448t.f(trackerEvent, "trackerEvent");
        if (optionalConfig != null) {
            trackerEvent.q(q(optionalConfig));
            trackerEvent.s(r(optionalConfig));
            trackerEvent.t(optionalConfig.c());
            trackerEvent.r(optionalConfig.b());
            return;
        }
        trackerEvent.q(this.reportingValueBase64);
        trackerEvent.s(this.reportingValueString);
        trackerEvent.t(this.reportingSource);
        trackerEvent.r(this.reportingContext);
    }

    public final String r(OptionalConfigs optionalConfig) {
        C4448t.f(optionalConfig, "optionalConfig");
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : optionalConfig.d().entrySet()) {
            String key = entry.getKey();
            if (!C4448t.a(key, "source") && !C4448t.a(key, "context")) {
                sb2.append(entry.getKey());
                sb2.append("(");
                sb2.append(entry.getValue());
                sb2.append("),");
            }
        }
        return s.A0(sb2, ",").toString();
    }

    public final InterfaceC2537f s() {
        InterfaceC2537f interfaceC2537f = this.configHandler;
        if (interfaceC2537f != null) {
            return interfaceC2537f;
        }
        C4448t.w("configHandler");
        return null;
    }

    public final InterfaceC2539h t() {
        InterfaceC2539h interfaceC2539h = this.conn;
        if (interfaceC2539h != null) {
            return interfaceC2539h;
        }
        C4448t.w("conn");
        return null;
    }

    public final d u() {
        d dVar = this.eventQueue;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("eventQueue");
        return null;
    }

    public final InterfaceC2542k v() {
        InterfaceC2542k interfaceC2542k = this.guestHandler;
        if (interfaceC2542k != null) {
            return interfaceC2542k;
        }
        C4448t.w("guestHandler");
        return null;
    }

    public final X3.a w() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final InterfaceC2550n x() {
        InterfaceC2550n interfaceC2550n = this.migrationHandler;
        if (interfaceC2550n != null) {
            return interfaceC2550n;
        }
        C4448t.w("migrationHandler");
        return null;
    }

    public final X y() {
        X x10 = this.scalpConfigHandler;
        if (x10 != null) {
            return x10;
        }
        C4448t.w("scalpConfigHandler");
        return null;
    }

    public final Z z() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }
}
