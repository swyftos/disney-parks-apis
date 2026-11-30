package ak;

import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class dk {

    @NotNull
    public static final yk a = new yk(1);

    @NotNull
    public static final cj.c b = new cj.c("CPUThreadPool");

    public static void a(@NotNull rj rjVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(rjVar, "task");
        yk ykVar = a;
        synchronized (ykVar) {
            try {
                Intrinsics.checkNotNullParameter(rjVar, "task");
                try {
                    ykVar.a.execute(rjVar);
                    z = true;
                } catch (RejectedExecutionException e) {
                    ykVar.b.g(e, "addTask failed");
                    z = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z) {
            return;
        }
        b.h("the CPUThreadPool is full, a task was skipped");
    }
}
