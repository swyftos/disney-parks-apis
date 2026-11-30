package com.onetrust.otpublishers.headless.UI.TVUI.datautils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.UI.UIProperty.A;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.cmp.g;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class d {
    public static d h;
    public JSONObject a;
    public String b;
    public String c;
    public String d;
    public String e = "";
    public A f;
    public C0202c g;

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    public static boolean a(Context context, String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = g.a;
        h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (!string2.isEmpty() && !com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            try {
                JSONObject jSONObject = new JSONObject(string2);
                if (jSONObject.has(str) && jSONObject.getInt(str) == 2) {
                    return true;
                }
            } catch (JSONException e) {
                C0164n.a("isAlwaysActiveSDK: ", e, 3, "TVDataUtils");
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0070  */
    /* JADX WARN: Code duplicated, block: B:15:0x0076  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092  */
    public final JSONArray b(FragmentActivity fragmentActivity) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        int i = 0;
        if (!g.a) {
            JSONArray jSONArrayA = I.a(this.a);
            JSONArray jSONArray = new JSONArray();
            while (i < jSONArrayA.length()) {
                try {
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(jSONArrayA, jSONArray, i, new JSONObject());
                    i++;
                } catch (JSONException e) {
                    C0159i.a(e, new StringBuilder("Error on parsing Categories list. Error msg = "), 6, "OTSDKListFilter");
                    return jSONArray;
                }
            }
            return jSONArray;
        }
        Intrinsics.checkNotNullParameter(fragmentActivity, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(fragmentActivity);
        SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = g.a;
        boolean z2 = true;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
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
        if (g.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        JSONArray jSONArray2 = new JSONArray();
        String string3 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
        if (string3 != null && string3.length() != 0) {
            jSONArray2 = new JSONArray(string3);
        }
        JSONArray jSONArray3 = new JSONArray();
        while (i < jSONArray2.length()) {
            try {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(jSONArray2, jSONArray3, i, new JSONObject());
                i++;
            } catch (JSONException e2) {
                C0159i.a(e2, new StringBuilder("Error on parsing Categories list. Error msg = "), 6, "OTSDKListFilter");
                return jSONArray3;
            }
        }
        return jSONArray3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006e A[Catch: JSONException -> 0x0225, TryCatch #0 {JSONException -> 0x0225, blocks: (B:3:0x000e, B:50:0x0143, B:53:0x0149, B:55:0x0157, B:57:0x015d, B:58:0x0168, B:60:0x019d, B:62:0x01a7, B:63:0x01b3, B:65:0x01c1, B:66:0x01c9, B:68:0x01d8, B:70:0x01e4, B:72:0x01ee, B:73:0x01fa, B:75:0x020a, B:76:0x0214, B:69:0x01de, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a6, B:27:0x00b5, B:29:0x00c4, B:31:0x00d8, B:40:0x0123, B:46:0x012f, B:48:0x013c, B:33:0x00f5, B:35:0x00f9, B:37:0x0106, B:39:0x011a, B:36:0x0100, B:28:0x00bd, B:11:0x0037, B:15:0x006e, B:17:0x0074, B:19:0x0081, B:21:0x0095, B:18:0x007b), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0074 A[Catch: JSONException -> 0x0225, TryCatch #0 {JSONException -> 0x0225, blocks: (B:3:0x000e, B:50:0x0143, B:53:0x0149, B:55:0x0157, B:57:0x015d, B:58:0x0168, B:60:0x019d, B:62:0x01a7, B:63:0x01b3, B:65:0x01c1, B:66:0x01c9, B:68:0x01d8, B:70:0x01e4, B:72:0x01ee, B:73:0x01fa, B:75:0x020a, B:76:0x0214, B:69:0x01de, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a6, B:27:0x00b5, B:29:0x00c4, B:31:0x00d8, B:40:0x0123, B:46:0x012f, B:48:0x013c, B:33:0x00f5, B:35:0x00f9, B:37:0x0106, B:39:0x011a, B:36:0x0100, B:28:0x00bd, B:11:0x0037, B:15:0x006e, B:17:0x0074, B:19:0x0081, B:21:0x0095, B:18:0x007b), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:18:0x007b A[Catch: JSONException -> 0x0225, TryCatch #0 {JSONException -> 0x0225, blocks: (B:3:0x000e, B:50:0x0143, B:53:0x0149, B:55:0x0157, B:57:0x015d, B:58:0x0168, B:60:0x019d, B:62:0x01a7, B:63:0x01b3, B:65:0x01c1, B:66:0x01c9, B:68:0x01d8, B:70:0x01e4, B:72:0x01ee, B:73:0x01fa, B:75:0x020a, B:76:0x0214, B:69:0x01de, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a6, B:27:0x00b5, B:29:0x00c4, B:31:0x00d8, B:40:0x0123, B:46:0x012f, B:48:0x013c, B:33:0x00f5, B:35:0x00f9, B:37:0x0106, B:39:0x011a, B:36:0x0100, B:28:0x00bd, B:11:0x0037, B:15:0x006e, B:17:0x0074, B:19:0x0081, B:21:0x0095, B:18:0x007b), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0095 A[Catch: JSONException -> 0x0225, TryCatch #0 {JSONException -> 0x0225, blocks: (B:3:0x000e, B:50:0x0143, B:53:0x0149, B:55:0x0157, B:57:0x015d, B:58:0x0168, B:60:0x019d, B:62:0x01a7, B:63:0x01b3, B:65:0x01c1, B:66:0x01c9, B:68:0x01d8, B:70:0x01e4, B:72:0x01ee, B:73:0x01fa, B:75:0x020a, B:76:0x0214, B:69:0x01de, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a6, B:27:0x00b5, B:29:0x00c4, B:31:0x00d8, B:40:0x0123, B:46:0x012f, B:48:0x013c, B:33:0x00f5, B:35:0x00f9, B:37:0x0106, B:39:0x011a, B:36:0x0100, B:28:0x00bd, B:11:0x0037, B:15:0x006e, B:17:0x0074, B:19:0x0081, B:21:0x0095, B:18:0x007b), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x012e  */
    /* JADX WARN: Code duplicated, block: B:48:0x013c A[Catch: JSONException -> 0x0225, TryCatch #0 {JSONException -> 0x0225, blocks: (B:3:0x000e, B:50:0x0143, B:53:0x0149, B:55:0x0157, B:57:0x015d, B:58:0x0168, B:60:0x019d, B:62:0x01a7, B:63:0x01b3, B:65:0x01c1, B:66:0x01c9, B:68:0x01d8, B:70:0x01e4, B:72:0x01ee, B:73:0x01fa, B:75:0x020a, B:76:0x0214, B:69:0x01de, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a6, B:27:0x00b5, B:29:0x00c4, B:31:0x00d8, B:40:0x0123, B:46:0x012f, B:48:0x013c, B:33:0x00f5, B:35:0x00f9, B:37:0x0106, B:39:0x011a, B:36:0x0100, B:28:0x00bd, B:11:0x0037, B:15:0x006e, B:17:0x0074, B:19:0x0081, B:21:0x0095, B:18:0x007b), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    public final void c(FragmentActivity fragmentActivity) {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        boolean z;
        String string;
        try {
            JSONObject jSONObject = this.a;
            if (jSONObject != null) {
                str = "PCenterVendorListFilterAria";
            } else {
                SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z2 = g.a;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        str = "PCenterVendorListFilterAria";
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string2);
                        hVar = null;
                    } else {
                        str = "PCenterVendorListFilterAria";
                        if (g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            aVar = null;
                            hVar = null;
                            z = false;
                        }
                    }
                    z = true;
                } else {
                    str = "PCenterVendorListFilterAria";
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                SharedPreferences sharedPreferences2 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                boolean z3 = g.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences2, string3);
                    }
                    if (!g.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    }
                    string = sharedPreferences.getString("OTT_PC_DATA", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(string);
                    }
                } else {
                    aVar = aVar;
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b((g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new h(fragmentActivity, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!g.a) {
                    if (z) {
                        sharedPreferences = hVar;
                    }
                } else if (z) {
                    sharedPreferences = hVar;
                }
                string = sharedPreferences.getString("OTT_PC_DATA", null);
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = null;
                }
            }
            this.a = jSONObject;
            if (jSONObject == null) {
                return;
            }
            this.b = jSONObject.optString("PcTextColor");
            if (this.a.has("LegIntSettings") && !com.onetrust.otpublishers.headless.Internal.d.d("LegIntSettings")) {
                this.a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            String strOptString = this.a.optString("PCenterVendorsListText");
            this.c = this.a.optString("PCenterApplyFiltersText");
            this.d = this.a.optString("PCenterClearFiltersText");
            this.e = this.a.optString("ThirdPartyCookieListText");
            A aB = new o(fragmentActivity).b(22);
            this.f = aB;
            if (aB != null) {
                String str2 = str;
                if (this.a.has(str2)) {
                    this.f.A.a = this.a.optString(str2);
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.f.y.a.e)) {
                    this.f.y.a.e = strOptString;
                }
                this.g = new C0202c();
                if (b.b().r) {
                    this.g.l = 0;
                } else {
                    this.g.l = 8;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.f.f)) {
                    this.f.f = this.a.optString("PcButtonColor");
                }
                C0202c c0202c = this.g;
                A a = this.f;
                c0202c.c = a.f;
                if (com.onetrust.otpublishers.headless.Internal.d.d(a.g)) {
                    this.f.g = this.a.optString("PcTextColor");
                }
                C0202c c0202c2 = this.g;
                c0202c2.b = this.f.g;
                c0202c2.i = b.b().g;
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while parsing PC data for VL rendering, error: "), 6, "OneTrust");
        }
    }

    public static synchronized d a() {
        if (h == null) {
            h = new d();
        }
        return h;
    }

    public final ArrayList a(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter("CustomGroupId", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupId", "cmpKeyName");
        String str = g.a ? "groupId" : "CustomGroupId";
        JSONArray jSONArrayB = b(fragmentActivity);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayB.length(); i++) {
            try {
                arrayList.add(jSONArrayB.getJSONObject(i).optString(str, ""));
            } catch (JSONException e) {
                C0164n.a("addCategoriesToMapForClearFilter: ", e, 6, "TVDataUtils");
            }
        }
        return arrayList;
    }

    public final String b() {
        String str;
        A a = this.f;
        return (a == null || (str = a.y.a.e) == null) ? "" : str;
    }
}
