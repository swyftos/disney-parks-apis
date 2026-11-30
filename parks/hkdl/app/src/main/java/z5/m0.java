package z5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class m0 implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<b> f24843b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f24844a;

    private static final class b implements r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Message f24845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private m0 f24846b;

        private b() {
        }

        private void b() {
            this.f24845a = null;
            this.f24846b = null;
            m0.q(this);
        }

        @Override // z5.r.a
        public void a() {
            ((Message) com.google.common.base.p.s(this.f24845a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) com.google.common.base.p.s(this.f24845a));
            b();
            return zSendMessageAtFrontOfQueue;
        }

        public b d(Message message, m0 m0Var) {
            this.f24845a = message;
            this.f24846b = m0Var;
            return this;
        }
    }

    public m0(Handler handler) {
        this.f24844a = handler;
    }

    private static b p() {
        b bVar;
        List<b> list = f24843b;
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
    public static void q(b bVar) {
        List<b> list = f24843b;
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

    @Override // z5.r
    public boolean a(int i6, int i7) {
        return this.f24844a.sendEmptyMessageDelayed(i6, i7);
    }

    @Override // z5.r
    public r.a b(int i6) {
        return p().d(this.f24844a.obtainMessage(i6), this);
    }

    @Override // z5.r
    public boolean c(int i6) {
        com.google.common.base.p.d(i6 != 0);
        return this.f24844a.hasMessages(i6);
    }

    @Override // z5.r
    public r.a d(int i6, Object obj) {
        return p().d(this.f24844a.obtainMessage(i6, obj), this);
    }

    @Override // z5.r
    public void e(Object obj) {
        this.f24844a.removeCallbacksAndMessages(obj);
    }

    @Override // z5.r
    public r.a f(int i6, int i7, int i8) {
        return p().d(this.f24844a.obtainMessage(i6, i7, i8), this);
    }

    @Override // z5.r
    public boolean g(r.a aVar) {
        return ((b) aVar).c(this.f24844a);
    }

    @Override // z5.r
    public r.a h(int i6, int i7, int i8, Object obj) {
        return p().d(this.f24844a.obtainMessage(i6, i7, i8, obj), this);
    }

    @Override // z5.r
    public Looper i() {
        return this.f24844a.getLooper();
    }

    @Override // z5.r
    public boolean j(Runnable runnable) {
        return this.f24844a.post(runnable);
    }

    @Override // z5.r
    public boolean k(Runnable runnable, long j6) {
        return this.f24844a.postDelayed(runnable, j6);
    }

    @Override // z5.r
    public boolean l(int i6) {
        return this.f24844a.sendEmptyMessage(i6);
    }

    @Override // z5.r
    public boolean m(int i6, long j6) {
        return this.f24844a.sendEmptyMessageAtTime(i6, j6);
    }

    @Override // z5.r
    public void n(int i6) {
        com.google.common.base.p.d(i6 != 0);
        this.f24844a.removeMessages(i6);
    }
}
