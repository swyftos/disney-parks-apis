package yj;

import android.os.Handler;
import android.os.Looper;
import com.baidu.platform.comapi.license.LicenseCode;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d1 {
    public static boolean b;
    public static boolean c;
    public static final d1 a = new d1();
    public static final LinkedBlockingQueue d = new LinkedBlockingQueue(LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION);
    public static final aj.c e = new aj.c("ContentsquareConsumerExecutor");

    public static void b(final t4.b bVar, final ik ikVar) {
        if (rl.a()) {
            bVar.accept(ikVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: yj.c1
                @Override // java.lang.Runnable
                public final void run() {
                    d1.d(bVar, ikVar);
                }
            });
        }
    }

    public static final void d(t4.b bVar, ik ikVar) {
        Intrinsics.checkNotNullParameter(bVar, "$consumer");
        Intrinsics.checkNotNullParameter(ikVar, "$runtime");
        bVar.accept(ikVar);
    }

    @JvmOverloads
    public final void a(t4.b<ik> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "consumer");
        c(false, bVar);
    }

    @JvmOverloads
    public final synchronized void c(boolean z, t4.b<ik> bVar) {
        try {
            Intrinsics.checkNotNullParameter(bVar, "consumer");
            if (b) {
                uj.c cVarC = uj.c.c();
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
