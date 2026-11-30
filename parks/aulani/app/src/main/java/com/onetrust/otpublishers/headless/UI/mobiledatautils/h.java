package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.app.Application;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.A;
import com.onetrust.otpublishers.headless.UI.UIProperty.B;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.E;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.v;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class h {
    public JSONObject a;
    public A b;
    public v c;
    public C d;
    public C e;
    public B f;
    public C0202c g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public Application q;
    public String r = "";

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, u uVar, A a, JSONObject jSONObject, Application application, int i) {
        JSONObject jSONObjectOptJSONObject;
        try {
            this.q = application;
            if (!com.onetrust.otpublishers.headless.cmp.g.a || uVar == null || jSONObject == null) {
                this.a = oTPublishersHeadlessSDK.getLegacyPreferenceCenterData();
            } else {
                Intrinsics.checkNotNullParameter(application, "context");
                Intrinsics.checkNotNullParameter(uVar, "otPcUiProperty");
                Intrinsics.checkNotNullParameter(jSONObject, "otPcData");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("BConsentText", uVar.n);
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
            }
            if (this.a == null) {
                return;
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                this.b = a;
            } else {
                Application application2 = this.q;
                E e = new E(application2);
                o oVar = new o(application2);
                Intrinsics.checkNotNullParameter(application2, "context");
                this.b = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e.g(), oVar.b(i));
            }
            A a2 = this.b;
            if (a2 != null) {
                this.c = a2.y;
            }
            b();
            C c = this.c.a;
            c.c = a(this.a, c.c, "PcTextColor");
            String strOptString = c.e;
            JSONObject jSONObject3 = this.a;
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString) || strOptString == null) {
                strOptString = !com.onetrust.otpublishers.headless.Internal.d.d("PCenterVendorsListText") ? jSONObject3.optString("PCenterVendorsListText") : "";
            }
            c.e = strOptString;
            this.c.a = c;
            this.d = a(this.a, this.b.r, "PCenterVendorsListText", false);
            this.e = a(this.a, this.b.s, "PCenterAllowAllConsentText", false);
            A a3 = this.b;
            this.f = a(a3.u, a3.a);
            this.g = a(this.b.v);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(this.b.a)) {
                String str = this.b.a;
                String strOptString2 = this.a.optString("PcBackgroundColor");
                if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                        str = i == 11 ? "#2F2F2F" : "#FFFFFF";
                    } else {
                        str = strOptString2;
                    }
                }
                this.h = str;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(this.b.m)) {
                this.n = this.a.optString("PcTextColor");
            } else {
                this.n = this.b.m;
            }
            String str2 = this.b.b;
            if (str2 == null || com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                str2 = "#E8E8E8";
            }
            this.o = str2;
            if (com.onetrust.otpublishers.headless.Internal.d.d(this.b.x)) {
                this.p = this.a.optString("PcTextColor");
            } else {
                this.p = this.b.x;
            }
            if (this.a.has("PCenterBackText")) {
                this.b.z.b = this.a.optString("PCenterBackText");
            }
            A a4 = this.b;
            this.k = a4.e;
            this.i = a4.c;
            this.j = a4.d;
            if (com.onetrust.otpublishers.headless.Internal.d.d(a4.f)) {
                this.l = this.a.getString("PcButtonColor");
            } else {
                this.l = this.b.f;
            }
            this.m = this.b.g;
            this.r = this.a.optString("BConsentText");
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("Error in ui property object, error message = "), 6, "VLDataConfig");
        }
    }

    public final void b() {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.b.A;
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
            this.b.u.i = this.a.optString("PCenterVendorListSearch");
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
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            c2.a.b = iVar.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.b)) {
            c2.b = c.b;
        }
        if (!z) {
            String strOptString = c.e;
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString) || strOptString == null) {
                if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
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
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && str != null) {
            return str;
        }
        try {
            return jSONObject.getString(str2);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while applying header text color"), 6, "VLDataConfig");
            return "";
        }
    }

    public static B a(B b, String str) {
        String str2;
        String str3;
        String str4;
        B b2 = new B();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(b.b)) {
            b2.b = b.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(b.i)) {
            b2.i = b.i;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(b.c)) {
            b2.c = b.c;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(b.d)) {
            b2.d = b.d;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(b.f)) {
            b2.f = b.f;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(b.g)) {
            str2 = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
        } else {
            str2 = b.g;
        }
        b2.g = str2;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(b.e)) {
            str = b.e;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            b2.e = str;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(b.a)) {
            str3 = "#2D6B6767";
        } else {
            str3 = b.a;
        }
        b2.a = str3;
        if (com.onetrust.otpublishers.headless.Internal.d.d(b.h)) {
            str4 = "20";
        } else {
            str4 = b.h;
        }
        b2.h = str4;
        b2.j = b.j;
        return b2;
    }

    public final C0202c a(C0202c c0202c) {
        C0202c c0202c2 = new C0202c();
        i iVar = c0202c.a;
        c0202c2.a = iVar;
        String strD = c0202c.d();
        JSONObject jSONObject = this.a;
        if (com.onetrust.otpublishers.headless.Internal.d.d(strD) || strD == null) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d("PreferenceCenterConfirmText")) {
                strD = jSONObject.optString("PreferenceCenterConfirmText");
            } else {
                strD = "";
            }
        }
        c0202c2.g = strD;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            c0202c2.a.b = iVar.b;
        }
        c0202c2.c = a(this.a, c0202c.e(), "PcButtonTextColor");
        c0202c2.b = a(this.a, c0202c.b, "PcButtonColor");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
            c0202c2.d = c0202c.d;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.f)) {
            c0202c2.f = c0202c.f;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e)) {
            c0202c2.e = c0202c.e;
        }
        return c0202c2;
    }
}
