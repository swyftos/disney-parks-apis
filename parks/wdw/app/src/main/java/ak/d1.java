package ak;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class d1 {
    public static boolean b;
    public static boolean c;

    @NotNull
    public static final d1 a = new d1();

    @NotNull
    public static final LinkedBlockingQueue d = new LinkedBlockingQueue(androidx.recyclerview.widget.l.e.DEFAULT_DRAG_ANIMATION_DURATION);

    @NotNull
    public static final cj.c e = new cj.c("ContentsquareConsumerExecutor");

    public static void b(final x4.b bVar, final ik ikVar) {
        if (rl.a()) {
            bVar.accept(ikVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ak.c1
                @Override // java.lang.Runnable
                public final void run() {
                    d1.d(bVar, ikVar);
                }
            });
        }
    }

    public static final void d(x4.b bVar, ik ikVar) {
        Intrinsics.checkNotNullParameter(bVar, "$consumer");
        Intrinsics.checkNotNullParameter(ikVar, "$runtime");
        bVar.accept(ikVar);
    }

    @JvmOverloads
    public final void a(@NotNull x4.b<ik> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "consumer");
        c(false, bVar);
    }

    @JvmOverloads
    public final synchronized void c(boolean z, @NotNull x4.b<ik> bVar) {
        try {
            Intrinsics.checkNotNullParameter(bVar, "consumer");
            if (b) {
                wj.c cVarC = wj.c.c();
                if (cVarC != null) {
                    ik ikVarF = cVarC.f();
                    Intrinsics.checkNotNullExpressionValue(ikVarF, "runtimeModule.runTime");
                    b(bVar, ikVarF);
                } else {
                    e.k("Contentsquare SDK: Unable to call the public API, make sure you are not opted out of the Contentsquare tracker and SDK was correctly initialized.");
                }
            } else if (!z && !c) {
                e.k("Contentsquare call ignored because SDK is not initialized yet.");
            } else if (!d.offer(bVar)) {
                e.k("Contentsquare SDK: Initialization pending, API command buffer is full.");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
