package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;

/* JADX INFO: compiled from: KeyguardUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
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
