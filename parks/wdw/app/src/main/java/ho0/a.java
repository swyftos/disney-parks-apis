package ho0;

import go0.f;

/* JADX INFO: loaded from: classes31.dex */
public final class a {
    public static void a() {
        if (io0.a.i()) {
            if ((Thread.currentThread() instanceof f) || io0.a.k()) {
                throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
            }
        }
    }
}
