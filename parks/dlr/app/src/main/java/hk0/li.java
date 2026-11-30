package hk0;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class li {
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicInteger c = new AtomicInteger(0);
    public final ThreadLocal d = new ThreadLocal();
    public final boolean a = false;

    public final void a() {
        if (this.a) {
            Long l = (Long) this.d.get();
            if (l == null) {
                Object[] args = new Object[0];
                Intrinsics.checkNotNullParameter(args, "args");
            } else {
                this.c.incrementAndGet();
                this.b.addAndGet((int) (SystemClock.uptimeMillis() - l.longValue()));
                this.d.set(null);
            }
        }
    }
}
