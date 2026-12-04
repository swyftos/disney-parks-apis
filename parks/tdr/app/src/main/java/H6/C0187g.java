package H6;

import L4.HandlerC0192a;
import X4.AbstractC0766j;
import X4.C0767k;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: H6.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0187g {
    private static final Object b = new Object();
    private static C0187g c;
    private final Handler a;

    private C0187g(Looper looper) {
        this.a = new HandlerC0192a(looper);
    }

    public static C0187g a() {
        C0187g c0187g;
        synchronized (b) {
            try {
                if (c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    c = new C0187g(handlerThread.getLooper());
                }
                c0187g = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0187g;
    }

    public static Executor d() {
        return u.a;
    }

    public <ResultT> AbstractC0766j<ResultT> b(final Callable<ResultT> callable) {
        final C0767k c0767k = new C0767k();
        c(new Runnable() { // from class: H6.t
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                C0767k c0767k2 = c0767k;
                try {
                    c0767k2.c(callable2.call());
                } catch (MlKitException e) {
                    c0767k2.b(e);
                } catch (Exception e2) {
                    c0767k2.b(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e2));
                }
            }
        });
        return c0767k.a();
    }

    public void c(Runnable runnable) {
        d().execute(runnable);
    }
}
