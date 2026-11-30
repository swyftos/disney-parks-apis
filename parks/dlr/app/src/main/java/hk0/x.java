package hk0;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x {
    public final boolean a = false;
    public long b;

    public final void a() {
        if (this.a) {
            if (this.b <= 0) {
                Object[] args = new Object[0];
                Intrinsics.checkNotNullParameter(args, "args");
            } else {
                SystemClock.uptimeMillis();
                this.b = 0L;
            }
        }
    }
}
