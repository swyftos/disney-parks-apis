package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.c0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Locale;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final Context b;

    public b(Context context) {
        this.b = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
    }

    public final void a(String str) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        this.a.b().edit().putString("OT_ACTIVE_PROFILE_ID", lowerCase).apply();
        OTLogger.a("MultiProfileFile", 3, "Active profile set to = " + lowerCase);
    }

    public final boolean b(String str, String str2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        OTLogger.a("MultiProfileFile", 3, "setProfile called, currentActiveProfileId = " + str + " , newProfileID = " + str2 + " , backupDefaultSharedPreferenceData = " + z + ", restoreDefaultSharedPreferenceData = " + z2);
        if (str2 == null || com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            return false;
        }
        String lowerCase = str2.toLowerCase(Locale.US);
        a aVar = new a(this.b);
        if (lowerCase.equalsIgnoreCase(str)) {
            z4 = false;
            z3 = false;
        } else {
            z3 = z2;
            z4 = z;
        }
        try {
            aVar.d(str, z4, z4, true, true, true, false);
        } catch (Exception e) {
            c0.a(e, new StringBuilder("Error on backupDataWithExceptionHandling,Error = "), 6, "OTSDKExceptions");
        }
        a(lowerCase);
        try {
            if (!d.d(this.a, str2)) {
                try {
                    aVar.c(lowerCase, z3, true, true);
                } catch (Exception e2) {
                    OTLogger.a("OTSDKExceptions", 6, "Error on restoreDataWithExceptionHandling,Error = " + e2.getMessage());
                }
            }
            return true;
        } catch (JSONException e3) {
            b0.a(e3, new StringBuilder("Error on updating multi-profile id maps. Error = "), 6, "MultiProfileFile");
            return false;
        }
    }

    public b(Context context, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        this.b = context;
        this.a = eVar;
    }
}
