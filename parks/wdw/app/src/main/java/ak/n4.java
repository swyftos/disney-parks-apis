package ak;

import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class n4 {

    @NotNull
    public static final n4 a = new n4();

    @NotNull
    public static final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();

    @Nullable
    public static o5 c;

    public static void a(@NotNull p2 p2Var) {
        oe oeVarL;
        Intrinsics.checkNotNullParameter(p2Var, "screenView");
        wj.b bVarI = wj.b.i();
        if (bVarI == null || (oeVarL = bVarI.l()) == null || !oeVarL.f) {
            return;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = b;
        concurrentLinkedQueue.add(p2Var);
        o5 o5Var = c;
        if (o5Var != null) {
            Intrinsics.checkNotNullParameter(concurrentLinkedQueue, "queue");
            if (o5Var.b.a.get() != null) {
                o5Var.a(concurrentLinkedQueue);
            }
        }
    }
}
