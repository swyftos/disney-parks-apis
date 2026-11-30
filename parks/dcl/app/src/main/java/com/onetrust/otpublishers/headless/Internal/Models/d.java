package com.onetrust.otpublishers.headless.Internal.Models;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class d {
    public Context a;
    public SharedPreferences b;

    public d(Context context) {
        f fVar;
        this.a = context;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.b = z ? fVar : sharedPreferences;
    }

    public long a() {
        String string = this.b.getString("OTT_LAST_RE_CONSENT_DATE", String.valueOf(-1L));
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return Long.parseLong(string);
        }
        OTLogger.a(4, "ShowBanner", "Last re-consent date not initialized, it will be set once OT SDK initialized.");
        return -1L;
    }

    public void a(String str) {
        this.b.edit().putString("OTT_LAST_RE_CONSENT_DATE", str).apply();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0088 A[Catch: Exception -> 0x0061, TRY_LEAVE, TryCatch #1 {Exception -> 0x0061, blocks: (B:8:0x004f, B:10:0x005b, B:17:0x0082, B:19:0x0088, B:16:0x007d, B:15:0x0064), top: B:138:0x004f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a6  */
    public int b(JSONObject jSONObject) {
        boolean z;
        f fVar;
        String string;
        boolean z2;
        f fVar2;
        String str;
        boolean z3;
        f fVar3;
        String str2;
        boolean z4;
        f fVar4;
        f fVar5;
        boolean z5;
        f fVar6;
        boolean z6;
        boolean z7;
        JSONObject jSONObject2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            z = false;
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        try {
            String string2 = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                jSONObject2 = new JSONObject();
                if (jSONObject2.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject2);
                } else {
                    string = "";
                }
            } else {
                try {
                    jSONObject2 = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject2 = new JSONObject();
                }
                if (jSONObject2.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject2);
                } else {
                    string = "";
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return -1;
        }
        JSONObject jSONObject3 = new JSONObject(string);
        Context context2 = this.a;
        SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesA = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, "OTT_DEFAULT_USER", false).a();
        Boolean bool = Boolean.FALSE;
        if (u.a(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar2 = new f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            z2 = true;
        } else {
            z2 = false;
            fVar2 = null;
        }
        long j = -1;
        if ((z2 ? fVar2 : sharedPreferences2).contains("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS")) {
            if (z2) {
                sharedPreferences2 = fVar2;
            }
            j = sharedPreferences2.getLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", -1L);
        }
        if (jSONObject3.has("ShowAlertNotice")) {
            if (jSONObject3.getBoolean("ShowAlertNotice")) {
                OTLogger.a(4, "ShowBanner", "Geolocation Status: Show Banner is enabled for current geolocation rule.");
                if (a(jSONObject3)) {
                    return 102;
                }
                Context context3 = this.a;
                SharedPreferences sharedPreferences3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    str = "";
                    fVar3 = new f(context3, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", str));
                    z3 = true;
                } else {
                    str = "";
                    z3 = false;
                    fVar3 = null;
                }
                if (z3) {
                    sharedPreferences3 = fVar3;
                }
                String string3 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
                if (string3 == null || com.onetrust.otpublishers.headless.Internal.b.c(string3) || "0".equals(string3)) {
                    str2 = "OTT_LAST_GIVEN_CONSENT";
                } else {
                    str2 = "OTT_LAST_GIVEN_CONSENT";
                    int days = (int) TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - Long.parseLong(string3));
                    if (jSONObject != null && jSONObject.has("ReconsentFrequencyDays") && days >= jSONObject.optInt("ReconsentFrequencyDays", 0)) {
                        new com.onetrust.otpublishers.headless.Internal.Helper.b(this.a).a(jSONObject3.getJSONArray("Groups"), false, new JSONObject());
                        OTLogger.a(4, "ShowBanner", "Enabled auto re-consent because the last given consent has been expired.");
                        return 103;
                    }
                }
                com.onetrust.otpublishers.headless.Internal.b bVar = new com.onetrust.otpublishers.headless.Internal.b();
                if (com.onetrust.otpublishers.headless.Internal.b.a(jSONObject3.getJSONArray("Groups"), jSONObject, j, this.a) && bVar.g(this.a)) {
                    OTLogger.a(4, "ShowBanner", "Enabled auto re-consent because the last given consent has been expired for IAB tcstring.");
                    return 104;
                }
                Context context4 = this.a;
                SharedPreferences sharedPreferences4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context4, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar4 = new f(context4, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", str));
                    z4 = true;
                } else {
                    z4 = false;
                    fVar4 = null;
                }
                if (z4) {
                    sharedPreferences4 = fVar4;
                }
                boolean z8 = sharedPreferences4.getBoolean("isServiceSpecific", true);
                if (!z8) {
                    OTLogger.a(4, "ShowBanner", "Saved isServiceSpecific = " + z8);
                    new com.onetrust.otpublishers.headless.Internal.Helper.b(this.a).a(jSONObject3.getJSONArray("Groups"), false, new JSONObject());
                    OTLogger.a(5, "ShowBanner", "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                    return 106;
                }
                String string4 = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", str);
                boolean zA = com.onetrust.otpublishers.headless.Internal.b.a(string4, false);
                OTLogger.a(4, "ShowBanner", "Saved allPurposesUpdatedAfterSync = " + zA);
                if (zA) {
                    return -1;
                }
                String string5 = this.b.getString(str2, "0");
                if ((com.onetrust.otpublishers.headless.Internal.b.c(string5) ? 0L : Long.parseLong(string5)) == 0) {
                    if (!com.onetrust.otpublishers.headless.Internal.b.a(this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false)) {
                        return 101;
                    }
                    Context context5 = this.a;
                    SharedPreferences sharedPreferences5 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context5, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                        fVar6 = new f(context5, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", str));
                        z6 = true;
                    } else {
                        fVar6 = null;
                        z6 = false;
                    }
                    if ((z6 ? fVar6 : sharedPreferences5).contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                        if (z6) {
                            sharedPreferences5 = fVar6;
                        }
                        z7 = sharedPreferences5.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        return 105;
                    }
                    return !com.onetrust.otpublishers.headless.Internal.b.a(string4, true) ? 107 : 101;
                }
                if (bVar.g(this.a) && com.onetrust.otpublishers.headless.Internal.b.c(bVar.b(this.a))) {
                    OTLogger.a(4, "ShowBanner", "IAB region: Showing UI as user has not given consent in IAB region previously");
                    return 109;
                }
                Context context6 = this.a;
                SharedPreferences sharedPreferences6 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar5 = new f(context6, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", str));
                    z5 = true;
                } else {
                    fVar5 = null;
                    z5 = false;
                }
                if (z5) {
                    sharedPreferences6 = fVar5;
                }
                if (!sharedPreferences6.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                    return -1;
                }
                OTLogger.a(4, "ShowBanner", "Showing UI as change in group configuration detected");
                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
            }
            OTLogger.a(4, "ShowBanner", "Geolocation Status: Show Banner is disabled for current geolocation rule.");
        }
        com.onetrust.otpublishers.headless.Internal.b.a(jSONObject3.optJSONArray("Groups"), jSONObject, j, this.a);
        return -1;
    }

    public boolean a(JSONObject jSONObject) {
        String str;
        if (!jSONObject.has("LastReconsentDate")) {
            return false;
        }
        String string = !jSONObject.isNull("LastReconsentDate") ? jSONObject.get("LastReconsentDate").toString() : null;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string) && !jSONObject.isNull("LastReconsentDate")) {
            long j = Long.parseLong(string);
            String string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", "0");
            long j2 = com.onetrust.otpublishers.headless.Internal.b.c(string2) ? 0L : Long.parseLong(string2);
            long jA = a();
            if (j2 == 0 || j <= j2) {
                str = (j2 == 0 && jA != -1 && j > jA) ? "Reconsent Status: Show Banner is enabled for current geolocation rule and previous lastReconsentDateFromServer is older than lastReconsentDateFromServer" : "Reconsent Status: Show Banner is enabled for current geolocation rule and user consent is older than lastReconsentDateFromServer";
            }
            OTLogger.a(4, "ShowBanner", str);
            return true;
        }
        return false;
    }
}
