package t4;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class h {

    private static class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f21939a;

        a(Handler handler) {
            this.f21939a = (Handler) x4.j.j(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f21939a.post((Runnable) x4.j.j(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f21939a + " is shutting down");
        }
    }

    public static Executor a(Handler handler) {
        return new a(handler);
    }
}
