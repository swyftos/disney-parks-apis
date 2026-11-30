package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.E;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.w;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g {
    public w a;
    public JSONObject b;

    public static JSONArray b(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                a(jSONArray, jSONArray2, i, new JSONObject());
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on parsing Categories list. Error msg = "), 6, "OTSDKListFilter");
                return jSONArray2;
            }
        }
        return jSONArray2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005f A[Catch: JSONException -> 0x01ce, TryCatch #0 {JSONException -> 0x01ce, blocks: (B:3:0x0004, B:5:0x0008, B:9:0x0021, B:11:0x002c, B:13:0x0040, B:23:0x0091, B:29:0x009c, B:32:0x00aa, B:34:0x00e7, B:38:0x0100, B:44:0x010d, B:53:0x0131, B:62:0x0155, B:64:0x0165, B:65:0x016f, B:67:0x0179, B:68:0x0183, B:70:0x018b, B:71:0x0193, B:73:0x019f, B:74:0x01a9, B:76:0x01b1, B:77:0x01b9, B:79:0x01c5, B:56:0x0149, B:47:0x0124, B:10:0x0027, B:14:0x005f, B:16:0x0063, B:18:0x006e, B:20:0x0082, B:17:0x0069, B:33:0x00d6), top: B:84:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0063 A[Catch: JSONException -> 0x01ce, TryCatch #0 {JSONException -> 0x01ce, blocks: (B:3:0x0004, B:5:0x0008, B:9:0x0021, B:11:0x002c, B:13:0x0040, B:23:0x0091, B:29:0x009c, B:32:0x00aa, B:34:0x00e7, B:38:0x0100, B:44:0x010d, B:53:0x0131, B:62:0x0155, B:64:0x0165, B:65:0x016f, B:67:0x0179, B:68:0x0183, B:70:0x018b, B:71:0x0193, B:73:0x019f, B:74:0x01a9, B:76:0x01b1, B:77:0x01b9, B:79:0x01c5, B:56:0x0149, B:47:0x0124, B:10:0x0027, B:14:0x005f, B:16:0x0063, B:18:0x006e, B:20:0x0082, B:17:0x0069, B:33:0x00d6), top: B:84:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0069 A[Catch: JSONException -> 0x01ce, TryCatch #0 {JSONException -> 0x01ce, blocks: (B:3:0x0004, B:5:0x0008, B:9:0x0021, B:11:0x002c, B:13:0x0040, B:23:0x0091, B:29:0x009c, B:32:0x00aa, B:34:0x00e7, B:38:0x0100, B:44:0x010d, B:53:0x0131, B:62:0x0155, B:64:0x0165, B:65:0x016f, B:67:0x0179, B:68:0x0183, B:70:0x018b, B:71:0x0193, B:73:0x019f, B:74:0x01a9, B:76:0x01b1, B:77:0x01b9, B:79:0x01c5, B:56:0x0149, B:47:0x0124, B:10:0x0027, B:14:0x005f, B:16:0x0063, B:18:0x006e, B:20:0x0082, B:17:0x0069, B:33:0x00d6), top: B:84:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0082 A[Catch: JSONException -> 0x01ce, TryCatch #0 {JSONException -> 0x01ce, blocks: (B:3:0x0004, B:5:0x0008, B:9:0x0021, B:11:0x002c, B:13:0x0040, B:23:0x0091, B:29:0x009c, B:32:0x00aa, B:34:0x00e7, B:38:0x0100, B:44:0x010d, B:53:0x0131, B:62:0x0155, B:64:0x0165, B:65:0x016f, B:67:0x0179, B:68:0x0183, B:70:0x018b, B:71:0x0193, B:73:0x019f, B:74:0x01a9, B:76:0x01b1, B:77:0x01b9, B:79:0x01c5, B:56:0x0149, B:47:0x0124, B:10:0x0027, B:14:0x005f, B:16:0x0063, B:18:0x006e, B:20:0x0082, B:17:0x0069, B:33:0x00d6), top: B:84:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    public final void a(int i, Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        try {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                boolean z = false;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                String string2 = sharedPreferences.getString("OT_CMP_PC_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    return;
                }
                this.b = new JSONObject(string2);
                E e = new E(context);
                new o(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e.e(), new com.onetrust.otpublishers.headless.cmp.c(i, context).a(this.b));
            } else {
                this.b = oTPublishersHeadlessSDK.getLegacyPreferenceCenterData();
                this.a = new y(context).a(i);
            }
            w wVar = this.a;
            String str = wVar.a;
            String strOptString = this.b.optString("PcBackgroundColor");
            String str2 = "#FFFFFF";
            if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    str = i == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str = strOptString;
                }
            }
            wVar.a = str;
            w wVar2 = this.a;
            String str3 = wVar2.o;
            String strOptString2 = this.b.optString("PcButtonColor");
            if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    str3 = i == 11 ? "#80BE5A" : "#6CC04A";
                } else {
                    str3 = strOptString2;
                }
            }
            wVar2.o = str3;
            C c = this.a.q;
            String str4 = c.c;
            String strOptString3 = this.b.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                str2 = str4;
            } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                str2 = strOptString3;
            } else if (i != 11) {
                str2 = "#696969";
            }
            c.c = str2;
            C0202c c0202c = this.a.r;
            if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d())) {
                c0202c.g = this.b.optString("PCenterApplyFiltersText");
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
                c0202c.c = this.b.optString("PcButtonTextColor");
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.b)) {
                c0202c.b = this.b.optString("PcButtonColor");
            }
            C c2 = this.a.p;
            if (com.onetrust.otpublishers.headless.Internal.d.d(c2.e)) {
                c2.e = this.b.optString("PCenterCancelFiltersText");
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(c2.c)) {
                c2.c = this.b.optString("PcTextColor");
            }
            C c3 = this.a.q;
            if (com.onetrust.otpublishers.headless.Internal.d.d(c3.c)) {
                c3.c = this.b.optString("PcTextColor");
            }
        } catch (JSONException e2) {
            C0164n.a("failed to initialize SDK list filter data, e: ", e2, 6, "OTSDKListFilter");
        }
    }

    public static ArrayList a(JSONArray jSONArray) {
        JSONArray jSONArrayB = b(jSONArray);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayB.length(); i++) {
            try {
                JSONObject jSONObject = jSONArrayB.getJSONObject(i);
                if (jSONObject.has("CustomGroupId")) {
                    arrayList.add(jSONObject.getString("CustomGroupId"));
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on parsing Categories list to get category string list. Error msg = "), 6, "OTSDKListFilter");
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0098 A[PHI: r5
  0x0098: PHI (r5v5 boolean) = (r5v4 boolean), (r5v9 boolean), (r5v9 boolean) binds: [B:19:0x0071, B:27:0x0092, B:28:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    public static void a(JSONArray jSONArray, JSONArray jSONArray2, int i, JSONObject jSONObject) {
        boolean z;
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strA = com.onetrust.otpublishers.headless.cmp.g.a.a("ShowSDKListLink", "showSDKListLink");
        String strA2 = com.onetrust.otpublishers.headless.cmp.g.a.a("SubGroups", "children");
        if (com.onetrust.otpublishers.headless.cmp.g.a || !jSONObject2.has(strA) || jSONObject2.getBoolean(strA)) {
            if (jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a.a("Type", "type")).equals("COOKIE") && jSONObject2.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a.a("FirstPartyCookies", "firstPartyCookies")).length() > 0 && (!jSONObject2.has(strA2) || jSONObject2.getJSONArray(strA2).length() <= 0)) {
                a(jSONArray2, jSONObject, jSONObject2);
            }
            boolean zOptBoolean = jSONObject2.optBoolean("ShowSubgroup", false);
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                zOptBoolean = jSONObject2.has(strA2) && jSONObject2.getJSONArray(strA2).length() > 0;
                if (jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a.a("Type", "type")).equals("COOKIE") && zOptBoolean) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (jSONObject2.has(strA2)) {
                JSONArray jSONArray3 = jSONObject2.getJSONArray(strA2);
                for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
                    Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("type", "cmpKeyName");
                    if (jSONObject4.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "type" : "Type").equals("COOKIE")) {
                        JSONObject jSONObject5 = jSONArray3.getJSONObject(i2);
                        Intrinsics.checkNotNullParameter("FirstPartyCookies", "nonCMPKeyName");
                        Intrinsics.checkNotNullParameter("firstPartyCookies", "cmpKeyName");
                        if (jSONObject5.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "firstPartyCookies" : "FirstPartyCookies").length() > 0) {
                            if (zOptBoolean) {
                                a(jSONArray2, jSONObject3, jSONArray3.getJSONObject(i2));
                            } else {
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    a(jSONArray2, new JSONObject(), jSONObject2);
                }
            }
        }
    }

    public static void a(JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        jSONObject.put("GroupName", n.a(jSONObject2));
        Intrinsics.checkNotNullParameter("CustomGroupId", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupId", "cmpKeyName");
        jSONObject.put("CustomGroupId", jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "groupId" : "CustomGroupId"));
        jSONArray.put(jSONObject);
    }
}
