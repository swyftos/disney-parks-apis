package yj;

import android.os.IBinder;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class qk {
    public final aj.c a = new aj.c("GestureStorage");
    public a b;

    public static final class a {
        public final int a;
        public final int b;
        public final WeakReference<IBinder> c;

        public a(IBinder iBinder, int i, int i2) {
            Intrinsics.checkNotNullParameter(iBinder, "windowToken");
            this.a = i;
            this.b = i2;
            this.c = new WeakReference<>(iBinder);
        }
    }
}
