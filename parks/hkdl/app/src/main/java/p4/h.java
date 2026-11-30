package p4;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h {

    private static class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f20911a;

        a(Handler handler) {
            this.f20911a = (Handler) t4.j.j(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f20911a.post((Runnable) t4.j.j(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f20911a + " is shutting down");
        }
    }

    public static Executor a(Handler handler) {
        return new a(handler);
    }
}
