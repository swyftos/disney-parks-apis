package h6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class j0 implements p {
    private static final List<b> b = new ArrayList(50);
    private final Handler a;

    private static final class b implements p.a {
        private Message a;
        private j0 b;

        private b() {
        }

        private void a() {
            this.a = null;
            this.b = null;
            j0.d(this);
        }

        public boolean b(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) com.google.common.base.s.s(this.a));
            a();
            return zSendMessageAtFrontOfQueue;
        }

        public b c(Message message, j0 j0Var) {
            this.a = message;
            this.b = j0Var;
            return this;
        }

        @Override // h6.p.a
        public void sendToTarget() {
            ((Message) com.google.common.base.s.s(this.a)).sendToTarget();
            a();
        }
    }

    public j0(Handler handler) {
        this.a = handler;
    }

    private static b c() {
        b bVar;
        List<b> list = b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(b bVar) {
        List<b> list = b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // h6.p
    public boolean a(p.a aVar) {
        return ((b) aVar).b(this.a);
    }

    @Override // h6.p
    public Looper getLooper() {
        return this.a.getLooper();
    }

    @Override // h6.p
    public boolean hasMessages(int i) {
        com.google.common.base.s.d(i != 0);
        return this.a.hasMessages(i);
    }

    @Override // h6.p
    public p.a obtainMessage(int i) {
        return c().c(this.a.obtainMessage(i), this);
    }

    @Override // h6.p
    public boolean post(Runnable runnable) {
        return this.a.post(runnable);
    }

    @Override // h6.p
    public boolean postDelayed(Runnable runnable, long j) {
        return this.a.postDelayed(runnable, j);
    }

    @Override // h6.p
    public void removeCallbacksAndMessages(Object obj) {
        this.a.removeCallbacksAndMessages(obj);
    }

    @Override // h6.p
    public void removeMessages(int i) {
        com.google.common.base.s.d(i != 0);
        this.a.removeMessages(i);
    }

    @Override // h6.p
    public boolean sendEmptyMessage(int i) {
        return this.a.sendEmptyMessage(i);
    }

    @Override // h6.p
    public boolean sendEmptyMessageAtTime(int i, long j) {
        return this.a.sendEmptyMessageAtTime(i, j);
    }

    @Override // h6.p
    public boolean sendEmptyMessageDelayed(int i, int i2) {
        return this.a.sendEmptyMessageDelayed(i, i2);
    }

    @Override // h6.p
    public p.a obtainMessage(int i, Object obj) {
        return c().c(this.a.obtainMessage(i, obj), this);
    }

    @Override // h6.p
    public p.a obtainMessage(int i, int i2, int i3) {
        return c().c(this.a.obtainMessage(i, i2, i3), this);
    }

    @Override // h6.p
    public p.a obtainMessage(int i, int i2, int i3, Object obj) {
        return c().c(this.a.obtainMessage(i, i2, i3, obj), this);
    }
}
