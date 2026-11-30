package ue;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class d {
    d() {
    }

    static d c() {
        return new d();
    }

    Intent a(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(String.format("%s://", str)));
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addCategory("android.intent.category.BROWSABLE");
        return intent;
    }

    Intent b(Context context, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addFlags(268435456);
        Context applicationContext = context.getApplicationContext();
        if (k.b(applicationContext)) {
            k.a(applicationContext, intent);
        }
        return intent;
    }
}
