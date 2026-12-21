package com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils;

import android.app.Application;
import com.onetrust.otpublishers.headless.Internal.Helper.f;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.B;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.h;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.v;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class e {
    public JSONObject a;
    public A b;
    public v c;
    public C d;
    public C e;
    public B f;
    public C0150c g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q = "";

    public final void a(u uVar, A a, JSONObject jSONObject, Application application, int i) {
        JSONObject jSONObjectOptJSONObject;
        if (uVar != null && jSONObject != null) {
            try {
                Intrinsics.checkNotNullParameter(application, "context");
                Intrinsics.checkNotNullParameter(uVar, "otPcUiProperty");
                Intrinsics.checkNotNullParameter(jSONObject, "otPcData");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("BConsentText", uVar.l);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("pcUIData");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("filter")) != null) {
                    jSONObject2.put("PCenterVendorListFilterAria", jSONObjectOptJSONObject.optString("filterVoiceOverTextsSDKs"));
                    jSONObject2.put("PCVendorListFilterUnselectedAriaLabel", jSONObjectOptJSONObject.optString("filterUnSelectedAriaLabel"));
                    jSONObject2.put("PCVendorListFilterSelectedAriaLabel", jSONObjectOptJSONObject.optString("filterSelectedAriaLabel"));
                    jSONObject2.put("PCVendorListFilterUnselectedAriaLabel", jSONObjectOptJSONObject.optString("filterUnSelectedAriaLabel"));
                }
                if (a != null) {
                    jSONObject2.put("PCenterVendorsListText", a.i);
                    jSONObject2.put("PCIABVendorsText", a.j);
                }
                this.a = jSONObject2;
            } catch (JSONException e) {
                f.a(e, new StringBuilder("Error in ui property object, error message = "), 6, "VLDataConfig");
                return;
            }
        }
        if (this.a == null) {
            return;
        }
        this.b = a;
        if (a != null) {
            this.c = a.z;
        }
        b();
        C c = this.c.a;
        c.c = a(this.a, c.c, "PcTextColor");
        String strOptString = c.e;
        JSONObject jSONObject3 = this.a;
        if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString) || strOptString == null) {
            strOptString = !com.onetrust.otpublishers.headless.Internal.d.a("PCenterVendorsListText") ? jSONObject3.optString("PCenterVendorsListText") : "";
        }
        c.e = strOptString;
        this.c.a = c;
        this.d = a(this.a, this.b.s, "PCenterVendorsListText", false);
        this.e = a(this.a, this.b.t, "PCenterAllowAllConsentText", false);
        A a2 = this.b;
        this.f = a(a2.v, a2.a);
        this.g = a(this.b.w);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(this.b.a)) {
            String str = this.b.a;
            String strOptString2 = this.a.optString("PcBackgroundColor");
            if (com.onetrust.otpublishers.headless.Internal.d.a(str)) {
                if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                    str = i == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str = strOptString2;
                }
            }
            this.h = str;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(this.b.m)) {
            this.n = this.a.optString("PcTextColor");
        } else {
            this.n = this.b.m;
        }
        String str2 = this.b.b;
        if (str2 == null || com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
            str2 = "#E8E8E8";
        }
        this.o = str2;
        if (com.onetrust.otpublishers.headless.Internal.d.a(this.b.y)) {
            this.p = this.a.optString("PcTextColor");
        } else {
            this.p = this.b.y;
        }
        if (this.a.has("PCenterBackText")) {
            this.b.A.b = this.a.optString("PCenterBackText");
        }
        A a3 = this.b;
        this.k = a3.e;
        this.i = a3.c;
        this.j = a3.d;
        if (com.onetrust.otpublishers.headless.Internal.d.a(a3.f)) {
            this.l = this.a.getString("PcButtonColor");
        } else {
            this.l = this.b.f;
        }
        this.m = this.b.g;
        this.q = this.a.optString("BConsentText");
    }

    public final void b() {
        h hVar = this.b.B;
        if (this.a.has("PCenterVendorListFilterAria")) {
            hVar.a = this.a.optString("PCenterVendorListFilterAria");
        }
        if (this.a.has("PCVendorListFilterUnselectedAriaLabel")) {
            hVar.c = this.a.optString("PCVendorListFilterUnselectedAriaLabel");
        }
        if (this.a.has("PCVendorListFilterSelectedAriaLabel")) {
            hVar.b = this.a.optString("PCVendorListFilterSelectedAriaLabel");
        }
        if (this.a.has("PCenterVendorListSearch")) {
            this.b.v.i = this.a.optString("PCenterVendorListSearch");
        }
    }

    public final JSONObject a() {
        return this.a;
    }

    public static C a(JSONObject jSONObject, C c, String str, boolean z) {
        C c2 = new C();
        i iVar = c.a;
        c2.a = iVar;
        c2.c = a(jSONObject, c.c, "PcTextColor");
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b)) {
            c2.a.b = iVar.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c.b)) {
            c2.b = c.b;
        }
        if (!z) {
            String strOptString = c.e;
            if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString) || strOptString == null) {
                if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
                    strOptString = jSONObject.optString(str);
                } else {
                    strOptString = "";
                }
            }
            c2.e = strOptString;
        }
        return c2;
    }

    public static String a(JSONObject jSONObject, String str, String str2) {
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str) && str != null) {
            return str;
        }
        try {
            return jSONObject.getString(str2);
        } catch (JSONException e) {
            f.a(e, new StringBuilder("error while applying header text color"), 6, "VLDataConfig");
            return "";
        }
    }

    public static B a(B b, String str) {
        String str2;
        String str3;
        String str4;
        B b2 = new B();
        if (!com.onetrust.otpublishers.headless.Internal.d.a(b.b)) {
            b2.b = b.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(b.i)) {
            b2.i = b.i;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(b.c)) {
            b2.c = b.c;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(b.d)) {
            b2.d = b.d;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(b.f)) {
            b2.f = b.f;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(b.g)) {
            str2 = "0";
        } else {
            str2 = b.g;
        }
        b2.g = str2;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(b.e)) {
            str = b.e;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            b2.e = str;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(b.a)) {
            str3 = "#2D6B6767";
        } else {
            str3 = b.a;
        }
        b2.a = str3;
        if (com.onetrust.otpublishers.headless.Internal.d.a(b.h)) {
            str4 = "20";
        } else {
            str4 = b.h;
        }
        b2.h = str4;
        b2.j = b.j;
        return b2;
    }

    public final C0150c a(C0150c c0150c) {
        C0150c c0150c2 = new C0150c();
        i iVar = c0150c.a;
        c0150c2.a = iVar;
        String strOptString = c0150c.g;
        JSONObject jSONObject = this.a;
        if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString) || strOptString == null) {
            if (!com.onetrust.otpublishers.headless.Internal.d.a("PreferenceCenterConfirmText")) {
                strOptString = jSONObject.optString("PreferenceCenterConfirmText");
            } else {
                strOptString = "";
            }
        }
        c0150c2.g = strOptString;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b)) {
            c0150c2.a.b = iVar.b;
        }
        c0150c2.c = a(this.a, c0150c.c, "PcButtonTextColor");
        c0150c2.b = a(this.a, c0150c.b, "PcButtonColor");
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d)) {
            c0150c2.d = c0150c.d;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.f)) {
            c0150c2.f = c0150c.f;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.e)) {
            c0150c2.e = c0150c.e;
        }
        return c0150c2;
    }
}
