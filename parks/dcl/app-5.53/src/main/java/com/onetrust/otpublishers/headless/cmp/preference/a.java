package com.onetrust.otpublishers.headless.cmp.preference;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.cmp.h;
import java.time.Instant;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class a {
    public final e a;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.preference.a$a, reason: collision with other inner class name */
    public static final class C0065a {
        @JvmStatic
        public static long a(e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "profileSharedPreference");
            String string = eVar.b().getString("OT_CMP_LAST_CONSENTED_DATE", null);
            if (string == null || d.a(string)) {
                return 0L;
            }
            Intrinsics.checkNotNullParameter(string, "dateString");
            return Instant.parse(string).toEpochMilli();
        }
    }

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new e(context, ".OT_CMP_DEFAULT_USER");
    }

    public final JSONObject a() {
        String string = this.a.b().getString("OT_CMP_SDKS_ID_NAME_MAP", "{}");
        if (string == null || string.length() == 0) {
            return new JSONObject();
        }
        try {
            return new JSONObject(string);
        } catch (Exception e) {
            OTLogger.c("OTCMP", "Error parsing SDK IDs: " + e.getMessage());
            return new JSONObject();
        }
    }

    public final void b(boolean z) {
        this.a.b().edit().putBoolean("OT_CMP_USE_RTL", z).apply();
        OTLogger.a("OTCMP", "setRTLFlag: " + z);
    }

    public final String c() {
        return this.a.b().getString("OT_CMP_PURPOSE_LIST_FOR_VENDOR_DETAILS", "");
    }

    public final String b() {
        try {
            String string = this.a.b().getString("OT_CMP_PC_GROUPS", "");
            if (string != null && string.length() != 0) {
                JSONArray jSONArray = new JSONArray(string);
                JSONObject jSONObject = new JSONObject();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("groupId");
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            jSONObject.put(strOptString, "");
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("children");
                            if (jSONArrayOptJSONArray != null) {
                                int length2 = jSONArrayOptJSONArray.length();
                                for (int i2 = 0; i2 < length2; i2++) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        String strOptString2 = jSONObjectOptJSONObject2.optString("groupId");
                                        Intrinsics.checkNotNull(strOptString2);
                                        if (strOptString2.length() > 0) {
                                            jSONObject.put(strOptString2, strOptString);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                String string2 = JSONObjectInstrumentation.toString(jSONObject);
                Intrinsics.checkNotNull(string2);
                return string2;
            }
            return "";
        } catch (Exception e) {
            OTLogger.c("OTCMP", "Error building CMP parent-child group map: " + e.getMessage());
            return "";
        }
    }

    public final void a(boolean z) {
        this.a.b().edit().putBoolean("OT_CMP_ADD_RENAME_HEADER", z).apply();
    }

    public final void a(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = -1;
                }
            }
        }
        SharedPreferences sharedPreferencesB = this.a.b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        OTLogger.a("OTCMP", "Saving data download status : " + i2);
        sharedPreferencesB.edit().putInt("OT_CMP_DATA_DOWNLOAD_STATUS", i2).apply();
    }

    public final int a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferencesB = this.a.b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        int i = sharedPreferencesB.getInt("OT_CMP_DATA_DOWNLOAD_STATUS", -1);
        OTLogger.a("OTCMP", "Data download status: " + i);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    /* JADX WARN: Code duplicated, block: B:17:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x008a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0099  */
    public final boolean a(ContextWrapper contextWrapper) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        e eVar2;
        Intrinsics.checkNotNullParameter(contextWrapper, "application");
        SharedPreferences sharedPreferencesB = this.a.b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        if (sharedPreferencesB.contains("OT_CMP_GOOGLE_VENDORS_ENABLED_STATE")) {
            return sharedPreferencesB.getBoolean("OT_CMP_GOOGLE_VENDORS_ENABLED_STATE", false);
        }
        SharedPreferences sharedPreferences = contextWrapper.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = h.a;
        boolean z2 = true;
        g gVar = null;
        if (z) {
            if (z) {
                eVar2 = new e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(contextWrapper, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextWrapper, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(contextWrapper, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(contextWrapper, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(contextWrapper, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(contextWrapper, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        boolean z3 = sharedPreferences.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false);
        if (z3) {
            b(contextWrapper);
            sharedPreferences.edit().remove("OT_GOOGLE_VENDORS_ENABLED_STATE").apply();
            OTLogger.a("OTCMP", 3, "migrated Google vendors enabled state from legacy to CMP");
        }
        return z3;
    }

    public final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.b().edit().putBoolean("OT_CMP_GOOGLE_VENDORS_ENABLED_STATE", true).apply();
        SharedPreferences sharedPreferencesB = new e(context, "OTT_DEFAULT_USER").b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        if (sharedPreferencesB.contains("OT_GOOGLE_VENDORS_ENABLED_STATE")) {
            sharedPreferencesB.edit().remove("OT_GOOGLE_VENDORS_ENABLED_STATE").apply();
            OTLogger.a("OTCMP", "Cleaned up legacy Google vendors enabled state key");
        }
        OTLogger.a("OTCMP", "setGoogleVendorsEnabled: true");
    }
}
