package com.onetrust.otpublishers.headless.UI.TVUI.datautils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.D;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.cmp.g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
    public u j;
    public String k;
    public String l;
    public String m;
    public boolean n;
    public com.onetrust.otpublishers.headless.UI.Helper.c q;
    public int s;
    public String o = "";
    public String p = "";
    public String r = "";

    public final void a(C0203d c0203d) {
        this.q = new com.onetrust.otpublishers.headless.UI.Helper.c();
        if (!com.onetrust.otpublishers.headless.Internal.b.b(c0203d.d)) {
            com.onetrust.otpublishers.headless.UI.Helper.c cVar = this.q;
            cVar.o = 8;
            cVar.s = 8;
            return;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.b(c0203d.c) || com.onetrust.otpublishers.headless.Internal.d.d(c0203d.i.d())) {
            C0202c c0202c = new C0202c();
            c0202c.i = b.b().g;
            c0202c.j = b.b().h;
            com.onetrust.otpublishers.headless.UI.Helper.c cVar2 = this.q;
            cVar2.r = c0202c;
            cVar2.o = 0;
            cVar2.s = 8;
            cVar2.g = this.a.optString("CloseText");
            return;
        }
        this.q.g = c0203d.i.d();
        String strOptString = c0203d.a;
        JSONObject jSONObject = this.a;
        if (strOptString == null || com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            strOptString = jSONObject != null ? jSONObject.optString("BannerLinksTextColor") : "#E8E8E8";
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            this.q.c = strOptString;
        }
        C0202c c0202c2 = c0203d.i;
        c0202c2.i = b.b().g;
        c0202c2.j = b.b().h;
        c0202c2.c = strOptString;
        com.onetrust.otpublishers.headless.UI.Helper.c cVar3 = this.q;
        cVar3.r = c0202c2;
        cVar3.o = 8;
        cVar3.s = 0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:16:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:20:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    public final JSONObject b(FragmentActivity fragmentActivity) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject = this.a;
        if (jSONObject != null) {
            return jSONObject;
        }
        SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = g.a;
        boolean z2 = true;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
            hVar = null;
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
                hVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = g.a;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences2, string2);
            } else {
                if (g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(fragmentActivity, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(fragmentActivity, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (g.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OTT_PC_DATA", null);
        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
            return null;
        }
        return new JSONObject(string3);
    }

    public final void c(FragmentActivity fragmentActivity) {
        String string;
        try {
            JSONObject jSONObjectB = b(fragmentActivity);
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
            this.r = this.a.optString("PCenterBackText").isEmpty() ? "Back" : this.a.optString("PCenterBackText");
            String strOptString10 = this.a.optString("OptanonLogo");
            this.c = a(I.a(this.a));
            this.e = this.a.optBoolean("IsIabEnabled");
            this.f = this.a.optString("IabType");
            this.g = this.a.optString("BConsentText");
            this.h = this.a.optString("BLegitInterestText");
            if (this.a.has("LegIntSettings") && !com.onetrust.otpublishers.headless.Internal.d.d("LegIntSettings")) {
                this.i = this.a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            String strOptString11 = this.a.optString("VendorListText");
            b bVarB = b.b();
            u uVarA = new o(fragmentActivity).a(22);
            this.j = uVarA;
            if (uVarA != null) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(uVarA.z.e)) {
                    this.j.z.e = strOptString4;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.j.A.e)) {
                    this.j.A.e = strOptString5;
                }
                a(this.j.O);
                a(this.j.L, strOptString6, strOptString3, strOptString9);
                a(this.j.M, strOptString7, strOptString3, strOptString9);
                a(this.j.N, strOptString8, strOptString3, strOptString9);
                this.j.N.a(0);
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.j.P.b())) {
                    this.j.P.b = strOptString10;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.j.a)) {
                    this.j.a = strOptString;
                }
                a(bVarB);
                C c = this.j.A;
                if (com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                    c.c = strOptString2;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.j.T.a.e)) {
                    this.j.T.a.e = strOptString11;
                }
                this.j.U.a.e = this.a.optString("ThirdPartyCookieListText");
                a(fragmentActivity);
            }
            this.l = D.a(fragmentActivity);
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
            C0159i.a(e, new StringBuilder("Error while parsing preference center data, error: "), 6, "OneTrust");
        }
    }

    public final boolean d() {
        return this.e || b.b().o;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:38:0x010c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0110  */
    /* JADX WARN: Code duplicated, block: B:41:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x012a  */
    public final void a(FragmentActivity fragmentActivity) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        u uVar = this.j;
        C c = uVar.C;
        C c2 = uVar.B;
        C c3 = uVar.E;
        C c4 = uVar.D;
        C c5 = uVar.G;
        boolean z2 = Boolean.parseBoolean(uVar.X);
        boolean z3 = Boolean.parseBoolean(this.j.Z);
        boolean z4 = Boolean.parseBoolean(this.j.Y);
        int i = 8;
        int i2 = z2 ? 0 : 8;
        int i3 = z3 ? 0 : 8;
        if (z4 && !com.onetrust.otpublishers.headless.Internal.d.d(this.j.G.e)) {
            i = 0;
        }
        c.f = i2;
        c2.f = i2;
        c3.f = i3;
        c4.f = i3;
        c5.f = i;
        SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z5 = g.a;
        if (z5) {
            if (z5) {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                hVar = null;
                z = true;
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    hVar = null;
                }
                aVar = null;
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                hVar = null;
            }
            aVar = null;
        }
        SharedPreferences sharedPreferences2 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z6 = g.a;
        if (z6) {
            if (z6) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences2, string2);
            } else {
                if (g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(fragmentActivity, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(fragmentActivity, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        if (0 == (com.onetrust.otpublishers.headless.Internal.d.d(string3) ? 0L : Long.parseLong(string3))) {
            c3.e = this.j.F.e;
        }
    }

    public static synchronized c b() {
        if (t == null) {
            t = new c();
        }
        return t;
    }

    public final int b(JSONObject jSONObject) {
        if (jSONObject.optBoolean("ShowSDKListLink") && this.n) {
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("FirstPartyCookies"))) {
                if (jSONObject.has("SubGroups")) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("SubGroups");
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray.optJSONObject(i).optJSONArray("FirstPartyCookies"))) {
                            }
                        }
                    }
                }
            }
            return 0;
        }
        return 8;
    }

    public final String c() {
        String str = this.j.A.c;
        return str != null ? str : "#696969";
    }

    public final int c(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("Parent");
        JSONObject jSONObject2 = this.d;
        return (jSONObject.optString("Status").contains("always") || !((jSONObject2 == null || com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) ? true : jSONObject2.optBoolean(strOptString))) ? 8 : 0;
    }

    public final void a(b bVar) {
        n nVar = this.j.Q;
        String str = bVar.i;
        nVar.a = str;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            nVar.a = this.j.a;
        }
        String str2 = bVar.j;
        nVar.b = str2;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            nVar.a = this.j.I.c;
        }
        nVar.c = bVar.k;
        nVar.d = bVar.l;
        nVar.e = bVar.m;
        nVar.f = bVar.n;
    }

    public static void a(C0202c c0202c, String str, String str2, String str3) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d())) {
            c0202c.g = str;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.b)) {
            c0202c.b = str2;
        }
        b bVarB = b.b();
        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
            c0202c.c = str3;
        }
        if (bVarB.t) {
            c0202c.d = str3;
            c0202c.k = bVarB.h;
        } else {
            c0202c.d = "";
            c0202c.k = "";
        }
        c0202c.a((!com.onetrust.otpublishers.headless.Internal.b.b(c0202c.h) || com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d())) ? 8 : 0);
        c0202c.i = bVarB.g;
        c0202c.j = bVarB.h;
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
                    C0159i.a(e, new StringBuilder("Error in getting subgroups for a category on TV, err: "), 6, "OneTrust");
                }
            }
        }
        this.d = jSONObject2;
        return jSONObject;
    }

    public final String a() {
        String str = this.j.a;
        return str != null ? str : "#FFFFFF";
    }

    public static String a(JSONObject jSONObject) {
        return (!jSONObject.has("GroupDescriptionOTT") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("GroupDescriptionOTT")) || jSONObject.isNull("GroupDescriptionOTT")) ? jSONObject.optString("GroupDescription") : jSONObject.optString("GroupDescriptionOTT");
    }
}
