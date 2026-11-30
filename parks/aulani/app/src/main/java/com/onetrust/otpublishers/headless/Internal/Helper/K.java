package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class K {
    public final SharedPreferences a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g b;
    public final JSONObject c = new JSONObject();
    public final Context d;

    /* JADX WARN: Code duplicated, block: B:10:0x005b  */
    /* JADX WARN: Code duplicated, block: B:12:0x005f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0065  */
    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    public K(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        this.d = context;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
        this.a = sharedPreferences;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
    }

    public final int a(String str, boolean z) {
        String string = this.a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        C0154d.a("SDK Status Object - ", 4, string, "SdkListHelper");
        try {
            JSONObject jSONObject = this.c;
            return (jSONObject == null || !jSONObject.has(str)) ? a(str, string, z) : this.c.getInt(str);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while getting sdk status "), 6, "SdkListHelper");
            return -1;
        }
    }

    public final void b(String str, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject(this.a.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
            if (!jSONObject.has(str) || 2 == jSONObject.getInt(str)) {
                return;
            }
            this.c.put(str, z ? 1 : 0);
            OTLogger.a("SdkListHelper", 4, "Updated SDK status for  - " + str + " To " + this.c.get(str));
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while updating sdk status "), 6, "SdkListHelper");
        }
    }

    public final void c(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            try {
                a(this.c, jSONObject);
            } catch (JSONException e) {
                e = e;
                C0159i.a(e, new StringBuilder("Error while Saving sdk status "), 6, "SdkListHelper");
            }
        } catch (JSONException e2) {
            e = e2;
            jSONObject = null;
        }
        if (jSONObject != null) {
            C0157g.a(jSONObject, this.a.edit(), "OT_INTERNAL_SDK_STATUS_MAP");
        }
    }

    public final int a(String str, String str2, boolean z) {
        Integer numValueOf;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            JSONObject jSONObject = new JSONObject(str2);
            if (!str2.contains(str)) {
                String strA = a(str);
                numValueOf = strA != null ? Integer.valueOf(this.b.a(strA)) : null;
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                C0154d.a("Invalid SDK_ID passed - ", 4, str, "SdkListHelper");
                return -1;
            }
            if (jSONObject.getInt(str) == 2) {
                return z ? 2 : 1;
            }
            OTLogger.a("SdkListHelper", 4, "SDK_ID " + str + "  Status " + jSONObject.get(str));
            return jSONObject.getInt(str);
        }
        String strA2 = a(str);
        numValueOf = strA2 != null ? Integer.valueOf(this.b.a(strA2)) : null;
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    public final JSONArray b(String str) {
        String strF = com.onetrust.otpublishers.headless.cmp.g.f(this.d);
        JSONArray jSONArray = new JSONArray();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(strF)) {
            try {
                JSONObject jSONObject = new JSONObject(strF);
                if (jSONObject.has(str)) {
                    return new JSONArray(jSONObject.get(str).toString());
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error while fetching Sdks by group : "), 6, "SdkListHelper");
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0079  */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0147  */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:58:0x015b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0165  */
    /* JADX WARN: Code duplicated, block: B:63:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    public final void a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String string;
        long j;
        K k;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        K k2 = this;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int i = jSONObject.getInt(next);
            if (jSONObject2.has(next)) {
                int i2 = jSONObject2.getInt(next);
                Context context = k2.d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                Iterator<String> it = itKeys;
                if (z2) {
                    if (z2) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                        z = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            z = true;
                        } else {
                            aVar = null;
                            z = false;
                        }
                    }
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        z = false;
                        hVar = null;
                    }
                }
                int i3 = 0;
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z3) {
                    if (z3) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA = C0152b.a("activeprofileId = ", string3, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        String strD = dVar.d(string3);
                        if (strD == null) {
                            strD = dVar.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA, strD, context, 0));
                    } else {
                        i3 = 0;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    }
                    string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        j = 0;
                    } else {
                        j = Long.parseLong(string);
                    }
                    if (0 != j) {
                        if (i2 != i) {
                            jSONObject2.put(next, i);
                            k = this;
                            new r(k.d).a(i, next);
                        } else {
                            k2 = this;
                        }
                        itKeys = it;
                    } else {
                        k = this;
                        jSONObject2.put(next, i);
                        new r(k.d).a(i, next);
                    }
                    k2 = k;
                    itKeys = it;
                } else {
                    aVar = aVar;
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strD2 = dVar2.d(string4);
                    if (strD2 == null) {
                        strD2 = dVar2.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb, strD2, context, 0));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z) {
                        sharedPreferences = hVar;
                    }
                } else if (z) {
                    sharedPreferences = hVar;
                }
                string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    j = 0;
                } else {
                    j = Long.parseLong(string);
                }
                if (0 != j) {
                    if (i2 != i) {
                        jSONObject2.put(next, i);
                        k = this;
                        new r(k.d).a(i, next);
                    } else {
                        k2 = this;
                    }
                    itKeys = it;
                } else {
                    k = this;
                    jSONObject2.put(next, i);
                    new r(k.d).a(i, next);
                }
                k2 = k;
                itKeys = it;
            }
        }
    }

    public final String a(String str) {
        String strF = com.onetrust.otpublishers.headless.cmp.g.f(this.d);
        String str2 = "";
        if (strF.isEmpty()) {
            OTLogger.a("SdkListHelper", 3, "Empty sdkMap found");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strF);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.get(next).toString().contains(str)) {
                    str2 = next;
                }
            }
            return str2;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while fetching groupId by sdkId : "), 6, "SdkListHelper");
            return str2;
        }
    }

    public final void a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        int iA;
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.getJSONObject("culture").getJSONObject("DomainData").has("Groups")) {
            JSONArray jSONArray2 = jSONObject.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
            if (jSONArray2.length() > 0) {
                String string = this.a.getString("OTT_INTERNAL_SDK_GROUP_MAP", null);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject2 = new JSONObject(string);
                } else {
                    jSONObject2 = new JSONObject();
                }
                String string2 = this.a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    jSONObject3 = new JSONObject(string2);
                } else {
                    jSONObject3 = new JSONObject();
                }
                boolean zShouldShowBanner = new OTPublishersHeadlessSDK(this.d).shouldShowBanner();
                for (int i = 0; i < jSONArray2.length(); i++) {
                    ArrayList arrayList = new ArrayList();
                    if ((!jSONArray2.getJSONObject(i).has("ShowSDKListLink") || jSONArray2.getJSONObject(i).getBoolean("ShowSDKListLink")) && jSONArray2.getJSONObject(i).getJSONArray("FirstPartyCookies").length() > 0) {
                        for (int i2 = 0; i2 < jSONArray2.getJSONObject(i).getJSONArray("FirstPartyCookies").length(); i2++) {
                            String strOptString = jSONArray2.getJSONObject(i).getJSONArray("FirstPartyCookies").getJSONObject(i2).optString("SdkId");
                            arrayList.add(strOptString);
                            if (jSONArray2.getJSONObject(i).optString("Status").contains("always")) {
                                iA = 2;
                            } else {
                                iA = !zShouldShowBanner ? a(strOptString, true) : -1;
                                if (zShouldShowBanner || -1 == iA || 2 == iA) {
                                    iA = !jSONArray2.getJSONObject(i).optString("Status").equals("inactive") ? 1 : 0;
                                }
                            }
                            jSONObject3.put(strOptString, iA);
                            jSONObject2.put(jSONArray2.getJSONObject(i).optString("CustomGroupId"), arrayList);
                        }
                        OTLogger.a("SdkListHelper", 4, "Saving SDK Status map = " + jSONObject3);
                        this.a.edit().putString("OT_INTERNAL_SDK_STATUS_MAP", !(jSONObject3 instanceof JSONObject) ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3)).apply();
                        jSONArray.put(jSONObject2);
                    }
                }
                C0157g.a(jSONObject2, this.a.edit(), "OTT_INTERNAL_SDK_GROUP_MAP");
            }
        }
    }

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, String str, boolean z) {
        JSONArray jSONArrayB = b(str);
        for (int i = 0; i < jSONArrayB.length(); i++) {
            try {
                oTPublishersHeadlessSDK.updateSDKConsentStatus(jSONArrayB.get(i).toString(), z);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error while Updating consent of SDK "), 6, "SdkListHelper");
            }
        }
    }

    public final void a(List<String> list, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : list) {
            JSONArray jSONArrayB = b(str);
            int purposeConsentLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(str);
            int length = jSONArrayB.length();
            if (length == 1) {
                int consentStatusForSDKId = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArrayB.optString(0));
                if (purposeConsentLocal != consentStatusForSDKId) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(str, consentStatusForSDKId == 1, true);
                }
            } else {
                for (int i = 1; i < length; i++) {
                    int consentStatusForSDKId2 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArrayB.optString(i - 1));
                    int consentStatusForSDKId3 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArrayB.optString(i));
                    if (consentStatusForSDKId2 != consentStatusForSDKId3) {
                        break;
                    }
                    if (i == length - 1) {
                        oTPublishersHeadlessSDK.updatePurposeConsent(str, consentStatusForSDKId3 == 1, true);
                    }
                }
            }
        }
    }
}
