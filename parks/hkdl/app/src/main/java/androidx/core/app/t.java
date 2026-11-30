package androidx.core.app;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class t {
    static int a(boolean z6, int i6) {
        int i7;
        if (!z6) {
            i7 = 67108864;
        } else {
            if (Build.VERSION.SDK_INT < 31) {
                return i6;
            }
            i7 = 33554432;
        }
        return i7 | i6;
    }

    public static PendingIntent b(Context context, int i6, Intent intent, int i7, boolean z6) {
        return PendingIntent.getActivity(context, i6, intent, a(z6, i7));
    }
}
