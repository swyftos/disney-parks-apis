package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.TextView;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.k;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.r;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    public String A;
    public b0 B;
    public b0 C;
    public b0 D;
    public b0 E;
    public b0 F;
    public String G;
    public String H;
    public boolean J;
    public String M;
    public String N;
    public String O;
    public com.onetrust.otpublishers.headless.UI.Helper.a a;
    public com.onetrust.otpublishers.headless.UI.Helper.a b;
    public a c;
    public JSONObject d;
    public com.onetrust.otpublishers.headless.UI.Helper.a e;
    public com.onetrust.otpublishers.headless.UI.Helper.a f;
    public com.onetrust.otpublishers.headless.UI.Helper.a g;
    public com.onetrust.otpublishers.headless.UI.Helper.a h;
    public com.onetrust.otpublishers.headless.UI.Helper.a i;
    public com.onetrust.otpublishers.headless.UI.Helper.a j;
    public com.onetrust.otpublishers.headless.UI.Helper.a k;
    public com.onetrust.otpublishers.headless.UI.Helper.a l;
    public com.onetrust.otpublishers.headless.UI.Helper.a m;
    public com.onetrust.otpublishers.headless.UI.Helper.a n;
    public boolean o;
    public String q;
    public String r;
    public String s;
    public String t;
    public t u;
    public r v;
    public com.onetrust.otpublishers.headless.UI.Helper.a w;
    public com.onetrust.otpublishers.headless.UI.Helper.a x;
    public com.onetrust.otpublishers.headless.UI.Helper.a y;
    public String z;
    public JSONArray p = new JSONArray();
    public String I = "";
    public boolean K = true;
    public boolean L = false;

    public t a() {
        return this.u;
    }

    public final void a(Context context) {
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.u.I) && "true".equals(this.u.I)) {
            t tVar = this.u;
            this.z = tVar.I;
            if (!com.onetrust.otpublishers.headless.Internal.b.c(tVar.J) && "true".equals(this.u.J)) {
                t tVar2 = this.u;
                this.A = tVar2.J;
                JSONObject jSONObject = this.d;
                b0 b0Var = tVar2.r;
                b0 b0Var2 = new b0();
                i iVar = b0Var.a;
                b0Var2.a = iVar;
                b0Var2.c = f.a(jSONObject, b0Var.c, "PcTextColor");
                if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
                    b0Var2.a.b = iVar.b;
                }
                if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.b)) {
                    b0Var2.b = b0Var.b;
                }
                b0Var2.e = f.a("", b0Var.e, jSONObject);
                this.C = b0Var2;
            }
            JSONObject jSONObject2 = this.d;
            b0 b0Var3 = this.u.n;
            b0 b0Var4 = new b0();
            i iVar2 = b0Var3.a;
            b0Var4.a = iVar2;
            b0Var4.c = f.a(jSONObject2, b0Var3.c, "PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar2.b)) {
                b0Var4.a.b = iVar2.b;
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var3.b)) {
                b0Var4.b = b0Var3.b;
            }
            b0Var4.e = f.a("", b0Var3.e, jSONObject2);
            this.D = b0Var4;
            JSONObject jSONObject3 = this.d;
            b0 b0Var5 = this.u.m;
            b0 b0Var6 = new b0();
            i iVar3 = b0Var5.a;
            b0Var6.a = iVar3;
            b0Var6.c = f.a(jSONObject3, b0Var5.c, "PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar3.b)) {
                b0Var6.a.b = iVar3.b;
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var5.b)) {
                b0Var6.b = b0Var5.b;
            }
            b0Var6.e = f.a("", b0Var5.e, jSONObject3);
            this.B = b0Var6;
            this.J = this.u.L;
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(this.u.K) || !"true".equals(this.u.K)) {
            return;
        }
        this.G = this.u.K;
        String string = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER").a().getString("OTT_LAST_GIVEN_CONSENT", "0");
        a((com.onetrust.otpublishers.headless.Internal.b.c(string) ? 0L : Long.parseLong(string)) != 0 ? this.u.p : this.u.q);
    }

    public void a(TextView textView, String str, String str2) {
        textView.setVisibility(("true".equals(str) || !com.onetrust.otpublishers.headless.Internal.b.c(str2)) ? 0 : 8);
    }

    public JSONArray b() {
        return this.p;
    }

    public final void b(b0 b0Var, com.onetrust.otpublishers.headless.UI.Helper.a aVar, String str) {
        if (!b0Var.a() || com.onetrust.otpublishers.headless.Internal.b.c(b0Var.e)) {
            aVar.m = 8;
            return;
        }
        aVar.g = b0Var.e;
        aVar.m = 0;
        String strA = this.c.a(b0Var.c, this.d.optString(str), "#696969", "#FFFFFF");
        if (aVar == this.e) {
            strA = this.c.a(b0Var.c, this.d.optString(str), "#3860BE", "#3860BE");
        }
        aVar.c = strA;
        aVar.n = this.c.a(b0Var.b);
        i iVar = b0Var.a;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
            aVar.o = iVar.b;
        }
        aVar.a = iVar;
    }

    public static t a(JSONObject jSONObject, t tVar) {
        b0 b0Var = tVar.k;
        if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var.e) && !com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("MainText"))) {
            b0Var.e = jSONObject.optString("MainText");
            b0Var.d = String.valueOf(true);
            tVar.k = b0Var;
        }
        b0 b0Var2 = tVar.l;
        if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var2.e) && !com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("MainInfoText"))) {
            b0Var2.e = jSONObject.optString("MainInfoText");
            b0Var2.d = String.valueOf(true);
            tVar.l = b0Var2;
        }
        l lVar = tVar.A;
        if (com.onetrust.otpublishers.headless.Internal.b.c(lVar.a()) && !com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("OptanonLogo"))) {
            lVar.b = jSONObject.optString("OptanonLogo");
            tVar.A = lVar;
        }
        k kVar = tVar.D;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("AboutText")) && com.onetrust.otpublishers.headless.Internal.b.c(kVar.a.e)) {
            kVar.a.e = jSONObject.optString("AboutText");
            kVar.a.d = String.valueOf(true);
            if (com.onetrust.otpublishers.headless.Internal.b.c(kVar.b)) {
                kVar.b = jSONObject.optString("AboutLink");
            }
            tVar.D = kVar;
        }
        tVar.v.d = String.valueOf(true);
        k kVar2 = tVar.E;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("PCenterVendorsListText")) && com.onetrust.otpublishers.headless.Internal.b.c(kVar2.a.e)) {
            kVar2.a.e = jSONObject.optString("PCenterVendorsListText");
            kVar2.a.d = String.valueOf(true);
            tVar.E = kVar2;
        }
        b0 b0Var3 = tVar.s;
        if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var3.e) && !com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("PreferenceCenterManagePreferencesText"))) {
            b0Var3.e = jSONObject.optString("PreferenceCenterManagePreferencesText");
        }
        b0Var3.d = String.valueOf(true);
        tVar.s = b0Var3;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = tVar.w;
        if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.a())) {
            cVar.g = jSONObject.optString("ConfirmText", "");
            cVar.h = com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("ConfirmText", "")) ? String.valueOf(false) : String.valueOf(true);
            tVar.w = cVar;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = tVar.x;
        if (com.onetrust.otpublishers.headless.Internal.b.c(cVar2.a())) {
            cVar2.g = jSONObject.optString("PCenterRejectAllButtonText", "");
            cVar2.h = (!jSONObject.optBoolean("PCenterShowRejectAllButton") || com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("PCenterRejectAllButtonText", ""))) ? String.valueOf(false) : String.valueOf(true);
            tVar.x = cVar2;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = tVar.y;
        if (com.onetrust.otpublishers.headless.Internal.b.c(cVar3.a())) {
            cVar3.g = jSONObject.optString("PreferenceCenterConfirmText", "");
        }
        cVar3.h = String.valueOf(true);
        tVar.y = cVar3;
        return tVar;
    }

    public boolean a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, Context context, int i) {
        try {
            JSONObject preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData();
            this.d = preferenceCenterData;
            int i2 = 0;
            if (preferenceCenterData == null) {
                return false;
            }
            this.c = new a(i);
            com.onetrust.otpublishers.headless.UI.Helper.f.b(preferenceCenterData, false);
            x xVar = new x(context);
            t tVarA = xVar.a(i);
            this.u = tVarA;
            this.u = a(this.d, tVarA);
            this.v = xVar.a.b();
            this.a = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.b = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.e = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.f = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.g = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.h = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.i = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.j = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.k = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.l = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.m = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.n = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.w = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.x = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.y = new com.onetrust.otpublishers.headless.UI.Helper.a();
            this.I = this.d.optString("BConsentText");
            b(this.u.k, this.a, "PcTextColor");
            b(this.u.l, this.b, "PcTextColor");
            k kVar = this.u.D;
            String string = this.d.getString("PcLinksTextColor");
            com.onetrust.otpublishers.headless.UI.Helper.a aVar = this.e;
            b0 b0Var = kVar.a;
            b(b0Var, aVar, "PcLinksTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.c)) {
                string = b0Var.c;
            }
            aVar.c = string;
            aVar.m = u.a(kVar.d, false) ? 0 : 8;
            b(this.u.v, this.f, "PcTextColor");
            t tVar = this.u;
            a(tVar.E.a, tVar.t, this.g, "PcTextColor");
            t tVar2 = this.u;
            a(tVar2.F.a, tVar2.t, this.h, "PcTextColor");
            l lVar = this.u.A;
            com.onetrust.otpublishers.headless.UI.Helper.a aVar2 = this.i;
            aVar2.g = (lVar.a() == null || lVar.a().equals("")) ? null : lVar.a();
            if (!lVar.b()) {
                i2 = 8;
            }
            aVar2.m = i2;
            b(this.u.s, this.j, "PcTextColor");
            a(this.u.w, this.k);
            a(this.u.x, this.l);
            a(this.u.y, this.m);
            if (this.d.has("LegIntSettings") && !this.d.isNull("LegIntSettings")) {
                this.o = this.d.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            this.p = u.a(this.d);
            t tVar3 = this.u;
            this.q = tVar3.D.b;
            this.r = this.c.a(tVar3.a, this.d.optString("PcBackgroundColor"), "#FFFFFF", "#2F2F2F");
            this.s = this.c.a(this.u.g, "PcTextColor", this.d);
            this.c.a("", "PcTextColor", this.d);
            this.t = this.c.a(this.u.b, "", "#E8E8E8", "#555555");
            t tVar4 = this.u;
            this.H = tVar4.h;
            a(tVar4.z, this.n, this.v);
            a(this.u.u, this.w, "PcLinksTextColor");
            a(this.u.t, this.x, "PcTextColor");
            a(this.u.l, this.y, "PcTextColor");
            a(context);
            a(this.d);
            this.K = this.u.j;
            this.L = this.d.optBoolean("IsIabEnabled");
            this.M = this.d.optString("IabType");
            this.N = this.d.optString("PCIllusText");
            this.O = this.d.optString("PCVendorsCountText");
            return true;
        } catch (JSONException e) {
            OTLogger.a(6, "PC Config", "Error in ui property object, error message = " + e.getMessage());
            return true;
        }
    }

    public final void a(com.onetrust.otpublishers.headless.UI.UIProperty.d dVar, com.onetrust.otpublishers.headless.UI.Helper.a aVar, r rVar) {
        String strOptString;
        if (!u.a(dVar.d, false)) {
            aVar.m = 8;
            aVar.q = 8;
            aVar.r = 8;
            return;
        }
        if (u.a(dVar.c, false) && !com.onetrust.otpublishers.headless.Internal.b.c(dVar.f.a())) {
            if (u.a(dVar.f.h, false)) {
                aVar.r = 0;
                aVar.q = 8;
                aVar.m = 8;
                String str = dVar.a;
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = dVar.f;
                i iVar = cVar.a;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
                    aVar.o = iVar.b;
                }
                aVar.a = iVar;
                String strB = cVar.b();
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strB)) {
                    str = strB;
                }
                aVar.c = this.c.a(str, this.d.optString("PcTextColor"), "#696969", "#FFFFFF");
                aVar.b = cVar.b;
                aVar.p = cVar;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.d)) {
                    aVar.d = cVar.d;
                }
            } else {
                String strA = this.c.a(dVar.a, "PcTextColor", this.d);
                if (rVar != null && !com.onetrust.otpublishers.headless.Internal.b.c(rVar.b)) {
                    strA = rVar.b;
                }
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strA)) {
                    aVar.c = strA;
                }
                aVar.q = 0;
                aVar.r = 8;
                aVar.m = 8;
            }
            strOptString = dVar.f.a();
        } else {
            String strA2 = this.c.a(dVar.e, this.d.optString("PcTextColor"), "#FFFFFF", "#696969");
            aVar.m = 0;
            aVar.q = 8;
            aVar.r = 8;
            aVar.c = strA2;
            strOptString = this.d.optString("CloseText");
        }
        aVar.g = strOptString;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    @SuppressLint({"WrongConstant"})
    public void a(TextView textView, b0 b0Var, com.onetrust.otpublishers.headless.UI.Helper.a aVar, OTConfiguration oTConfiguration) {
        String str;
        i iVar;
        String str2;
        int style;
        Typeface typefaceCreate;
        Typeface typeface;
        Typeface otTypeFaceMap;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(aVar.b())) {
            textView.setTextColor(Color.parseColor(aVar.b()));
        } else if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.c)) {
            textView.setTextColor(Color.parseColor(b0Var.c));
        }
        textView.setTextAlignment(aVar.n);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(aVar.o)) {
            str = aVar.o;
        } else {
            if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.a.b)) {
                str = b0Var.a.b;
            }
            iVar = aVar.a;
            str2 = iVar.d;
            if (com.onetrust.otpublishers.headless.Internal.b.c(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
                textView.setTypeface(otTypeFaceMap);
                return;
            }
            style = iVar.c;
            if (style == -1 && (typeface = textView.getTypeface()) != null) {
                style = typeface.getStyle();
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(iVar.a)) {
                typefaceCreate = Typeface.create(textView.getTypeface(), style);
            } else {
                typefaceCreate = Typeface.create(iVar.a, style);
            }
            textView.setTypeface(typefaceCreate);
        }
        textView.setTextSize(Float.parseFloat(str));
        iVar = aVar.a;
        str2 = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
        }
        style = iVar.c;
        if (style == -1) {
            style = typeface.getStyle();
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(iVar.a)) {
            typefaceCreate = Typeface.create(iVar.a, style);
        } else {
            typefaceCreate = Typeface.create(textView.getTypeface(), style);
        }
        textView.setTypeface(typefaceCreate);
    }

    public void a(TextView textView, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        t tVar = this.u;
        if (tVar != null && tVar.i) {
            textView.setVisibility(0);
            b0 b0Var = this.u.l;
            textView.setTextColor(Color.parseColor(b0Var.c));
            String str = b0Var.a.b;
            if (str != null) {
                textView.setTextSize(Float.parseFloat(str));
            }
            i iVar = b0Var.a;
            String str2 = iVar.d;
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
                textView.setTypeface(otTypeFaceMap);
                return;
            }
            int style = iVar.c;
            if (style == -1 && (typeface = textView.getTypeface()) != null) {
                style = typeface.getStyle();
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(iVar.a)) {
                textView.setTypeface(Typeface.create(textView.getTypeface(), style));
                return;
            } else {
                textView.setTypeface(Typeface.create(iVar.a, style));
                return;
            }
        }
        textView.setVisibility(8);
    }

    public final void a(b0 b0Var, com.onetrust.otpublishers.headless.UI.Helper.a aVar, String str) {
        if (aVar == this.w) {
            String strOptString = com.onetrust.otpublishers.headless.Internal.b.c(b0Var.e) ? this.d.optString("AlwaysActiveText", "") : b0Var.e;
            aVar.c = this.c.a(b0Var.c, this.d.optString(str), "#3860BE", "#3860BE");
            aVar.g = strOptString;
        } else {
            aVar.c = this.c.a(b0Var.c, this.d.optString(str), "#696969", "#FFFFFF");
            aVar.m = 0;
        }
        aVar.n = (aVar == this.w && com.onetrust.otpublishers.headless.Internal.b.c(b0Var.b)) ? 6 : this.c.a(b0Var.b);
        i iVar = b0Var.a;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
            aVar.o = iVar.b;
        }
        aVar.a = iVar;
    }

    public final void a(JSONObject jSONObject) {
        this.u.z.b = jSONObject.optString("CloseText");
        this.u.A.c = jSONObject.optString("PCLogoScreenReader");
        this.u.G.a = jSONObject.optString("PCDSIDCopyAriaLabel");
        this.u.D.e = jSONObject.optString("PCPrivacyLinkActionAriaLabel");
    }

    public final void a(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, com.onetrust.otpublishers.headless.UI.Helper.a aVar) {
        i iVar = cVar.a;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
            aVar.o = iVar.b;
        }
        aVar.a = iVar;
        String strA = this.c.a(cVar.b(), this.d.optString("PcButtonTextColor"), "#FFFFFF", "#FFFFFF");
        String strA2 = this.c.a(cVar.b, this.d.optString("PcButtonColor"), "#6CC04A", "#80BE5A");
        if (aVar == this.m) {
            strA = this.c.a(cVar.b(), this.d.optString("PcButtonTextColor"), "#FFFFFF", "#80BE5A");
            strA2 = this.c.a(cVar.b, this.d.optString("PcButtonColor"), "#6CC04A", "#FFFFFF");
        }
        aVar.c = strA;
        aVar.b = strA2;
        aVar.p = cVar;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.d)) {
            aVar.d = cVar.d;
        }
        aVar.g = cVar.a();
        if (aVar == this.m) {
            aVar.m = 0;
        } else {
            aVar.m = cVar.h.equals(String.valueOf(true)) ? 0 : 8;
        }
    }

    public final void a(b0 b0Var, b0 b0Var2, com.onetrust.otpublishers.headless.UI.Helper.a aVar, String str) {
        if (aVar == this.g && !this.d.optBoolean("IsIabEnabled") && "".equals(this.d.optString("IabType"))) {
            aVar.m = 8;
        }
        if (aVar == this.h) {
            aVar.m = b0Var.f;
        }
        aVar.g = b0Var.e;
        aVar.c = this.c.a(b0Var2.c, this.d.optString(str), "#696969", "#FFFFFF");
        aVar.n = this.c.a(b0Var2.b);
        i iVar = b0Var2.a;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
            aVar.o = iVar.b;
        }
        aVar.a = iVar;
    }

    public final void a(b0 b0Var) {
        JSONObject jSONObject = this.d;
        b0 b0Var2 = new b0();
        i iVar = b0Var.a;
        b0Var2.a = iVar;
        b0Var2.c = f.a(jSONObject, b0Var.c, "PcTextColor");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
            b0Var2.a.b = iVar.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.b)) {
            b0Var2.b = b0Var.b;
        }
        b0Var2.e = f.a("", b0Var.e, jSONObject);
        this.E = b0Var2;
        JSONObject jSONObject2 = this.d;
        b0 b0Var3 = this.u.o;
        b0 b0Var4 = new b0();
        i iVar2 = b0Var3.a;
        b0Var4.a = iVar2;
        b0Var4.c = f.a(jSONObject2, b0Var3.c, "PcTextColor");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar2.b)) {
            b0Var4.a.b = iVar2.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var3.b)) {
            b0Var4.b = b0Var3.b;
        }
        b0Var4.e = f.a("", b0Var3.e, jSONObject2);
        this.F = b0Var4;
    }
}
