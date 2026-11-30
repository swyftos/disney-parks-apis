package com.onetrust.otpublishers.headless.UI.TVUI.datautils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.Html;
import android.text.SpannableStringBuilder;
import androidx.fragment.app.r;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.h;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.s;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class c {
    public static c t;
    public JSONObject a;
    public String b;
    public JSONObject c;
    public JSONObject d;
    public boolean e;
    public String f;
    public String g;
    public String h;
    public boolean i;
    public z j;
    public String k;
    public String l;
    public String m;
    public boolean n;
    public com.onetrust.otpublishers.headless.UI.Helper.d q;
    public int s;
    public String o = "";
    public String p = "";
    public String r = "";

    public static String b(JSONObject jSONObject) {
        return (!jSONObject.has("GroupDescriptionOTT") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("GroupDescriptionOTT")) || jSONObject.isNull("GroupDescriptionOTT")) ? jSONObject.optString("GroupDescription") : jSONObject.optString("GroupDescriptionOTT");
    }

    public static void f(h hVar, String str, String str2, String str3) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.e())) {
            hVar.g = str;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.b)) {
            hVar.b = str2;
        }
        b bVarE = b.e();
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.f())) {
            hVar.c = str3;
        }
        if (bVarE.t) {
            hVar.d = str3;
            hVar.k = bVarE.h;
        } else {
            hVar.d = "";
            hVar.k = "";
        }
        hVar.b((!com.onetrust.otpublishers.headless.Internal.b.b(hVar.h) || com.onetrust.otpublishers.headless.Internal.d.v(hVar.e())) ? 8 : 0);
        hVar.i = bVarE.g;
        hVar.j = bVarE.h;
    }

    public static synchronized c h() {
        try {
            if (t == null) {
                t = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return t;
    }

    public static String i(JSONObject jSONObject) {
        return new SpannableStringBuilder(Html.fromHtml(jSONObject.optString("DescriptionLegal"), null, new m.a())).toString().replace("\n\n", "\n\n• ").concat(ComposeSessionReplayConstants.Masking.MASK_CHARACTER).replace("\n\n• *", "");
    }

    public final String a() {
        String str = this.j.a;
        return str != null ? str : "#FFFFFF";
    }

    public final JSONObject c(JSONArray jSONArray) {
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
                    b0.a(e, new StringBuilder("Error in getting subgroups for a category on TV, err: "), 6, "OneTrust");
                }
            }
        }
        this.d = jSONObject2;
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:24:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x010b  */
    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0116  */
    /* JADX WARN: Code duplicated, block: B:44:0x0129  */
    public final void d(r rVar) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        z zVar = this.j;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = zVar.C;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = zVar.B;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = zVar.E;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4 = zVar.D;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar5 = zVar.G;
        boolean z2 = Boolean.parseBoolean(zVar.X);
        boolean z3 = Boolean.parseBoolean(this.j.Z);
        boolean z4 = Boolean.parseBoolean(this.j.Y);
        int i = 8;
        int i2 = z2 ? 0 : 8;
        int i3 = z3 ? 0 : 8;
        if (z4 && !com.onetrust.otpublishers.headless.Internal.d.v(this.j.G.e)) {
            i = 0;
        }
        cVar.f = i2;
        cVar2.f = i2;
        cVar3.f = i3;
        cVar4.f = i3;
        cVar5.f = i;
        SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z5) {
            if (a0.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string);
                hVar = null;
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    hVar = null;
                }
                aVar = null;
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                hVar = null;
            }
            aVar = null;
        }
        SharedPreferences sharedPreferences2 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z6) {
            if (a0.a(Boolean.FALSE, (z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences2, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
        if (0 == (com.onetrust.otpublishers.headless.Internal.d.v(string3) ? 0L : Long.parseLong(string3))) {
            cVar3.e = this.j.F.e;
        }
    }

    public final void e(b bVar) {
        s sVar = this.j.Q;
        String str = bVar.i;
        sVar.a = str;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            sVar.a = this.j.a;
        }
        String str2 = bVar.j;
        sVar.b = str2;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            sVar.a = this.j.I.c;
        }
        sVar.c = bVar.k;
        sVar.d = bVar.l;
        sVar.e = bVar.m;
        sVar.f = bVar.n;
    }

    public final void g(i iVar) {
        this.q = new com.onetrust.otpublishers.headless.UI.Helper.d();
        if (!com.onetrust.otpublishers.headless.Internal.b.b(iVar.d)) {
            com.onetrust.otpublishers.headless.UI.Helper.d dVar = this.q;
            dVar.o = 8;
            dVar.s = 8;
            return;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.b(iVar.c) || com.onetrust.otpublishers.headless.Internal.d.v(iVar.i.e())) {
            h hVar = new h();
            hVar.i = b.e().g;
            hVar.j = b.e().h;
            com.onetrust.otpublishers.headless.UI.Helper.d dVar2 = this.q;
            dVar2.r = hVar;
            dVar2.o = 0;
            dVar2.s = 8;
            dVar2.g = this.a.optString("CloseText");
            return;
        }
        this.q.g = iVar.i.e();
        String strOptString = iVar.a;
        JSONObject jSONObject = this.a;
        if (strOptString == null || com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            strOptString = jSONObject != null ? jSONObject.optString("BannerLinksTextColor") : "#E8E8E8";
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            this.q.c = strOptString;
        }
        h hVar2 = iVar.i;
        hVar2.i = b.e().g;
        hVar2.j = b.e().h;
        hVar2.c = strOptString;
        com.onetrust.otpublishers.headless.UI.Helper.d dVar3 = this.q;
        dVar3.r = hVar2;
        dVar3.o = 8;
        dVar3.s = 0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1  */
    public final JSONObject j(r rVar) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject = this.a;
        if (jSONObject != null) {
            return jSONObject;
        }
        SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
            hVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
                hVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences2, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OTT_PC_DATA", null);
        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
            return null;
        }
        return new JSONObject(string3);
    }

    public final int k(JSONObject jSONObject) {
        if (jSONObject.optBoolean("ShowSDKListLink") && this.n) {
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.optJSONArray("FirstPartyCookies"))) {
                if (jSONObject.has("SubGroups")) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("SubGroups");
                    if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray.optJSONObject(i).optJSONArray("FirstPartyCookies"))) {
                            }
                        }
                    }
                }
            }
            return 0;
        }
        return 8;
    }

    public final String l() {
        String str = this.j.A.c;
        return str != null ? str : "#696969";
    }

    public final void m(r rVar) {
        String string;
        try {
            JSONObject jSONObjectJ = j(rVar);
            this.a = jSONObjectJ;
            if (jSONObjectJ == null) {
                return;
            }
            String strOptString = jSONObjectJ.optString("PcBackgroundColor");
            String strOptString2 = this.a.optString("PcTextColor");
            String strOptString3 = this.a.optString("PcButtonColor");
            String strOptString4 = this.a.optString("MainText");
            String strOptString5 = this.a.optString("MainInfoText");
            String strOptString6 = this.a.optString("ConfirmText");
            String strOptString7 = this.a.optString("PCenterRejectAllButtonText");
            String strOptString8 = this.a.optString("PreferenceCenterConfirmText");
            String strOptString9 = this.a.optString("PcButtonTextColor");
            this.b = this.a.optString("AlwaysActiveText").isEmpty() ? "Always On" : this.a.optString("AlwaysActiveText");
            this.r = this.a.optString("PCenterBackText").isEmpty() ? "Back" : this.a.optString("PCenterBackText");
            String strOptString10 = this.a.optString("OptanonLogo");
            this.c = c(j.a(this.a));
            this.e = this.a.optBoolean("IsIabEnabled");
            this.f = this.a.optString("IabType");
            this.g = this.a.optString("BConsentText");
            this.h = this.a.optString("BLegitInterestText");
            if (this.a.has("LegIntSettings") && !com.onetrust.otpublishers.headless.Internal.d.v("LegIntSettings")) {
                this.i = this.a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            String strOptString11 = this.a.optString("VendorListText");
            b bVarE = b.e();
            z zVarG = new t(rVar).g(22);
            this.j = zVarG;
            if (zVarG != null) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(zVarG.z.e)) {
                    this.j.z.e = strOptString4;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.j.A.e)) {
                    this.j.A.e = strOptString5;
                }
                g(this.j.O);
                f(this.j.L, strOptString6, strOptString3, strOptString9);
                f(this.j.M, strOptString7, strOptString3, strOptString9);
                f(this.j.N, strOptString8, strOptString3, strOptString9);
                this.j.N.b(0);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.j.P.b())) {
                    this.j.P.b = strOptString10;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.j.a)) {
                    this.j.a = strOptString;
                }
                e(bVarE);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.j.A;
                if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                    cVar.c = strOptString2;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.j.T.a.e)) {
                    this.j.T.a.e = strOptString11;
                }
                this.j.U.a.e = this.a.optString("ThirdPartyCookieListText");
                d(rVar);
            }
            this.l = com.onetrust.otpublishers.headless.Internal.Helper.e.a(rVar);
            JSONObject jSONObject = this.a;
            if (jSONObject.has("PCIABVendorsText")) {
                string = jSONObject.getString("PCIABVendorsText");
            } else {
                string = jSONObject.has("PCenterVendorsListText") ? jSONObject.getString("PCenterVendorsListText") : "";
            }
            this.k = string;
            this.m = this.a.optString("PCenterVendorListDescText", "");
            this.n = this.a.optBoolean("ShowCookieList");
            this.a.optString("IabLegalTextUrl");
            this.o = this.a.optString("PCVendorFullLegalText");
            this.p = this.a.optString("PCIllusText");
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while parsing preference center data, error: "), 6, "OneTrust");
        }
    }

    public final int n(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("Parent");
        JSONObject jSONObject2 = this.d;
        return (jSONObject.optString("Status").contains("always") || !((jSONObject2 == null || com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) ? true : jSONObject2.optBoolean(strOptString))) ? 8 : 0;
    }

    public final boolean o() {
        return this.e || b.e().o;
    }
}
