package com.onetrust.otpublishers.headless.UI.TVUI.datautils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.r;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.g0;
import com.onetrust.otpublishers.headless.Internal.Helper.j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.UIProperty.h;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.mobiledatautils.g;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class d {
    public static d h;
    public JSONObject a;
    public String b;
    public String c;
    public String d;
    public String e = "";
    public com.onetrust.otpublishers.headless.UI.UIProperty.a f;
    public h g;

    public static synchronized d a() {
        try {
            if (h == null) {
                h = new d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return h;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public static boolean c(Context context, String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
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
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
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
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (!string2.isEmpty() && !com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            try {
                JSONObject jSONObject = new JSONObject(string2);
                if (jSONObject.has(str) && jSONObject.getInt(str) == 2) {
                    return true;
                }
            } catch (JSONException e) {
                g0.a("isAlwaysActiveSDK: ", e, 3, "TVDataUtils");
            }
        }
        return false;
    }

    @NotNull
    public final ArrayList b(r rVar) {
        Intrinsics.checkNotNullParameter("CustomGroupId", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupId", "cmpKeyName");
        String str = com.onetrust.otpublishers.headless.cmp.h.a ? "groupId" : "CustomGroupId";
        JSONArray jSONArrayE = e(rVar);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayE.length(); i++) {
            try {
                arrayList.add(jSONArrayE.getJSONObject(i).optString(str, ""));
            } catch (JSONException e) {
                g0.a("addCategoriesToMapForClearFilter: ", e, 6, "TVDataUtils");
            }
        }
        return arrayList;
    }

    public final String d() {
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar = this.f;
        return (aVar == null || (str = aVar.y.a.e) == null) ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006b  */
    /* JADX WARN: Code duplicated, block: B:14:0x006f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    /* JADX WARN: Code duplicated, block: B:18:0x0086  */
    /* JADX WARN: Code duplicated, block: B:19:0x0091  */
    public final JSONArray e(r rVar) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        int i = 0;
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            JSONArray jSONArrayA = j.a(this.a);
            JSONArray jSONArray = new JSONArray();
            while (i < jSONArrayA.length()) {
                try {
                    g.c(jSONArrayA, jSONArray, i, new JSONObject());
                    i++;
                } catch (JSONException e) {
                    b0.a(e, new StringBuilder("Error on parsing Categories list. Error msg = "), 6, "OTSDKListFilter");
                    return jSONArray;
                }
            }
            return jSONArray;
        }
        Intrinsics.checkNotNullParameter(rVar, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(rVar);
        SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string);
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
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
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
                g.c(jSONArray2, jSONArray3, i, new JSONObject());
                i++;
            } catch (JSONException e2) {
                b0.a(e2, new StringBuilder("Error on parsing Categories list. Error msg = "), 6, "OTSDKListFilter");
                return jSONArray3;
            }
        }
        return jSONArray3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006f A[Catch: JSONException -> 0x0223, TryCatch #0 {JSONException -> 0x0223, blocks: (B:3:0x000e, B:50:0x0141, B:53:0x0147, B:55:0x0155, B:57:0x015b, B:58:0x0166, B:60:0x019b, B:62:0x01a5, B:63:0x01b1, B:65:0x01bf, B:66:0x01c7, B:68:0x01d6, B:70:0x01e2, B:72:0x01ec, B:73:0x01f8, B:75:0x0208, B:76:0x0212, B:69:0x01dc, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a5, B:27:0x00b4, B:29:0x00c3, B:31:0x00d7, B:40:0x0121, B:46:0x012d, B:48:0x013a, B:33:0x00f3, B:35:0x00f7, B:37:0x0104, B:39:0x0118, B:36:0x00fe, B:28:0x00bc, B:11:0x0037, B:16:0x006f, B:18:0x0075, B:20:0x0082, B:22:0x0096, B:19:0x007c), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0075 A[Catch: JSONException -> 0x0223, TryCatch #0 {JSONException -> 0x0223, blocks: (B:3:0x000e, B:50:0x0141, B:53:0x0147, B:55:0x0155, B:57:0x015b, B:58:0x0166, B:60:0x019b, B:62:0x01a5, B:63:0x01b1, B:65:0x01bf, B:66:0x01c7, B:68:0x01d6, B:70:0x01e2, B:72:0x01ec, B:73:0x01f8, B:75:0x0208, B:76:0x0212, B:69:0x01dc, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a5, B:27:0x00b4, B:29:0x00c3, B:31:0x00d7, B:40:0x0121, B:46:0x012d, B:48:0x013a, B:33:0x00f3, B:35:0x00f7, B:37:0x0104, B:39:0x0118, B:36:0x00fe, B:28:0x00bc, B:11:0x0037, B:16:0x006f, B:18:0x0075, B:20:0x0082, B:22:0x0096, B:19:0x007c), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x007c A[Catch: JSONException -> 0x0223, TryCatch #0 {JSONException -> 0x0223, blocks: (B:3:0x000e, B:50:0x0141, B:53:0x0147, B:55:0x0155, B:57:0x015b, B:58:0x0166, B:60:0x019b, B:62:0x01a5, B:63:0x01b1, B:65:0x01bf, B:66:0x01c7, B:68:0x01d6, B:70:0x01e2, B:72:0x01ec, B:73:0x01f8, B:75:0x0208, B:76:0x0212, B:69:0x01dc, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a5, B:27:0x00b4, B:29:0x00c3, B:31:0x00d7, B:40:0x0121, B:46:0x012d, B:48:0x013a, B:33:0x00f3, B:35:0x00f7, B:37:0x0104, B:39:0x0118, B:36:0x00fe, B:28:0x00bc, B:11:0x0037, B:16:0x006f, B:18:0x0075, B:20:0x0082, B:22:0x0096, B:19:0x007c), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0096 A[Catch: JSONException -> 0x0223, TryCatch #0 {JSONException -> 0x0223, blocks: (B:3:0x000e, B:50:0x0141, B:53:0x0147, B:55:0x0155, B:57:0x015b, B:58:0x0166, B:60:0x019b, B:62:0x01a5, B:63:0x01b1, B:65:0x01bf, B:66:0x01c7, B:68:0x01d6, B:70:0x01e2, B:72:0x01ec, B:73:0x01f8, B:75:0x0208, B:76:0x0212, B:69:0x01dc, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a5, B:27:0x00b4, B:29:0x00c3, B:31:0x00d7, B:40:0x0121, B:46:0x012d, B:48:0x013a, B:33:0x00f3, B:35:0x00f7, B:37:0x0104, B:39:0x0118, B:36:0x00fe, B:28:0x00bc, B:11:0x0037, B:16:0x006f, B:18:0x0075, B:20:0x0082, B:22:0x0096, B:19:0x007c), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:44:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x013a A[Catch: JSONException -> 0x0223, TryCatch #0 {JSONException -> 0x0223, blocks: (B:3:0x000e, B:50:0x0141, B:53:0x0147, B:55:0x0155, B:57:0x015b, B:58:0x0166, B:60:0x019b, B:62:0x01a5, B:63:0x01b1, B:65:0x01bf, B:66:0x01c7, B:68:0x01d6, B:70:0x01e2, B:72:0x01ec, B:73:0x01f8, B:75:0x0208, B:76:0x0212, B:69:0x01dc, B:6:0x0017, B:10:0x0031, B:12:0x003c, B:14:0x0050, B:24:0x00a5, B:27:0x00b4, B:29:0x00c3, B:31:0x00d7, B:40:0x0121, B:46:0x012d, B:48:0x013a, B:33:0x00f3, B:35:0x00f7, B:37:0x0104, B:39:0x0118, B:36:0x00fe, B:28:0x00bc, B:11:0x0037, B:16:0x006f, B:18:0x0075, B:20:0x0082, B:22:0x0096, B:19:0x007c), top: B:81:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    public final void f(r rVar) {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        String string;
        try {
            JSONObject jSONObject = this.a;
            if (jSONObject != null) {
                str = "PCenterVendorListFilterAria";
            } else {
                SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        str = "PCenterVendorListFilterAria";
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string2);
                        hVar = null;
                    } else {
                        str = "PCenterVendorListFilterAria";
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                SharedPreferences sharedPreferences2 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences2, string3);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    }
                    string = sharedPreferences.getString("OTT_PC_DATA", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(string);
                    }
                } else {
                    aVar = aVar;
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z) {
                        sharedPreferences = hVar;
                    }
                } else if (z) {
                    sharedPreferences = hVar;
                }
                string = sharedPreferences.getString("OTT_PC_DATA", null);
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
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
            if (this.a.has("LegIntSettings") && !com.onetrust.otpublishers.headless.Internal.d.v("LegIntSettings")) {
                this.a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            String strOptString = this.a.optString("PCenterVendorsListText");
            this.c = this.a.optString("PCenterApplyFiltersText");
            this.d = this.a.optString("PCenterClearFiltersText");
            this.e = this.a.optString("ThirdPartyCookieListText");
            com.onetrust.otpublishers.headless.UI.UIProperty.a aVarI = new t(rVar).i(22);
            this.f = aVarI;
            if (aVarI != null) {
                String str2 = str;
                if (this.a.has(str2)) {
                    this.f.A.a = this.a.optString(str2);
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.f.y.a.e)) {
                    this.f.y.a.e = strOptString;
                }
                this.g = new h();
                if (b.e().r) {
                    this.g.l = 0;
                } else {
                    this.g.l = 8;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.f.f)) {
                    this.f.f = this.a.optString("PcButtonColor");
                }
                h hVar2 = this.g;
                com.onetrust.otpublishers.headless.UI.UIProperty.a aVar2 = this.f;
                hVar2.c = aVar2.f;
                if (com.onetrust.otpublishers.headless.Internal.d.v(aVar2.g)) {
                    this.f.g = this.a.optString("PcTextColor");
                }
                h hVar3 = this.g;
                hVar3.b = this.f.g;
                hVar3.i = b.e().g;
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while parsing PC data for VL rendering, error: "), 6, "OneTrust");
        }
    }
}
