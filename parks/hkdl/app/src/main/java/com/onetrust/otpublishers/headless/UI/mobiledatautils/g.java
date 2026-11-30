package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Helper.g0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.d0;
import com.onetrust.otpublishers.headless.UI.UIProperty.k;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class g {
    public b0 a;
    public JSONObject b;

    public static ArrayList a(JSONArray jSONArray) {
        JSONArray jSONArrayE = e(jSONArray);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayE.length(); i++) {
            try {
                JSONObject jSONObject = jSONArrayE.getJSONObject(i);
                if (jSONObject.has("CustomGroupId")) {
                    arrayList.add(jSONObject.getString("CustomGroupId"));
                }
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error on parsing Categories list to get category string list. Error msg = "), 6, "OTSDKListFilter");
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0097 A[PHI: r5
  0x0097: PHI (r5v5 boolean) = (r5v4 boolean), (r5v9 boolean), (r5v9 boolean) binds: [B:19:0x0070, B:27:0x0091, B:28:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    public static void c(JSONArray jSONArray, JSONArray jSONArray2, int i, JSONObject jSONObject) {
        boolean z;
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strB = com.onetrust.otpublishers.headless.cmp.h.a.b("ShowSDKListLink", "showSDKListLink");
        String strB2 = com.onetrust.otpublishers.headless.cmp.h.a.b("SubGroups", "children");
        if (com.onetrust.otpublishers.headless.cmp.h.a || !jSONObject2.has(strB) || jSONObject2.getBoolean(strB)) {
            if (jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a.b("Type", AnalyticsAttribute.TYPE_ATTRIBUTE)).equals("COOKIE") && jSONObject2.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a.b("FirstPartyCookies", "firstPartyCookies")).length() > 0 && (!jSONObject2.has(strB2) || jSONObject2.getJSONArray(strB2).length() <= 0)) {
                d(jSONArray2, jSONObject, jSONObject2);
            }
            boolean zOptBoolean = jSONObject2.optBoolean("ShowSubgroup", false);
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                zOptBoolean = jSONObject2.has(strB2) && jSONObject2.getJSONArray(strB2).length() > 0;
                if (jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a.b("Type", AnalyticsAttribute.TYPE_ATTRIBUTE)).equals("COOKIE") && zOptBoolean) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (jSONObject2.has(strB2)) {
                JSONArray jSONArray3 = jSONObject2.getJSONArray(strB2);
                for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
                    Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter(AnalyticsAttribute.TYPE_ATTRIBUTE, "cmpKeyName");
                    if (jSONObject4.getString(com.onetrust.otpublishers.headless.cmp.h.a ? AnalyticsAttribute.TYPE_ATTRIBUTE : "Type").equals("COOKIE")) {
                        JSONObject jSONObject5 = jSONArray3.getJSONObject(i2);
                        Intrinsics.checkNotNullParameter("FirstPartyCookies", "nonCMPKeyName");
                        Intrinsics.checkNotNullParameter("firstPartyCookies", "cmpKeyName");
                        if (jSONObject5.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "firstPartyCookies" : "FirstPartyCookies").length() > 0) {
                            if (zOptBoolean) {
                                d(jSONArray2, jSONObject3, jSONArray3.getJSONObject(i2));
                            } else {
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    d(jSONArray2, new JSONObject(), jSONObject2);
                }
            }
        }
    }

    public static void d(JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        jSONObject.put("GroupName", m.i(jSONObject2));
        Intrinsics.checkNotNullParameter("CustomGroupId", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupId", "cmpKeyName");
        jSONObject.put("CustomGroupId", jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a ? "groupId" : "CustomGroupId"));
        jSONArray.put(jSONObject);
    }

    public static JSONArray e(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                c(jSONArray, jSONArray2, i, new JSONObject());
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error on parsing Categories list. Error msg = "), 6, "OTSDKListFilter");
                return jSONArray2;
            }
        }
        return jSONArray2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f A[Catch: JSONException -> 0x01cd, TryCatch #0 {JSONException -> 0x01cd, blocks: (B:3:0x0004, B:5:0x0008, B:9:0x0021, B:11:0x002c, B:13:0x0040, B:23:0x0090, B:29:0x009b, B:32:0x00a9, B:34:0x00e6, B:38:0x00ff, B:44:0x010c, B:53:0x0130, B:62:0x0154, B:64:0x0164, B:65:0x016e, B:67:0x0178, B:68:0x0182, B:70:0x018a, B:71:0x0192, B:73:0x019e, B:74:0x01a8, B:76:0x01b0, B:77:0x01b8, B:79:0x01c4, B:56:0x0148, B:47:0x0123, B:10:0x0027, B:15:0x005f, B:17:0x0063, B:19:0x006e, B:21:0x0082, B:18:0x0069, B:33:0x00d5), top: B:84:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0063 A[Catch: JSONException -> 0x01cd, TryCatch #0 {JSONException -> 0x01cd, blocks: (B:3:0x0004, B:5:0x0008, B:9:0x0021, B:11:0x002c, B:13:0x0040, B:23:0x0090, B:29:0x009b, B:32:0x00a9, B:34:0x00e6, B:38:0x00ff, B:44:0x010c, B:53:0x0130, B:62:0x0154, B:64:0x0164, B:65:0x016e, B:67:0x0178, B:68:0x0182, B:70:0x018a, B:71:0x0192, B:73:0x019e, B:74:0x01a8, B:76:0x01b0, B:77:0x01b8, B:79:0x01c4, B:56:0x0148, B:47:0x0123, B:10:0x0027, B:15:0x005f, B:17:0x0063, B:19:0x006e, B:21:0x0082, B:18:0x0069, B:33:0x00d5), top: B:84:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0069 A[Catch: JSONException -> 0x01cd, TryCatch #0 {JSONException -> 0x01cd, blocks: (B:3:0x0004, B:5:0x0008, B:9:0x0021, B:11:0x002c, B:13:0x0040, B:23:0x0090, B:29:0x009b, B:32:0x00a9, B:34:0x00e6, B:38:0x00ff, B:44:0x010c, B:53:0x0130, B:62:0x0154, B:64:0x0164, B:65:0x016e, B:67:0x0178, B:68:0x0182, B:70:0x018a, B:71:0x0192, B:73:0x019e, B:74:0x01a8, B:76:0x01b0, B:77:0x01b8, B:79:0x01c4, B:56:0x0148, B:47:0x0123, B:10:0x0027, B:15:0x005f, B:17:0x0063, B:19:0x006e, B:21:0x0082, B:18:0x0069, B:33:0x00d5), top: B:84:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0082 A[Catch: JSONException -> 0x01cd, TryCatch #0 {JSONException -> 0x01cd, blocks: (B:3:0x0004, B:5:0x0008, B:9:0x0021, B:11:0x002c, B:13:0x0040, B:23:0x0090, B:29:0x009b, B:32:0x00a9, B:34:0x00e6, B:38:0x00ff, B:44:0x010c, B:53:0x0130, B:62:0x0154, B:64:0x0164, B:65:0x016e, B:67:0x0178, B:68:0x0182, B:70:0x018a, B:71:0x0192, B:73:0x019e, B:74:0x01a8, B:76:0x01b0, B:77:0x01b8, B:79:0x01c4, B:56:0x0148, B:47:0x0123, B:10:0x0027, B:15:0x005f, B:17:0x0063, B:19:0x006e, B:21:0x0082, B:18:0x0069, B:33:0x00d5), top: B:84:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    public final void b(int i, Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        try {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                boolean z = false;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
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
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                String string2 = sharedPreferences.getString("OT_CMP_PC_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    return;
                }
                this.b = new JSONObject(string2);
                com.onetrust.otpublishers.headless.UI.UIProperty.e eVar2 = new com.onetrust.otpublishers.headless.UI.UIProperty.e(context);
                new t(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = k.m(eVar2.j(), new com.onetrust.otpublishers.headless.cmp.c(i, context).g(this.b));
            } else {
                this.b = oTPublishersHeadlessSDK.getLegacyPreferenceCenterData();
                this.a = new d0(context).c(i);
            }
            b0 b0Var = this.a;
            String str = b0Var.a;
            String strOptString = this.b.optString("PcBackgroundColor");
            String str2 = "#FFFFFF";
            if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    str = i == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str = strOptString;
                }
            }
            b0Var.a = str;
            b0 b0Var2 = this.a;
            String str3 = b0Var2.o;
            String strOptString2 = this.b.optString("PcButtonColor");
            if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    str3 = i == 11 ? "#80BE5A" : "#6CC04A";
                } else {
                    str3 = strOptString2;
                }
            }
            b0Var2.o = str3;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.a.q;
            String str4 = cVar.c;
            String strOptString3 = this.b.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                str2 = str4;
            } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                str2 = strOptString3;
            } else if (i != 11) {
                str2 = "#696969";
            }
            cVar.c = str2;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = this.a.r;
            if (com.onetrust.otpublishers.headless.Internal.d.v(hVar2.e())) {
                hVar2.g = this.b.optString("PCenterApplyFiltersText");
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(hVar2.f())) {
                hVar2.c = this.b.optString("PcButtonTextColor");
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(hVar2.b)) {
                hVar2.b = this.b.optString("PcButtonColor");
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.a.p;
            if (com.onetrust.otpublishers.headless.Internal.d.v(cVar2.e)) {
                cVar2.e = this.b.optString("PCenterCancelFiltersText");
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(cVar2.c)) {
                cVar2.c = this.b.optString("PcTextColor");
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = this.a.q;
            if (com.onetrust.otpublishers.headless.Internal.d.v(cVar3.c)) {
                cVar3.c = this.b.optString("PcTextColor");
            }
        } catch (JSONException e) {
            g0.a("failed to initialize SDK list filter data, e: ", e, 6, "OTSDKListFilter");
        }
    }
}
