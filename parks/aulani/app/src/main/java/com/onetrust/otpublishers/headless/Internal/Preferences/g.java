package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0153c;
import com.onetrust.otpublishers.headless.Internal.Helper.C0154d;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0157g;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Helper.C0161k;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g {
    public final e a;
    public final e b;
    public final c c;

    public g(Context context) {
        e eVar = new e(context, "OTT_DEFAULT_USER");
        this.a = eVar;
        this.b = new e(context, ".OT_CMP_DEFAULT_USER");
        this.c = new c(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:14:0x005b  */
    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x0072  */
    /* JADX WARN: Code duplicated, block: B:20:0x0080  */
    public final int a(FragmentActivity fragmentActivity) {
        int i;
        e eVar;
        a aVar;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            boolean z = false;
            SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            h hVar = null;
            if (z2) {
                if (C0158h.a(Boolean.FALSE, (z2 ? new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new a(fragmentActivity, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            i = sharedPreferences.getInt("OT_UI_MODE_TYPE", 102);
        } else {
            i = this.a.b().getInt("OT_UI_MODE_TYPE", 102);
        }
        OTLogger.a("OneTrust", 4, "ui type " + i);
        return i;
    }

    public final void b(int i) {
        this.a.b().edit().putInt("OT_MIGRATION_STATUS", i).apply();
    }

    public final JSONObject c() {
        String string = this.a.b().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error while returning common data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    public final boolean d() {
        return this.a.b().getBoolean("OT_CONSENT_LOG_ENABLED", true);
    }

    public final JSONObject e() {
        String string = this.a.b().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error while returning culture domain data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    public final String f() {
        String string = this.a.b().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
        return string == null ? "" : string;
    }

    public final JSONObject g() {
        String string = this.a.b().getString("OTT_DOMAIN_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error while returning domain data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    public final String h() {
        try {
            JSONObject jSONObjectE = e();
            if (jSONObjectE.length() <= 0) {
                return "";
            }
            if (!(jSONObjectE instanceof JSONObject)) {
                return jSONObjectE.toString();
            }
            JSONObject jSONObject = jSONObjectE;
            return JSONObjectInstrumentation.toString(jSONObjectE);
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("empty data as SDK not yet initialized "), 3, "OneTrust");
            return "";
        }
    }

    public final JSONObject i() {
        try {
            String string = this.a.b().getString("OT_MOBILE_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
        }
        return new JSONObject();
    }

    public final JSONArray j() {
        JSONArray jSONArray = new JSONArray();
        String string = this.a.b().getString("OTT_PC_DATA", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                return new JSONObject(string).getJSONArray("Groups");
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on getting pc group array, message = "), 6, "OTSPUtils");
            }
        }
        return jSONArray;
    }

    public final JSONObject k() {
        try {
            String string = this.a.b().getString("OT_PROFILE_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while getting profile data json, err: "), 6, "OneTrust");
        }
        return new JSONObject();
    }

    public final String l() {
        String string = this.a.b().getString("OT_TEMPLATE_TYPE", "");
        return com.onetrust.otpublishers.headless.Internal.d.d(string) ? "" : string;
    }

    public final boolean m() {
        return this.a.b().getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false);
    }

    public final boolean n() {
        try {
            String string = this.a.b().getString("OTT_PC_DATA", null);
            JSONObject jSONObject = com.onetrust.otpublishers.headless.Internal.d.d(string) ? null : new JSONObject(string);
            if (jSONObject != null) {
                boolean zE = com.onetrust.otpublishers.headless.Internal.d.e(jSONObject.optString("IabType"));
                OTLogger.a("IAB2V2Flow", 3, "Is Iab2v2type = " + zE);
                return zE;
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error on getting iab type : "), 6, "IAB2V2Flow");
        }
        OTLogger.a("IAB2V2Flow", 3, "Iab2v2type false.");
        return false;
    }

    public final boolean o() {
        String string = this.a.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            return false;
        }
        return Boolean.parseBoolean(string);
    }

    public final void d(String str) {
        Date dateA = com.onetrust.otpublishers.headless.Internal.d.a(str);
        if (dateA != null) {
            this.a.b().edit().putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", dateA.getTime()).apply();
            OTLogger.a("TCStringDate", 2, "Updating tc string Created date from profile sync value,Date = " + str + " , milliseconds = " + dateA.getTime());
        }
    }

    public final boolean b(String str) {
        String strValueOf;
        e eVar = this.a;
        e eVar2 = this.b;
        Intrinsics.checkNotNullParameter(eVar, "otSharedPreference");
        Intrinsics.checkNotNullParameter(eVar2, "cmpSharedPref");
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            SharedPreferences sharedPreferencesB = eVar2.b();
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
            strValueOf = String.valueOf(sharedPreferencesB.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", ""));
        } else {
            SharedPreferences sharedPreferencesB2 = eVar.b();
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesB2, "getSharedPreferences(...)");
            strValueOf = String.valueOf(sharedPreferencesB2.getString("OTT_ALWAYS_ACTIVE_GROUPS", ""));
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(strValueOf)) {
            return false;
        }
        try {
            Locale locale = Locale.ENGLISH;
            return new JSONObject(strValueOf.toLowerCase(locale)).has(str.toLowerCase(locale));
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("Error in getting always active groups "), 6, "OTSPUtils");
            return false;
        }
    }

    public final void f(String str) {
        C0153c.a(this.a, "OTT_DATA_SUBJECT_IDENTIFIER", str);
    }

    public g(Context context, e eVar) {
        this.a = eVar;
        this.b = new e(context, ".OT_CMP_DEFAULT_USER");
        this.c = new c(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0055  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:15:0x005f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    public final void a(int i, Context context) {
        e eVar;
        a aVar;
        e eVar2;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            h hVar = null;
            if (z2) {
                if (z2) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new a(context, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            sharedPreferences.edit().putInt("OT_UI_MODE_TYPE", i).apply();
            return;
        }
        this.a.b().edit().putInt("OT_UI_MODE_TYPE", i).apply();
    }

    public final void a(int i) {
        this.a.b().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", i).apply();
    }

    public final JSONObject a() {
        try {
            String string = this.a.b().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while getting culture data json on getActiveGoogleVendors, err: "), 6, "OneTrust");
        }
        return null;
    }

    public final void g(String str) {
        C0154d.a("Updating consent given time, timeStamp = ", 4, str, "OTSPUtils");
        C0153c.a(this.a, "OTT_LAST_GIVEN_CONSENT", str);
    }

    public final boolean c(boolean z) {
        String string = this.a.b().getString("OT_IS_LIMIT_AD_TRACKING_ENABLED", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            this.a.b().edit().putString("OT_IS_LIMIT_AD_TRACKING_ENABLED", Boolean.toString(z)).apply();
            OTLogger.a("GoogleAdInfo", 4, "Saving Google Ad isLimitAdTrackingEnabled, value = " + z);
            return true;
        }
        if (Boolean.parseBoolean(string) != z) {
            this.a.b().edit().putString("OT_IS_LIMIT_AD_TRACKING_ENABLED", Boolean.toString(z)).apply();
            OTLogger.a("GoogleAdInfo", 4, "Updating Google Ad isLimitAdTrackingEnabled, value = " + z);
            return true;
        }
        OTLogger.a("GoogleAdInfo", 4, "Google Ad isLimitAdTrackingEnabled status not changed.");
        return false;
    }

    public final void c(String str) {
        OTLogger.a("authenticatedConsentFlow", 3, "saveOTSDKAuthenticatedConsentConfiguration = ".concat(str));
        C0153c.a(this.a, "OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", str);
    }

    public final void e(String str) {
        Date dateA = com.onetrust.otpublishers.headless.Internal.d.a(str);
        if (dateA != null) {
            this.a.b().edit().putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateA.getTime()).apply();
            OTLogger.a("TCStringDate", 2, "Updating tc string updated date from profile sync value,Date = " + str + " , milliseconds = " + dateA.getTime());
        }
    }

    public final int a(String str) {
        JSONObject jSONObject;
        if (b(str)) {
            return 1;
        }
        String string = this.a.b().getString("OTT_CONSENT_STATUS", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                jSONObject = new JSONObject(string.toLowerCase(locale));
                try {
                    if (jSONObject.has(lowerCase)) {
                        return jSONObject.getInt(lowerCase);
                    }
                    return -1;
                } catch (JSONException unused) {
                    OTLogger.a("OTSPUtils", 3, "error in json parsing for customGroup Value = " + jSONObject);
                    return -1;
                }
            } catch (JSONException unused2) {
                jSONObject = null;
            }
        } else {
            OTLogger.a("OTSPUtils", 3, "customGroup Value not set.");
            return -1;
        }
    }

    public static boolean a(String str, String str2) {
        JSONObject jSONObject;
        if (str2 != null && !com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                jSONObject = new JSONObject(str2.toLowerCase(locale));
                try {
                    return jSONObject.has(lowerCase);
                } catch (JSONException unused) {
                    OTLogger.a("OTSPUtils", 4, "error in json parsing for customGroup Value = " + jSONObject);
                    return false;
                }
            } catch (JSONException unused2) {
                jSONObject = null;
            }
        } else {
            OTLogger.a("OTSPUtils", 4, "customGroup Value not set.");
            return false;
        }
    }

    public final void a(JSONArray jSONArray) {
        String str;
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                if (jSONObject.has("CustomGroupId")) {
                    String string = "";
                    String string2 = jSONObject.getString("CustomGroupId");
                    if (jSONObject.has("Parent")) {
                        string = jSONObject.getString("Parent");
                    }
                    map.put(string2, string);
                }
            } catch (JSONException e) {
                C0161k.a(e, new StringBuilder("JSON exception = "), 6, "OTSPUtils");
            }
        }
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str2) && (str = (String) map.get(str2)) != null && !com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                if (map2.get(str) == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str2);
                    map2.put(str, arrayList);
                } else {
                    ((List) Objects.requireNonNull((List) map2.get(str))).add(str2);
                }
            }
        }
        JSONObject jSONObject2 = new JSONObject(map2);
        JSONObject jSONObject3 = new JSONObject(map);
        C0157g.a(jSONObject3, this.a.b().edit(), "DOMAIN_PARENT_ID_MAP");
        C0157g.a(jSONObject2, this.a.b().edit(), "OTT_PARENT_GROUPS");
        boolean z = jSONObject2 instanceof JSONObject;
        this.a.b().edit().putString("OTT_PARENT_CHILD_GROUPS", !z ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
        OTLogger.a("OTSPUtils", 4, "parent groups : " + (!z ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)));
        OTLogger.a("OTSPUtils", 4, "parent map = " + (!(jSONObject3 instanceof JSONObject) ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3)));
    }

    public final void b(boolean z) {
        this.a.b().edit().putBoolean("OTT_OFFLINE_DATA_SET_FLAG", z).apply();
    }

    public final String b() {
        JSONObject jSONObject;
        String string = this.a.b().getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on getting vendor count for categories : "), 6, "OTSPUtils");
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        return n.a("activeIabVendorsCount", jSONObject);
    }

    public final void a(boolean z) {
        C0155e.a("saveAuthenticatedConsentFlag = ", z, 3, "authenticatedConsentFlow");
        this.a.b().edit().putBoolean("OT_AUTHENTICATED_CONSENT_SERVER_FLAG", z).apply();
    }
}
