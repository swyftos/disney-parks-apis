package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.A;
import com.onetrust.otpublishers.headless.Internal.Helper.C0157g;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0165o;
import com.onetrust.otpublishers.headless.Internal.Helper.C0167q;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Helper.r;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.cmp.api.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public final Context a;
    public final SharedPreferences b;

    /* JADX WARN: Code duplicated, block: B:10:0x0069  */
    /* JADX WARN: Code duplicated, block: B:12:0x006d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0084  */
    /* JADX WARN: Code duplicated, block: B:17:0x0090  */
    public a(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        this.a = context;
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        this.b = sharedPreferences;
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 == null || string2.length() == 0) {
            return;
        }
        new JSONObject(string2);
    }

    public final void a(String str) {
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(str, "otDataValue");
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_BANNER_DATA", str).apply();
            sharedPreferences.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", System.currentTimeMillis()).apply();
        }
        Context context = this.a;
        A a = context != null ? new A(context) : null;
        OTGeolocationModel oTGeolocationModelA = a != null ? a.a(2) : null;
        f(str);
        boolean z2 = false;
        a(str, false);
        e(str);
        if (str.length() != 0) {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("bannerUIData") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("bannerUIData")) != null) {
                I.a(this.a, jSONObjectOptJSONObject);
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(this.a) < 1) {
            com.onetrust.otpublishers.headless.Internal.d.a(0, this.a);
        }
        if (a == null) {
            z = true;
        } else {
            OTGeolocationModel oTGeolocationModelA2 = a.a(2);
            if (oTGeolocationModelA2 == null) {
                OTLogger.a("GLDataHandler", 4, "No current downloaded location found, geo change detected.");
            } else if (oTGeolocationModelA == null) {
                OTLogger.a("GLDataHandler", 4, "No previously saved location found, geo change detected.");
            } else {
                String str2 = oTGeolocationModelA2.country;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = oTGeolocationModelA2.state;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = oTGeolocationModelA.country;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = oTGeolocationModelA.state;
                String str6 = str5 != null ? str5 : "";
                z = (str4.equalsIgnoreCase(str2) && str6.equalsIgnoreCase(str3)) ? false : true;
                if (z) {
                    OTLogger.a("GLDataHandler", 4, "Geolocation change detected. Previous: " + str4 + "/" + str6 + ", New: " + str2 + "/" + str3);
                } else {
                    OTLogger.a("GLDataHandler", 4, "No geolocation change detected. PC/Vendor data preserved.");
                }
            }
            z = true;
        }
        if (z) {
            OTLogger.a("otSDKCMPFlowLog", 3, "OT_CMP_PC_DATA_FETCH_REQUIRED set to true.");
            SharedPreferences sharedPreferences2 = this.b;
            Intrinsics.checkNotNull(sharedPreferences2);
            sharedPreferences2.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true).apply();
            SharedPreferences sharedPreferences3 = this.b;
            Intrinsics.checkNotNull(sharedPreferences3);
            sharedPreferences3.edit().remove("OT_CMP_PC_DATA").apply();
            SharedPreferences sharedPreferences4 = this.b;
            Intrinsics.checkNotNull(sharedPreferences4);
            sharedPreferences4.edit().remove("OT_CMP_ACTIVE_VL").apply();
            SharedPreferences sharedPreferences5 = this.b;
            Intrinsics.checkNotNull(sharedPreferences5);
            sharedPreferences5.edit().remove("OT_CMP_ACTIVE_GOOGLE_VL").apply();
            SharedPreferences sharedPreferences6 = this.b;
            Intrinsics.checkNotNull(sharedPreferences6);
            sharedPreferences6.edit().remove("OT_CMP_ACTIVE_GENERAL_VL").apply();
            OTLogger.a("otSDKCMPFlowLog", 3, "PC and Vendor data cleared due to geolocation change.");
        } else {
            SharedPreferences sharedPreferences7 = this.b;
            Intrinsics.checkNotNull(sharedPreferences7);
            sharedPreferences7.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true).apply();
            OTLogger.a("otSDKCMPFlowLog", 3, "No geolocation change detected, PC/Vendor data retained.");
        }
        Context context2 = this.a;
        if (context2 != null) {
            int iC = g.c(context2);
            if (5 <= iC && iC < 8) {
                z2 = true;
            }
            if (!z2 || g.h(context2)) {
                return;
            }
            g.a(7, context2);
        }
    }

    public final void b(String str) {
        A a;
        OTGeolocationModel oTGeolocationModelA;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(str, "consentApiResponse");
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("OT_CMP_CONSENT_API_RESPONSE_DATA", str)) != null) {
            editorPutString.apply();
        }
        f(str);
        a(str, true);
        Context context = this.a;
        if (context != null && (oTGeolocationModelA = (a = new A(context)).a(2)) != null) {
            a.a(oTGeolocationModelA.country, 3, oTGeolocationModelA.state);
            OTLogger.a("GLDataHandler", 4, "Consent given location saved as country:" + oTGeolocationModelA.country + " state:" + oTGeolocationModelA.state);
        }
        SharedPreferences sharedPreferences2 = this.b;
        String string = sharedPreferences2 != null ? sharedPreferences2.getString("OT_CMP_GCM_DATA", "") : null;
        if (string == null || string.length() == 0) {
            OTLogger.a("OTCMP", 4, "GCM disabled in admin settings, not setting consent to Firebase.");
        } else {
            new com.onetrust.otpublishers.headless.gcm.b().a(this.a);
        }
    }

    public final void c(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("generalVendors")) {
            Context context = this.a;
            Intrinsics.checkNotNull(context);
            new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).c.a(false);
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("generalVendors");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
            Context context2 = this.a;
            Intrinsics.checkNotNull(context2);
            new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2).c.a(false);
            return;
        }
        OTLogger.a("OTCMP", "parse general VendorData: " + jSONObject2);
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        sharedPreferences.edit().putString("OT_CMP_ACTIVE_GENERAL_VL", !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
        Context context3 = this.a;
        Intrinsics.checkNotNull(context3);
        new com.onetrust.otpublishers.headless.Internal.Preferences.g(context3).c.a(true);
        if (jSONObject.has("vendorListUIData")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("vendorListUIData");
            if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTVendorListMode.GENERAL);
                if (jSONObject4.has("showTogglesForGeneralVendors")) {
                    Context context4 = this.a;
                    Intrinsics.checkNotNull(context4);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.g(context4).c.b(jSONObject4.optBoolean("showTogglesForGeneralVendors", false));
                }
            }
        }
    }

    public final void d(JSONObject jSONObject) {
        if (!jSONObject.has("googleVendors")) {
            a();
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.getJSONObject("googleVendors").optJSONObject("vendors");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            a();
            return;
        }
        OTLogger.a("OTCMP", "parse google VendorData: " + jSONObjectOptJSONObject);
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        sharedPreferences.edit().putString("OT_CMP_ACTIVE_GOOGLE_VL", !(jSONObjectOptJSONObject instanceof JSONObject) ? jSONObjectOptJSONObject.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject)).apply();
        Context context = this.a;
        Intrinsics.checkNotNull(context);
        C0167q.a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e(String str) throws NoWhenBranchMatchedException {
        String string;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("prompts");
                if (jSONObjectOptJSONObject != null) {
                    OTLogger.a("OTCMP", "Storing prompts data in savePrompts");
                    if (jSONObjectOptJSONObject instanceof JSONObject) {
                        JSONObject jSONObject = jSONObjectOptJSONObject;
                        string = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject);
                    } else {
                        string = jSONObjectOptJSONObject.toString();
                    }
                    editorEdit.putString("OT_CMP_PROMPTS_DATA", string);
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("googleAd");
                    if (jSONObjectOptJSONObject2 != null) {
                        Intrinsics.checkNotNull(jSONObjectOptJSONObject2);
                        a(jSONObjectOptJSONObject2);
                    }
                } else {
                    OTLogger.a("OTCMP", "No 'prompts' object found in data, removing stored prompts data.");
                    editorEdit.remove("OT_CMP_PROMPTS_DATA");
                }
                editorEdit.apply();
                Unit unit = Unit.INSTANCE;
            } catch (JSONException e) {
                OTLogger.c("OTCMP", "Error parsing otDataValue in savePrompts: " + e.getMessage() + ". Stored prompts data will not be changed.");
            }
        }
    }

    public final JSONObject f() {
        String string;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (string = sharedPreferences.getString("OT_CMP_UCP_DATA", null)) != null && string.length() != 0) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.c("OTCMP", "Error parsing ucp data: " + e.getMessage());
            }
        }
        return null;
    }

    public final void g(String str) throws JSONException {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            C0165o.a(sharedPreferences, "OT_CMP_UCP_DATA", str);
        }
        OTLogger.a("OTCMP", 3, "UCP data saved successfully");
        a(str, false);
    }

    public final void f(String str) throws JSONException {
        Context context = this.a;
        if (context != null) {
            JSONObject jSONObject = new JSONObject(str);
            SharedPreferences sharedPreferences = this.b;
            SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
            String strOptString = jSONObject.optString("otConsentString");
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_OT_CONSENT_STR", strOptString);
            }
            OTLogger.a("OTCMP", "consent string from response - " + strOptString);
            String strOptString2 = jSONObject.optString("receipt");
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_CONSENT_RECEIPT", strOptString2);
            }
            f(jSONObject.optJSONObject("appConfig"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("storageKeys");
            if (jSONObjectOptJSONObject != null) {
                com.onetrust.otpublishers.headless.Internal.Preferences.b bVar = new com.onetrust.otpublishers.headless.Internal.Preferences.b(context);
                com.onetrust.otpublishers.headless.Internal.Preferences.b.a(context);
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    if (StringsKt.startsWith$default(next, "IAB", false, 2, (Object) null)) {
                        Object obj = jSONObjectOptJSONObject.get(next);
                        if (obj instanceof Integer) {
                            bVar.a(((Number) obj).intValue(), next);
                            OTLogger.a("OTCMP", next + " : " + obj);
                        } else if (obj instanceof String) {
                            String str2 = (String) obj;
                            bVar.a(next, str2);
                            if (editorEdit != null) {
                                a(next, editorEdit, str2);
                            }
                            OTLogger.a("OTCMP", next + " : " + obj);
                        } else if (obj instanceof Boolean) {
                            bVar.a(com.onetrust.otpublishers.headless.cmp.consent.b.a(((Boolean) obj).booleanValue()), next);
                            OTLogger.a("OTCMP", next + " : " + obj);
                        }
                    }
                    if (next.equals("OT_AlwaysActiveIds")) {
                        JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(next);
                        Intrinsics.checkNotNull(jSONObject2);
                        b(jSONObject2);
                    }
                }
            }
            if (editorEdit != null) {
                editorEdit.apply();
            }
        }
    }

    public final void b(JSONObject jSONObject) {
        String string;
        String string2;
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("groups");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdks");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    jSONObject2.put(jSONArrayOptJSONArray.get(i).toString(), 2);
                }
            }
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    jSONObject3.put(jSONArrayOptJSONArray2.get(i2).toString(), 2);
                }
            }
            SharedPreferences sharedPreferences = this.b;
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                Intrinsics.checkNotNullExpressionValue(editorEdit, "editor");
                if (jSONObject2 instanceof JSONObject) {
                    string = JSONObjectInstrumentation.toString(jSONObject2);
                } else {
                    string = jSONObject2.toString();
                }
                editorEdit.putString("OT_CMP_ALWAYS_ACTIVE_GROUPS", string);
                if (jSONObject3 instanceof JSONObject) {
                    string2 = JSONObjectInstrumentation.toString(jSONObject3);
                } else {
                    string2 = jSONObject3.toString();
                }
                editorEdit.putString("OT_CMP_ALWAYS_ACTIVE_SDKS", string2);
                editorEdit.apply();
            }
            OTLogger.a("OTCMP", "save always active groups : " + jSONObject2);
            OTLogger.a("OTCMP", "save always active SDKs : " + jSONObject3);
        } catch (JSONException e) {
            OTLogger.c("OTCMP", "JSON parsing error in always active IDs: " + e.getMessage());
        } catch (Exception e2) {
            OTLogger.c("OTCMP", "Unexpected error in always active IDs: " + e2.getMessage());
        }
    }

    public final void d(String str) throws JSONException {
        if (str != null) {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).getJSONObject("pcUIData").getJSONObject("purposeTree").optJSONArray("purposes");
            new JSONObject();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            SharedPreferences sharedPreferences = this.b;
            SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
            if (jSONArrayOptJSONArray != null) {
                Intrinsics.checkNotNull(jSONArrayOptJSONArray);
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject5 = jSONArrayOptJSONArray.getJSONObject(i);
                    c(jSONObject, jSONObject5);
                    b(jSONObject5, jSONObject3);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject5.optJSONArray("children");
                    Intrinsics.checkNotNull(jSONObject5);
                    a(jSONObject5, jSONObject2);
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray2)) {
                        JSONArray jSONArray = new JSONArray();
                        Intrinsics.checkNotNull(jSONArrayOptJSONArray2);
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            JSONObject jSONObject6 = jSONArrayOptJSONArray2.getJSONObject(i2);
                            c(jSONObject, jSONObject6);
                            Intrinsics.checkNotNull(jSONObject6);
                            a(jSONObject6, jSONObject2);
                            b(jSONObject6, jSONObject3);
                            jSONArray.put(jSONObject6.optString("groupId"));
                        }
                        jSONObject4.put(jSONObject5.optString("groupId"), jSONArray);
                    }
                }
                if (editorEdit != null) {
                    editorEdit.putString("OT_CMP_PC_GROUPS", !(jSONArrayOptJSONArray instanceof JSONArray) ? jSONArrayOptJSONArray.toString() : JSONArrayInstrumentation.toString(jSONArrayOptJSONArray));
                }
            }
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray) && editorEdit != null) {
                JSONArray jSONArray2 = new JSONArray();
                editorEdit.putString("OT_CMP_PC_GROUPS", !(jSONArray2 instanceof JSONArray) ? jSONArray2.toString() : JSONArrayInstrumentation.toString(jSONArray2));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_VENDOR_COUNT_FOR_CATEGORIES", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_SDKS_ID_NAME_MAP", !(jSONObject3 instanceof JSONObject) ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_INTERNAL_SDK_GROUP_MAP", !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
            }
            if (editorEdit != null) {
                editorEdit.putString("OT_CMP_PARENT_SUBGROUP_MAP_WITH_TOGGLES", !(jSONObject4 instanceof JSONObject) ? jSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObject4));
            }
            OTLogger.a("OTCMP", "save vendor count map: " + jSONObject);
            OTLogger.a("OTCMP", "save sdks : " + jSONObject3);
            OTLogger.a("OTCMP", "save sdk map with groups : " + jSONObject2);
            OTLogger.a("OTCMP", "save parent - child map with toggles : " + jSONObject4);
            if (editorEdit != null) {
                editorEdit.apply();
            }
        }
    }

    public final JSONObject c() {
        try {
            SharedPreferences sharedPreferences = this.b;
            Intrinsics.checkNotNull(sharedPreferences);
            String string = sharedPreferences.getString("OT_CMP_ACTIVE_GOOGLE_VL", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error while getting culture data json on getGoogleVendorsData, err: " + e.getMessage());
        }
        return new JSONObject();
    }

    public final JSONObject e() {
        String string;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null && (string = sharedPreferences.getString("OT_CMP_PROMPTS_DATA", null)) != null && string.length() != 0) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.c("OTCMP", "Error parsing prompts data: " + e.getMessage());
            }
        }
        return null;
    }

    public final void e(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("iab2V2Vendors")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("iab2V2Vendors");
            if (jSONObject2.has("vendors")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("vendors");
                OTLogger.a("OTCMP", "parse IAB VendorData: " + jSONObject3);
                SharedPreferences sharedPreferences = this.b;
                Intrinsics.checkNotNull(sharedPreferences);
                C0157g.a(jSONObject3, sharedPreferences.edit(), "OT_CMP_ACTIVE_VL");
            }
            Intrinsics.checkNotNull(jSONObject2);
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("purposes");
            if (jSONObjectOptJSONObject != null) {
                jSONObject4.put("purposes", jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("specialPurposes");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObject4.put("specialPurposes", jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("specialFeatures");
            if (jSONObjectOptJSONObject3 != null) {
                jSONObject4.put("specialFeatures", jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("features");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObject4.put("features", jSONObjectOptJSONObject4);
            }
            SharedPreferences sharedPreferences2 = this.b;
            Intrinsics.checkNotNull(sharedPreferences2);
            sharedPreferences2.edit().putString("OT_CMP_PURPOSE_LIST_FOR_VENDOR_DETAILS", !(jSONObject4 instanceof JSONObject) ? jSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObject4)).apply();
            if (jSONObject2.has("iabDataCategories")) {
                SharedPreferences sharedPreferences3 = this.b;
                Intrinsics.checkNotNull(sharedPreferences3);
                SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
                JSONObject jSONObject5 = jSONObject2.getJSONObject("iabDataCategories");
                editorEdit.putString("OT_CMP_DATA_DECLARATION_CATEGORIES", !(jSONObject5 instanceof JSONObject) ? jSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObject5)).apply();
            }
        }
    }

    public static void c(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 == null || !jSONObject2.has("vendorsLinkedInfo")) {
            return;
        }
        String string = jSONObject2.getString("vendorsLinkedInfo");
        Intrinsics.checkNotNull(string);
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = string.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "filterTo(StringBuilder(), predicate).toString()");
        jSONObject.put(jSONObject2.optString("groupId"), string2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        Context context;
        String str;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(OTVendorListMode.GENERAL);
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("enableConsent", false) && (context = this.a) != null && com.onetrust.otpublishers.headless.Internal.d.g(context)) {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            Intrinsics.checkNotNullExpressionValue(advertisingIdInfo, "getAdvertisingIdInfo(...)");
            boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
            if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).c(zIsLimitAdTrackingEnabled)) {
                if (zIsLimitAdTrackingEnabled) {
                    str = OTConsentInteractionType.GOOGLE_ADS_CONFIRM;
                } else if (!zIsLimitAdTrackingEnabled) {
                    str = OTConsentInteractionType.GOOGLE_ADS_OPT_OUT;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                OTLogger.a("OTCMP", "Google Ad consent status updated: " + (zIsLimitAdTrackingEnabled ? "Confirmed" : "Opted Out") + ", Interaction Type: " + str + ", Environment: " + g.a.a());
                new o(context).a(str, g.a.a(), false, false);
            }
        }
    }

    public final JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        SharedPreferences sharedPreferences = this.b;
        String string = sharedPreferences != null ? sharedPreferences.getString("OT_CMP_PC_GROUPS", "") : null;
        return (string == null || string.length() == 0) ? jSONArray : new JSONArray(string);
    }

    public static void a(String str, SharedPreferences.Editor editor, String str2) {
        if (StringsKt.equals(str, OTIABTCFKeys.IABTCF_TCSTRING, true) || StringsKt.equals(str, OTGppKeys.IAB_GPP_TCFEU2_STRING, true) || StringsKt.equals(str, OTGppKeys.IAB_GPP_HDR_GPP_STRING, true) || StringsKt.equals(str, OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, true)) {
            editor.putString(str, str2);
            if (StringsKt.equals(str, OTGppKeys.IAB_GPP_HDR_GPP_STRING, true)) {
                OTLogger.a("OTCMP", "Gpp string: " + str2 + " ");
            }
        }
        if (StringsKt.equals(str, "IABGPP_TCFEU2_AddtlConsent", true)) {
            editor.putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009b  */
    /* JADX WARN: Code duplicated, block: B:22:0x009f  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    public final void a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        JSONObject jSONObjectOptJSONObject;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Intrinsics.checkNotNullParameter(str, "responseBody");
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_PC_DATA", str).apply();
            sharedPreferences.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", System.currentTimeMillis()).apply();
        }
        e(str);
        if (str != null && str.length() != 0 && (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("appConfig")) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("templateType");
            Context context = this.a;
            Intrinsics.checkNotNull(context);
            boolean z = false;
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = g.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (z2) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string);
                } else {
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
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
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                }
            }
            if (g.a && z) {
                sharedPreferences2 = aVar;
            } else if (z) {
                sharedPreferences2 = hVar;
            }
            C0165o.a(sharedPreferences2, "OT_TEMPLATE_TYPE", strOptString);
        }
        d(str);
        f(str);
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.reInitiateLocalVariable();
        }
    }

    public final void g(JSONObject jSONObject) throws JSONException {
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            return;
        }
        Intrinsics.checkNotNull(jSONObject);
        if (jSONObject.has("purposes")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("purposes");
            JSONObject jSONObject2 = new JSONObject();
            Intrinsics.checkNotNull(jSONArrayOptJSONArray);
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                String strOptString = jSONObject3.optString("id");
                JSONArray jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("customPreferences");
                JSONObject jSONObject4 = new JSONObject();
                Intrinsics.checkNotNull(jSONArrayOptJSONArray2);
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray2)) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject jSONObject5 = jSONArrayOptJSONArray2.getJSONObject(i2);
                        String strOptString2 = jSONObject5.optString("id");
                        JSONArray jSONArrayOptJSONArray3 = jSONObject5.optJSONArray("options");
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray3)) {
                            JSONArray jSONArray = new JSONArray();
                            int length3 = jSONArrayOptJSONArray3.length();
                            for (int i3 = 0; i3 < length3; i3++) {
                                jSONArray.put(jSONArrayOptJSONArray3.getJSONObject(i3).optString("id"));
                            }
                            jSONObject4.put(strOptString2, jSONArray);
                        }
                    }
                    jSONObject2.put(strOptString, jSONObject4);
                }
            }
            Context context = this.a;
            Intrinsics.checkNotNull(context);
            C0157g.a(jSONObject2, new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER").b().edit(), "OT_CMP_UCP_HIERARCHY");
            OTLogger.a("OTCMP", "saveUCPurposeHierarchyData: " + jSONObject2);
        }
    }

    public final void c(String str) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(str, "consentApiResponse");
        JSONObject jSONObject = new JSONObject(str);
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strOptString = jSONObject.optString("otConsentString");
        editorEdit.putString("OT_CMP_OT_CONSENT_STR", strOptString);
        OTLogger.a("OTCMP", "consent string from response - " + strOptString);
        editorEdit.putString("OT_CMP_CONSENT_RECEIPT", jSONObject.optString("receipt"));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("storageKeys");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("OT_UCPConsents")) != null) {
            Intrinsics.checkNotNull(jSONObjectOptJSONObject);
            editorEdit.putString("OT_CMP_UCP_CONSENT_STATUS", !(jSONObjectOptJSONObject instanceof JSONObject) ? jSONObjectOptJSONObject.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject));
            OTLogger.a("OTCMP", "UCP: consent saved from API response as " + jSONObjectOptJSONObject);
        }
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0066  */
    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0070  */
    /* JADX WARN: Code duplicated, block: B:16:0x0081  */
    /* JADX WARN: Code duplicated, block: B:18:0x008f  */
    public final void a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        sharedPreferences.edit().remove("OT_CMP_ACTIVE_GOOGLE_VL").apply();
        Context context = this.a;
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (z2) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string);
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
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
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences2 = aVar;
        } else if (z) {
            sharedPreferences2 = hVar;
        }
        sharedPreferences2.edit().remove("OT_GOOGLE_VENDORS_ENABLED_STATE").apply();
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "purposesItem");
        Intrinsics.checkNotNullParameter(jSONObject2, "sdkGroupObj");
        ArrayList arrayList = new ArrayList();
        if (!jSONObject.has("firstPartyCookies") || jSONObject.getJSONArray("firstPartyCookies").length() <= 0) {
            return;
        }
        String strOptString = jSONObject.optString("groupId");
        int length = jSONObject.getJSONArray("firstPartyCookies").length();
        for (int i = 0; i < length; i++) {
            String strOptString2 = jSONObject.getJSONArray("firstPartyCookies").getJSONObject(i).optString("sdkId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            arrayList.add(strOptString2);
        }
        jSONObject2.put(strOptString, new JSONArray((Collection) arrayList));
    }

    public final void a(String str, boolean z) throws JSONException {
        Iterator<String> itKeys;
        if (str == null || str.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("storageKeys");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_GroupConsents") : null;
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNull(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
            if (z) {
                JSONObject jSONObject2 = new JSONObject();
                SharedPreferences sharedPreferences2 = this.b;
                Intrinsics.checkNotNull(sharedPreferences2);
                String string = sharedPreferences2.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                SharedPreferences sharedPreferences3 = this.b;
                Intrinsics.checkNotNull(sharedPreferences3);
                String string2 = sharedPreferences3.getString("OT_CMP_LAST_CONSENTED_DATE", "");
                if (string != null && string.length() != 0) {
                    Intrinsics.checkNotNull(string2);
                    if (string2.length() > 0) {
                        JSONObject jSONObject3 = new JSONObject(string);
                        if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                            Intrinsics.checkNotNull(itKeys);
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                int i = jSONObjectOptJSONObject2.getInt(next);
                                if (jSONObject3.optInt(next, -1) != i) {
                                    jSONObject2.put(next, i);
                                }
                            }
                        }
                    }
                }
                Intrinsics.checkNotNull(string2);
                if (string2.length() == 0 && jSONObjectOptJSONObject2 != null) {
                    jSONObject2 = jSONObjectOptJSONObject2;
                }
                if (jSONObject2.length() > 0) {
                    new r(this.a).c(jSONObject2);
                }
            } else if (jSONObjectOptJSONObject2 != null) {
                new r(this.a).c(jSONObjectOptJSONObject2);
            }
            if (jSONObjectOptJSONObject != null) {
                editorEdit.putString("OT_CMP_LAST_CONSENTED_DATE", jSONObjectOptJSONObject.optString("OT_LastConsentedDate"));
            }
            editorEdit.putString("OT_CMP_CONSENT_STATUS_MAP", String.valueOf(jSONObjectOptJSONObject2));
            OTLogger.a("OTCMP", "saved consent map with status: " + jSONObjectOptJSONObject2);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_GroupLIConsents") : null;
        if (jSONObjectOptJSONObject3 != null) {
            editorEdit.putString("OT_CMP_LI_STATUS_MAP", !(jSONObjectOptJSONObject3 instanceof JSONObject) ? jSONObjectOptJSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3));
            OTLogger.a("OTCMP", "save leg int purpose ids: " + jSONObjectOptJSONObject3);
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_SdkConsents") : null;
        if (jSONObjectOptJSONObject4 != null) {
            editorEdit.putString("OT_CMP_SDK_IDS", !(jSONObjectOptJSONObject4 instanceof JSONObject) ? jSONObjectOptJSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject4));
            OTLogger.a("OTCMP", "save sdk id with status: " + jSONObjectOptJSONObject4);
            new r(this.a).a(jSONObjectOptJSONObject4);
        }
        editorEdit.apply();
        g(jSONObject.optJSONObject("ucPurposesData"));
        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("OT_UCPConsents") : null;
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject5)) {
            JSONArray jSONArrayNames = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.names() : null;
            Intrinsics.checkNotNull(jSONArrayNames);
            int length = jSONArrayNames.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject4 = jSONObjectOptJSONObject5.getJSONObject(jSONArrayNames.get(i2).toString());
                if (!jSONObject4.has("userConsentStatus")) {
                    jSONObject4.put("userConsentStatus", jSONObject4.optInt("consentStatus"));
                }
                JSONObject jSONObjectOptJSONObject6 = jSONObject4.optJSONObject("options");
                if (!jSONObject4.has("userConsentOptions")) {
                    jSONObject4.put("userConsentOptions", jSONObjectOptJSONObject6);
                } else if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject6)) {
                    JSONObject jSONObjectOptJSONObject7 = jSONObject4.optJSONObject("userConsentOptions");
                    JSONObject jSONObject5 = new JSONObject();
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject6);
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject6.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject7) && jSONObjectOptJSONObject7.has(next2)) {
                            jSONObject5.put(next2, jSONObjectOptJSONObject7.get(next2));
                        } else {
                            jSONObject5.put(next2, jSONObjectOptJSONObject6.get(next2));
                        }
                        jSONObject4.put("userConsentOptions", jSONObject5);
                    }
                }
            }
            OTLogger.a("OTCMP", "UCP consent saved as " + jSONObjectOptJSONObject5);
            editorEdit.putString("OT_CMP_UCP_CONSENT_STATUS", !(jSONObjectOptJSONObject5 instanceof JSONObject) ? jSONObjectOptJSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject5));
            editorEdit.apply();
        }
        if (z) {
            new r(this.a).a(g.a.b());
        }
    }

    public final void f(JSONObject jSONObject) throws JSONException {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutString2;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorPutString3;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorEdit5;
        SharedPreferences.Editor editorEdit6;
        SharedPreferences.Editor editorPutBoolean2;
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("showBanner");
            SharedPreferences sharedPreferences2 = this.b;
            if (sharedPreferences2 != null && (editorEdit6 = sharedPreferences2.edit()) != null && (editorPutBoolean2 = editorEdit6.putBoolean("OT_CMP_SHOW_BANNER", zOptBoolean)) != null) {
                editorPutBoolean2.apply();
            }
            String strOptString = jSONObject.optString("countryCode");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = jSONObject.optString("regionCode");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            a(strOptString, strOptString2);
            if (jSONObject.has("gcmInfo")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("gcmInfo");
                SharedPreferences sharedPreferences3 = this.b;
                if (sharedPreferences3 != null && (editorEdit5 = sharedPreferences3.edit()) != null) {
                    SharedPreferences.Editor editorPutString4 = editorEdit5.putString("OT_CMP_GCM_DATA", !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
                    if (editorPutString4 != null) {
                        editorPutString4.apply();
                    }
                }
            } else {
                SharedPreferences sharedPreferences4 = this.b;
                if (sharedPreferences4 != null && (editorEdit = sharedPreferences4.edit()) != null && (editorPutString = editorEdit.putString("OT_CMP_GCM_DATA", "")) != null) {
                    editorPutString.apply();
                }
            }
            new com.onetrust.otpublishers.headless.Internal.profile.e(this.a).a(jSONObject);
            String strOptString3 = jSONObject.optString("templateType", "");
            if (strOptString3.equals("IAB2V2") && (sharedPreferences = this.b) != null && (editorEdit4 = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit4.putBoolean("IS_IAB2_V2_TEMPLATE_FLAG", true)) != null) {
                editorPutBoolean.apply();
            }
            SharedPreferences sharedPreferences5 = this.b;
            if (sharedPreferences5 != null && (editorEdit3 = sharedPreferences5.edit()) != null && (editorPutString3 = editorEdit3.putString("OT_CMP_TEMPLATE_TYPE", strOptString3)) != null) {
                editorPutString3.apply();
            }
            String strOptString4 = jSONObject.optString("rejectAllButtonBehavior", "");
            OTLogger.a("OTCMP", "LI Button behavior - " + strOptString4);
            SharedPreferences sharedPreferences6 = this.b;
            if (sharedPreferences6 == null || (editorEdit2 = sharedPreferences6.edit()) == null || (editorPutString2 = editorEdit2.putString("OT_CMP_REJECT_BUTTON_LI_BEHAVIOUR", strOptString4)) == null) {
                return;
            }
            editorPutString2.apply();
        }
    }

    public final OTUIDisplayReason a(Context context, boolean z) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            SharedPreferences sharedPreferences = this.b;
            Intrinsics.checkNotNull(sharedPreferences);
            String string = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
            if (string != null && string.length() != 0) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
        } else {
            SharedPreferences sharedPreferences2 = this.b;
            Intrinsics.checkNotNull(sharedPreferences2);
            String string2 = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
            if (string2 != null && string2.length() != 0) {
                jSONObject = new JSONObject(string2);
            } else {
                jSONObject = new JSONObject();
            }
        }
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(-1, context.getString(R.string.str_ot_renderui_error_msg));
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) || com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONObject("appConfig"))) {
            return oTUIDisplayReason;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("appConfig");
        return new OTUIDisplayReason(jSONObject2.optInt("bannerReasonCode"), jSONObject2.optString("bannerReason"));
    }

    public final void a(String str, String str2) {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return;
                }
                Context context = this.a;
                Intrinsics.checkNotNull(context);
                OTGeolocationModel oTGeolocationModelA = new A(context).a(str, 2, str2);
                if (oTGeolocationModelA != null) {
                    OTLogger.d("OneTrust", "Geolocation - country: " + oTGeolocationModelA.country + " , region: " + oTGeolocationModelA.state);
                }
            } catch (Exception e) {
                OTLogger.c("NetworkRequestHandler", "Error while saving geolocation " + e.getMessage());
            }
        }
    }

    public final void b(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("OT_CMP_VENDOR_DATA", str).apply();
            sharedPreferences.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", System.currentTimeMillis()).apply();
        }
        JSONObject jSONObject = new JSONObject();
        if (str != null && str.length() != 0) {
            f(str);
            jSONObject = new JSONObject(str);
        }
        e(jSONObject);
        d(jSONObject);
        c(jSONObject);
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.reInitVendorArray();
        }
    }

    public final JSONObject b() {
        try {
            SharedPreferences sharedPreferences = this.b;
            Intrinsics.checkNotNull(sharedPreferences);
            String string = sharedPreferences.getString("OT_CMP_ACTIVE_GENERAL_VL", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error while getting culture data json on getGeneralVendorsData, err: " + e.getMessage());
        }
        return new JSONObject();
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("firstPartyCookies")) == null) {
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("name") && jSONObjectOptJSONObject.has("sdkId")) {
                    jSONObject2.put(jSONObjectOptJSONObject.optString("sdkId"), jSONObjectOptJSONObject.optString("name"));
                }
            }
        }
    }
}
