package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.jivesoftware.smackx.csi.packet.ClientStateIndication;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class s {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final Context b;

    public s(Context context) {
        this.b = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context);
    }

    public static void a(JSONObject jSONObject, String str, boolean z, String str2, String str3) {
        if (str != null) {
            int i = 0;
            while (i < str.length()) {
                int i2 = i + 1;
                jSONObject.put((z ? str2 : str3) + i2, Integer.parseInt(str.substring(i, i2)));
                i = i2;
            }
        }
    }

    public void a(JSONObject jSONObject) {
        this.a.a(1);
        JSONObject jSONObject2 = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.b);
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0);
        String string = defaultSharedPreferences.getString("optanonCookieConsentGroups", "");
        String string2 = defaultSharedPreferences.getString("completeOptanonCookie", "");
        String string3 = defaultSharedPreferences.getString("OTuserConsentGivenLocation", "");
        int i = sharedPreferences.getInt("OT_BANNER_SHOWN_TO_USER", -1);
        String string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, "");
        String string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, "");
        String string6 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, "");
        String string7 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
        String string8 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
        try {
            JSONObject jSONObject3 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                jSONObject3 = new JSONObject(string);
            }
            JSONArray jSONArray = new JSONArray(new JSONTokener(string2).nextValue().toString());
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (jSONArray.getJSONObject(i2).optString("name", "").equals("OptanonAlertBoxClosed")) {
                    jSONObject2 = jSONArray.getJSONObject(i2);
                    break;
                }
            }
            JSONObject jSONObject4 = jSONObject2;
            b(jSONObject4);
            a(string3);
            com.onetrust.otpublishers.headless.Internal.b bVar = new com.onetrust.otpublishers.headless.Internal.b();
            if (bVar.a(this.b) < 1 && i == 1) {
                bVar.a(this.b, 1);
            }
            JSONArray jSONArrayNames = jSONObject3.names();
            if (jSONArrayNames != null) {
                for (int i3 = 0; i3 < jSONArrayNames.length(); i3++) {
                    jSONObject.put(jSONArrayNames.getString(i3), Integer.parseInt(jSONObject3.getString(jSONArrayNames.getString(i3))));
                }
            }
            a(jSONObject, string4, string5, string6, string7, string8, jSONObject4);
            if (this.a.k() != 6) {
                this.a.a(3);
            }
        } catch (JSONException e) {
            this.a.a(2);
            OTLogger.a(6, "OneTrust", "error while syncing data from Web SDK, err: " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    public final void b(JSONObject jSONObject) {
        long time;
        if (jSONObject.has("value")) {
            String string = jSONObject.getString("value");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                return;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(WebConstants.TIME_ZONE));
            if (string != null) {
                try {
                    Date date = simpleDateFormat.parse(string);
                    if (date != null) {
                        time = date.getTime();
                    } else {
                        time = -1;
                    }
                } catch (ParseException e) {
                    OTLogger.a(6, "OTSDKMigration", "Error while migrating consent given time, err : " + e.getMessage());
                }
            } else {
                time = -1;
            }
            if (time != -1) {
                this.a.f(String.valueOf(time));
            }
            OTLogger.a(2, "OTSDKMigration", "Saving Consent given time from WebSDK");
        }
    }

    public void a(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                m mVar = new m(this.b);
                mVar.a(1, jSONObject.optString("country"), jSONObject.optString("state"));
                mVar.a(3, jSONObject.optString("country"), jSONObject.optString("state"));
                OTLogger.a(2, "OTSDKMigration", "Saving Consent given location from Web SDK, country : " + jSONObject.optString("country") + "state : " + jSONObject.optString("state"));
            } catch (Exception e) {
                OTLogger.a(3, "OTSDKMigration", "Error while migrating consent given location, err : " + e.getMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01c9  */
    public final void a(JSONObject jSONObject, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject2) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z;
        boolean z2;
        String str6;
        String str7;
        JSONObject jSONObjectE = this.a.e();
        r rVar = new r(this.b);
        if (!new com.onetrust.otpublishers.headless.Internal.Models.d(this.b).a(jSONObjectE)) {
            rVar.a(str2, str3, str);
            JSONObject jSONObjectP = this.a.p();
            if (jSONObject2.has("value")) {
                if (jSONObjectP != null) {
                    rVar.a(str4, str5);
                } else if (this.a.o().startsWith("IAB")) {
                    this.a.a(6);
                }
            }
            if (this.a.u()) {
                str6 = "IAB2V2_";
                str7 = "ISF2V2_";
            } else {
                str6 = "IABV2_";
                str7 = "ISFV2_";
            }
            a(jSONObject, str, false, str6, str7);
            a(jSONObject, str2, true, str6, str7);
            return;
        }
        new JSONArray();
        Context context = this.b;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesA = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a();
        Boolean bool = Boolean.FALSE;
        if (u.a(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        Context context2 = this.b;
        SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            fVar = null;
            z = false;
        }
        JSONArray jSONArray = jSONObjectE.getJSONArray("Groups");
        if (com.onetrust.otpublishers.headless.Internal.b.c(this.a.j()) || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
            boolean zEquals = jSONObject3.getString("Status").equals(ClientStateIndication.Inactive.ELEMENT);
            int i2 = !zEquals ? 1 : 0;
            String strOptString = jSONObject3.optString("Parent");
            if (jSONObject3.getBoolean("IsIabPurpose") && jSONObject3.getBoolean("ShowInPopup") && d.a(jSONObject3, false)) {
                jSONObject.put(jSONObject3.optString("CustomGroupId"), i2);
                String string = dVar.a().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
                if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                    z2 = false;
                } else {
                    try {
                        Locale locale = Locale.ENGLISH;
                        if (new JSONObject(string.toLowerCase(locale)).has(strOptString.toLowerCase(locale))) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } catch (Exception e) {
                        OTLogger.a(6, "OTSPUtils", "Error in getting always active groups " + e.getMessage());
                    }
                }
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString) && zEquals && !z2 && !strOptString.startsWith("IABV2") && !strOptString.startsWith("IAB2V2") && !strOptString.startsWith("ISFV2") && !strOptString.startsWith("ISF2V2")) {
                    jSONObject.put(strOptString, i2);
                }
            }
        }
        (z ? fVar : sharedPreferences3).edit().putString("OTT_CONSENT_STATUS", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
        String string2 = (z ? fVar : sharedPreferences3).getString("OT_IAB_DEFAULT_AVL", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
            return;
        }
        if (z) {
            sharedPreferences3 = fVar;
        }
        sharedPreferences3.edit().putString("OT_IAB_ACTIVE_VENDORLIST", string2).apply();
    }
}
