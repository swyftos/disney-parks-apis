package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Locale;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.d a;
    public final Context b;

    public b(Context context) {
        this.b = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false);
    }

    public b(Context context, com.onetrust.otpublishers.headless.Internal.Preferences.d dVar) {
        this.b = context;
        this.a = dVar;
    }

    public boolean a(String str) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        this.a.a().edit().putString("OT_ACTIVE_PROFILE_ID", lowerCase).apply();
        OTLogger.a(3, "MultiProfileFile", "Active profile set to = " + lowerCase);
        return true;
    }

    public boolean a(String str, String str2, boolean z, boolean z2) {
        OTLogger.a(3, "MultiProfileFile", "setProfile called, currentActiveProfileId = " + str + " , newProfileID = " + str2 + " , backupDefaultSharedPreferenceData = " + z + ", restoreDefaultSharedPreferenceData = " + z2);
        if (str2 != null && !com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            String lowerCase = str2.toLowerCase(Locale.US);
            a aVar = new a(this.b);
            if (lowerCase.equalsIgnoreCase(str)) {
                z = false;
                z2 = false;
            }
            aVar.b(str, z, z);
            a(lowerCase);
            try {
                if (d.a(str2, this.a)) {
                    return true;
                }
                aVar.b(lowerCase, z2);
                return true;
            } catch (JSONException e) {
                OTLogger.a(6, "MultiProfileFile", "Error on updating multi-profile id maps. Error = " + e.getMessage());
            }
        }
        return false;
    }
}
