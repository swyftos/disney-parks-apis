package yj;

import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class dk {
    public static final yk a = new yk(1);
    public static final aj.c b = new aj.c("CPUThreadPool");

    public static void a(rj rjVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(rjVar, "task");
        yk ykVar = a;
        synchronized (ykVar) {
            Intrinsics.checkNotNullParameter(rjVar, "task");
            try {
                ykVar.a.execute(rjVar);
                z = true;
            } catch (RejectedExecutionException e) {
                ykVar.b.g(e, "addTask failed");
                z = false;
            }
        }
        if (z) {
            return;
        }
        b.h("the CPUThreadPool is full, a task was skipped");
    }
}
