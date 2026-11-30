package sm0;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import qm0.k;
import tm0.c;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class b extends k {
    private final Handler b;
    private final boolean c;

    private static final class a extends k.b {
        private final Handler a;
        private final boolean b;
        private volatile boolean c;

        a(Handler handler, boolean z) {
            this.a = handler;
            this.b = z;
        }

        @Override // qm0.k.b
        @SuppressLint({"NewApi"})
        public tm0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.c) {
                return c.a();
            }
            RunnableC0167b runnableC0167b = new RunnableC0167b(this.a, dn0.a.n(runnable));
            Message messageObtain = Message.obtain(this.a, runnableC0167b);
            messageObtain.obj = this;
            if (this.b) {
                messageObtain.setAsynchronous(true);
            }
            this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.c) {
                return runnableC0167b;
            }
            this.a.removeCallbacks(runnableC0167b);
            return c.a();
        }

        @Override // tm0.b
        public void dispose() {
            this.c = true;
            this.a.removeCallbacksAndMessages(this);
        }
    }

    /* JADX INFO: renamed from: sm0.b$b, reason: collision with other inner class name */
    private static final class RunnableC0167b implements Runnable, tm0.b {
        private final Handler a;
        private final Runnable b;
        private volatile boolean c;

        RunnableC0167b(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }

        @Override // tm0.b
        public void dispose() {
            this.a.removeCallbacks(this);
            this.c = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
            } catch (Throwable th) {
                dn0.a.l(th);
            }
        }
    }

    b(Handler handler, boolean z) {
        this.b = handler;
        this.c = z;
    }

    @Override // qm0.k
    public k.b a() {
        return new a(this.b, this.c);
    }

    @Override // qm0.k
    @SuppressLint({"NewApi"})
    public tm0.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        RunnableC0167b runnableC0167b = new RunnableC0167b(this.b, dn0.a.n(runnable));
        Message messageObtain = Message.obtain(this.b, runnableC0167b);
        if (this.c) {
            messageObtain.setAsynchronous(true);
        }
        this.b.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return runnableC0167b;
    }
}
