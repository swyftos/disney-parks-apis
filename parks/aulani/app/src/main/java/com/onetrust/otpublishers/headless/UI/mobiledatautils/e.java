package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.TextView;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.onetrust.otpublishers.headless.UI.UIProperty.E;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.s;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class e {
    public String A;
    public C B;
    public C C;
    public C D;
    public C E;
    public C F;
    public String G;
    public String H;
    public boolean J;
    public String M;
    public String N;
    public com.onetrust.otpublishers.headless.UI.Helper.c a;
    public com.onetrust.otpublishers.headless.UI.Helper.c b;
    public a c;
    public JSONObject d;
    public com.onetrust.otpublishers.headless.UI.Helper.c e;
    public com.onetrust.otpublishers.headless.UI.Helper.c f;
    public com.onetrust.otpublishers.headless.UI.Helper.c g;
    public com.onetrust.otpublishers.headless.UI.Helper.c h;
    public com.onetrust.otpublishers.headless.UI.Helper.c i;
    public com.onetrust.otpublishers.headless.UI.Helper.c j;
    public com.onetrust.otpublishers.headless.UI.Helper.c k;
    public com.onetrust.otpublishers.headless.UI.Helper.c l;
    public com.onetrust.otpublishers.headless.UI.Helper.c m;
    public com.onetrust.otpublishers.headless.UI.Helper.c n;
    public boolean o;
    public String q;
    public String r;
    public String s;
    public String t;
    public u u;
    public s v;
    public com.onetrust.otpublishers.headless.UI.Helper.c w;
    public com.onetrust.otpublishers.headless.UI.Helper.c x;
    public com.onetrust.otpublishers.headless.UI.Helper.c y;
    public String z;
    public JSONArray p = new JSONArray();
    public String I = "";
    public boolean K = true;
    public boolean L = false;

    public final void a(C0202c c0202c, com.onetrust.otpublishers.headless.UI.Helper.c cVar) {
        i iVar = c0202c.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            cVar.q = iVar.b;
        }
        cVar.a = iVar;
        String strA = this.c.a(c0202c.e(), this.d.optString("PcButtonTextColor"), "#FFFFFF", "#FFFFFF");
        String strA2 = this.c.a(c0202c.b, this.d.optString("PcButtonColor"), "#6CC04A", "#80BE5A");
        if (cVar == this.m) {
            strA = this.c.a(c0202c.e(), this.d.optString("PcButtonTextColor"), "#FFFFFF", "#80BE5A");
            strA2 = this.c.a(c0202c.b, this.d.optString("PcButtonColor"), "#6CC04A", "#FFFFFF");
        }
        cVar.c = strA;
        cVar.b = strA2;
        cVar.r = c0202c;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
            cVar.d = c0202c.d;
        }
        cVar.g = c0202c.d();
        if (cVar == this.m) {
            cVar.o = 0;
        } else {
            cVar.o = c0202c.h.equals(String.valueOf(true)) ? 0 : 8;
        }
    }

    public final void b(C c, com.onetrust.otpublishers.headless.UI.Helper.c cVar, String str) {
        c.getClass();
        if (!String.valueOf(true).equalsIgnoreCase(c.d) || com.onetrust.otpublishers.headless.Internal.d.d(c.e)) {
            cVar.o = 8;
            return;
        }
        cVar.g = c.e;
        cVar.o = 0;
        String strA = this.c.a(c.c, this.d.optString(str), "#696969", "#FFFFFF");
        if (cVar == this.e) {
            strA = this.c.a(c.c, this.d.optString(str), "#3860BE", "#3860BE");
        }
        cVar.c = strA;
        a aVar = this.c;
        String strValueOf = c.b;
        aVar.getClass();
        if (com.onetrust.otpublishers.headless.Internal.d.d(strValueOf)) {
            strValueOf = String.valueOf(2);
        }
        cVar.p = strValueOf;
        i iVar = c.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            cVar.q = iVar.b;
        }
        cVar.a = iVar;
    }

    public final void a(C0203d c0203d, com.onetrust.otpublishers.headless.UI.Helper.c cVar, s sVar) {
        if (!com.onetrust.otpublishers.headless.Internal.b.b(c0203d.d)) {
            cVar.o = 8;
            cVar.s = 8;
            cVar.t = 8;
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.b.b(c0203d.c) && !com.onetrust.otpublishers.headless.Internal.d.d(c0203d.i.d())) {
            if (com.onetrust.otpublishers.headless.Internal.b.b(c0203d.i.h)) {
                cVar.t = 0;
                cVar.s = 8;
                cVar.o = 8;
                String str = c0203d.a;
                C0202c c0202c = c0203d.i;
                i iVar = c0202c.a;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
                    cVar.q = iVar.b;
                }
                cVar.a = iVar;
                String strE = c0202c.e();
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strE)) {
                    str = strE;
                }
                cVar.c = this.c.a(str, this.d.optString("PcTextColor"), "#696969", "#FFFFFF");
                cVar.b = c0202c.b;
                cVar.r = c0202c;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
                    cVar.d = c0202c.d;
                }
            } else {
                a aVar = this.c;
                String str2 = c0203d.a;
                JSONObject jSONObject = this.d;
                aVar.getClass();
                String strA = a.a(str2, jSONObject);
                if (sVar != null && !com.onetrust.otpublishers.headless.Internal.d.d(sVar.b)) {
                    strA = sVar.b;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                    cVar.c = strA;
                }
                cVar.s = 0;
                cVar.t = 8;
                cVar.o = 8;
            }
            cVar.g = c0203d.i.d();
            return;
        }
        String strA2 = this.c.a(c0203d.e, this.d.optString("PcTextColor"), "#FFFFFF", "#696969");
        cVar.o = 0;
        cVar.s = 8;
        cVar.t = 8;
        cVar.c = strA2;
        cVar.g = this.d.optString("CloseText");
    }

    public static u a(JSONObject jSONObject, u uVar) {
        String strValueOf;
        String strValueOf2;
        C c = uVar.z;
        if (com.onetrust.otpublishers.headless.Internal.d.d(c.e) && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("MainText"))) {
            c.e = jSONObject.optString("MainText");
            c.d = String.valueOf(true);
            uVar.z = c;
        }
        C c2 = uVar.A;
        if (com.onetrust.otpublishers.headless.Internal.d.d(c2.e) && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("MainInfoText"))) {
            c2.e = jSONObject.optString("MainInfoText");
            c2.d = String.valueOf(true);
            uVar.A = c2;
        }
        m mVar = uVar.P;
        if (com.onetrust.otpublishers.headless.Internal.d.d(mVar.b()) && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("OptanonLogo"))) {
            mVar.b = jSONObject.optString("OptanonLogo");
            uVar.P = mVar;
        }
        l lVar = uVar.S;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("AboutText")) && com.onetrust.otpublishers.headless.Internal.d.d(lVar.a.e)) {
            lVar.a.e = jSONObject.optString("AboutText");
            lVar.a.d = String.valueOf(true);
            if (com.onetrust.otpublishers.headless.Internal.d.d(lVar.b)) {
                lVar.b = jSONObject.optString("AboutLink");
            }
            uVar.S = lVar;
        }
        uVar.K.d = String.valueOf(true);
        l lVar2 = uVar.T;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("PCenterVendorsListText")) && com.onetrust.otpublishers.headless.Internal.d.d(lVar2.a.e)) {
            lVar2.a.e = jSONObject.optString("PCenterVendorsListText");
            lVar2.a.d = String.valueOf(true);
            uVar.T = lVar2;
        }
        C c3 = uVar.H;
        if (com.onetrust.otpublishers.headless.Internal.d.d(c3.e) && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("PreferenceCenterManagePreferencesText"))) {
            c3.e = jSONObject.optString("PreferenceCenterManagePreferencesText");
        }
        c3.d = String.valueOf(true);
        uVar.H = c3;
        C0202c c0202c = uVar.L;
        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d())) {
            c0202c.g = jSONObject.optString("ConfirmText", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("ConfirmText", ""))) {
                strValueOf2 = String.valueOf(false);
            } else {
                strValueOf2 = String.valueOf(true);
            }
            c0202c.h = strValueOf2;
            uVar.L = c0202c;
        }
        C0202c c0202c2 = uVar.M;
        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c2.d())) {
            c0202c2.g = jSONObject.optString("PCenterRejectAllButtonText", "");
            if (jSONObject.optBoolean("PCenterShowRejectAllButton") && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("PCenterRejectAllButtonText", ""))) {
                strValueOf = String.valueOf(true);
            } else {
                strValueOf = String.valueOf(false);
            }
            c0202c2.h = strValueOf;
            uVar.M = c0202c2;
        }
        C0202c c0202c3 = uVar.N;
        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c3.d())) {
            c0202c3.g = jSONObject.optString("PreferenceCenterConfirmText", "");
        }
        c0202c3.h = String.valueOf(true);
        uVar.N = c0202c3;
        return uVar;
    }

    public final boolean a(int i, Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        try {
            JSONObject legacyPreferenceCenterData = oTPublishersHeadlessSDK.getLegacyPreferenceCenterData();
            this.d = legacyPreferenceCenterData;
            int i2 = 0;
            if (legacyPreferenceCenterData == null) {
                return false;
            }
            this.c = new a(i);
            n.a(legacyPreferenceCenterData, false);
            E e = new E(context);
            o oVar = new o(context);
            Intrinsics.checkNotNullParameter(context, "context");
            u uVarA = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e.d(), oVar.a(i), e.b());
            this.u = uVarA;
            this.u = a(this.d, uVarA);
            this.v = e.b();
            this.a = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.b = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.e = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.f = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.g = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.h = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.i = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.j = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.k = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.l = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.m = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.n = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.w = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.x = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.y = new com.onetrust.otpublishers.headless.UI.Helper.c();
            this.I = this.d.optString("BConsentText");
            b(this.u.z, this.a, "PcTextColor");
            b(this.u.A, this.b, "PcTextColor");
            l lVar = this.u.S;
            String string = this.d.getString("PcLinksTextColor");
            com.onetrust.otpublishers.headless.UI.Helper.c cVar = this.e;
            C c = lVar.a;
            b(c, cVar, "PcLinksTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                string = c.c;
            }
            cVar.c = string;
            if (com.onetrust.otpublishers.headless.Internal.b.b(lVar.d)) {
                cVar.o = 0;
            } else {
                cVar.o = 8;
            }
            b(this.u.K, this.f, "PcTextColor");
            u uVar = this.u;
            a(uVar.T.a, uVar.I, this.g);
            u uVar2 = this.u;
            a(uVar2.U.a, uVar2.I, this.h);
            m mVar = this.u.P;
            com.onetrust.otpublishers.headless.UI.Helper.c cVar2 = this.i;
            cVar2.g = (mVar.b() == null || mVar.b().equals("")) ? null : mVar.b();
            if (!mVar.d()) {
                i2 = 8;
            }
            cVar2.o = i2;
            b(this.u.H, this.j, "PcTextColor");
            a(this.u.L, this.k);
            a(this.u.M, this.l);
            a(this.u.N, this.m);
            if (this.d.has("LegIntSettings") && !this.d.isNull("LegIntSettings")) {
                this.o = this.d.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            this.p = I.a(this.d);
            u uVar3 = this.u;
            this.q = uVar3.S.b;
            this.r = this.c.a(uVar3.a, this.d.optString("PcBackgroundColor"), "#FFFFFF", "#2F2F2F");
            a aVar = this.c;
            String str = this.u.h;
            JSONObject jSONObject = this.d;
            aVar.getClass();
            this.s = a.a(str, jSONObject);
            a aVar2 = this.c;
            JSONObject jSONObject2 = this.d;
            aVar2.getClass();
            a.a("", jSONObject2);
            this.t = this.c.a(this.u.b, "", "#E8E8E8", "#555555");
            u uVar4 = this.u;
            this.H = uVar4.i;
            a(uVar4.O, this.n, this.v);
            a(this.u.J, this.w, "PcLinksTextColor");
            a(this.u.I, this.x, "PcTextColor");
            a(this.u.A, this.y, "PcTextColor");
            a(context);
            a(this.d);
            this.K = this.u.k;
            this.L = this.d.optBoolean("IsIabEnabled");
            this.M = this.d.optString("IabType");
            this.N = this.d.optString("PCIllusText");
            return true;
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("Error in ui property object, error message = "), 6, "PC Config");
            return true;
        }
    }

    public final void a(JSONObject jSONObject) {
        this.u.O.b = jSONObject.optString("CloseText");
        this.u.P.c = jSONObject.optString("PCLogoScreenReader");
        this.u.V.b = jSONObject.optString("PCDSIDCopyAriaLabel");
        this.u.S.e = jSONObject.optString("PCPrivacyLinkActionAriaLabel");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:41:0x0138  */
    /* JADX WARN: Code duplicated, block: B:43:0x013c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0143  */
    /* JADX WARN: Code duplicated, block: B:47:0x0156  */
    public final void a(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.u.X) && "true".equals(this.u.X)) {
            u uVar = this.u;
            this.z = uVar.X;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(uVar.Y) && "true".equals(this.u.Y)) {
                u uVar2 = this.u;
                this.A = uVar2.Y;
                this.C = h.a(this.d, uVar2.G, "", false);
            }
            this.D = h.a(this.d, this.u.C, "", false);
            this.B = h.a(this.d, this.u.B, "", false);
            this.J = this.u.a0;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.u.Z) || !"true".equals(this.u.Z)) {
            return;
        }
        this.G = this.u.Z;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (z2) {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z = false;
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (z3) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        if ((com.onetrust.otpublishers.headless.Internal.d.d(string3) ? 0L : Long.parseLong(string3)) != 0) {
            this.E = h.a(this.d, this.u.E, "", false);
            this.F = h.a(this.d, this.u.D, "", false);
        } else {
            this.E = h.a(this.d, this.u.F, "", false);
            this.F = h.a(this.d, this.u.D, "", false);
        }
    }

    public final void a(C c, com.onetrust.otpublishers.headless.UI.Helper.c cVar, String str) {
        String strValueOf;
        String strOptString;
        if (cVar == this.w) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(c.e)) {
                strOptString = this.d.optString("AlwaysActiveText", "");
            } else {
                strOptString = c.e;
            }
            cVar.c = this.c.a(c.c, this.d.optString(str), "#3860BE", "#3860BE");
            cVar.g = strOptString;
        } else {
            cVar.c = this.c.a(c.c, this.d.optString(str), "#696969", "#FFFFFF");
            cVar.o = 0;
        }
        if (cVar == this.w && com.onetrust.otpublishers.headless.Internal.d.d(c.b)) {
            strValueOf = "6";
        } else {
            a aVar = this.c;
            String str2 = c.b;
            aVar.getClass();
            strValueOf = !com.onetrust.otpublishers.headless.Internal.d.d(str2) ? str2 : String.valueOf(2);
        }
        cVar.p = strValueOf;
        i iVar = c.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            cVar.q = iVar.b;
        }
        cVar.a = iVar;
    }

    public final void a(C c, C c2, com.onetrust.otpublishers.headless.UI.Helper.c cVar) {
        if (cVar == this.g && !this.d.optBoolean("IsIabEnabled") && "".equals(this.d.optString("IabType"))) {
            cVar.o = 8;
        }
        if (cVar == this.h) {
            cVar.o = c.f;
        }
        cVar.g = c.e;
        cVar.c = this.c.a(c2.c, this.d.optString("PcTextColor"), "#696969", "#FFFFFF");
        a aVar = this.c;
        String strValueOf = c2.b;
        aVar.getClass();
        if (com.onetrust.otpublishers.headless.Internal.d.d(strValueOf)) {
            strValueOf = String.valueOf(2);
        }
        cVar.p = strValueOf;
        i iVar = c2.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            cVar.q = iVar.b;
        }
        cVar.a = iVar;
    }

    public final u a() {
        return this.u;
    }

    public static void a(TextView textView, C c, com.onetrust.otpublishers.headless.UI.Helper.c cVar, OTConfiguration oTConfiguration) {
        Typeface otTypeFaceMap;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar.e())) {
            textView.setTextColor(Color.parseColor(cVar.e()));
        } else if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
            textView.setTextColor(Color.parseColor(c.c));
        }
        n.a(textView, cVar.p);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar.q)) {
            textView.setTextSize(Float.parseFloat(cVar.q));
        } else if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
            textView.setTextSize(Float.parseFloat(c.a.b));
        }
        i iVar = cVar.a;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
        }
    }

    public final void a(TextView textView, OTConfiguration oTConfiguration) {
        Typeface otTypeFaceMap;
        u uVar = this.u;
        if (uVar != null && uVar.j) {
            textView.setVisibility(0);
            C c = this.u.A;
            textView.setTextColor(Color.parseColor(c.c));
            String str = c.a.b;
            if (str != null) {
                textView.setTextSize(Float.parseFloat(str));
            }
            i iVar = c.a;
            String str2 = iVar.d;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
                textView.setTypeface(otTypeFaceMap);
            } else {
                int iA = i.a(textView, iVar.c);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                    textView.setTypeface(Typeface.create(iVar.a, iA));
                } else {
                    com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                }
            }
            if (I.b(textView.getContext())) {
                textView.setTextAlignment(6);
                return;
            } else {
                textView.setTextAlignment(4);
                return;
            }
        }
        textView.setVisibility(8);
    }
}
