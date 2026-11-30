package yj;

import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b2 {
    public static boolean c;
    public static boolean d;
    public static final kotlinx.coroutines.l0 a = kotlinx.coroutines.g1.b().limitedParallelism(1);
    public static final kotlinx.coroutines.p0 b = kotlinx.coroutines.q0.a(new kotlinx.coroutines.o0("CsInitCoroutine"));
    public static final aj.c e = new aj.c(null, 1, null);

    public static void a() {
        if (c && d) {
            synchronized (d1.a) {
                while (true) {
                    try {
                        LinkedBlockingQueue linkedBlockingQueue = d1.d;
                        if (linkedBlockingQueue.isEmpty()) {
                            d1.b = true;
                        } else {
                            t4.b bVar = (t4.b) linkedBlockingQueue.remove();
                            Intrinsics.checkNotNullExpressionValue(bVar, "consumer");
                            uj.c cVarC = uj.c.c();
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
