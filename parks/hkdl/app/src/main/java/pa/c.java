package pa;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.v1;
import t4.x;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    @Override // pa.b
    public l0 a() {
        return this.b;
    }

    @Override // pa.b
    public Executor c() {
        return this.d;
    }

    @Override // pa.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public x d() {
        return this.a;
    }
}
