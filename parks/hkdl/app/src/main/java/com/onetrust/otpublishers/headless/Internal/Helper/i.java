package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class i {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g a;
    public final Context b;

    public i(Context context) {
        this.b = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
    }

    public final void a(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(this.b);
                aVar.c(jSONObject.optString("country"), 1, jSONObject.optString("state"));
                aVar.c(jSONObject.optString("country"), 3, jSONObject.optString("state"));
                OTLogger.a("OTSDKMigration", 2, "Saving Consent given location from Web SDK, country : " + jSONObject.optString("country") + "state : " + jSONObject.optString("state"));
            } catch (Exception e) {
                c0.a(e, new StringBuilder("Error while migrating consent given location, err : "), 3, "OTSDKMigration");
            }
        }
    }

    public final void b(JSONObject jSONObject) {
        this.a.j(1);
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
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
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
            d(jSONObject4);
            a(string3);
            if (com.onetrust.otpublishers.headless.Internal.d.a(this.b) < 1 && i == 1) {
                com.onetrust.otpublishers.headless.Internal.d.e(1, this.b);
            }
            JSONArray jSONArrayNames = jSONObject3.names();
            if (jSONArrayNames != null) {
                for (int i3 = 0; i3 < jSONArrayNames.length(); i3++) {
                    jSONObject.put(jSONArrayNames.getString(i3), Integer.parseInt(jSONObject3.getString(jSONArrayNames.getString(i3))));
                }
            }
            c(jSONObject, string4, string5, string6, string7, string8, jSONObject4);
            if (this.a.a.b().getInt("OT_MIGRATION_STATUS", 5) != 6) {
                this.a.j(3);
            }
        } catch (JSONException e) {
            this.a.j(2);
            b0.a(e, new StringBuilder("error while syncing data from Web SDK, err: "), 6, "OneTrust");
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0125  */
    /* JADX WARN: Code duplicated, block: B:37:0x0129  */
    /* JADX WARN: Code duplicated, block: B:38:0x012f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0140  */
    /* JADX WARN: Code duplicated, block: B:43:0x014c  */
    public final void c(JSONObject jSONObject, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject2) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        String str6;
        String str7;
        JSONObject jSONObjectR = this.a.r();
        g gVar = new g(this.b);
        int i = 0;
        if (!new com.onetrust.otpublishers.headless.Internal.Models.d(this.b).a(jSONObjectR)) {
            gVar.c(str2, str3, str);
            String string = this.a.a.b().getString("OT_IAB_ACTIVE_VENDORLIST", null);
            JSONObject jSONObject3 = com.onetrust.otpublishers.headless.Internal.d.v(string) ? null : new JSONObject(string);
            if (jSONObject2.has("value")) {
                if (jSONObject3 != null) {
                    gVar.b(str4, str5);
                } else if (this.a.B().startsWith("IAB")) {
                    this.a.j(6);
                }
            }
            if (this.a.D()) {
                str6 = "IAB2V2_";
                str7 = "ISF2V2_";
            } else {
                str6 = "IABV2_";
                str7 = "ISFV2_";
            }
            if (str != null) {
                int i2 = 0;
                while (i2 < str.length()) {
                    int i3 = i2 + 1;
                    jSONObject.put(str7 + i3, Integer.parseInt(str.substring(i2, i3)));
                    i2 = i3;
                }
            }
            if (str2 != null) {
                while (i < str2.length()) {
                    int i4 = i + 1;
                    jSONObject.put(str6 + i4, Integer.parseInt(str2.substring(i, i4)));
                    i = i4;
                }
                return;
            }
            return;
        }
        new JSONArray();
        f0 f0Var = new f0(this.b);
        Context context = this.b;
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string2);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z2 = false;
                    hVar = null;
                }
                aVar = null;
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z2 = false;
                hVar = null;
            }
            aVar = null;
        }
        JSONArray jSONArray = jSONObjectR.getJSONArray("Groups");
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.a.a.b().getString("OTT_LAST_GIVEN_CONSENT", "0")) || jSONArray.length() <= 0) {
            return;
        }
        while (i < jSONArray.length()) {
            f0Var.k(jSONArray, jSONObject, i);
            i++;
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences = aVar;
        } else {
            sharedPreferences = z2 ? hVar : sharedPreferences3;
        }
        z.a(jSONObject, sharedPreferences.edit(), "OTT_CONSENT_STATUS");
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences2 = aVar;
        } else {
            sharedPreferences2 = z2 ? hVar : sharedPreferences3;
        }
        String string3 = sharedPreferences2.getString("OT_IAB_DEFAULT_AVL", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
            return;
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences3 = aVar;
        } else if (z2) {
            sharedPreferences3 = hVar;
        }
        h0.a(sharedPreferences3, "OT_IAB_ACTIVE_VENDORLIST", string3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    public final void d(JSONObject jSONObject) throws JSONException {
        long time;
        if (jSONObject.has("value")) {
            String string = jSONObject.getString("value");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                return;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            if (string != null) {
                try {
                    Date date = simpleDateFormat.parse(string);
                    if (date != null) {
                        time = date.getTime();
                    } else {
                        time = -1;
                    }
                } catch (ParseException e) {
                    OTLogger.a("OTSDKMigration", 6, "Error while migrating consent given time, err : " + e.getMessage());
                }
            } else {
                time = -1;
            }
            if (time != -1) {
                this.a.w(String.valueOf(time));
            }
            OTLogger.a("OTSDKMigration", 2, "Saving Consent given time from WebSDK");
        }
    }
}
