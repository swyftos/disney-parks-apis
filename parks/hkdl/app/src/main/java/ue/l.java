package ue;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class l {
    static String a(String str, Context context) {
        return context.getApplicationContext().getSharedPreferences("com.braintreepayament.browserswitch.persistentstore", 0).getString(str, null);
    }

    static void b(String str, String str2, Context context) {
        context.getApplicationContext().getSharedPreferences("com.braintreepayament.browserswitch.persistentstore", 0).edit().putString(str, str2).apply();
    }

    static void c(String str, Context context) {
        context.getApplicationContext().getSharedPreferences("com.braintreepayament.browserswitch.persistentstore", 0).edit().remove(str).apply();
    }
}
