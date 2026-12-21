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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
class b extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f12400b;

    /* JADX INFO: compiled from: LooperScheduler.java */
    static class a extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f12401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Ub.b f12402b = Ub.a.a().b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f12403c;

        a(Handler handler) {
            this.f12401a = handler;
        }

        @Override // Tb.h
        public boolean b() {
            return this.f12403c;
        }

        @Override // Tb.f.a
        public h c(Xb.a aVar) {
            return e(aVar, 0L, TimeUnit.MILLISECONDS);
        }

        @Override // Tb.h
        public void d() {
            this.f12403c = true;
            this.f12401a.removeCallbacksAndMessages(this);
        }

        @Override // Tb.f.a
        public h e(Xb.a aVar, long j10, TimeUnit timeUnit) {
            if (this.f12403c) {
                return e.c();
            }
            RunnableC0139b runnableC0139b = new RunnableC0139b(this.f12402b.c(aVar), this.f12401a);
            Message messageObtain = Message.obtain(this.f12401a, runnableC0139b);
            messageObtain.obj = this;
            this.f12401a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j10));
            if (!this.f12403c) {
                return runnableC0139b;
            }
            this.f12401a.removeCallbacks(runnableC0139b);
            return e.c();
        }
    }

    /* JADX INFO: renamed from: Vb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LooperScheduler.java */
    static final class RunnableC0139b implements Runnable, h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Xb.a f12404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f12405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f12406c;

        RunnableC0139b(Xb.a aVar, Handler handler) {
            this.f12404a = aVar;
            this.f12405b = handler;
        }

        @Override // Tb.h
        public boolean b() {
            return this.f12406c;
        }

        @Override // Tb.h
        public void d() {
            this.f12406c = true;
            this.f12405b.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f12404a.call();
            } catch (Throwable th) {
                IllegalStateException illegalStateException = th instanceof OnErrorNotImplementedException ? new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", th) : new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th);
                d.b().a().a(illegalStateException);
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, illegalStateException);
            }
        }
    }

    b(Looper looper) {
        this.f12400b = new Handler(looper);
    }

    @Override // Tb.f
    public f.a a() {
        return new a(this.f12400b);
    }
}
