package com.onetrust.otpublishers.headless.Internal.authenticatedconsent;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.h;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.d;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Internal.b;
import java.time.Instant;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public final Context a;

    public a(Context context) {
        this.a = context;
    }

    public static long a(String str) {
        if (b.c(str)) {
            return 0L;
        }
        return Long.parseLong(str);
    }

    public static boolean a(JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2 = jSONObject.getJSONObject("fetch");
        if (jSONObject2.has("preferences") && jSONObject2.getJSONArray("preferences").length() == 0) {
            return true;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00db  */
    public boolean a() {
        f fVar;
        boolean z;
        int i;
        e eVar = new e(this.a);
        if (eVar.r()) {
            String string = eVar.a.a().getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
            OTLogger.a(3, "authenticatedConsentFlow", "getOTSDKAuthenticatedConsentConfiguration = " + string);
            if (string == null || "0".equalsIgnoreCase(string)) {
                return false;
            }
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                fVar = null;
                z = false;
            }
            boolean z2 = z;
            String string2 = (z ? fVar : sharedPreferences).getString("OTT_FORMATTED_DATA_TO_RETURN", null);
            if (string2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(string2);
                    if (jSONObject.has("status")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("status");
                        if (jSONObject2.has("profile")) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("profile");
                            if (jSONObject3.has("code")) {
                                i = jSONObject3.getInt("code");
                            } else {
                                i = 0;
                            }
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 0;
                    }
                } catch (JSONException e) {
                    OTLogger.a(6, "authenticatedConsentFlow", "Error on parsing OT formatted data. Error = " + e.getMessage());
                }
            } else {
                i = 0;
            }
            OTLogger.a(3, "authenticatedConsentFlow", "Profile sync status = " + i);
            if (200 != i || (!b() && !b(string))) {
                return false;
            }
            OTLogger.a(3, "authenticatedConsentFlow", "Its new user or existing user with old consent flow.");
            if ("1".equalsIgnoreCase(string)) {
                d dVar = new d(this.a, "OTT_DEFAULT_USER", false);
                String string3 = dVar.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                if (b.c(string3)) {
                    return false;
                }
                SharedPreferences sharedPreferences2 = this.a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).c(string3), 0);
                if (a(sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", "0")) <= 0) {
                    OTLogger.a(3, "authenticatedConsentFlow", "User is not consented in generic profile, so aborting authenticated consent flow.");
                    return false;
                }
                String string4 = dVar.a().getString("OT_ACTIVE_PROFILE_ID", "");
                if (string4 == null || string3.equalsIgnoreCase(string4)) {
                    return false;
                }
                SharedPreferences sharedPreferences3 = this.a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).c(string4), 0);
                if (a(sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0")) > 0) {
                    OTLogger.a(3, "authenticatedConsentFlow", "User is already consented in active profile, so aborting authenticated consent flow.");
                    return false;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
                OTLogger.a(3, "authenticatedConsentFlow", "Updating activeProfile " + string4 + " with generic profile data.");
                for (String str : com.onetrust.otpublishers.headless.Internal.Constants.a.b) {
                    if (str.endsWith(".string")) {
                        String strReplace = str.replace(".string", "");
                        if (sharedPreferences2.contains(strReplace)) {
                            editorEdit.putString(strReplace, sharedPreferences2.getString(strReplace, ""));
                        }
                    } else if (str.endsWith(".int")) {
                        String strReplace2 = str.replace(".int", "");
                        if (sharedPreferences2.contains(strReplace2)) {
                            editorEdit.putInt(strReplace2, sharedPreferences2.getInt(strReplace2, -1));
                        }
                    } else if (str.endsWith(".long")) {
                        String strReplace3 = str.replace(".long", "");
                        if (sharedPreferences2.contains(strReplace3)) {
                            editorEdit.putLong(strReplace3, sharedPreferences2.getLong(strReplace3, -1L));
                        }
                    } else if (str.endsWith(".bool")) {
                        String strReplace4 = str.replace(".bool", "");
                        if (sharedPreferences2.contains(strReplace4)) {
                            editorEdit.putBoolean(strReplace4, sharedPreferences2.getBoolean(strReplace4, false));
                        }
                    }
                }
                editorEdit.apply();
                new com.onetrust.otpublishers.headless.Internal.profile.a(this.a).b(string3, true);
            }
            if (!"0".equalsIgnoreCase(string)) {
                (z2 ? fVar : sharedPreferences).edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
                if (z2) {
                    sharedPreferences = fVar;
                }
                JSONObject jSONObjectB = b.b(sharedPreferences.getString("OTT_CONSENT_STATUS", ""));
                if (jSONObjectB != null) {
                    new h(this.a).a(jSONObjectB, false);
                }
            }
        }
        eVar.c("0");
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d9 A[Catch: JSONException -> 0x00df, TRY_LEAVE, TryCatch #1 {JSONException -> 0x00df, blocks: (B:28:0x00c9, B:30:0x00d9), top: B:44:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:42:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean b(String str) {
        long jA;
        JSONObject jSONObject;
        String string;
        boolean zA = false;
        d dVar = new d(this.a, "OTT_DEFAULT_USER", false);
        long j = 0;
        try {
            if (!"1".equalsIgnoreCase(str)) {
                if ("2".equalsIgnoreCase(str)) {
                    String string2 = dVar.a().getString("OT_ACTIVE_PROFILE_ID", "");
                    String string3 = dVar.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (string2 != null && !string2.equalsIgnoreCase(string3)) {
                        Context context = this.a;
                        StringBuilder sb = new StringBuilder();
                        sb.append("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
                        String strD = dVar2.d(string2);
                        if (strD == null) {
                            strD = dVar2.d();
                        }
                        sb.append(strD);
                        jA = a(context.getSharedPreferences(sb.toString(), 0).getString("OTT_LAST_GIVEN_CONSENT", "0"));
                        if (jA <= 0) {
                            OTLogger.a(3, "authenticatedConsentFlow", "Existing user is not consented in device, so aborting authenticated consent flow.");
                        }
                    }
                    return false;
                }
                string = new d(this.a, "OTT_DEFAULT_USER").a().getString("OT_PROFILE_DATA", "");
                if (b.c(string)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(string);
                }
                if (jSONObject.has("sync")) {
                    try {
                        zA = a(false, j, jSONObject.getJSONObject("sync"));
                    } catch (JSONException unused) {
                        OTLogger.a(6, "authenticatedConsentFlow", "Error on parsing profile data.");
                    }
                }
                OTLogger.a(3, "authenticatedConsentFlow", "existingUserWithOldProfileConsent flow = " + zA);
                return zA;
            }
            String string4 = dVar.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (b.c(string4)) {
                return false;
            }
            jA = a(this.a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).c(string4), 0).getString("OTT_LAST_GIVEN_CONSENT", "0"));
            if (jA <= 0) {
                OTLogger.a(3, "authenticatedConsentFlow", "User is not consented in generic profile, so aborting authenticated consent flow.");
                return false;
            }
            string = new d(this.a, "OTT_DEFAULT_USER").a().getString("OT_PROFILE_DATA", "");
            if (b.c(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting profile data json, err: " + e.getMessage());
        }
        j = jA;
        if (jSONObject.has("sync")) {
            zA = a(false, j, jSONObject.getJSONObject("sync"));
        }
        OTLogger.a(3, "authenticatedConsentFlow", "existingUserWithOldProfileConsent flow = " + zA);
        return zA;
    }

    public final boolean b() {
        JSONObject jSONObject;
        try {
            String string = new d(this.a, "OTT_DEFAULT_USER").a().getString("OT_PROFILE_DATA", "");
            jSONObject = !b.c(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting profile data json, err: " + e.getMessage());
        }
        boolean zA = false;
        if (jSONObject.has("fetch")) {
            try {
                zA = a(jSONObject, false);
            } catch (JSONException unused) {
                OTLogger.a(6, "authenticatedConsentFlow", "Error on parsing profile data.");
            }
        }
        OTLogger.a(3, "authenticatedConsentFlow", "New user profile flow = " + zA);
        return zA;
    }

    public final boolean a(boolean z, long j, JSONObject jSONObject) {
        long epochMilli;
        if (jSONObject.has("preferences")) {
            JSONArray jSONArray = jSONObject.getJSONArray("preferences");
            if (jSONArray.length() != 0) {
                long j2 = 0;
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2.has("consentDate")) {
                        String string = jSONObject2.getString("consentDate");
                        epochMilli = ("null".equalsIgnoreCase(string) || b.c(string)) ? -1L : Instant.parse(string).toEpochMilli();
                    } else {
                        epochMilli = 0;
                    }
                    if (epochMilli > j2) {
                        j2 = epochMilli;
                    }
                }
                OTLogger.a(3, "authenticatedConsentFlow", "recent consented time stamp = " + j2);
                if (j > j2) {
                    return true;
                }
            }
        }
        return z;
    }
}
