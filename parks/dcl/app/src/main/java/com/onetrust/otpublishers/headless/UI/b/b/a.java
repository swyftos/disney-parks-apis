package com.onetrust.otpublishers.headless.UI.b.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.Html;
import android.text.SpannableStringBuilder;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.k;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.q;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static a h;
    public JSONObject a;
    public boolean c;
    public com.onetrust.otpublishers.headless.UI.Helper.a e;
    public q f;
    public String b = "";
    public String d = "";
    public com.onetrust.otpublishers.headless.UI.UIProperty.c g = new com.onetrust.otpublishers.headless.UI.UIProperty.c();

    public static synchronized a b() {
        try {
            if (h == null) {
                h = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return h;
    }

    public final void a(com.onetrust.otpublishers.headless.UI.UIProperty.d dVar) {
        com.onetrust.otpublishers.headless.UI.Helper.a aVar;
        this.e = new com.onetrust.otpublishers.headless.UI.Helper.a();
        int i = 0;
        if (!u.a(dVar.d, false)) {
            com.onetrust.otpublishers.headless.UI.Helper.a aVar2 = this.e;
            aVar2.m = 8;
            aVar2.q = 8;
            return;
        }
        if (!u.a(dVar.c, false) || com.onetrust.otpublishers.headless.Internal.b.c(dVar.f.a())) {
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
            cVar.i = b.a().e;
            cVar.j = b.a().f;
            aVar = this.e;
            aVar.p = cVar;
            aVar.m = 0;
            i = 8;
        } else {
            this.e.g = dVar.f.a();
            String strOptString = dVar.a;
            JSONObject jSONObject = this.a;
            if (strOptString == null || com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                strOptString = jSONObject != null ? jSONObject.optString("BannerLinksTextColor") : "#E8E8E8";
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                this.e.c = strOptString;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = dVar.f;
            cVar2.i = b.a().e;
            cVar2.j = b.a().f;
            cVar2.c = strOptString;
            aVar = this.e;
            aVar.p = cVar2;
            aVar.m = 8;
        }
        aVar.q = i;
    }

    public String a() {
        String str = this.f.a;
        return str != null ? str : "#FFFFFF";
    }

    public void a(Context context) {
        String strReplace;
        boolean z;
        f fVar;
        try {
            JSONObject jSONObject = this.a;
            String str = "";
            if (jSONObject == null) {
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                Boolean bool = Boolean.FALSE;
                if (u.a(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    fVar = null;
                }
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.c(sharedPreferences4, context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context).c(sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "")), 0));
                }
                if (z) {
                    sharedPreferences = fVar;
                }
                String string = sharedPreferences.getString("OTT_BANNER_DATA", null);
                jSONObject = !com.onetrust.otpublishers.headless.Internal.b.c(string) ? new JSONObject(string) : null;
            }
            this.a = jSONObject;
            String strOptString = jSONObject.optString("BackgroundColor");
            this.b = this.a.optString("TextColor");
            String strOptString2 = this.a.optString("BannerTitle");
            String strOptString3 = this.a.optString("AlertNoticeText");
            String strOptString4 = this.a.optString("AlertAllowCookiesText");
            String strOptString5 = this.a.optString("BannerRejectAllButtonText");
            String strOptString6 = this.a.optString("AlertMoreInfoText");
            String strOptString7 = this.a.optString("ButtonColor");
            String strOptString8 = this.a.optString("ButtonColor");
            String strOptString9 = this.a.optString("BannerMPButtonColor");
            String strOptString10 = this.a.optString("ButtonTextColor");
            String strOptString11 = this.a.optString("BannerMPButtonTextColor");
            this.c = this.a.optBoolean("IsIabEnabled");
            String strOptString12 = this.a.optString("BannerDPDTitle");
            String strOptString13 = this.a.optString("BannerDPDDescription");
            if (strOptString13.isEmpty()) {
                strOptString6 = strOptString6;
                strOptString9 = strOptString9;
            } else {
                if (Pattern.compile(".*\\<[^>]+>.*", 32).matcher(strOptString13).matches()) {
                    String strReplace2 = strOptString13.replace("\\/", "/");
                    if (strReplace2.startsWith("[") || strReplace2.endsWith("]")) {
                        strReplace2 = strReplace2.replace("[", "").replace("]", "").replace("\"", "").replace("\\", "");
                    }
                    strReplace = new SpannableStringBuilder(Html.fromHtml(strReplace2, null, new com.onetrust.otpublishers.headless.UI.Helper.f.a())).toString();
                } else {
                    strReplace = strOptString13.replace("[", "").replace("]", "").replace("\"", "").replace("\\", "");
                }
                str = strReplace;
            }
            String strOptString14 = this.a.optString("OptanonLogo");
            String strOptString15 = this.a.optString("BannerAdditionalDescription");
            this.d = this.a.optString("BannerAdditionalDescPlacement");
            q qVarB = new n(context).b();
            this.f = qVarB;
            if (qVarB != null) {
                a(qVarB.h);
                a(this.f.i, strOptString4, strOptString7, strOptString10);
                a(this.f.j, strOptString5, strOptString8, strOptString10);
                a(this.f.k, strOptString6, strOptString9, strOptString11);
                b bVarA = b.a();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = bVarA.v;
                String strB = cVar.b();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.f.k;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strB)) {
                    cVar2.c = strB;
                    if (bVarA.s) {
                        cVar2.d = strB;
                    }
                }
                String str2 = cVar.b;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
                    cVar2.b = str2;
                }
                a(this.a);
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.f.a)) {
                    this.f.a = strOptString;
                }
                a(this.f.c, strOptString2);
                a(this.f.e, strOptString3);
                b0 b0Var = this.f.d;
                a(b0Var, strOptString12);
                String str3 = b0Var.e;
                b0Var.f = (str3 == null || com.onetrust.otpublishers.headless.Internal.b.c(str3) || !this.c) ? 8 : 0;
                b0 b0Var2 = this.f.f;
                a(b0Var2, str);
                String str4 = b0Var2.e;
                b0Var2.f = (str4 == null || com.onetrust.otpublishers.headless.Internal.b.c(str4) || !this.c) ? 8 : 0;
                a(this.f.g, strOptString15);
                l lVar = this.f.n;
                if (com.onetrust.otpublishers.headless.Internal.b.c(lVar.a())) {
                    lVar.b = strOptString14;
                }
                k kVar = this.f.l;
                if (com.onetrust.otpublishers.headless.Internal.b.c(kVar.a.e)) {
                    kVar.a.e = this.a.optString("BannerLinkText");
                }
            }
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "Error while parsing Banner data, error: " + e.getMessage());
        }
    }

    public static void a(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str, b bVar) {
        String str2;
        if (bVar.s) {
            cVar.d = str;
            str2 = bVar.f;
        } else {
            str2 = "";
            cVar.d = "";
        }
        cVar.k = str2;
    }

    public static void a(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str, String str2, String str3) {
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
        a(cVar, str3, bVarA);
        cVar.a((!u.a(cVar.h, false) || com.onetrust.otpublishers.headless.Internal.b.c(cVar.a())) ? 8 : 0);
        cVar.i = bVarA.e;
        cVar.j = bVarA.f;
    }

    public final void a(b0 b0Var, String str) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var.c)) {
            b0Var.c = this.b;
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var.e)) {
            b0Var.e = str;
        }
        b0Var.f = com.onetrust.otpublishers.headless.Internal.b.c(b0Var.e) ? 8 : 0;
    }

    public final void a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("BannerIABPartnersLink");
        k kVar = this.f.m;
        b0 b0Var = kVar.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var.e)) {
            b0Var.e = strOptString;
        }
        cVar.g = b0Var.e;
        int i = (u.a(kVar.d, false) && this.c) ? 0 : 8;
        kVar.c = i;
        cVar.l = i;
        b bVarA = b.a();
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = bVarA.u;
        String strB = cVar2.b();
        if (com.onetrust.otpublishers.headless.Internal.b.c(strB)) {
            strB = b0Var.c;
            if (com.onetrust.otpublishers.headless.Internal.b.c(strB)) {
                strB = jSONObject.optString("BannerLinksTextColor");
            }
        }
        cVar.c = strB;
        String str = cVar2.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = this.f.k;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            str = cVar3.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            cVar.b = str;
        }
        String str2 = cVar3.i;
        if (str2 != null) {
            cVar.i = str2;
        }
        String str3 = cVar3.j;
        if (str3 != null) {
            cVar.j = str3;
        }
        a(cVar, strB, bVarA);
        this.g = cVar;
    }
}
