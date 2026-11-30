package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.cmp.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class e {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;

    public e(Context context) {
        if (g.a) {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        }
    }

    public final void a(String str) throws JSONException {
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("culture")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("culture");
            if (jSONObject2.has("MobileData")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("MobileData");
                if (jSONObject3.has("multiProfileConsent")) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("multiProfileConsent");
                    boolean zOptBoolean = jSONObject4.optBoolean("isEnabled", false);
                    boolean zOptBoolean2 = jSONObject4.optBoolean("downloadDataAfterSwitch", false);
                    int iOptInt = jSONObject4.optInt("maxProfilesLimit", 6);
                    OTLogger.a("MultiprofileConsent", 3, "Multiprofile consent isEnabled = " + zOptBoolean + ", downloadAfterSwitch = " + zOptBoolean2 + " , maximumProfileLimit = " + iOptInt);
                    SharedPreferences.Editor editorEdit = this.a.b().edit();
                    editorEdit.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", zOptBoolean);
                    editorEdit.putBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", zOptBoolean2);
                    editorEdit.putInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", iOptInt);
                    editorEdit.apply();
                }
            }
        }
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject.has("multiProfileConsent")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("multiProfileConsent");
            boolean zOptBoolean = jSONObject2.optBoolean("downloadDataAfterSwitch", false);
            int iOptInt = jSONObject2.optInt("maxProfilesLimit", 6);
            OTLogger.a("MultiprofileConsent", 3, "Multiprofile consent isEnabled = true, downloadAfterSwitch = " + zOptBoolean + " , maximumProfileLimit = " + iOptInt);
            SharedPreferences.Editor editorEdit = this.a.b().edit();
            editorEdit.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", true);
            editorEdit.putBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", true);
            editorEdit.putInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", iOptInt);
            editorEdit.apply();
            return;
        }
        SharedPreferences.Editor editorEdit2 = this.a.b().edit();
        editorEdit2.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false);
        editorEdit2.remove("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH");
        editorEdit2.remove("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT");
        editorEdit2.apply();
    }

    public final void a() {
        this.a.b().edit().remove("OT_MULTI_PROFILE_DELETE_ID").apply();
    }
}
