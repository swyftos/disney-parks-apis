package hl0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.core.app.ActivityCompat;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public class c {
    static boolean A;
    private static boolean B;
    static boolean C;
    static boolean D;
    private static c E;
    private static boolean F;
    static boolean G;
    private static final String[] H;
    public static String I;
    private static boolean J;
    private static String K;
    private static String L;
    private static final String v;
    private static final String w;
    static boolean x;
    public static String y;
    private static boolean z;
    private JSONObject a;
    final y c;
    private final w d;
    private final l e;
    private final Context f;
    private final n g;
    public final g0 i;
    private u.c k;
    WeakReference<Activity> o;
    private hl0.d s;
    private final n0 t;
    private f u;
    final ConcurrentHashMap<i, String> j = new ConcurrentHashMap<>();
    private e l = e.PENDING;
    g m = g.UNINITIALISED;
    public boolean n = false;
    CountDownLatch p = null;
    CountDownLatch q = null;
    private boolean r = false;
    private il0.a b = new il0.b(this);
    private final hl0.f h = new hl0.f();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.r0();
        }
    }

    class b implements l0.f {
        final /* synthetic */ c0 a;

        b(c0 c0Var) {
            this.a = c0Var;
        }

        @Override // hl0.l0.f
        public void a() {
            this.a.B(c0.b.INSTALL_REFERRER_FETCH_WAIT_LOCK);
            j.l("INSTALL_REFERRER_FETCH_WAIT_LOCK removed");
            c.this.i.t("onInstallReferrersFinished");
        }
    }

    /* JADX INFO: renamed from: hl0.c$c, reason: collision with other inner class name */
    class C0026c implements l0.e {
        C0026c() {
        }

        @Override // hl0.l0.e
        public void a() {
            c.this.i.w(c0.b.GAID_FETCH_WAIT_LOCK);
            c.this.i.t("onAdsParamsFetchFinished");
        }
    }

    public interface d {
        void a(JSONObject jSONObject, hl0.g gVar);
    }

    enum e {
        PENDING,
        READY
    }

    public static class f {
        private d a;
        private boolean b;
        private int c;
        private Uri d;
        private Boolean e;
        private boolean f;

        /* synthetic */ f(Activity activity, a aVar) {
            this(activity);
        }

        private void a(f fVar) {
            c.P().u = this;
            j.l("Session initialization deferred until plugin invokes notifyNativeToInit()\nCaching Session Builder " + c.P().u + "\nuri: " + c.P().u.d + "\ncallback: " + c.P().u.a + "\nisReInitializing: " + c.P().u.f + "\ndelay: " + c.P().u.c + "\nisAutoInitialization: " + c.P().u.b + "\nignoreIntent: " + c.P().u.e);
        }

        public void b() {
            j.l("Beginning session initialization");
            j.l("Session uri is " + this.d);
            j.l("Callback is " + this.a);
            j.l("Is auto init " + this.b);
            j.l("Will ignore intent " + this.e);
            j.l("Is reinitializing " + this.f);
            if (c.G) {
                j.l("Session init is deferred until signaled by plugin.");
                a(this);
                return;
            }
            c cVarP = c.P();
            if (cVarP == null) {
                j.e("Branch is not setup properly, make sure to call getAutoInstance in your application class or declare BranchApp in your manifest.");
                return;
            }
            Boolean bool = this.e;
            if (bool != null) {
                c.j(bool.booleanValue());
            }
            Activity activityK = cVarP.K();
            Intent intent = activityK != null ? activityK.getIntent() : null;
            Uri referrer = activityK != null ? ActivityCompat.getReferrer(activityK) : null;
            j.l("Activity: " + activityK);
            j.l("Intent: " + intent);
            j.l("Initial Referrer: " + referrer);
            if (activityK != null && intent != null && referrer != null) {
                y.D(activityK).z0(referrer.toString());
            }
            Uri uri = this.d;
            if (uri != null) {
                cVarP.p0(uri, activityK);
            } else if (this.f && cVarP.g0(intent)) {
                cVarP.p0(intent != null ? intent.getData() : null, activityK);
            } else if (this.f) {
                d dVar = this.a;
                if (dVar != null) {
                    dVar.a(null, new hl0.g(Utils.Str.EMPTY_STRING, -119));
                    return;
                }
                return;
            }
            j.l("isInstantDeepLinkPossible " + cVarP.r);
            if (cVarP.r) {
                cVarP.r = false;
                d dVar2 = this.a;
                if (dVar2 != null) {
                    dVar2.a(cVarP.Q(), null);
                }
                c.P().i.b(t.InstantDeepLinkSession.getKey(), "true");
                cVarP.k();
                this.a = null;
            }
            if (this.c > 0) {
                c.y(true);
            }
            f0 f0VarO = cVarP.O(this.a, this.b);
            j.a("Creating " + f0VarO + " from init on thread " + Thread.currentThread().getName());
            cVarP.Z(f0VarO, this.c);
        }

        f c(boolean z) {
            this.b = z;
            return this;
        }

        public f d(d dVar) {
            j.l("InitSessionBuilder setting BranchReferralInitListener withCallback with " + dVar);
            this.a = dVar;
            return this;
        }

        public f e(Uri uri) {
            j.l("InitSessionBuilder setting withData with " + uri);
            this.d = uri;
            return this;
        }

        private f(Activity activity) {
            c cVarP = c.P();
            if (activity != null) {
                if (cVarP.K() == null || !cVarP.K().getLocalClassName().equals(activity.getLocalClassName())) {
                    j.l("currentActivityReference_ was " + cVarP.o);
                    cVarP.o = new WeakReference<>(activity);
                    j.l("currentActivityReference_ is now set to " + cVarP.o);
                }
            }
        }
    }

    public enum g {
        INITIALISED,
        INITIALISING,
        UNINITIALISED
    }

    public interface h {
        void a(boolean z, JSONObject jSONObject, hl0.g gVar);
    }

    static {
        String str = "io.branch.sdk.android:library:" + U();
        v = str;
        w = "!SDK-VERSION-STRING!:" + str;
        y = Utils.Str.EMPTY_STRING;
        A = false;
        B = false;
        D = false;
        F = false;
        G = false;
        H = new String[]{"extra_launch_uri", "branch_intent"};
        I = null;
        J = false;
        K = null;
        L = null;
    }

    private c(Context context) {
        this.f = context;
        this.c = y.D(context);
        this.t = new n0(context);
        this.d = new w(context);
        this.e = new l(context);
        this.g = new n(context);
        this.i = g0.g(context);
    }

    private boolean A(Activity activity) {
        String string;
        j.l("extractBranchLinkFromIntentExtra " + activity);
        if (activity == null) {
            return false;
        }
        try {
            if (activity.getIntent() == null || activity.getIntent().getExtras() == null || e0(activity)) {
                return false;
            }
            Object obj = activity.getIntent().getExtras().get(s.BranchURI.getKey());
            if (obj instanceof String) {
                string = (String) obj;
            } else {
                string = obj instanceof Uri ? ((Uri) obj).toString() : null;
            }
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            this.c.J0(string);
            Intent intent = activity.getIntent();
            intent.putExtra(s.BranchLinkUsed.getKey(), true);
            activity.setIntent(intent);
            return true;
        } catch (Exception e2) {
            j.a(e2.getMessage());
            return false;
        }
    }

    private boolean B(Uri uri, Activity activity) {
        String queryParameter;
        String str;
        if (uri != null) {
            try {
                if (!uri.isHierarchical() || (queryParameter = uri.getQueryParameter(t.LinkClickID.getKey())) == null) {
                    return false;
                }
                this.c.H0(queryParameter);
                String str2 = "link_click_id=" + queryParameter;
                String string = uri.toString();
                if (str2.equals(uri.getQuery())) {
                    str = "\\?" + str2;
                } else if (string.length() - str2.length() == string.indexOf(str2)) {
                    str = "&" + str2;
                } else {
                    str = str2 + "&";
                }
                activity.getIntent().setData(Uri.parse(string.replaceFirst(str, Utils.Str.EMPTY_STRING)));
                activity.getIntent().putExtra(s.BranchLinkUsed.getKey(), true);
                return true;
            } catch (Exception e2) {
                j.a(e2.getMessage());
            }
        }
        return false;
    }

    private void C(Uri uri, Activity activity) {
        j.l("extractExternalUriAndIntentExtras " + uri + Constants.SINGLE_SPACE + activity);
        try {
            if (e0(activity)) {
                return;
            }
            String strE = o0.d(this.f).e(uri.toString());
            this.c.x0(strE);
            if (strE.equals(uri.toString())) {
                Bundle extras = activity.getIntent().getExtras();
                Set<String> setKeySet = extras.keySet();
                if (setKeySet.isEmpty()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                for (String str : H) {
                    if (setKeySet.contains(str)) {
                        jSONObject.put(str, extras.get(str));
                    }
                }
                if (jSONObject.length() > 0) {
                    this.c.w0(JSONObjectInstrumentation.toString(jSONObject));
                }
            }
        } catch (Exception e2) {
            j.a(e2.getMessage());
        }
    }

    private void D(Activity activity) {
        j.l("extractInitialReferrer " + activity);
        if (activity != null) {
            Uri referrer = ActivityCompat.getReferrer(activity);
            j.l("Initial referrer: " + referrer);
            if (referrer != null) {
                this.c.z0(referrer.toString());
            }
        }
    }

    private void E(Uri uri, Activity activity) {
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        Intent intent = activity.getIntent();
        if (uri != null) {
            try {
                if (!e0(activity)) {
                    s sVar = s.BranchData;
                    if (!TextUtils.isEmpty(intent.getStringExtra(sVar.getKey()))) {
                        String stringExtra = intent.getStringExtra(sVar.getKey());
                        if (stringExtra != null) {
                            JSONObject jSONObject = new JSONObject(stringExtra);
                            jSONObject.put(t.Clicked_Branch_Link.getKey(), true);
                            this.c.Q0(JSONObjectInstrumentation.toString(jSONObject));
                            this.r = true;
                        }
                        intent.removeExtra(sVar.getKey());
                        activity.setIntent(intent);
                        return;
                    }
                    if (uri.isHierarchical() && Boolean.valueOf(uri.getQueryParameter(t.Instant.getKey())).booleanValue()) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (String str : uri.getQueryParameterNames()) {
                            jSONObject2.put(str, uri.getQueryParameter(str));
                        }
                        jSONObject2.put(t.Clicked_Branch_Link.getKey(), true);
                        this.c.Q0(JSONObjectInstrumentation.toString(jSONObject2));
                        this.r = true;
                        return;
                    }
                    return;
                }
            } catch (JSONException e2) {
                j.a(e2.getMessage());
                return;
            }
        }
        if (this.c.B().equals("bnc_no_value")) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(t.IsFirstSession.getKey(), false);
        this.c.Q0(JSONObjectInstrumentation.toString(jSONObject3));
        this.r = true;
    }

    public static c G(Context context, String str) {
        if (E == null) {
            if (p.c(context)) {
                u();
            }
            t(p.b(context));
            p.l(context);
            p.o(context);
            p.n(context);
            p.p(context);
            p.q(p.a(context));
            if (!y.h0(str)) {
                j.m("Warning, Invalid branch key passed! Branch key will be read from manifest instead!");
                str = p.f(context);
            }
            c cVarX = X(context, str);
            E = cVarX;
            m.c(cVarX, context);
        }
        return E;
    }

    public static x I() {
        return null;
    }

    public static synchronized c P() {
        try {
            if (E == null) {
                j.l("Branch instance is not created yet. Make sure you call getAutoInstance(Context).");
            }
        } catch (Throwable th) {
            throw th;
        }
        return E;
    }

    static String R() {
        return L;
    }

    public static String S() {
        return K;
    }

    public static String U() {
        return "5.21.1";
    }

    private static synchronized c X(Context context, String str) {
        if (E != null) {
            j.m("Warning, attempted to reinitialize Branch SDK singleton!");
            return E;
        }
        E = new c(context.getApplicationContext());
        if (TextUtils.isEmpty(str)) {
            j.m("Warning: Please enter your branch_key in your project's Manifest file!");
            E.c.s0("bnc_no_value");
        } else {
            E.c.s0(str);
            if (!str.equals(p.f(context))) {
                E.c.t0("init_function");
            }
        }
        if (context instanceof Application) {
            E.v0((Application) context);
        }
        return E;
    }

    private void Y(c0 c0Var) {
        j.l("initTasks " + c0Var);
        if (this.l != e.READY && i0()) {
            c0Var.d(c0.b.INTENT_PENDING_WAIT_LOCK);
            j.l("Added INTENT_PENDING_WAIT_LOCK");
        }
        if (c0Var instanceof h0) {
            c0Var.d(c0.b.INSTALL_REFERRER_FETCH_WAIT_LOCK);
            j.l("Added INSTALL_REFERRER_FETCH_WAIT_LOCK");
            this.d.f().d(this.f, new b(c0Var));
        }
        c0Var.d(c0.b.GAID_FETCH_WAIT_LOCK);
        j.l("Added GAID_FETCH_WAIT_LOCK");
        this.d.f().a(this.f, new C0026c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(f0 f0Var, int i) {
        j.l("initializeSession " + f0Var + " delay " + i);
        if (this.c.n() == null || this.c.n().equalsIgnoreCase("bnc_no_value")) {
            z0(g.UNINITIALISED);
            d dVar = f0Var.m;
            if (dVar != null) {
                dVar.a(null, new hl0.g("Trouble initializing Branch.", -114));
            }
            j.m("Warning: Please enter your branch_key in your project's manifest");
            return;
        }
        if (p.e()) {
            j.m("Warning: You are using your test app's Branch Key. Remember to change it to live Branch Key during deployment.");
        }
        if (i > 0) {
            f0Var.d(c0.b.USER_SET_WAIT_LOCK);
            new Handler().postDelayed(new a(), i);
        }
        Intent intent = K() != null ? K().getIntent() : null;
        boolean zG0 = g0(intent);
        g gVarN = N();
        j.l("Intent: " + intent + " forceBranchSession: " + zG0 + " initState: " + gVarN);
        if (gVarN == g.UNINITIALISED || zG0) {
            if (zG0 && intent != null) {
                intent.removeExtra(s.ForceNewBranchSession.getKey());
            }
            q0(f0Var, zG0);
            return;
        }
        d dVar2 = f0Var.m;
        if (dVar2 != null) {
            dVar2.a(null, new hl0.g("Warning.", -118));
        }
    }

    private boolean a0(Activity activity) {
        return (activity == null || activity.getIntent() == null || (activity.getIntent().getFlags() & 1048576) == 0) ? false : true;
    }

    public static boolean b0() {
        return z;
    }

    private boolean e0(Activity activity) {
        boolean z2 = false;
        if (activity != null && activity.getIntent() != null && activity.getIntent().getBooleanExtra(s.BranchLinkUsed.getKey(), false)) {
            z2 = true;
        }
        j.l("isIntentParamsAlreadyConsumed " + z2);
        return z2;
    }

    public static boolean f0() {
        return D;
    }

    private JSONObject h(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = this.a;
                if (jSONObject2 != null) {
                    if (jSONObject2.length() > 0) {
                        j.l("You're currently in deep link debug mode. Please comment out 'setDeepLinkDebugMode' to receive the deep link parameters from a real Branch link");
                    }
                    Iterator<String> itKeys = this.a.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, this.a.get(next));
                    }
                }
            } catch (Exception e2) {
                j.a(e2.getMessage());
            }
        }
        return jSONObject;
    }

    public static boolean i() {
        return B;
    }

    public static boolean i0() {
        return !A;
    }

    public static void j(boolean z2) {
        A = z2;
    }

    private void j0(String str, Activity activity) {
        k0(new u.c.e().a(), str, activity);
    }

    private void k0(u.c cVar, String str, Activity activity) {
        try {
            this.c.U0(t.IN_APP_WEBVIEW.getKey());
            this.c.T0(System.currentTimeMillis());
            cVar.b(activity, Uri.parse(str));
        } catch (Exception e2) {
            j.b("launchCustomTabBrowser caught exception: " + e2);
        }
    }

    private boolean l(JSONObject jSONObject, ActivityInfo activityInfo) {
        if (activityInfo.metaData.getString("io.branch.sdk.auto_link_keys") != null) {
            for (String str : activityInfo.metaData.getString("io.branch.sdk.auto_link_keys").split(",")) {
                if (jSONObject.has(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void l0(String str) {
        try {
            this.c.U0(t.EXTERNAL_BROWSER.getKey());
            this.c.T0(System.currentTimeMillis());
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            this.f.startActivity(intent);
        } catch (Exception e2) {
            j.b("launchExternalBrowser caught exception: " + e2);
        }
    }

    private boolean m(JSONObject jSONObject, ActivityInfo activityInfo) {
        String string = null;
        try {
            t tVar = t.AndroidDeepLinkPath;
            if (jSONObject.has(tVar.getKey())) {
                string = jSONObject.getString(tVar.getKey());
            } else {
                t tVar2 = t.DeepLinkPath;
                if (jSONObject.has(tVar2.getKey())) {
                    string = jSONObject.getString(tVar2.getKey());
                }
            }
        } catch (JSONException e2) {
            j.a(e2.getMessage());
        }
        if (activityInfo.metaData.getString("io.branch.sdk.auto_link_path") != null && string != null) {
            for (String str : activityInfo.metaData.getString("io.branch.sdk.auto_link_path").split(",")) {
                if (o0(str.trim(), string)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean n(Intent intent) {
        if (intent != null) {
            return intent.getBooleanExtra(s.ForceNewBranchSession.getKey(), false);
        }
        return false;
    }

    private boolean o(Intent intent) {
        if (intent != null) {
            boolean z2 = intent.getStringExtra(s.BranchURI.getKey()) != null;
            boolean booleanExtra = intent.getBooleanExtra(s.BranchLinkUsed.getKey(), false);
            if (z2 && !booleanExtra) {
                return true;
            }
        }
        return false;
    }

    private boolean o0(String str, String str2) {
        String[] strArrSplit = str.split("\\?")[0].split(Constants.SEPARATOR);
        String[] strArrSplit2 = str2.split("\\?")[0].split(Constants.SEPARATOR);
        if (strArrSplit.length != strArrSplit2.length) {
            return false;
        }
        for (int i = 0; i < strArrSplit.length && i < strArrSplit2.length; i++) {
            String str3 = strArrSplit[i];
            if (!str3.equals(strArrSplit2[i]) && !str3.contains("*")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(Uri uri, Activity activity) {
        j.l("Read params uri: " + uri + " bypassCurrentActivityIntentState: " + B + " intent state: " + this.l);
        if (this.h.e()) {
            boolean z2 = this.l == e.READY || !this.s.a();
            j.l("activityHasValidIntent: " + z2);
            boolean zG0 = g0(activity != null ? activity.getIntent() : null);
            if (z2 && !zG0) {
                E(uri, activity);
            }
        }
        if (B) {
            this.l = e.READY;
        }
        if (this.l == e.READY) {
            C(uri, activity);
            D(activity);
            if (A(activity) || a0(activity) || B(uri, activity)) {
                return;
            }
            z(uri, activity);
        }
    }

    private JSONObject s(String str) {
        if (str.equals("bnc_no_value")) {
            return new JSONObject();
        }
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            try {
                return new JSONObject(new String(hl0.b.a(str.getBytes(), 2)));
            } catch (JSONException e2) {
                e2.printStackTrace();
                return new JSONObject();
            }
        }
    }

    static void t(boolean z2) {
        j.l("deferInitForPluginRuntime " + z2);
        G = z2;
        if (z2) {
            y(true);
            if (P() != null) {
                P().h.h(true);
            }
        }
    }

    public static f t0(Activity activity) {
        return new f(activity, null);
    }

    public static void u() {
        v(null, j.a.VERBOSE);
    }

    public static void u0(String str) {
        if (TextUtils.isEmpty(str)) {
            j.m("setAPIUrl: URL cannot be empty or null");
            return;
        }
        if (!str.endsWith(Constants.SEPARATOR)) {
            str = str + Constants.SEPARATOR;
        }
        y.l0(str);
        j.l("setAPIUrl: Branch API URL was set to " + str);
    }

    public static void v(gl0.a aVar, j.a aVar2) {
        j.f(aVar);
        j.h(aVar2);
        j.g(true);
        j.e(w);
    }

    private void v0(Application application) {
        j.l("setActivityLifeCycleObserver activityLifeCycleObserver: " + this.s + " application: " + application);
        try {
            this.s = new hl0.d();
            j.l("setActivityLifeCycleObserver set new activityLifeCycleObserver: " + this.s + " application: " + application);
            application.unregisterActivityLifecycleCallbacks(this.s);
            application.registerActivityLifecycleCallbacks(this.s);
            F = true;
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            F = false;
            j.l(new hl0.g(Utils.Str.EMPTY_STRING, -108).a());
        }
    }

    public static void w() {
        if (P() != null) {
            P().h.j(true);
        } else {
            p.q(true);
        }
        j.e("enableTestMode has been changed. It now uses the test key but will not log or randomize the device IDs. If you wish to enable logging, please invoke enableLogging. If you wish to simulate installs, please see add a Test Device (https://help.branch.io/using-branch/docs/adding-test-devices) then reset your test device's data (https://help.branch.io/using-branch/docs/adding-test-devices#section-resetting-your-test-device-data).");
    }

    private void x() {
        g gVar = this.m;
        g gVar2 = g.UNINITIALISED;
        if (gVar != gVar2) {
            z0(gVar2);
        }
    }

    public static void y(boolean z2) {
        C = z2;
        c cVarP = P();
        if (cVarP == null || !z2) {
            return;
        }
        cVarP.h.i(true);
    }

    public static void y0(String str) {
        if (TextUtils.isEmpty(str)) {
            j.m("setFBAppID: fbAppID cannot be empty or null");
            return;
        }
        y.k = str;
        j.l("setFBAppID to " + str);
    }

    private void z(Uri uri, Activity activity) {
        if (uri == null || activity == null) {
            return;
        }
        String scheme = uri.getScheme();
        Intent intent = activity.getIntent();
        if (scheme == null || intent == null) {
            return;
        }
        if ((!scheme.equalsIgnoreCase(Constants.HTTP_SCHEME) && !scheme.equalsIgnoreCase(Constants.HTTPS_SCHEME)) || TextUtils.isEmpty(uri.getHost()) || e0(activity)) {
            return;
        }
        if (uri.toString().equalsIgnoreCase(o0.d(this.f).e(uri.toString()))) {
            this.c.n0(uri.toString());
        }
        intent.putExtra(s.BranchLinkUsed.getKey(), true);
        activity.setIntent(intent);
    }

    public void A0(boolean z2) {
        this.r = z2;
    }

    void B0(e eVar) {
        this.l = eVar;
    }

    public c C0(String str) {
        g(u.campaign.getKey(), str);
        return this;
    }

    public c D0(String str) {
        g(u.partner.getKey(), str);
        return this;
    }

    public void E0(String str, String str2) {
        this.c.O0(str, str2);
    }

    public Context F() {
        return this.f;
    }

    void F0() {
        g0 g0Var = this.i;
        if (g0Var == null) {
            return;
        }
        g0Var.r();
        this.i.w(c0.b.SDK_INIT_WAIT_LOCK);
        this.i.t("unlockSDKInitWaitLock");
    }

    void G0() {
        o0.d(this.f).c(this.f);
    }

    public il0.a H() {
        return this.b;
    }

    public hl0.f J() {
        return this.h;
    }

    Activity K() {
        WeakReference<Activity> weakReference = this.o;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public w L() {
        return this.d;
    }

    public JSONObject M() {
        return h(s(this.c.B()));
    }

    public g N() {
        return this.m;
    }

    f0 O(d dVar, boolean z2) {
        return this.i.l() ? new i0(this.f, dVar, z2) : new h0(this.f, dVar, z2);
    }

    public JSONObject Q() {
        return h(s(this.c.W()));
    }

    y T() {
        return this.c;
    }

    k0 V() {
        return null;
    }

    public n0 W() {
        return this.t;
    }

    boolean c0() {
        return Boolean.parseBoolean(P().i.f.get(t.InstantDeepLinkSession.getKey()));
    }

    public boolean d0() {
        return this.r;
    }

    public c g(String str, String str2) {
        this.c.a(str, str2);
        return this;
    }

    boolean g0(Intent intent) {
        return n(intent) || o(intent);
    }

    public boolean h0() {
        return this.t.c();
    }

    void k() {
        Bundle bundle;
        JSONObject jSONObjectQ = Q();
        String str = null;
        try {
            t tVar = t.Clicked_Branch_Link;
            if (jSONObjectQ.has(tVar.getKey()) && jSONObjectQ.getBoolean(tVar.getKey())) {
                if (jSONObjectQ.length() > 0) {
                    Bundle bundle2 = this.f.getPackageManager().getApplicationInfo(this.f.getPackageName(), n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER).metaData;
                    if (bundle2 == null || !bundle2.getBoolean("io.branch.sdk.auto_link_disable", false)) {
                        ActivityInfo[] activityInfoArr = this.f.getPackageManager().getPackageInfo(this.f.getPackageName(), n36.LENSSTUDIO_ONBOARDING_ENTRY_POINT_FIELD_NUMBER).activities;
                        int i = 1501;
                        if (activityInfoArr != null) {
                            for (ActivityInfo activityInfo : activityInfoArr) {
                                if (activityInfo != null && (bundle = activityInfo.metaData) != null && ((bundle.getString("io.branch.sdk.auto_link_keys") != null || activityInfo.metaData.getString("io.branch.sdk.auto_link_path") != null) && (l(jSONObjectQ, activityInfo) || m(jSONObjectQ, activityInfo)))) {
                                    str = activityInfo.name;
                                    i = activityInfo.metaData.getInt("io.branch.sdk.auto_link_request_code", 1501);
                                    break;
                                }
                            }
                        }
                        j.l("deepLinkActivity " + str + " getCurrentActivity " + K());
                        if (str == null || K() == null) {
                            j.l("No activity reference to launch deep linked activity");
                            return;
                        }
                        Activity activityK = K();
                        Intent intent = new Intent(activityK, Class.forName(str));
                        intent.putExtra(s.AutoDeepLinked.getKey(), "true");
                        intent.putExtra(t.ReferringData.getKey(), JSONObjectInstrumentation.toString(jSONObjectQ));
                        Iterator<String> itKeys = jSONObjectQ.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            intent.putExtra(next, jSONObjectQ.getString(next));
                        }
                        activityK.startActivityForResult(intent, i);
                        return;
                    }
                    return;
                }
                return;
            }
            j.l("Does not have Clicked_Branch_Link or Clicked_Branch_Link is false, returning");
        } catch (PackageManager.NameNotFoundException unused) {
            j.m("Warning: Please make sure Activity names set for auto deep link are correct!");
        } catch (ClassNotFoundException unused2) {
            j.m("Warning: Please make sure Activity names set for auto deep link are correct! Error while looking for activity " + ((String) null));
        } catch (Exception unused3) {
        }
    }

    void m0(Activity activity) {
        j.l("onIntentReady " + activity + " removing INTENT_PENDING_WAIT_LOCK");
        B0(e.READY);
        this.i.w(c0.b.INTENT_PENDING_WAIT_LOCK);
        Intent intent = activity.getIntent();
        g gVarN = N();
        boolean z2 = (intent == null || gVarN == g.INITIALISED) ? false : true;
        j.l("onIntentReady intent: " + intent + " sessionState: " + gVarN + " grabIntentParams: " + z2);
        if (z2) {
            p0(activity.getIntent().getData(), activity);
        }
        this.i.t("onIntentReady");
    }

    public void n0(JSONObject jSONObject) {
        j.l("openBrowserExperience JSONObject: " + String.valueOf(jSONObject));
        try {
            if (jSONObject == null) {
                j.b("openBrowserExperience: jsonObject is null");
                return;
            }
            t tVar = t.Enhanced_Web_Link_UX;
            String strOptString = jSONObject.has(tVar.getKey()) ? jSONObject.optString(tVar.getKey(), null) : null;
            t tVar2 = t.Web_Link_Redirect_URL;
            String strOptString2 = jSONObject.has(tVar2.getKey()) ? jSONObject.optString(tVar2.getKey(), null) : null;
            if (strOptString2 != null && !strOptString2.isEmpty()) {
                boolean zA = jl0.a.a("androidx.browser.customtabs.CustomTabsIntent");
                if (t.IN_APP_WEBVIEW.getKey().equals(strOptString) && zA) {
                    if (this.k != null) {
                        j.l("Using developer specified CustomTabs");
                        k0(this.k, strOptString2, K());
                        return;
                    } else {
                        j.l("Using default CustomTabs");
                        j0(strOptString2, K());
                        return;
                    }
                }
                j.l("customTabsImported " + zA);
                j.l("Opening in external browser.");
                l0(strOptString2);
                return;
            }
            j.b("openBrowserExperience: weblinkUrl is null or empty");
        } catch (Exception e2) {
            j.b("openBrowserExperience caught exception: " + e2);
        }
    }

    public void p() {
        this.c.f.b();
    }

    void q() {
        this.i.e();
    }

    void q0(f0 f0Var, boolean z2) {
        j.l("registerAppInit " + f0Var + " forceBranchSession: " + z2);
        z0(g.INITIALISING);
        f0 f0VarH = this.i.h();
        j.l("Ordering init calls");
        j.l("Self init request: " + f0VarH);
        this.i.s();
        if (f0VarH == null || z2) {
            j.l("Moving " + f0Var + " to front of the queue or behind network-in-progress request");
            this.i.n(f0Var);
        } else {
            j.l("Retrieved " + f0VarH + " with callback " + f0VarH.m + " in queue currently");
            f0VarH.m = f0Var.m;
            StringBuilder sb = new StringBuilder();
            sb.append(f0VarH);
            sb.append(" now has callback ");
            sb.append(f0Var.m);
            j.l(sb.toString());
        }
        j.l("Finished ordering init calls");
        this.i.s();
        Y(f0Var);
        this.i.t("registerAppInit");
    }

    void r() {
        p();
        x();
        this.c.Q0("bnc_no_value");
        this.c.x0(null);
        this.t.f(this.f);
    }

    public void r0() {
        this.i.w(c0.b.USER_SET_WAIT_LOCK);
        this.i.t("removeSessionInitializationDelay");
    }

    public void s0() {
        z0(g.UNINITIALISED);
    }

    public void w0(q qVar) {
        x0(qVar, null);
    }

    public void x0(q qVar, h hVar) {
        this.c.u0(qVar);
        j.l("Set Consumer Protection Preference to " + qVar);
        if (qVar == q.NONE) {
            this.t.b(this.f, true, hVar);
        } else if (this.t.c()) {
            this.t.b(this.f, false, hVar);
        }
    }

    void z0(g gVar) {
        this.m = gVar;
    }
}
