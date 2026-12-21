package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Helper.f;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import java.util.Locale;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class b {
    public final e a;
    public final Context b;

    public b(Context context) {
        this.b = context;
        this.a = new e(context, "OTT_DEFAULT_USER", 0);
    }

    public final boolean a(String str, String str2, boolean z, boolean z2) {
        OTLogger.a("MultiProfileFile", 3, "setProfile called, currentActiveProfileId = " + str + " , newProfileID = " + str2 + " , backupDefaultSharedPreferenceData = " + z + ", restoreDefaultSharedPreferenceData = " + z2);
        if (str2 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
            String lowerCase = str2.toLowerCase(Locale.US);
            a aVar = new a(this.b);
            if (lowerCase.equalsIgnoreCase(str)) {
                z = false;
                z2 = false;
            }
            try {
                aVar.a(str, z, z);
            } catch (Exception e) {
                com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Error on backupDataWithExceptionHandling,Error = "), 6, "OTSDKExceptions");
            }
            a(lowerCase);
            try {
                if (c.a(str2, this.a)) {
                    return true;
                }
                try {
                    aVar.a(lowerCase, z2);
                    return true;
                } catch (Exception e2) {
                    OTLogger.a("OTSDKExceptions", 6, "Error on restoreDataWithExceptionHandling,Error = " + e2.getMessage());
                    return true;
                }
            } catch (JSONException e3) {
                f.a(e3, new StringBuilder("Error on updating multi-profile id maps. Error = "), 6, "MultiProfileFile");
            }
        }
        return false;
    }

    public b(Context context, e eVar) {
        this.b = context;
        this.a = eVar;
    }

    public final void a(String str) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            return;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        this.a.b().edit().putString("OT_ACTIVE_PROFILE_ID", lowerCase).apply();
        OTLogger.a("MultiProfileFile", 3, "Active profile set to = " + lowerCase);
    }
}
