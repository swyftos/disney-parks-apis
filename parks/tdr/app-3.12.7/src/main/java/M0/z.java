package M0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SystemHandlerWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class z implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<b> f7481b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f7482a;

    /* JADX INFO: compiled from: SystemHandlerWrapper.java */
    private static final class b implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Message f7483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private z f7484b;

        private b() {
        }

        private void b() {
            this.f7483a = null;
            this.f7484b = null;
            z.n(this);
        }

        @Override // M0.i.a
        public void a() {
            ((Message) C1466a.e(this.f7483a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) C1466a.e(this.f7483a));
            b();
            return zSendMessageAtFrontOfQueue;
        }

        public b d(Message message, z zVar) {
            this.f7483a = message;
            this.f7484b = zVar;
            return this;
        }
    }

    public z(Handler handler) {
        this.f7482a = handler;
    }

    private static b m() {
        b bVar;
        List<b> list = f7481b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(b bVar) {
        List<b> list = f7481b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M0.i
    public boolean a(i.a aVar) {
        return ((b) aVar).c(this.f7482a);
    }

    @Override // M0.i
    public i.a b(int i10) {
        return m().d(this.f7482a.obtainMessage(i10), this);
    }

    @Override // M0.i
    public boolean c(int i10) {
        C1466a.a(i10 != 0);
        return this.f7482a.hasMessages(i10);
    }

    @Override // M0.i
    public i.a d(int i10, Object obj) {
        return m().d(this.f7482a.obtainMessage(i10, obj), this);
    }

    @Override // M0.i
    public void e(Object obj) {
        this.f7482a.removeCallbacksAndMessages(obj);
    }

    @Override // M0.i
    public Looper f() {
        return this.f7482a.getLooper();
    }

    @Override // M0.i
    public i.a g(int i10, int i11, int i12) {
        return m().d(this.f7482a.obtainMessage(i10, i11, i12), this);
    }

    @Override // M0.i
    public boolean h(Runnable runnable) {
        return this.f7482a.post(runnable);
    }

    @Override // M0.i
    public boolean i(int i10) {
        return this.f7482a.sendEmptyMessage(i10);
    }

    @Override // M0.i
    public boolean j(int i10, long j10) {
        return this.f7482a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // M0.i
    public void k(int i10) {
        C1466a.a(i10 != 0);
        this.f7482a.removeMessages(i10);
    }
}
