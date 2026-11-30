package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.TextView;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.Helper.k;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.q;
import com.onetrust.otpublishers.headless.UI.UIProperty.r;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class e {
    public String A;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c B;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c C;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c D;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c E;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c F;
    public String G;
    public String H;
    public boolean J;
    public String M;
    public String N;
    public com.onetrust.otpublishers.headless.UI.Helper.d a;
    public com.onetrust.otpublishers.headless.UI.Helper.d b;
    public a c;
    public JSONObject d;
    public com.onetrust.otpublishers.headless.UI.Helper.d e;
    public com.onetrust.otpublishers.headless.UI.Helper.d f;
    public com.onetrust.otpublishers.headless.UI.Helper.d g;
    public com.onetrust.otpublishers.headless.UI.Helper.d h;
    public com.onetrust.otpublishers.headless.UI.Helper.d i;
    public com.onetrust.otpublishers.headless.UI.Helper.d j;
    public com.onetrust.otpublishers.headless.UI.Helper.d k;
    public com.onetrust.otpublishers.headless.UI.Helper.d l;
    public com.onetrust.otpublishers.headless.UI.Helper.d m;
    public com.onetrust.otpublishers.headless.UI.Helper.d n;
    public boolean o;
    public String q;
    public String r;
    public String s;
    public String t;
    public z u;
    public x v;
    public com.onetrust.otpublishers.headless.UI.Helper.d w;
    public com.onetrust.otpublishers.headless.UI.Helper.d x;
    public com.onetrust.otpublishers.headless.UI.Helper.d y;
    public String z;
    public JSONArray p = new JSONArray();
    public String I = "";
    public boolean K = true;
    public boolean L = false;

    public static z b(JSONObject jSONObject, z zVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = zVar.z;
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.e) && !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("MainText"))) {
            cVar.e = jSONObject.optString("MainText");
            cVar.d = String.valueOf(true);
            zVar.z = cVar;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = zVar.A;
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar2.e) && !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("MainInfoText"))) {
            cVar2.e = jSONObject.optString("MainInfoText");
            cVar2.d = String.valueOf(true);
            zVar.A = cVar2;
        }
        r rVar = zVar.P;
        if (com.onetrust.otpublishers.headless.Internal.d.v(rVar.b()) && !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("OptanonLogo"))) {
            rVar.b = jSONObject.optString("OptanonLogo");
            zVar.P = rVar;
        }
        q qVar = zVar.S;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("AboutText")) && com.onetrust.otpublishers.headless.Internal.d.v(qVar.a.e)) {
            qVar.a.e = jSONObject.optString("AboutText");
            qVar.a.d = String.valueOf(true);
            if (com.onetrust.otpublishers.headless.Internal.d.v(qVar.b)) {
                qVar.b = jSONObject.optString("AboutLink");
            }
            zVar.S = qVar;
        }
        zVar.K.d = String.valueOf(true);
        q qVar2 = zVar.T;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("PCenterVendorsListText")) && com.onetrust.otpublishers.headless.Internal.d.v(qVar2.a.e)) {
            qVar2.a.e = jSONObject.optString("PCenterVendorsListText");
            qVar2.a.d = String.valueOf(true);
            zVar.T = qVar2;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = zVar.H;
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar3.e) && !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("PreferenceCenterManagePreferencesText"))) {
            cVar3.e = jSONObject.optString("PreferenceCenterManagePreferencesText");
        }
        cVar3.d = String.valueOf(true);
        zVar.H = cVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar.L;
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.e())) {
            hVar.g = jSONObject.optString("ConfirmText", "");
            hVar.h = com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("ConfirmText", "")) ? String.valueOf(false) : String.valueOf(true);
            zVar.L = hVar;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = zVar.M;
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar2.e())) {
            hVar2.g = jSONObject.optString("PCenterRejectAllButtonText", "");
            hVar2.h = (!jSONObject.optBoolean("PCenterShowRejectAllButton") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("PCenterRejectAllButtonText", ""))) ? String.valueOf(false) : String.valueOf(true);
            zVar.M = hVar2;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3 = zVar.N;
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar3.e())) {
            hVar3.g = jSONObject.optString("PreferenceCenterConfirmText", "");
        }
        hVar3.h = String.valueOf(true);
        zVar.N = hVar3;
        return zVar;
    }

    @SuppressLint({"WrongConstant"})
    public static void e(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, com.onetrust.otpublishers.headless.UI.Helper.d dVar, OTConfiguration oTConfiguration) {
        Typeface otTypeFaceMap;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar.f())) {
            textView.setTextColor(Color.parseColor(dVar.f()));
        } else if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
            textView.setTextColor(Color.parseColor(cVar.c));
        }
        m.s(textView, dVar.p);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar.q)) {
            textView.setTextSize(Float.parseFloat(dVar.q));
        } else if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
            textView.setTextSize(Float.parseFloat(cVar.a.b));
        }
        n nVar = dVar.a;
        String str = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = n.a(textView, nVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
            k.a(textView, iA);
        } else {
            textView.setTypeface(Typeface.create(nVar.a, iA));
        }
    }

    public final z a() {
        return this.u;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:41:0x0135  */
    /* JADX WARN: Code duplicated, block: B:43:0x0139  */
    /* JADX WARN: Code duplicated, block: B:44:0x0140  */
    /* JADX WARN: Code duplicated, block: B:47:0x0153  */
    public final void c(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.u.X) && "true".equals(this.u.X)) {
            z zVar = this.u;
            this.z = zVar.X;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(zVar.Y) && "true".equals(this.u.Y)) {
                z zVar2 = this.u;
                this.A = zVar2.Y;
                this.C = h.b(this.d, zVar2.G, "", false);
            }
            this.D = h.b(this.d, this.u.C, "", false);
            this.B = h.b(this.d, this.u.B, "", false);
            this.J = this.u.a0;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.u.Z) || !"true".equals(this.u.Z)) {
            return;
        }
        this.G = this.u.Z;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z = false;
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
        if ((com.onetrust.otpublishers.headless.Internal.d.v(string3) ? 0L : Long.parseLong(string3)) != 0) {
            this.E = h.b(this.d, this.u.E, "", false);
            this.F = h.b(this.d, this.u.D, "", false);
        } else {
            this.E = h.b(this.d, this.u.F, "", false);
            this.F = h.b(this.d, this.u.D, "", false);
        }
    }

    public final void d(TextView textView, OTConfiguration oTConfiguration) {
        Typeface otTypeFaceMap;
        z zVar = this.u;
        if (zVar == null || !zVar.j) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.u.A;
        textView.setTextColor(Color.parseColor(cVar.c));
        String str = cVar.a.b;
        if (str != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
        n nVar = cVar.a;
        String str2 = nVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
            int iA = n.a(textView, nVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                k.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(nVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (j.e(textView.getContext())) {
            textView.setTextAlignment(6);
        } else {
            textView.setTextAlignment(4);
        }
    }

    public final void f(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, com.onetrust.otpublishers.headless.UI.Helper.d dVar, String str) {
        String strValueOf;
        if (dVar == this.w) {
            String strOptString = com.onetrust.otpublishers.headless.Internal.d.v(cVar.e) ? this.d.optString("AlwaysActiveText", "") : cVar.e;
            dVar.c = this.c.a(cVar.c, this.d.optString(str), "#3860BE", "#3860BE");
            dVar.g = strOptString;
        } else {
            dVar.c = this.c.a(cVar.c, this.d.optString(str), "#696969", "#FFFFFF");
            dVar.o = 0;
        }
        if (dVar == this.w && com.onetrust.otpublishers.headless.Internal.d.v(cVar.b)) {
            strValueOf = "6";
        } else {
            a aVar = this.c;
            String str2 = cVar.b;
            aVar.getClass();
            strValueOf = !com.onetrust.otpublishers.headless.Internal.d.v(str2) ? str2 : String.valueOf(2);
        }
        dVar.p = strValueOf;
        n nVar = cVar.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            dVar.q = nVar.b;
        }
        dVar.a = nVar;
    }

    public final void g(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2, com.onetrust.otpublishers.headless.UI.Helper.d dVar) {
        if (dVar == this.g && !this.d.optBoolean("IsIabEnabled") && "".equals(this.d.optString("IabType"))) {
            dVar.o = 8;
        }
        if (dVar == this.h) {
            dVar.o = cVar.f;
        }
        dVar.g = cVar.e;
        dVar.c = this.c.a(cVar2.c, this.d.optString("PcTextColor"), "#696969", "#FFFFFF");
        a aVar = this.c;
        String strValueOf = cVar2.b;
        aVar.getClass();
        if (com.onetrust.otpublishers.headless.Internal.d.v(strValueOf)) {
            strValueOf = String.valueOf(2);
        }
        dVar.p = strValueOf;
        n nVar = cVar2.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            dVar.q = nVar.b;
        }
        dVar.a = nVar;
    }

    public final void h(com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, com.onetrust.otpublishers.headless.UI.Helper.d dVar) {
        n nVar = hVar.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            dVar.q = nVar.b;
        }
        dVar.a = nVar;
        String strA = this.c.a(hVar.f(), this.d.optString("PcButtonTextColor"), "#FFFFFF", "#FFFFFF");
        String strA2 = this.c.a(hVar.b, this.d.optString("PcButtonColor"), "#6CC04A", "#80BE5A");
        if (dVar == this.m) {
            strA = this.c.a(hVar.f(), this.d.optString("PcButtonTextColor"), "#FFFFFF", "#80BE5A");
            strA2 = this.c.a(hVar.b, this.d.optString("PcButtonColor"), "#6CC04A", "#FFFFFF");
        }
        dVar.c = strA;
        dVar.b = strA2;
        dVar.r = hVar;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
            dVar.d = hVar.d;
        }
        dVar.g = hVar.e();
        if (dVar == this.m) {
            dVar.o = 0;
        } else {
            dVar.o = hVar.h.equals(String.valueOf(true)) ? 0 : 8;
        }
    }

    public final void i(i iVar, com.onetrust.otpublishers.headless.UI.Helper.d dVar, x xVar) {
        if (!com.onetrust.otpublishers.headless.Internal.b.b(iVar.d)) {
            dVar.o = 8;
            dVar.s = 8;
            dVar.t = 8;
            return;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.b(iVar.c) || com.onetrust.otpublishers.headless.Internal.d.v(iVar.i.e())) {
            String strA = this.c.a(iVar.e, this.d.optString("PcTextColor"), "#FFFFFF", "#696969");
            dVar.o = 0;
            dVar.s = 8;
            dVar.t = 8;
            dVar.c = strA;
            dVar.g = this.d.optString("CloseText");
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.b.b(iVar.i.h)) {
            dVar.t = 0;
            dVar.s = 8;
            dVar.o = 8;
            String str = iVar.a;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = iVar.i;
            n nVar = hVar.a;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
                dVar.q = nVar.b;
            }
            dVar.a = nVar;
            String strF = hVar.f();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strF)) {
                str = strF;
            }
            dVar.c = this.c.a(str, this.d.optString("PcTextColor"), "#696969", "#FFFFFF");
            dVar.b = hVar.b;
            dVar.r = hVar;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
                dVar.d = hVar.d;
            }
        } else {
            a aVar = this.c;
            String str2 = iVar.a;
            JSONObject jSONObject = this.d;
            aVar.getClass();
            String strB = a.b(str2, jSONObject);
            if (xVar != null && !com.onetrust.otpublishers.headless.Internal.d.v(xVar.b)) {
                strB = xVar.b;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                dVar.c = strB;
            }
            dVar.s = 0;
            dVar.t = 8;
            dVar.o = 8;
        }
        dVar.g = iVar.i.e();
    }

    public final void j(JSONObject jSONObject) {
        this.u.O.b = jSONObject.optString("CloseText");
        this.u.P.c = jSONObject.optString("PCLogoScreenReader");
        this.u.V.b = jSONObject.optString("PCDSIDCopyAriaLabel");
        this.u.S.e = jSONObject.optString("PCPrivacyLinkActionAriaLabel");
    }

    public final boolean k(int i, Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        try {
            JSONObject legacyPreferenceCenterData = oTPublishersHeadlessSDK.getLegacyPreferenceCenterData();
            this.d = legacyPreferenceCenterData;
            int i2 = 0;
            if (legacyPreferenceCenterData == null) {
                return false;
            }
            this.c = new a(i);
            m.y(legacyPreferenceCenterData, false);
            com.onetrust.otpublishers.headless.UI.UIProperty.e eVar = new com.onetrust.otpublishers.headless.UI.UIProperty.e(context);
            t tVar = new t(context);
            Intrinsics.checkNotNullParameter(context, "context");
            z zVarL = com.onetrust.otpublishers.headless.UI.UIProperty.k.l(eVar.h(), tVar.g(i), eVar.d());
            this.u = zVarL;
            this.u = b(this.d, zVarL);
            this.v = eVar.d();
            this.a = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.b = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.e = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.f = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.g = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.h = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.i = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.j = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.k = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.l = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.m = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.n = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.w = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.x = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.y = new com.onetrust.otpublishers.headless.UI.Helper.d();
            this.I = this.d.optString("BConsentText");
            l(this.u.z, this.a, "PcTextColor");
            l(this.u.A, this.b, "PcTextColor");
            q qVar = this.u.S;
            String string = this.d.getString("PcLinksTextColor");
            com.onetrust.otpublishers.headless.UI.Helper.d dVar = this.e;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = qVar.a;
            l(cVar, dVar, "PcLinksTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                string = cVar.c;
            }
            dVar.c = string;
            if (com.onetrust.otpublishers.headless.Internal.b.b(qVar.d)) {
                dVar.o = 0;
            } else {
                dVar.o = 8;
            }
            l(this.u.K, this.f, "PcTextColor");
            z zVar = this.u;
            g(zVar.T.a, zVar.I, this.g);
            z zVar2 = this.u;
            g(zVar2.U.a, zVar2.I, this.h);
            r rVar = this.u.P;
            com.onetrust.otpublishers.headless.UI.Helper.d dVar2 = this.i;
            dVar2.g = (rVar.b() == null || rVar.b().equals("")) ? null : rVar.b();
            if (!rVar.d()) {
                i2 = 8;
            }
            dVar2.o = i2;
            l(this.u.H, this.j, "PcTextColor");
            h(this.u.L, this.k);
            h(this.u.M, this.l);
            h(this.u.N, this.m);
            if (this.d.has("LegIntSettings") && !this.d.isNull("LegIntSettings")) {
                this.o = this.d.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            this.p = j.a(this.d);
            z zVar3 = this.u;
            this.q = zVar3.S.b;
            this.r = this.c.a(zVar3.a, this.d.optString("PcBackgroundColor"), "#FFFFFF", "#2F2F2F");
            a aVar = this.c;
            String str = this.u.h;
            JSONObject jSONObject = this.d;
            aVar.getClass();
            this.s = a.b(str, jSONObject);
            a aVar2 = this.c;
            JSONObject jSONObject2 = this.d;
            aVar2.getClass();
            a.b("", jSONObject2);
            this.t = this.c.a(this.u.b, "", "#E8E8E8", "#555555");
            z zVar4 = this.u;
            this.H = zVar4.i;
            i(zVar4.O, this.n, this.v);
            f(this.u.J, this.w, "PcLinksTextColor");
            f(this.u.I, this.x, "PcTextColor");
            f(this.u.A, this.y, "PcTextColor");
            c(context);
            j(this.d);
            this.K = this.u.k;
            this.L = this.d.optBoolean("IsIabEnabled");
            this.M = this.d.optString("IabType");
            this.N = this.d.optString("PCIllusText");
            return true;
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in ui property object, error message = "), 6, "PC Config");
            return true;
        }
    }

    public final void l(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, com.onetrust.otpublishers.headless.UI.Helper.d dVar, String str) {
        cVar.getClass();
        if (!String.valueOf(true).equalsIgnoreCase(cVar.d) || com.onetrust.otpublishers.headless.Internal.d.v(cVar.e)) {
            dVar.o = 8;
            return;
        }
        dVar.g = cVar.e;
        dVar.o = 0;
        String strA = this.c.a(cVar.c, this.d.optString(str), "#696969", "#FFFFFF");
        if (dVar == this.e) {
            strA = this.c.a(cVar.c, this.d.optString(str), "#3860BE", "#3860BE");
        }
        dVar.c = strA;
        a aVar = this.c;
        String strValueOf = cVar.b;
        aVar.getClass();
        if (com.onetrust.otpublishers.headless.Internal.d.v(strValueOf)) {
            strValueOf = String.valueOf(2);
        }
        dVar.p = strValueOf;
        n nVar = cVar.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            dVar.q = nVar.b;
        }
        dVar.a = nVar;
    }
}
