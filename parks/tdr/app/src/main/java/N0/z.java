package N0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SystemHandlerWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class z implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<b> f3134b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f3135a;

    /* JADX INFO: compiled from: SystemHandlerWrapper.java */
    private static final class b implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Message f3136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private z f3137b;

        private b() {
        }

        private void b() {
            this.f3136a = null;
            this.f3137b = null;
            z.n(this);
        }

        @Override // N0.i.a
        public void a() {
            ((Message) C0574a.e(this.f3136a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) C0574a.e(this.f3136a));
            b();
            return zSendMessageAtFrontOfQueue;
        }

        public b d(Message message, z zVar) {
            this.f3136a = message;
            this.f3137b = zVar;
            return this;
        }
    }

    public z(Handler handler) {
        this.f3135a = handler;
    }

    private static b m() {
        b bVar;
        List<b> list = f3134b;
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
        List<b> list = f3134b;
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

    @Override // N0.i
    public i.a a(int i5) {
        return m().d(this.f3135a.obtainMessage(i5), this);
    }

    @Override // N0.i
    public boolean b(int i5) {
        C0574a.a(i5 != 0);
        return this.f3135a.hasMessages(i5);
    }

    @Override // N0.i
    public i.a c(int i5, Object obj) {
        return m().d(this.f3135a.obtainMessage(i5, obj), this);
    }

    @Override // N0.i
    public void d(Object obj) {
        this.f3135a.removeCallbacksAndMessages(obj);
    }

    @Override // N0.i
    public Looper e() {
        return this.f3135a.getLooper();
    }

    @Override // N0.i
    public i.a f(int i5, int i6, int i7) {
        return m().d(this.f3135a.obtainMessage(i5, i6, i7), this);
    }

    @Override // N0.i
    public boolean g(i.a aVar) {
        return ((b) aVar).c(this.f3135a);
    }

    @Override // N0.i
    public boolean h(Runnable runnable) {
        return this.f3135a.post(runnable);
    }

    @Override // N0.i
    public boolean i(int i5) {
        return this.f3135a.sendEmptyMessage(i5);
    }

    @Override // N0.i
    public boolean j(int i5, long j5) {
        return this.f3135a.sendEmptyMessageAtTime(i5, j5);
    }

    @Override // N0.i
    public void k(int i5) {
        C0574a.a(i5 != 0);
        this.f3135a.removeMessages(i5);
    }
}
