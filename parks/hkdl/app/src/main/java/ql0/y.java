package ql0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class y {
    private static y g = null;
    private static String h = null;
    private static String i = null;
    private static boolean j = false;
    public static String k;
    private final SharedPreferences a;
    private SharedPreferences.Editor b;
    private final JSONObject c = new JSONObject();
    private final JSONObject d = new JSONObject();
    private final JSONObject e = new JSONObject();
    final k f = new k();

    private y(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("branch_referral_shared_pref", 0);
        this.a = sharedPreferences;
        this.b = sharedPreferences.edit();
    }

    public static y D(Context context) {
        if (g == null) {
            g = new y(context);
        }
        return g;
    }

    private void c() {
        j.l("clearPrefOnBranchKeyChange");
        String strG = G();
        String strH = H();
        String strI = i();
        String strL = L();
        this.b.clear();
        G0(strG);
        H0(strH);
        n0(strI);
        J0(strL);
        this.b.apply();
    }

    static boolean h0(String str) {
        if (str != null) {
            return str.startsWith(p.e() ? "key_test_" : "key_");
        }
        return false;
    }

    static void j0(JSONObject jSONObject, k kVar) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, ConcurrentHashMap<String, String>> entry : kVar.a().entrySet()) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry<String, String> entry2 : entry.getValue().entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put(entry.getKey(), jSONObject3);
        }
        jSONObject.put(t.PartnerData.getKey(), jSONObject2);
    }

    static void l0(String str) {
        h = str;
    }

    static String p() {
        return !TextUtils.isEmpty(i) ? i : "https://cdn.branch.io/";
    }

    public JSONObject A() {
        return this.d;
    }

    public void A0(String str) {
        R0("bnc_install_params", str);
    }

    public String B() {
        return X("bnc_install_params");
    }

    public void B0(String str) {
        R0("bnc_install_referrer", str);
    }

    public int C() {
        return E("bnc_install_referrer_timeout", 0);
    }

    public void C0(int i2) {
        D0("bnc_install_referrer_timeout", i2);
    }

    public void D0(String str, int i2) {
        this.b.putInt(str, i2).apply();
    }

    public int E(String str, int i2) {
        return this.a.getInt(str, i2);
    }

    public void E0(boolean z) {
        r0("bnc_is_full_app_conversion", Boolean.valueOf(z));
    }

    public boolean F() {
        return m("bnc_is_meta_clickthrough");
    }

    public void F0(boolean z) {
        r0("bnc_is_meta_clickthrough", Boolean.valueOf(z));
    }

    public String G() {
        return X("bnc_link_click_id");
    }

    public void G0(String str) {
        R0("bnc_link_click_id", str);
    }

    public String H() {
        return X("bnc_link_click_identifier");
    }

    public void H0(String str) {
        j.l("setLinkClickIdentifier: " + str);
        R0("bnc_link_click_identifier", str);
    }

    public long I(String str) {
        return J(str, 0L);
    }

    public void I0(String str, long j2) {
        this.b.putLong(str, j2).apply();
    }

    public long J(String str, long j2) {
        return this.a.getLong(str, j2);
    }

    public void J0(String str) {
        R0("bnc_push_identifier", str);
    }

    public int K() {
        return E("bnc_no_connection_retry_max", 3);
    }

    public void K0(String str) {
        R0("bnc_randomized_bundle_token", str);
    }

    public String L() {
        return X("bnc_push_identifier");
    }

    public void L0(String str) {
        R0("bnc_randomized_device_token", str);
    }

    public String M() {
        String strX = X("bnc_randomized_bundle_token");
        return (TextUtils.isEmpty(strX) || strX.equals("bnc_no_value")) ? X("bnc_identity_id") : strX;
    }

    public void M0(String str) {
        R0("bnc_randomly_generated_uuid", str);
    }

    public String N() {
        String strX = X("bnc_randomized_device_token");
        return (TextUtils.isEmpty(strX) || strX.equals("bnc_no_value")) ? X("bnc_device_fingerprint_id") : strX;
    }

    public void N0(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            R0("bnc_referringUrlQueryParameters", "bnc_no_value");
        } else {
            R0("bnc_referringUrlQueryParameters", JSONObjectInstrumentation.toString(jSONObject));
        }
    }

    public String O() {
        return X("bnc_randomly_generated_uuid");
    }

    public void O0(String str, String str2) {
        if (str == null) {
            return;
        }
        if (this.c.has(str) && str2 == null) {
            this.c.remove(str);
        }
        try {
            this.c.put(str, str2);
        } catch (JSONException unused) {
        }
    }

    public String P() {
        String strX = X("bnc_gclid_json_object");
        if (strX.equals("bnc_no_value")) {
            return "bnc_no_value";
        }
        try {
            JSONObject jSONObject = new JSONObject(strX);
            if (((Long) jSONObject.get("bnc_gclid_expiration_date")).longValue() - System.currentTimeMillis() > 0) {
                return jSONObject.getString("bnc_gclid_value");
            }
            k0("bnc_gclid_json_object");
            return null;
        } catch (JSONException e) {
            k0("bnc_gclid_json_object");
            e.printStackTrace();
            return null;
        }
    }

    public void P0(String str) {
        R0("bnc_session_id", str);
    }

    public long Q() {
        return J("bnc_gclid_expiration_window", 2592000000L);
    }

    public void Q0(String str) {
        R0("bnc_session_params", str);
    }

    public JSONObject R() {
        String strX = X("bnc_referringUrlQueryParameters");
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(strX) && !"bnc_no_value".equals(strX)) {
            try {
                return new JSONObject(strX);
            } catch (JSONException e) {
                j.m("Unable to get URL query parameters as string: " + e);
            }
        }
        return jSONObject;
    }

    public void R0(String str, String str2) {
        this.b.putString(str, str2).apply();
    }

    public JSONObject S() {
        return this.c;
    }

    public void S0(String str) {
        R0("bnc_user_url", str);
    }

    public int T() {
        return E("bnc_retry_count", 3);
    }

    public void T0(long j2) {
        I0("bnc_url_load_ms", j2);
    }

    public int U() {
        return E("bnc_retry_interval", PipesIterator.DEFAULT_QUEUE_SIZE);
    }

    public void U0(String str) {
        R0("bnc_enhanced_web_link_ux_used", str);
    }

    public String V() {
        return X("bnc_session_id");
    }

    public String W() {
        return X("bnc_session_params");
    }

    public String X(String str) {
        return this.a.getString(str, "bnc_no_value");
    }

    public int Y() {
        return E("bnc_timeout", 5500) + E("bnc_connect_timeout", PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS);
    }

    public int Z() {
        return E("bnc_timeout", 5500);
    }

    void a(String str, String str2) {
        if (str == null) {
            return;
        }
        try {
            this.d.putOpt(str, str2);
        } catch (JSONException e) {
            j.a(e.getMessage());
        }
    }

    public long a0() {
        return I("bnc_url_load_ms");
    }

    public void b() {
        k0("bnc_gclid_json_object");
    }

    public String b0() {
        return X("bnc_enhanced_web_link_ux_used");
    }

    public boolean c0(String str) {
        return this.a.contains(str);
    }

    public String d() {
        if (URLUtil.isHttpsUrl(h)) {
            return h;
        }
        return j ? "https://api3-eu.branch.io/" : "https://api2.branch.io/";
    }

    boolean d0() {
        return m("bnc_limit_facebook_tracking");
    }

    public boolean e() {
        return m("bnc_ad_network_callouts_disabled");
    }

    boolean e0() {
        return c0("bnc_consumer_protection_attribution_level");
    }

    boolean f() {
        return m("bnc_dma_ad_personalization");
    }

    boolean f0() {
        return c0("bnc_dma_eea");
    }

    boolean g() {
        return m("bnc_dma_ad_user_data");
    }

    public boolean g0() {
        return m("bnc_is_full_app_conversion");
    }

    public String h() {
        return X("bnc_anon_id");
    }

    public String i() {
        return X("bnc_app_link");
    }

    public void i0(JSONObject jSONObject) throws JSONException {
        j0(jSONObject, this.f);
    }

    public String j() {
        return X("bnc_google_play_install_referrer_extras");
    }

    public String k() {
        return X("bnc_app_store_source");
    }

    public void k0(String str) {
        this.b.remove(str).apply();
    }

    public String l() {
        return X("bnc_app_version");
    }

    public boolean m(String str) {
        return this.a.getBoolean(str, false);
    }

    public void m0(String str) {
        R0("bnc_anon_id", str);
    }

    public String n() {
        return X("bnc_branch_key");
    }

    public void n0(String str) {
        R0("bnc_app_link", str);
    }

    public String o() {
        return X("bnc_branch_key_source");
    }

    public void o0(String str) {
        R0("bnc_google_play_install_referrer_extras", str);
    }

    public void p0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        R0("bnc_app_store_source", str);
    }

    public int q() {
        return E("bnc_connect_timeout", PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS);
    }

    public void q0(String str) {
        R0("bnc_app_version", str);
    }

    public q r() {
        String strX = X("bnc_consumer_protection_attribution_level");
        return strX.equals("bnc_no_value") ? q.FULL : q.valueOf(strX);
    }

    public void r0(String str, Boolean bool) {
        this.b.putBoolean(str, bool.booleanValue()).apply();
    }

    public boolean s() {
        return m("bnc_delayed_session_init_used");
    }

    public boolean s0(String str) {
        if (X("bnc_branch_key").equals(str)) {
            return false;
        }
        c();
        R0("bnc_branch_key", str);
        if (c.P() == null) {
            return true;
        }
        c.P().j.clear();
        c.P().i.e();
        return true;
    }

    boolean t() {
        return m("bnc_dma_eea");
    }

    public void t0(String str) {
        R0("bnc_branch_key_source", str);
    }

    public String u() {
        return X("bnc_external_intent_extra");
    }

    public void u0(q qVar) {
        R0("bnc_consumer_protection_attribution_level", qVar.toString());
    }

    public String v() {
        return X("bnc_external_intent_uri");
    }

    public void v0(boolean z) {
        r0("bnc_delayed_session_init_used", Boolean.valueOf(z));
    }

    public String w() {
        return X("bnc_google_search_install_identifier");
    }

    public void w0(String str) {
        R0("bnc_external_intent_extra", str);
    }

    public String x() {
        return X("bnc_identity");
    }

    public void x0(String str) {
        R0("bnc_external_intent_uri", str);
    }

    public String y() {
        String strX = X("bnc_initial_referrer");
        j.l("getInitialReferrer " + strX);
        return strX;
    }

    public void y0(String str) {
        R0("bnc_google_search_install_identifier", str);
    }

    String z(String str) {
        if (str == null) {
            return null;
        }
        try {
            return this.d.get(str).toString();
        } catch (JSONException e) {
            j.a(e.getMessage());
            return null;
        }
    }

    public void z0(String str) {
        j.l("setInitialReferrer " + str);
        R0("bnc_initial_referrer", str);
    }
}
