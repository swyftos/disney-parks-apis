package androidx.core.app;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: compiled from: BundleCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Deprecated
public final class d {
    @Deprecated
    public static IBinder a(Bundle bundle, String str) {
        return bundle.getBinder(str);
    }
}
