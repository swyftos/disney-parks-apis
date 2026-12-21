package co.ujet.android.common.util;

import android.content.Context;
import co.ujet.android.UjetResponseCallback;
import co.ujet.android.api.lib.Authenticator;
import co.ujet.android.data.UjetContext;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class SessionManagerUtil {
    public static UjetResponseCallback a;

    public static void a(Context context) {
        Logger.e("Clear user data", new Object[0]);
        UjetContext ujetContextM = Injection.m(context);
        ujetContextM.c = null;
        ujetContextM.b = null;
        ujetContextM.d = null;
        ujetContextM.e = null;
        ujetContextM.a(false);
        Authenticator authenticatorC = Injection.c(context);
        authenticatorC.d();
        authenticatorC.g.edit().remove("user_name").apply();
        String[] list = new File(context.getFilesDir().getParent() + "/shared_prefs/").list();
        if (list == null || list.length <= 0) {
            return;
        }
        for (String str : list) {
            String strReplace = str.replace(".xml", "");
            if (strReplace.toLowerCase().startsWith("co.ujet.android") && !strReplace.equals("co.ujet.android.data.auth")) {
                context.getSharedPreferences(strReplace, 0).edit().clear().apply();
            }
        }
    }

    public static void a() {
        UjetResponseCallback ujetResponseCallback = a;
        if (ujetResponseCallback != null) {
            ujetResponseCallback.onFinished();
            a = null;
        }
    }
}
