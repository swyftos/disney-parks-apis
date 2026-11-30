package rm0;

import qm0.f;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a {
    public static void a() {
        if (sm0.a.i()) {
            if ((Thread.currentThread() instanceof f) || sm0.a.k()) {
                throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
            }
        }
    }
}
