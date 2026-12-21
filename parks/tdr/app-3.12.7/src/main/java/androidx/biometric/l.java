package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;

/* JADX INFO: compiled from: KeyguardUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class l {

    /* JADX INFO: compiled from: KeyguardUtils.java */
    private static class a {
        static KeyguardManager a(Context context) {
            return (KeyguardManager) context.getSystemService(KeyguardManager.class);
        }
    }

    static KeyguardManager a(Context context) {
        return a.a(context);
    }
}
