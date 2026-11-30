package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχϖϖχϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class ExecutorC0563 implements Executor {

    /* JADX INFO: renamed from: Ж04160416041604160416Ж, reason: contains not printable characters */
    private static final Handler f261704160416041604160416 = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        f261704160416041604160416.post(runnable);
    }
}
