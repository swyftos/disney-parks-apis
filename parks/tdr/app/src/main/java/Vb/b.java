package Vb;

import Tb.f;
import Tb.h;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import fc.d;
import ic.e;
import java.util.concurrent.TimeUnit;
import rx.exceptions.OnErrorNotImplementedException;

/* JADX INFO: compiled from: LooperScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
class b extends f {
    private final Handler b;

    /* JADX INFO: compiled from: LooperScheduler.java */
    static class a extends f.a {
        private final Handler a;
        private final Ub.b b = Ub.a.a().b();
        private volatile boolean c;

        a(Handler handler) {
            this.a = handler;
        }

        @Override // Tb.h
        public boolean b() {
            return this.c;
        }

        @Override // Tb.f.a
        public h c(Xb.a aVar) {
            return e(aVar, 0L, TimeUnit.MILLISECONDS);
        }

        @Override // Tb.h
        public void d() {
            this.c = true;
            this.a.removeCallbacksAndMessages(this);
        }

        @Override // Tb.f.a
        public h e(Xb.a aVar, long j, TimeUnit timeUnit) {
            if (this.c) {
                return e.c();
            }
            RunnableC0053b runnableC0053b = new RunnableC0053b(this.b.c(aVar), this.a);
            Message messageObtain = Message.obtain(this.a, runnableC0053b);
            messageObtain.obj = this;
            this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.c) {
                return runnableC0053b;
            }
            this.a.removeCallbacks(runnableC0053b);
            return e.c();
        }
    }

    /* JADX INFO: renamed from: Vb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LooperScheduler.java */
    static final class RunnableC0053b implements Runnable, h {
        private final Xb.a a;
        private final Handler b;
        private volatile boolean c;

        RunnableC0053b(Xb.a aVar, Handler handler) {
            this.a = aVar;
            this.b = handler;
        }

        @Override // Tb.h
        public boolean b() {
            return this.c;
        }

        @Override // Tb.h
        public void d() {
            this.c = true;
            this.b.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.call();
            } catch (Throwable th) {
                IllegalStateException illegalStateException = th instanceof OnErrorNotImplementedException ? new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", th) : new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th);
                d.b().a().a(illegalStateException);
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, illegalStateException);
            }
        }
    }

    b(Looper looper) {
        this.b = new Handler(looper);
    }

    @Override // Tb.f
    public f.a a() {
        return new a(this.b);
    }
}
