package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.cmp.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class d {
    public final e a;

    public d(Context context) {
        if (h.a) {
            this.a = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            this.a = new e(context, "OTT_DEFAULT_USER", 0);
        }
    }

    public final void a(JSONObject jSONObject) {
        if (!jSONObject.has("multiProfileConsent")) {
            SharedPreferences.Editor editorEdit = this.a.b().edit();
            editorEdit.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false);
            editorEdit.remove("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH");
            editorEdit.remove("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT");
            editorEdit.apply();
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("multiProfileConsent");
        boolean zOptBoolean = jSONObject2.optBoolean("downloadDataAfterSwitch", false);
        int iOptInt = jSONObject2.optInt("maxProfilesLimit", 6);
        OTLogger.a("MultiprofileConsent", 3, "Multiprofile consent isEnabled = true, downloadAfterSwitch = " + zOptBoolean + " , maximumProfileLimit = " + iOptInt);
        SharedPreferences.Editor editorEdit2 = this.a.b().edit();
        editorEdit2.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", true);
        editorEdit2.putBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", true);
        editorEdit2.putInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", iOptInt);
        editorEdit2.apply();
    }

    public final void a(String str) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            return;
        }
        this.a.b().edit().putString("OT_MULTI_PROFILE_DELETE_ID", str).apply();
    }

    public final void a() {
        this.a.b().edit().remove("OT_MULTI_PROFILE_DELETE_ID").apply();
    }
}
