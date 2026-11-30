package hk0;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h3 extends s9 {
    public final ExecutorService a;
    public final fk b;

    public h3(ScheduledExecutorService executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.a = executor;
        fk fkVarA = tk.a(executor);
        Intrinsics.checkNotNullExpressionValue(fkVarA, "from(executor)");
        this.b = fkVarA;
    }

    @Override // hk0.s9
    public final s8 c() {
        s8 s8VarC = this.b.c();
        Intrinsics.checkNotNullExpressionValue(s8VarC, "executorScheduler.createWorker()");
        return s8VarC;
    }

    @Override // hk0.s9
    public final void d() {
        if (this.a.isShutdown()) {
            return;
        }
        this.a.shutdown();
    }
}
