package fb0;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class b0 {
    public static Context a(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }
}
