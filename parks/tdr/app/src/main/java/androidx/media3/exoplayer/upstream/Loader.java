package androidx.media3.exoplayer.upstream;

import N0.C;
import N0.C0574a;
import N0.G;
import N0.m;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class Loader {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f11347d = g(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f11348e = g(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f11349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f11350g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f11351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d<? extends e> f11352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f11353c;

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("Unexpected ");
            sb.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb.append(str);
            super(sb.toString(), th);
        }
    }

    public interface b<T extends e> {
        c f(T t5, long j5, long j6, IOException iOException, int i5);

        void r(T t5, long j5, long j6);

        void u(T t5, long j5, long j6, boolean z4);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f11355b;

        public boolean c() {
            int i5 = this.f11354a;
            return i5 == 0 || i5 == 1;
        }

        private c(int i5, long j5) {
            this.f11354a = i5;
            this.f11355b = j5;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private final class d<T extends e> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f11357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f11358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b<T> f11359d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IOException f11360e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f11361f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Thread f11362g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f11363h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f11364i;

        public d(Looper looper, T t5, b<T> bVar, int i5, long j5) {
            super(looper);
            this.f11357b = t5;
            this.f11359d = bVar;
            this.f11356a = i5;
            this.f11358c = j5;
        }

        private void b() {
            this.f11360e = null;
            Loader.this.f11351a.execute((Runnable) C0574a.e(Loader.this.f11352b));
        }

        private void c() {
            Loader.this.f11352b = null;
        }

        private long d() {
            return Math.min((this.f11361f - 1) * 1000, 5000);
        }

        public void a(boolean z4) {
            this.f11364i = z4;
            this.f11360e = null;
            if (hasMessages(1)) {
                this.f11363h = true;
                removeMessages(1);
                if (!z4) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f11363h = true;
                        this.f11357b.c();
                        Thread thread = this.f11362g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z4) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) C0574a.e(this.f11359d)).u(this.f11357b, jElapsedRealtime, jElapsedRealtime - this.f11358c, true);
                this.f11359d = null;
            }
        }

        public void e(int i5) throws IOException {
            IOException iOException = this.f11360e;
            if (iOException != null && this.f11361f > i5) {
                throw iOException;
            }
        }

        public void f(long j5) {
            C0574a.g(Loader.this.f11352b == null);
            Loader.this.f11352b = this;
            if (j5 > 0) {
                sendEmptyMessageDelayed(1, j5);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f11364i) {
                return;
            }
            int i5 = message.what;
            if (i5 == 1) {
                b();
                return;
            }
            if (i5 == 4) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = jElapsedRealtime - this.f11358c;
            b bVar = (b) C0574a.e(this.f11359d);
            if (this.f11363h) {
                bVar.u(this.f11357b, jElapsedRealtime, j5, false);
                return;
            }
            int i6 = message.what;
            if (i6 == 2) {
                try {
                    bVar.r(this.f11357b, jElapsedRealtime, j5);
                    return;
                } catch (RuntimeException e5) {
                    m.d("LoadTask", "Unexpected exception handling load completed", e5);
                    Loader.this.f11353c = new UnexpectedLoaderException(e5);
                    return;
                }
            }
            if (i6 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f11360e = iOException;
            int i7 = this.f11361f + 1;
            this.f11361f = i7;
            c cVarF = bVar.f(this.f11357b, jElapsedRealtime, j5, iOException, i7);
            if (cVarF.f11354a == 3) {
                Loader.this.f11353c = this.f11360e;
            } else if (cVarF.f11354a != 2) {
                if (cVarF.f11354a == 1) {
                    this.f11361f = 1;
                }
                f(cVarF.f11355b != -9223372036854775807L ? cVarF.f11355b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z4;
            try {
                synchronized (this) {
                    z4 = this.f11363h;
                    this.f11362g = Thread.currentThread();
                }
                if (!z4) {
                    C.a("load:" + this.f11357b.getClass().getSimpleName());
                    try {
                        this.f11357b.b();
                        C.b();
                    } catch (Throwable th) {
                        C.b();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f11362g = null;
                    Thread.interrupted();
                }
                if (this.f11364i) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e5) {
                if (this.f11364i) {
                    return;
                }
                obtainMessage(3, e5).sendToTarget();
            } catch (Error e6) {
                if (!this.f11364i) {
                    m.d("LoadTask", "Unexpected error loading stream", e6);
                    obtainMessage(4, e6).sendToTarget();
                }
                throw e6;
            } catch (Exception e7) {
                if (this.f11364i) {
                    return;
                }
                m.d("LoadTask", "Unexpected exception loading stream", e7);
                obtainMessage(3, new UnexpectedLoaderException(e7)).sendToTarget();
            } catch (OutOfMemoryError e8) {
                if (this.f11364i) {
                    return;
                }
                m.d("LoadTask", "OutOfMemory error loading stream", e8);
                obtainMessage(3, new UnexpectedLoaderException(e8)).sendToTarget();
            }
        }
    }

    public interface e {
        void b() throws IOException;

        void c();
    }

    public interface f {
        void j();
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f11366a;

        public g(f fVar) {
            this.f11366a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11366a.j();
        }
    }

    static {
        long j5 = -9223372036854775807L;
        f11349f = new c(2, j5);
        f11350g = new c(3, j5);
    }

    public Loader(String str) {
        this.f11351a = G.M0("ExoPlayer:Loader:" + str);
    }

    public static c g(boolean z4, long j5) {
        return new c(z4 ? 1 : 0, j5);
    }

    public void e() {
        ((d) C0574a.i(this.f11352b)).a(false);
    }

    public void f() {
        this.f11353c = null;
    }

    public boolean h() {
        return this.f11353c != null;
    }

    public boolean i() {
        return this.f11352b != null;
    }

    public void j() throws IOException {
        k(Integer.MIN_VALUE);
    }

    public void k(int i5) throws IOException {
        IOException iOException = this.f11353c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f11352b;
        if (dVar != null) {
            if (i5 == Integer.MIN_VALUE) {
                i5 = dVar.f11356a;
            }
            dVar.e(i5);
        }
    }

    public void l() {
        m(null);
    }

    public void m(f fVar) {
        d<? extends e> dVar = this.f11352b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f11351a.execute(new g(fVar));
        }
        this.f11351a.shutdown();
    }

    public <T extends e> long n(T t5, b<T> bVar, int i5) {
        Looper looper = (Looper) C0574a.i(Looper.myLooper());
        this.f11353c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t5, bVar, i5, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }
}
