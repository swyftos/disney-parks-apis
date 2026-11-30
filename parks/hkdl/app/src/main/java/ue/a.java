package ue;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class a {
    private a() {
    }

    static a c() {
        return new a();
    }

    boolean a(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }

    boolean b(Context context) {
        return a(context, new Intent("android.intent.action.VIEW", Uri.parse("https://")));
    }
}
