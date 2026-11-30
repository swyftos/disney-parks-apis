package eb0;

import android.content.Context;
import android.content.Intent;
import fb0.w0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class s {
    private static final w0 c = new w0("SplitInstallService");
    private static final Intent d = new Intent("com.google.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage("com.android.vending");
    private final String a;
    fb0.c b;

    s(Context context, String str) {
        this.a = str;
        if (fb0.e0.a(context)) {
            this.b = new fb0.c(fb0.b0.a(context), c, "SplitInstallService", d, q.a, null);
        }
    }
}
