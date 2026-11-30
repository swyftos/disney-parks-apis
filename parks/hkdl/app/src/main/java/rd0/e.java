package rd0;

import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_common.zzlx;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@KeepForSdk
public class e<DetectionResultT> implements Closeable, d0 {
    private static final GmsLogger f = new GmsLogger("MobileVisionBase", "");
    public static final /* synthetic */ int g = 0;
    private final AtomicBoolean a = new AtomicBoolean(false);
    private final com.google.mlkit.common.sdkinternal.f b;
    private final CancellationTokenSource c;
    private final Executor d;
    private final Task e;

    @KeepForSdk
    public e(com.google.mlkit.common.sdkinternal.f<DetectionResultT, qd0.a> fVar, Executor executor) {
        this.b = fVar;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        fVar.c();
        this.e = fVar.a(executor, new Callable() { // from class: rd0.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i = e.g;
                return null;
            }
        }, cancellationTokenSource.getToken()).addOnFailureListener(new OnFailureListener() { // from class: rd0.h
            public final void onFailure(Exception exc) {
                e.f.e("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    @KeepForSdk
    public synchronized Task<DetectionResultT> b(final qd0.a aVar) {
        Preconditions.checkNotNull(aVar, "InputImage can not be null");
        if (this.a.get()) {
            return Tasks.forException(new fd0.a("This detector is already closed!", 14));
        }
        if (aVar.j() < 32 || aVar.f() < 32) {
            return Tasks.forException(new fd0.a("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new Callable() { // from class: rd0.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.f(aVar);
            }
        }, this.c.getToken());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, kd0.a
    @KeepForSdk
    @t0(u.a.ON_DESTROY)
    public synchronized void close() {
        if (this.a.getAndSet(true)) {
            return;
        }
        this.c.cancel();
        this.b.e(this.d);
    }

    final /* synthetic */ Object f(qd0.a aVar) throws Exception {
        zzlx zzlxVarZze = zzlx.zze("detectorTaskWithResource#run");
        zzlxVarZze.zzb();
        try {
            Object objI = this.b.i(aVar);
            zzlxVarZze.close();
            return objI;
        } catch (Throwable th) {
            try {
                zzlxVarZze.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }
}
