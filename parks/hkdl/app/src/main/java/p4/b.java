package p4;

import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final /* synthetic */ class b {
    public static /* synthetic */ int a() {
        int i6 = Build.VERSION.SDK_INT;
        return i6 < 36 ? i6 * 100000 : Build.VERSION.SDK_INT_FULL;
    }
}
