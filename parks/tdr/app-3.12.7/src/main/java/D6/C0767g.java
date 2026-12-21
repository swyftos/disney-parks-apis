package D6;

import K4.HandlerC0942a;
import W4.AbstractC2002j;
import W4.C2003k;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: D6.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C0767g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f1545b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C0767g f1546c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f1547a;

    private C0767g(Looper looper) {
        this.f1547a = new HandlerC0942a(looper);
    }

    public static C0767g a() {
        C0767g c0767g;
        synchronized (f1545b) {
            try {
                if (f1546c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f1546c = new C0767g(handlerThread.getLooper());
                }
                c0767g = f1546c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0767g;
    }

    public static Executor d() {
        return u.f1606a;
    }

    public <ResultT> AbstractC2002j<ResultT> b(final Callable<ResultT> callable) {
        final C2003k c2003k = new C2003k();
        c(new Runnable() { // from class: D6.t
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                C2003k c2003k2 = c2003k;
                try {
                    c2003k2.c(callable2.call());
                } catch (MlKitException e10) {
                    c2003k2.b(e10);
                } catch (Exception e11) {
                    c2003k2.b(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e11));
                }
            }
        });
        return c2003k.a();
    }

    public void c(Runnable runnable) {
        d().execute(runnable);
    }
}
