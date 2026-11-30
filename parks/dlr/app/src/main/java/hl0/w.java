package hl0;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class w {
    private final l0 a = new c();
    private final Context b;

    class a implements Continuation<String> {
        final /* synthetic */ JSONObject a;

        a(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            if (obj != null) {
                hl0.c.y = (String) obj;
                j.l("onUserAgentStringFetchFinished getUserAgentSync resumeWith releasing lock");
                try {
                    this.a.put(t.UserAgent.getKey(), hl0.c.y);
                } catch (JSONException e) {
                    j.m("Caught JSONException " + e.getMessage());
                }
            }
            hl0.c.P().i.w(c0.b.USER_AGENT_STRING_LOCK);
            hl0.c.P().i.t("onUserAgentStringFetchFinished");
        }
    }

    class b implements Continuation<String> {
        final /* synthetic */ JSONObject a;

        b(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            if (obj != null) {
                hl0.c.y = (String) obj;
                j.l("onUserAgentStringFetchFinished getUserAgentAsync resumeWith releasing lock");
                try {
                    this.a.put(t.UserAgent.getKey(), hl0.c.y);
                } catch (JSONException e) {
                    j.m("Caught JSONException " + e.getMessage());
                }
            }
            hl0.c.P().i.w(c0.b.USER_AGENT_STRING_LOCK);
            hl0.c.P().i.t("getUserAgentAsync resumeWith");
        }
    }

    private class c extends l0 {
        public c() {
        }
    }

    w(Context context) {
        this.b = context;
    }

    static w d() {
        hl0.c cVarP = hl0.c.P();
        if (cVarP == null) {
            return null;
        }
        return cVarP.L();
    }

    public static boolean g(String str) {
        return TextUtils.isEmpty(str) || str.equals("bnc_no_value");
    }

    private void i(JSONObject jSONObject) {
        j.l("setPostUserAgent " + Thread.currentThread().getName());
        try {
            if (!TextUtils.isEmpty(hl0.c.y)) {
                j.l("userAgent was cached: " + hl0.c.y);
                jSONObject.put(t.UserAgent.getKey(), hl0.c.y);
                hl0.c.P().i.w(c0.b.USER_AGENT_STRING_LOCK);
                hl0.c.P().i.t("setPostUserAgent");
                return;
            }
            if (!hl0.c.x) {
                el0.b.b(this.b, new b(jSONObject));
                return;
            }
            j.l("Start invoking getUserAgentSync from thread " + Thread.currentThread().getName());
            el0.b.c(this.b, new a(jSONObject));
        } catch (Exception e) {
            j.m("Caught exception trying to set userAgent " + e.getMessage());
            hl0.c.P().i.w(c0.b.USER_AGENT_STRING_LOCK);
            hl0.c.P().i.t("getUserAgentAsync");
        }
    }

    public String a() {
        return l0.h(this.b);
    }

    public long b() {
        return l0.m(this.b);
    }

    public l0.g c() {
        f();
        return l0.A(this.b, hl0.c.b0());
    }

    public long e() {
        return l0.q(this.b);
    }

    l0 f() {
        return this.a;
    }

    public boolean h() {
        return l0.G(this.b);
    }

    void j(c0 c0Var, JSONObject jSONObject) {
        try {
            l0.g gVarC = c();
            if (!g(gVarC.a())) {
                jSONObject.put(t.HardwareID.getKey(), gVarC.a());
                jSONObject.put(t.IsHardwareIDReal.getKey(), gVarC.b());
            }
            String strG = l0.g(this.b);
            if (!g(strG)) {
                jSONObject.put(t.AnonID.getKey(), strG);
            }
            String strW = l0.w();
            if (!g(strW)) {
                jSONObject.put(t.Brand.getKey(), strW);
            }
            String strX = l0.x();
            if (!g(strX)) {
                jSONObject.put(t.Model.getKey(), strX);
            }
            DisplayMetrics displayMetricsY = l0.y(this.b);
            jSONObject.put(t.ScreenDpi.getKey(), displayMetricsY.densityDpi);
            jSONObject.put(t.ScreenHeight.getKey(), displayMetricsY.heightPixels);
            jSONObject.put(t.ScreenWidth.getKey(), displayMetricsY.widthPixels);
            jSONObject.put(t.WiFi.getKey(), l0.B(this.b));
            jSONObject.put(t.UIMode.getKey(), l0.z(this.b));
            String strT = l0.t(this.b);
            if (!g(strT)) {
                jSONObject.put(t.OS.getKey(), strT);
            }
            jSONObject.put(t.APILevel.getKey(), l0.f());
            if (hl0.c.R() != null) {
                jSONObject.put(t.PluginName.getKey(), hl0.c.R());
                jSONObject.put(t.PluginVersion.getKey(), hl0.c.S());
            }
            String strN = l0.n();
            if (!TextUtils.isEmpty(strN)) {
                jSONObject.put(t.Country.getKey(), strN);
            }
            String strO = l0.o();
            if (!TextUtils.isEmpty(strO)) {
                jSONObject.put(t.Language.getKey(), strO);
            }
            String strR = l0.r();
            if (!TextUtils.isEmpty(strR)) {
                jSONObject.put(t.LocalIP.getKey(), strR);
            }
            if (c0Var.s()) {
                jSONObject.put(t.CPUType.getKey(), l0.i());
                jSONObject.put(t.DeviceBuildId.getKey(), l0.l());
                jSONObject.put(t.Locale.getKey(), l0.s());
                jSONObject.put(t.ConnectionType.getKey(), l0.k(this.b));
                jSONObject.put(t.DeviceCarrier.getKey(), l0.j(this.b));
                jSONObject.put(t.OSVersionAndroid.getKey(), l0.u());
            }
        } catch (JSONException e) {
            j.m("Caught JSONException" + e.getMessage());
        }
    }

    void k(c0 c0Var, y yVar, JSONObject jSONObject) {
        int iO;
        try {
            l0.g gVarC = c();
            if (!g(gVarC.a())) {
                jSONObject.put(t.AndroidID.getKey(), gVarC.a());
            }
            String strG = l0.g(this.b);
            if (!g(strG)) {
                jSONObject.put(t.AnonID.getKey(), strG);
            }
            String strW = l0.w();
            if (!g(strW)) {
                jSONObject.put(t.Brand.getKey(), strW);
            }
            String strX = l0.x();
            if (!g(strX)) {
                jSONObject.put(t.Model.getKey(), strX);
            }
            DisplayMetrics displayMetricsY = l0.y(this.b);
            jSONObject.put(t.ScreenDpi.getKey(), displayMetricsY.densityDpi);
            jSONObject.put(t.ScreenHeight.getKey(), displayMetricsY.heightPixels);
            jSONObject.put(t.ScreenWidth.getKey(), displayMetricsY.widthPixels);
            jSONObject.put(t.UIMode.getKey(), l0.z(this.b));
            String strT = l0.t(this.b);
            if (!g(strT)) {
                jSONObject.put(t.OS.getKey(), strT);
            }
            jSONObject.put(t.APILevel.getKey(), l0.f());
            if (hl0.c.R() != null) {
                jSONObject.put(t.PluginName.getKey(), hl0.c.R());
                jSONObject.put(t.PluginVersion.getKey(), hl0.c.S());
            }
            String strN = l0.n();
            if (!TextUtils.isEmpty(strN)) {
                jSONObject.put(t.Country.getKey(), strN);
            }
            String strO = l0.o();
            if (!TextUtils.isEmpty(strO)) {
                jSONObject.put(t.Language.getKey(), strO);
            }
            String strR = l0.r();
            if (!TextUtils.isEmpty(strR)) {
                jSONObject.put(t.LocalIP.getKey(), strR);
            }
            if (yVar != null) {
                if (!g(yVar.N())) {
                    jSONObject.put(t.RandomizedDeviceToken.getKey(), yVar.N());
                }
                String strX2 = yVar.x();
                if (!g(strX2)) {
                    jSONObject.put(t.DeveloperIdentity.getKey(), strX2);
                }
                Object objK = yVar.k();
                if (!"bnc_no_value".equals(objK)) {
                    jSONObject.put(t.App_Store.getKey(), objK);
                }
            }
            jSONObject.put(t.AppVersion.getKey(), a());
            jSONObject.put(t.SDK.getKey(), "android");
            jSONObject.put(t.SdkVersion.getKey(), hl0.c.U());
            i(jSONObject);
            if ((c0Var instanceof e0) && (iO = ((e0) c0Var).O()) > 0) {
                jSONObject.put(t.LATDAttributionWindow.getKey(), iO);
            }
            if (c0Var.s()) {
                jSONObject.put(t.CPUType.getKey(), l0.i());
                jSONObject.put(t.DeviceBuildId.getKey(), l0.l());
                jSONObject.put(t.Locale.getKey(), l0.s());
                jSONObject.put(t.ConnectionType.getKey(), l0.k(this.b));
                jSONObject.put(t.DeviceCarrier.getKey(), l0.j(this.b));
                jSONObject.put(t.OSVersionAndroid.getKey(), l0.u());
            }
        } catch (JSONException e) {
            j.m("Caught JSONException" + e.getMessage());
        }
    }
}
