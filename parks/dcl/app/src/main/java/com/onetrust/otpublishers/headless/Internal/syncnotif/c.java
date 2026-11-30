package com.onetrust.otpublishers.headless.Internal.syncnotif;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    public boolean c;
    public int d;
    public JSONObject a = new JSONObject();
    public JSONObject b = new JSONObject();
    public int e = 10;

    public void a(Context context) {
        f fVar;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(context, "AppDataParser")) {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                fVar = null;
            }
            if (z) {
                sharedPreferences = fVar;
            }
            sharedPreferences.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 10).apply();
        }
    }
}
