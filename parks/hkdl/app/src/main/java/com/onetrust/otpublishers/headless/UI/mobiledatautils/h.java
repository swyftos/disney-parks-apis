package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.app.Application;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.a0;
import com.onetrust.otpublishers.headless.UI.UIProperty.k;
import com.onetrust.otpublishers.headless.UI.UIProperty.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class h {
    public JSONObject a;
    public com.onetrust.otpublishers.headless.UI.UIProperty.a b;
    public a0 c;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c d;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c e;
    public com.onetrust.otpublishers.headless.UI.UIProperty.b f;
    public com.onetrust.otpublishers.headless.UI.UIProperty.h g;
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

    public static com.onetrust.otpublishers.headless.UI.UIProperty.b a(com.onetrust.otpublishers.headless.UI.UIProperty.b bVar, String str) {
        com.onetrust.otpublishers.headless.UI.UIProperty.b bVar2 = new com.onetrust.otpublishers.headless.UI.UIProperty.b();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(bVar.b)) {
            bVar2.b = bVar.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(bVar.i)) {
            bVar2.i = bVar.i;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(bVar.c)) {
            bVar2.c = bVar.c;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(bVar.d)) {
            bVar2.d = bVar.d;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(bVar.f)) {
            bVar2.f = bVar.f;
        }
        bVar2.g = com.onetrust.otpublishers.headless.Internal.d.v(bVar.g) ? "0" : bVar.g;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(bVar.e)) {
            str = bVar.e;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            bVar2.e = str;
        }
        bVar2.a = com.onetrust.otpublishers.headless.Internal.d.v(bVar.a) ? "#2D6B6767" : bVar.a;
        bVar2.h = com.onetrust.otpublishers.headless.Internal.d.v(bVar.h) ? "20" : bVar.h;
        bVar2.j = bVar.j;
        return bVar2;
    }

    public static com.onetrust.otpublishers.headless.UI.UIProperty.c b(JSONObject jSONObject, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        n nVar = cVar.a;
        cVar2.a = nVar;
        cVar2.c = d(jSONObject, cVar.c, "PcTextColor");
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            cVar2.a.b = nVar.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.b)) {
            cVar2.b = cVar.b;
        }
        if (!z) {
            String strOptString = cVar.e;
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString) || strOptString == null) {
                strOptString = !com.onetrust.otpublishers.headless.Internal.d.v(str) ? jSONObject.optString(str) : "";
            }
            cVar2.e = strOptString;
        }
        return cVar2;
    }

    public static String d(JSONObject jSONObject, String str, String str2) {
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && str != null) {
            return str;
        }
        try {
            return jSONObject.getString(str2);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error while applying header text color"), 6, "VLDataConfig");
            return "";
        }
    }

    public final com.onetrust.otpublishers.headless.UI.UIProperty.h c(com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = new com.onetrust.otpublishers.headless.UI.UIProperty.h();
        n nVar = hVar.a;
        hVar2.a = nVar;
        String strE = hVar.e();
        JSONObject jSONObject = this.a;
        if (com.onetrust.otpublishers.headless.Internal.d.v(strE) || strE == null) {
            strE = !com.onetrust.otpublishers.headless.Internal.d.v("PreferenceCenterConfirmText") ? jSONObject.optString("PreferenceCenterConfirmText") : "";
        }
        hVar2.g = strE;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            hVar2.a.b = nVar.b;
        }
        hVar2.c = d(this.a, hVar.f(), "PcButtonTextColor");
        hVar2.b = d(this.a, hVar.b, "PcButtonColor");
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
            hVar2.d = hVar.d;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.f)) {
            hVar2.f = hVar.f;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.e)) {
            hVar2.e = hVar.e;
        }
        return hVar2;
    }

    public final JSONObject e() {
        return this.a;
    }

    public final void f(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, z zVar, com.onetrust.otpublishers.headless.UI.UIProperty.a aVar, JSONObject jSONObject, Application application, int i) {
        JSONObject jSONObjectOptJSONObject;
        try {
            this.q = application;
            if (!com.onetrust.otpublishers.headless.cmp.h.a || zVar == null || jSONObject == null) {
                this.a = oTPublishersHeadlessSDK.getLegacyPreferenceCenterData();
            } else {
                Intrinsics.checkNotNullParameter(application, "context");
                Intrinsics.checkNotNullParameter(zVar, "otPcUiProperty");
                Intrinsics.checkNotNullParameter(jSONObject, "otPcData");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("BConsentText", zVar.n);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("pcUIData");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("filter")) != null) {
                    jSONObject2.put("PCenterVendorListFilterAria", jSONObjectOptJSONObject.optString("filterVoiceOverTextsSDKs"));
                    jSONObject2.put("PCVendorListFilterUnselectedAriaLabel", jSONObjectOptJSONObject.optString("filterUnSelectedAriaLabel"));
                    jSONObject2.put("PCVendorListFilterSelectedAriaLabel", jSONObjectOptJSONObject.optString("filterSelectedAriaLabel"));
                    jSONObject2.put("PCVendorListFilterUnselectedAriaLabel", jSONObjectOptJSONObject.optString("filterUnSelectedAriaLabel"));
                }
                if (aVar != null) {
                    jSONObject2.put("PCenterVendorsListText", aVar.i);
                    jSONObject2.put("PCIABVendorsText", aVar.j);
                }
                this.a = jSONObject2;
            }
            if (this.a == null) {
                return;
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                this.b = aVar;
            } else {
                Application application2 = this.q;
                com.onetrust.otpublishers.headless.UI.UIProperty.e eVar = new com.onetrust.otpublishers.headless.UI.UIProperty.e(application2);
                t tVar = new t(application2);
                Intrinsics.checkNotNullParameter(application2, "context");
                this.b = k.a(eVar.l(), tVar.i(i));
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.a aVar2 = this.b;
            if (aVar2 != null) {
                this.c = aVar2.y;
            }
            g();
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.c.a;
            cVar.c = d(this.a, cVar.c, "PcTextColor");
            String strOptString = cVar.e;
            JSONObject jSONObject3 = this.a;
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString) || strOptString == null) {
                strOptString = !com.onetrust.otpublishers.headless.Internal.d.v("PCenterVendorsListText") ? jSONObject3.optString("PCenterVendorsListText") : "";
            }
            cVar.e = strOptString;
            this.c.a = cVar;
            this.d = b(this.a, this.b.r, "PCenterVendorsListText", false);
            this.e = b(this.a, this.b.s, "PCenterAllowAllConsentText", false);
            com.onetrust.otpublishers.headless.UI.UIProperty.a aVar3 = this.b;
            this.f = a(aVar3.u, aVar3.a);
            this.g = c(this.b.v);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(this.b.a)) {
                String str = this.b.a;
                String strOptString2 = this.a.optString("PcBackgroundColor");
                if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                        str = i == 11 ? "#2F2F2F" : "#FFFFFF";
                    } else {
                        str = strOptString2;
                    }
                }
                this.h = str;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(this.b.m)) {
                this.n = this.a.optString("PcTextColor");
            } else {
                this.n = this.b.m;
            }
            String str2 = this.b.b;
            if (str2 == null || com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                str2 = "#E8E8E8";
            }
            this.o = str2;
            if (com.onetrust.otpublishers.headless.Internal.d.v(this.b.x)) {
                this.p = this.a.optString("PcTextColor");
            } else {
                this.p = this.b.x;
            }
            if (this.a.has("PCenterBackText")) {
                this.b.z.b = this.a.optString("PCenterBackText");
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.a aVar4 = this.b;
            this.k = aVar4.e;
            this.i = aVar4.c;
            this.j = aVar4.d;
            if (com.onetrust.otpublishers.headless.Internal.d.v(aVar4.f)) {
                this.l = this.a.getString("PcButtonColor");
            } else {
                this.l = this.b.f;
            }
            this.m = this.b.g;
            this.r = this.a.optString("BConsentText");
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in ui property object, error message = "), 6, "VLDataConfig");
        }
    }

    public final void g() {
        m mVar = this.b.A;
        if (this.a.has("PCenterVendorListFilterAria")) {
            mVar.a = this.a.optString("PCenterVendorListFilterAria");
        }
        if (this.a.has("PCVendorListFilterUnselectedAriaLabel")) {
            mVar.c = this.a.optString("PCVendorListFilterUnselectedAriaLabel");
        }
        if (this.a.has("PCVendorListFilterSelectedAriaLabel")) {
            mVar.b = this.a.optString("PCVendorListFilterSelectedAriaLabel");
        }
        if (this.a.has("PCenterVendorListSearch")) {
            this.b.u.i = this.a.optString("PCenterVendorListSearch");
        }
    }
}
