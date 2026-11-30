package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.UIProperty.a0;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.h;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class f {
    public JSONObject a;
    public z b;
    public u c;
    public b0 d;
    public b0 e;
    public a0 f;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public Context q;
    public String r = "";

    public static String a(String str, String str2, JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str2) || str2 == null) {
            return !com.onetrust.otpublishers.headless.Internal.b.c(str) ? jSONObject.optString(str) : "";
        }
        return str2;
    }

    public com.onetrust.otpublishers.headless.UI.UIProperty.c a(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        i iVar = cVar.a;
        cVar2.a = iVar;
        cVar2.g = a(str, cVar.a(), this.a);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
            cVar2.a.b = iVar.b;
        }
        cVar2.c = a(this.a, cVar.b(), "PcButtonTextColor");
        cVar2.b = a(this.a, cVar.b, "PcButtonColor");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.d)) {
            cVar2.d = cVar.d;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.f)) {
            cVar2.f = cVar.f;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.e)) {
            cVar2.e = cVar.e;
        }
        return cVar2;
    }

    public a0 a(a0 a0Var, String str) {
        a0 a0Var2 = new a0();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(a0Var.b)) {
            a0Var2.b = a0Var.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(a0Var.i)) {
            a0Var2.i = a0Var.i;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(a0Var.c)) {
            a0Var2.c = a0Var.c;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(a0Var.d)) {
            a0Var2.d = a0Var.d;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(a0Var.f)) {
            a0Var2.f = a0Var.f;
        }
        a0Var2.g = com.onetrust.otpublishers.headless.Internal.b.c(a0Var.g) ? "0" : a0Var.g;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(a0Var.e)) {
            str = a0Var.e;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            a0Var2.e = str;
        }
        a0Var2.a = com.onetrust.otpublishers.headless.Internal.b.c(a0Var.a) ? "#2D6B6767" : a0Var.a;
        a0Var2.h = com.onetrust.otpublishers.headless.Internal.b.c(a0Var.h) ? "20" : a0Var.h;
        return a0Var2;
    }

    public static String a(JSONObject jSONObject, String str, String str2) {
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str) && str != null) {
            return str;
        }
        try {
            return jSONObject.getString(str2);
        } catch (JSONException e) {
            OTLogger.a(6, "VLDataConfig", "error while applying header text color" + e.getMessage());
            return "";
        }
    }

    public b0 a(JSONObject jSONObject, b0 b0Var, String str, boolean z) {
        b0 b0Var2 = new b0();
        i iVar = b0Var.a;
        b0Var2.a = iVar;
        b0Var2.c = a(jSONObject, b0Var.c, "PcTextColor");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
            b0Var2.a.b = iVar.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.b)) {
            b0Var2.b = b0Var.b;
        }
        if (!z) {
            b0Var2.e = a(str, b0Var.e, jSONObject);
        }
        return b0Var2;
    }

    public final void a() {
        h hVar = this.b.t;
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
            this.b.n.i = this.a.optString("PCenterVendorListSearch");
        }
    }
}
