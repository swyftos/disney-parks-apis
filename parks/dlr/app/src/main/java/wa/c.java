package wa;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.v1;
import x4.x;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class c implements b {
    private final x a;
    private final l0 b;
    final Handler c = new Handler(Looper.getMainLooper());
    private final Executor d = new a();

    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            c.this.c.post(runnable);
        }
    }

    public c(Executor executor) {
        x xVar = new x(executor);
        this.a = xVar;
        this.b = v1.b(xVar);
    }

    @Override // wa.b
    public l0 a() {
        return this.b;
    }

    @Override // wa.b
    public Executor c() {
        return this.d;
    }

    @Override // wa.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public x d() {
        return this.a;
    }
}
