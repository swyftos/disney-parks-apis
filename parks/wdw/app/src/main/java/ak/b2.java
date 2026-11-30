package ak;

import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class b2 {
    public static boolean c;
    public static boolean d;

    @NotNull
    public static final kotlinx.coroutines.l0 a = kotlinx.coroutines.g1.b().limitedParallelism(1);

    @NotNull
    public static final kotlinx.coroutines.p0 b = kotlinx.coroutines.q0.a(new kotlinx.coroutines.o0("CsInitCoroutine"));

    @NotNull
    public static final cj.c e = new cj.c(null, 1, null);

    public static void a() {
        if (c && d) {
            synchronized (d1.a) {
                while (true) {
                    try {
                        LinkedBlockingQueue linkedBlockingQueue = d1.d;
                        if (linkedBlockingQueue.isEmpty()) {
                            d1.b = true;
                        } else {
                            x4.b bVar = (x4.b) linkedBlockingQueue.remove();
                            Intrinsics.checkNotNullExpressionValue(bVar, "consumer");
                            wj.c cVarC = wj.c.c();
                            if (cVarC != null) {
                                ik ikVarF = cVarC.f();
                                Intrinsics.checkNotNullExpressionValue(ikVarF, "runtimeModule.runTime");
                                d1.b(bVar, ikVarF);
                            } else {
                                d1.e.k("Contentsquare SDK: Unable to call the public API, make sure you are not opted out of the Contentsquare tracker and SDK was correctly initialized.");
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }
}
