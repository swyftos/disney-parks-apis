package yj;

import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class n4 {
    public static final n4 a = new n4();
    public static final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public static o5 c;

    public static void a(p2 p2Var) {
        oe oeVarL;
        Intrinsics.checkNotNullParameter(p2Var, "screenView");
        uj.b bVarI = uj.b.i();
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
