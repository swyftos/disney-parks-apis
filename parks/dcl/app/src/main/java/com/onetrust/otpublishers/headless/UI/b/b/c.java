package com.onetrust.otpublishers.headless.UI.b.b;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.p;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.Helper.f;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public final class c {
    public static c s;
    public JSONObject a;
    public String b;
    public JSONObject c;
    public JSONObject d;
    public boolean e;
    public String f;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public t k;
    public String l;
    public String m;
    public String n;
    public boolean o;
    public String p = "";
    public String q = "";
    public String r = "";

    public static boolean a(JSONObject jSONObject) {
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("FirstPartyCookies"))) {
            return true;
        }
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("SubGroups");
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray.optJSONObject(i).optJSONArray("FirstPartyCookies"))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String b(JSONObject jSONObject) {
        return (!jSONObject.has("GroupDescriptionOTT") || com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("GroupDescriptionOTT")) || jSONObject.isNull("GroupDescriptionOTT")) ? jSONObject.optString("GroupDescription") : jSONObject.optString("GroupDescriptionOTT");
    }

    public static synchronized c c() {
        try {
            if (s == null) {
                s = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return s;
    }

    public static String c(JSONObject jSONObject) {
        return new SpannableStringBuilder(Html.fromHtml(jSONObject.optString("DescriptionLegal"), null, new f.a())).toString().replace("\n\n", "\n\n• ").concat("*").replace("\n\n• *", "");
    }

    public static JSONArray g(JSONObject jSONObject) {
        if (jSONObject.optJSONArray("SubGroups") == null || jSONObject.optJSONArray("SubGroups").length() <= 0) {
            return null;
        }
        return jSONObject.optJSONArray("SubGroups");
    }

    public static boolean h(JSONObject jSONObject) {
        return (jSONObject.has("SubGroups") && jSONObject.optBoolean("ShowSubgroup")) ? false : true;
    }

    public int a(int i) {
        return (!this.j || i <= -1) ? 8 : 0;
    }

    public String b() {
        String str = this.k.a;
        return str != null ? str : "#FFFFFF";
    }

    public int d(JSONObject jSONObject) {
        String strC = c(jSONObject);
        return (com.onetrust.otpublishers.headless.Internal.b.c(strC) || !this.e || "*".equals(strC)) ? 8 : 0;
    }

    public int e(JSONObject jSONObject) {
        return (jSONObject.optBoolean("ShowSDKListLink") && this.o && a(jSONObject)) ? 0 : 8;
    }

    public boolean e() {
        return this.e || b.a().o;
    }

    public int f(JSONObject jSONObject) {
        return (jSONObject.optString("Status").contains("always") || !a(jSONObject.optString("Parent"))) ? 8 : 0;
    }

    public final void a(Context context) {
        t tVar = this.k;
        b0 b0Var = tVar.n;
        b0 b0Var2 = tVar.m;
        b0 b0Var3 = tVar.p;
        b0 b0Var4 = tVar.o;
        b0 b0Var5 = tVar.r;
        boolean z = Boolean.parseBoolean(tVar.I);
        boolean z2 = Boolean.parseBoolean(this.k.K);
        boolean z3 = Boolean.parseBoolean(this.k.J);
        int i = 8;
        int i2 = z ? 0 : 8;
        int i3 = z2 ? 0 : 8;
        if (z3 && !com.onetrust.otpublishers.headless.Internal.b.c(this.k.r.e)) {
            i = 0;
        }
        b0Var.f = i2;
        b0Var2.f = i2;
        b0Var3.f = i3;
        b0Var4.f = i3;
        b0Var5.f = i;
        String string = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER").a().getString("OTT_LAST_GIVEN_CONSENT", "0");
        if (0 == (com.onetrust.otpublishers.headless.Internal.b.c(string) ? 0L : Long.parseLong(string))) {
            b0Var3.e = this.k.q.e;
        }
    }

    public JSONObject b(Context context) {
        JSONObject jSONObject = this.a;
        if (jSONObject != null) {
            return jSONObject;
        }
        String string = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER").a().getString("OTT_PC_DATA", null);
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    public void c(Context context) {
        try {
            JSONObject jSONObjectB = b(context);
            this.a = jSONObjectB;
            if (jSONObjectB == null) {
                return;
            }
            String strOptString = jSONObjectB.optString("PcBackgroundColor");
            String strOptString2 = this.a.optString("PcTextColor");
            String strOptString3 = this.a.optString("PcButtonColor");
            String strOptString4 = this.a.optString("MainText");
            String strOptString5 = this.a.optString("MainInfoText");
            String strOptString6 = this.a.optString("ConfirmText");
            String strOptString7 = this.a.optString("PCenterRejectAllButtonText");
            String strOptString8 = this.a.optString("PreferenceCenterConfirmText");
            String strOptString9 = this.a.optString("PcButtonTextColor");
            this.b = this.a.optString("AlwaysActiveText").isEmpty() ? "Always On" : this.a.optString("AlwaysActiveText");
            String strOptString10 = this.a.optString("OptanonLogo");
            this.c = a(u.a(this.a));
            this.e = this.a.optBoolean("IsIabEnabled");
            this.f = this.a.optString("IabType");
            this.g = this.a.optString("PCVendorsCountText");
            this.h = this.a.optString("BConsentText");
            this.i = this.a.optString("BLegitInterestText");
            if (this.a.has("LegIntSettings") && !com.onetrust.otpublishers.headless.Internal.b.c("LegIntSettings")) {
                this.j = this.a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            String strOptString11 = this.a.optString("VendorListText");
            b bVarA = b.a();
            t tVarA = new n(context).a(22);
            this.k = tVarA;
            if (tVarA != null) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(tVarA.k.e)) {
                    this.k.k.e = strOptString4;
                }
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.k.l.e)) {
                    this.k.l.e = strOptString5;
                }
                a(this.k.w, strOptString6, strOptString3, strOptString9);
                a(this.k.x, strOptString7, strOptString3, strOptString9);
                a(this.k.y, strOptString8, strOptString3, strOptString9);
                this.k.y.a(0);
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.k.A.a())) {
                    this.k.A.b = strOptString10;
                }
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.k.a)) {
                    this.k.a = strOptString;
                }
                a(bVarA);
                b0 b0Var = this.k.l;
                if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var.c)) {
                    b0Var.c = strOptString2;
                }
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.k.E.a.e)) {
                    this.k.E.a.e = strOptString11;
                }
                this.k.F.a.e = this.a.optString("ThirdPartyCookieListText");
                a(context);
            }
            p pVar = new p(context);
            this.m = pVar.a(context);
            this.l = pVar.a(this.a);
            this.n = this.a.optString("PCenterVendorListDescText", "");
            this.o = this.a.optBoolean("ShowCookieList");
            this.p = this.a.optString("IabLegalTextUrl");
            this.q = this.a.optString("PCVendorFullLegalText");
            this.r = this.a.optString("PCIllusText");
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "Error while parsing preference center data, error: " + e.getMessage());
        }
    }

    public String d() {
        String str = this.k.l.c;
        return str != null ? str : "#696969";
    }

    public final JSONObject a(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    if (jSONArray.getJSONObject(i).has("SubGroups")) {
                        String strOptString = jSONArray.getJSONObject(i).optString("CustomGroupId");
                        JSONArray jSONArray2 = new JSONArray();
                        JSONArray jSONArray3 = jSONArray.getJSONObject(i).getJSONArray("SubGroups");
                        jSONObject2.put(strOptString, jSONArray.getJSONObject(i).optBoolean("ShowSubgroupToggle"));
                        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                            jSONArray2.put(jSONArray3.getJSONObject(i2).optString("CustomGroupId"));
                            jSONObject.put(strOptString, jSONArray2);
                        }
                    }
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "Error in getting subgroups for a category on TV, err: " + e.getMessage());
                }
            }
        }
        this.d = jSONObject2;
        return jSONObject;
    }

    public String a() {
        String str = this.k.u.e;
        return str != null ? str : this.b;
    }

    public String a(boolean z) {
        if (z) {
            return b.a().p;
        }
        return this.h;
    }

    public boolean a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        JSONObject jSONObject = this.c;
        JSONArray jSONArrayNames = jSONObject.names();
        if (!(jSONArrayNames == null ? jSONArrayNames.toString() : JSONArrayInstrumentation.toString(jSONArrayNames)).contains(str)) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONArrayOptJSONArray.getString(i)) == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean a(String str) {
        JSONObject jSONObject = this.d;
        if (jSONObject == null || com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return true;
        }
        return jSONObject.optBoolean(str);
    }

    public static void a(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str, String str2, String str3) {
        String str4;
        if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.a())) {
            cVar.g = str;
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.b)) {
            cVar.b = str2;
        }
        b bVarA = b.a();
        if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.b())) {
            cVar.c = str3;
        }
        if (bVarA.t) {
            cVar.d = str3;
            str4 = bVarA.h;
        } else {
            str4 = "";
            cVar.d = "";
        }
        cVar.k = str4;
        cVar.a((!u.a(cVar.h, false) || com.onetrust.otpublishers.headless.Internal.b.c(cVar.a())) ? 8 : 0);
        cVar.i = bVarA.g;
        cVar.j = bVarA.h;
    }

    public final void a(b bVar) {
        m mVar = this.k.B;
        String str = bVar.i;
        mVar.a = str;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            mVar.a = this.k.a;
        }
        String str2 = bVar.j;
        mVar.b = str2;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            mVar.a = this.k.t.c;
        }
        mVar.c = bVar.k;
        mVar.d = bVar.l;
        mVar.e = bVar.m;
        mVar.f = bVar.n;
    }
}
