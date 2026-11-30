package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class e {
    public final d a;
    public b b;

    public e(Context context) {
        d dVar = new d(context, "OTT_DEFAULT_USER");
        this.a = dVar;
        this.b = new b(dVar);
    }

    public e(d dVar) {
        this.a = dVar;
        this.b = new b(dVar);
    }

    public JSONObject a() {
        try {
            String string = this.a.a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting culture data json on getActiveGoogleVendors, err: " + e.getMessage());
        }
        return null;
    }

    public void a(int i) {
        this.a.a().edit().putInt("OT_MIGRATION_STATUS", i).apply();
    }

    public boolean a(JSONObject jSONObject) {
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) && jSONObject.has("CookiesCategoryIds")) {
            JSONArray jSONArray = jSONObject.getJSONArray("CookiesCategoryIds");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (b(jSONArray.getString(i).trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    public JSONObject b() {
        String string = this.a.a().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while returning common data, err: " + e.getMessage());
            }
        }
        return new JSONObject();
    }

    public void c(String str) {
        OTLogger.a(3, "authenticatedConsentFlow", "saveOTSDKAuthenticatedConsentConfiguration = " + str);
        this.a.a().edit().putString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", str).apply();
    }

    public boolean c() {
        if (this.a.a().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
            return this.a.a().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
        }
        return false;
    }

    public JSONObject d() {
        String string = this.a.a().getString("OT_CONSENT_INTEGRATION_DATA", "");
        try {
            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                return null;
            }
            return new JSONObject(string);
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while returning consent integration data, err: " + e.getMessage());
            return null;
        }
    }

    public JSONObject e() {
        String string = this.a.a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
            }
        }
        return new JSONObject();
    }

    public String f() {
        String string = this.a.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
        return string == null ? "" : string;
    }

    public void f(String str) {
        OTLogger.a(4, "OTSPUtils", "Updating consent given time, timeStamp = " + str);
        this.a.a().edit().putString("OTT_LAST_GIVEN_CONSENT", str).apply();
    }

    public JSONObject g() {
        String string = this.a.a().getString("OTT_DOMAIN_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while returning domain data, err: " + e.getMessage());
            }
        }
        return new JSONObject();
    }

    public String h() {
        try {
            JSONObject jSONObjectE = e();
            return jSONObjectE.length() > 0 ? JSONObjectInstrumentation.toString(jSONObjectE) : "";
        } catch (Exception e) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e.getMessage());
            return "";
        }
    }

    public String i() {
        return this.a.a().getString("OT_IAB_PURPOSES_TRANSLATED", "");
    }

    public String j() {
        return this.a.a().getString("OTT_LAST_GIVEN_CONSENT", "0");
    }

    public int k() {
        return this.a.a().getInt("OT_MIGRATION_STATUS", 5);
    }

    public JSONObject l() {
        try {
            String string = this.a.a().getString("OT_MOBILE_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e.getMessage());
        }
        return new JSONObject();
    }

    public JSONArray m() {
        JSONArray jSONArray = new JSONArray();
        String string = this.a.a().getString("OTT_PC_DATA", null);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                return new JSONObject(string).getJSONArray("Groups");
            } catch (JSONException e) {
                OTLogger.a(6, "OTSPUtils", "Error on getting pc group array, message = " + e.getMessage());
            }
        }
        return jSONArray;
    }

    public JSONObject n() {
        try {
            String string = this.a.a().getString("OT_PROFILE_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting profile data json, err: " + e.getMessage());
        }
        return new JSONObject();
    }

    public String o() {
        String string = this.a.a().getString("OT_TEMPLATE_TYPE", "");
        return com.onetrust.otpublishers.headless.Internal.b.c(string) ? "" : string;
    }

    public JSONObject p() {
        String string = this.a.a().getString("OT_IAB_ACTIVE_VENDORLIST", null);
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    public JSONObject q() {
        String string = this.a.a().getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e.getMessage());
            }
        }
        return new JSONObject();
    }

    public boolean r() {
        boolean z = this.a.a().getBoolean("OT_AUTHENTICATED_CONSENT_SERVER_FLAG", false);
        OTLogger.a(3, "authenticatedConsentFlow", "isAuthenticatedConsentEnabled = " + z);
        return z;
    }

    public boolean s() {
        return this.a.a().getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false);
    }

    public boolean t() {
        boolean z = this.a.a().getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        OTLogger.a(3, "IAB2V2Flow", "Is iab2V2TypeFlag = " + z);
        return z;
    }

    public boolean u() {
        try {
            JSONObject jSONObjectW = w();
            if (jSONObjectW != null) {
                boolean zD = com.onetrust.otpublishers.headless.Internal.b.d(jSONObjectW.optString("IabType"));
                OTLogger.a(3, "IAB2V2Flow", "Is Iab2v2type = " + zD);
                return zD;
            }
        } catch (JSONException e) {
            OTLogger.a(6, "IAB2V2Flow", "Error on getting iab type : " + e.getMessage());
        }
        OTLogger.a(3, "IAB2V2Flow", "Iab2v2type false.");
        return false;
    }

    public boolean v() {
        JSONObject jSONObjectD = d();
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectD)) {
            return false;
        }
        return jSONObjectD.optBoolean("IdentifiedReceiptsAllowed");
    }

    public JSONObject w() {
        String string = this.a.a().getString("OTT_PC_DATA", null);
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    public int a(String str) {
        String str2;
        JSONObject jSONObject;
        if (b(str)) {
            return 1;
        }
        String string = this.a.a().getString("OTT_CONSENT_STATUS", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            str2 = "customGroup Value not set.";
        } else {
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
                    str2 = "error in json parsing for customGroup Value = " + jSONObject;
                    OTLogger.a(4, "OTSPUtils", str2);
                    return -1;
                }
            } catch (JSONException unused2) {
                jSONObject = null;
            }
        }
        OTLogger.a(4, "OTSPUtils", str2);
        return -1;
    }

    public void d(String str) {
        Date dateA = com.onetrust.otpublishers.headless.Internal.b.a(str, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        if (dateA != null) {
            this.a.a().edit().putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", dateA.getTime()).apply();
            OTLogger.a(2, "TCStringDate", "Updating tc string Created date from profile sync value,Date = " + str + " , milliseconds = " + dateA.getTime());
        }
    }

    public boolean a(String str, String str2) {
        String str3;
        JSONObject jSONObject;
        if (str2 == null || com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            str3 = "customGroup Value not set.";
        } else {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                jSONObject = new JSONObject(str2.toLowerCase(locale));
                try {
                    return jSONObject.has(lowerCase);
                } catch (JSONException unused) {
                    str3 = "error in json parsing for customGroup Value = " + jSONObject;
                    OTLogger.a(4, "OTSPUtils", str3);
                    return false;
                }
            } catch (JSONException unused2) {
                jSONObject = null;
            }
        }
        OTLogger.a(4, "OTSPUtils", str3);
        return false;
    }

    public boolean b(String str) {
        String string = this.a.a().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return false;
        }
        try {
            Locale locale = Locale.ENGLISH;
            return new JSONObject(string.toLowerCase(locale)).has(str.toLowerCase(locale));
        } catch (Exception e) {
            OTLogger.a(6, "OTSPUtils", "Error in getting always active groups " + e.getMessage());
            return false;
        }
    }

    public void e(String str) {
        Date dateA = com.onetrust.otpublishers.headless.Internal.b.a(str, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        if (dateA != null) {
            this.a.a().edit().putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateA.getTime()).apply();
            OTLogger.a(2, "TCStringDate", "Updating tc string updated date from profile sync value,Date = " + str + " , milliseconds = " + dateA.getTime());
        }
    }
}
