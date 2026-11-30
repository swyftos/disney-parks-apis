package f7;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.base.s;
import h6.m0;
import h6.q0;
import h6.t;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes13.dex */
public final class m implements n {
    public static final c d = g(false, -9223372036854775807L);
    public static final c e = g(true, -9223372036854775807L);
    public static final c f;
    public static final c g;
    private final g7.a a;
    private d<? extends e> b;
    private IOException c;

    public interface b<T extends e> {
        c d(T t, long j, long j2, IOException iOException, int i);

        void f(T t, long j, long j2, boolean z);

        default void l(T t, long j, long j2, int i) {
        }

        void n(T t, long j, long j2);
    }

    public static final class c {
        private final int a;
        private final long b;

        public boolean c() {
            int i = this.a;
            return i == 0 || i == 1;
        }

        private c(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private final class d<T extends e> extends Handler implements Runnable {
        public final int a;
        private final T b;
        private final long c;
        private b<T> d;
        private IOException e;
        private int f;
        private Thread g;
        private boolean h;
        private volatile boolean i;

        public d(Looper looper, T t, b<T> bVar, int i, long j) {
            super(looper);
            this.b = t;
            this.d = bVar;
            this.a = i;
            this.c = j;
        }

        private void b() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((b) s.s(this.d)).l(this.b, jElapsedRealtime, jElapsedRealtime - this.c, this.f);
            this.e = null;
            m.this.a.execute((Runnable) s.s(m.this.b));
        }

        private void c() {
            m.this.b = null;
        }

        private long d() {
            return Math.min((this.f - 1) * ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, ReaderConnectionParams.DEFAULT_CONNECTION_TIMEOUT);
        }

        public void a(boolean z) {
            this.i = z;
            this.e = null;
            if (hasMessages(1)) {
                this.h = true;
                removeMessages(1);
                if (!z) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.h = true;
                        this.b.cancelLoad();
                        Thread thread = this.g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) s.s(this.d)).f(this.b, jElapsedRealtime, jElapsedRealtime - this.c, true);
                this.d = null;
            }
        }

        public void e(int i) throws IOException {
            IOException iOException = this.e;
            if (iOException != null && this.f > i) {
                throw iOException;
            }
        }

        public void f(long j) {
            s.y(m.this.b == null);
            m.this.b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(1, j);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.i) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                b();
                return;
            }
            if (i == 4) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.c;
            b bVar = (b) s.s(this.d);
            if (this.h) {
                bVar.f(this.b, jElapsedRealtime, j, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 2) {
                try {
                    bVar.n(this.b, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    t.d("LoadTask", "Unexpected exception handling load completed", e);
                    m.this.c = new h(e);
                    return;
                }
            }
            if (i2 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            c cVarD = bVar.d(this.b, jElapsedRealtime, j, iOException, i3);
            if (cVarD.a == 3) {
                m.this.c = this.e;
            } else if (cVarD.a != 2) {
                if (cVarD.a == 1) {
                    this.f = 1;
                }
                f(cVarD.b != -9223372036854775807L ? cVarD.b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = this.h;
                    this.g = Thread.currentThread();
                }
                if (!z) {
                    m0.a("load:" + this.b.getClass().getSimpleName());
                    try {
                        this.b.load();
                        m0.b();
                    } catch (Throwable th2) {
                        m0.b();
                        throw th2;
                    }
                }
                synchronized (this) {
                    this.g = null;
                    Thread.interrupted();
                }
                if (this.i) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e) {
                if (this.i) {
                    return;
                }
                obtainMessage(3, e).sendToTarget();
            } catch (Error e2) {
                if (!this.i) {
                    t.d("LoadTask", "Unexpected error loading stream", e2);
                    obtainMessage(4, e2).sendToTarget();
                }
                throw e2;
            } catch (Exception e3) {
                if (this.i) {
                    return;
                }
                t.d("LoadTask", "Unexpected exception loading stream", e3);
                obtainMessage(3, new h(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                if (this.i) {
                    return;
                }
                t.d("LoadTask", "OutOfMemory error loading stream", e4);
                obtainMessage(3, new h(e4)).sendToTarget();
            }
        }
    }

    public interface e {
        void cancelLoad();

        void load() throws IOException;
    }

    public interface f {
        void onLoaderReleased();
    }

    private static final class g implements Runnable {
        private final f a;

        public g(f fVar) {
            this.a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onLoaderReleased();
        }
    }

    public static final class h extends IOException {
        public h(Throwable th2) {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("Unexpected ");
            sb.append(th2.getClass().getSimpleName());
            if (th2.getMessage() != null) {
                str = ": " + th2.getMessage();
            } else {
                str = ResidentOffersDataFactory.EMPTY_STRING;
            }
            sb.append(str);
            super(sb.toString(), th2);
        }
    }

    static {
        long j = -9223372036854775807L;
        f = new c(2, j);
        g = new c(3, j);
    }

    public m(String str) {
        this(g7.a.j0(q0.V0("ExoPlayer:Loader:" + str), new h6.k() { // from class: f7.l
            @Override // h6.k
            public final void accept(Object obj) {
                ((ExecutorService) obj).shutdown();
            }
        }));
    }

    public static c g(boolean z, long j) {
        return new c(z ? 1 : 0, j);
    }

    public void e() {
        ((d) s.s(this.b)).a(false);
    }

    public void f() {
        this.c = null;
    }

    public boolean h() {
        return this.c != null;
    }

    public boolean i() {
        return this.b != null;
    }

    public void j(int i) throws IOException {
        IOException iOException = this.c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.b;
        if (dVar != null) {
            if (i == Integer.MIN_VALUE) {
                i = dVar.a;
            }
            dVar.e(i);
        }
    }

    public void k() {
        l(null);
    }

    public void l(f fVar) {
        d<? extends e> dVar = this.b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.a.execute(new g(fVar));
        }
        this.a.release();
    }

    public <T extends e> long m(T t, b<T> bVar, int i) {
        Looper looper = (Looper) s.s(Looper.myLooper());
        this.c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t, bVar, i, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }

    @Override // f7.n
    public void maybeThrowError() throws IOException {
        j(Integer.MIN_VALUE);
    }

    public m(g7.a aVar) {
        this.a = aVar;
    }
}
