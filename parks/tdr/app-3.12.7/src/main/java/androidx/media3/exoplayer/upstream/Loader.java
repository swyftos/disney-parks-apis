package androidx.media3.exoplayer.upstream;

import M0.C;
import M0.C1466a;
import M0.G;
import M0.m;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class Loader {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f20699d = g(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f20700e = g(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f20701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f20702g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f20703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d<? extends e> f20704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f20705c;

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unexpected ");
            sb2.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb2.append(str);
            super(sb2.toString(), th);
        }
    }

    public interface b<T extends e> {
        c g(T t10, long j10, long j11, IOException iOException, int i10);

        void r(T t10, long j10, long j11);

        void u(T t10, long j10, long j11, boolean z10);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f20706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f20707b;

        public boolean c() {
            int i10 = this.f20706a;
            return i10 == 0 || i10 == 1;
        }

        private c(int i10, long j10) {
            this.f20706a = i10;
            this.f20707b = j10;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private final class d<T extends e> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f20709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f20710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b<T> f20711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IOException f20712e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f20713f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Thread f20714g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f20715h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f20716i;

        public d(Looper looper, T t10, b<T> bVar, int i10, long j10) {
            super(looper);
            this.f20709b = t10;
            this.f20711d = bVar;
            this.f20708a = i10;
            this.f20710c = j10;
        }

        private void b() {
            this.f20712e = null;
            Loader.this.f20703a.execute((Runnable) C1466a.e(Loader.this.f20704b));
        }

        private void c() {
            Loader.this.f20704b = null;
        }

        private long d() {
            return Math.min((this.f20713f - 1) * 1000, 5000);
        }

        public void a(boolean z10) {
            this.f20716i = z10;
            this.f20712e = null;
            if (hasMessages(1)) {
                this.f20715h = true;
                removeMessages(1);
                if (!z10) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f20715h = true;
                        this.f20709b.c();
                        Thread thread = this.f20714g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z10) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) C1466a.e(this.f20711d)).u(this.f20709b, jElapsedRealtime, jElapsedRealtime - this.f20710c, true);
                this.f20711d = null;
            }
        }

        public void e(int i10) throws IOException {
            IOException iOException = this.f20712e;
            if (iOException != null && this.f20713f > i10) {
                throw iOException;
            }
        }

        public void f(long j10) {
            C1466a.g(Loader.this.f20704b == null);
            Loader.this.f20704b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(1, j10);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f20716i) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                b();
                return;
            }
            if (i10 == 4) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f20710c;
            b bVar = (b) C1466a.e(this.f20711d);
            if (this.f20715h) {
                bVar.u(this.f20709b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 2) {
                try {
                    bVar.r(this.f20709b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    m.d("LoadTask", "Unexpected exception handling load completed", e10);
                    Loader.this.f20705c = new UnexpectedLoaderException(e10);
                    return;
                }
            }
            if (i11 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f20712e = iOException;
            int i12 = this.f20713f + 1;
            this.f20713f = i12;
            c cVarG = bVar.g(this.f20709b, jElapsedRealtime, j10, iOException, i12);
            if (cVarG.f20706a == 3) {
                Loader.this.f20705c = this.f20712e;
            } else if (cVarG.f20706a != 2) {
                if (cVarG.f20706a == 1) {
                    this.f20713f = 1;
                }
                f(cVarG.f20707b != -9223372036854775807L ? cVarG.f20707b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f20715h;
                    this.f20714g = Thread.currentThread();
                }
                if (!z10) {
                    C.a("load:" + this.f20709b.getClass().getSimpleName());
                    try {
                        this.f20709b.a();
                        C.b();
                    } catch (Throwable th) {
                        C.b();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f20714g = null;
                    Thread.interrupted();
                }
                if (this.f20716i) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e10) {
                if (this.f20716i) {
                    return;
                }
                obtainMessage(3, e10).sendToTarget();
            } catch (Error e11) {
                if (!this.f20716i) {
                    m.d("LoadTask", "Unexpected error loading stream", e11);
                    obtainMessage(4, e11).sendToTarget();
                }
                throw e11;
            } catch (Exception e12) {
                if (this.f20716i) {
                    return;
                }
                m.d("LoadTask", "Unexpected exception loading stream", e12);
                obtainMessage(3, new UnexpectedLoaderException(e12)).sendToTarget();
            } catch (OutOfMemoryError e13) {
                if (this.f20716i) {
                    return;
                }
                m.d("LoadTask", "OutOfMemory error loading stream", e13);
                obtainMessage(3, new UnexpectedLoaderException(e13)).sendToTarget();
            }
        }
    }

    public interface e {
        void a() throws IOException;

        void c();
    }

    public interface f {
        void l();
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f20718a;

        public g(f fVar) {
            this.f20718a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20718a.l();
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f20701f = new c(2, j10);
        f20702g = new c(3, j10);
    }

    public Loader(String str) {
        this.f20703a = G.M0("ExoPlayer:Loader:" + str);
    }

    public static c g(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    public void e() {
        ((d) C1466a.i(this.f20704b)).a(false);
    }

    public void f() {
        this.f20705c = null;
    }

    public boolean h() {
        return this.f20705c != null;
    }

    public boolean i() {
        return this.f20704b != null;
    }

    public void j() throws IOException {
        k(Integer.MIN_VALUE);
    }

    public void k(int i10) throws IOException {
        IOException iOException = this.f20705c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f20704b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f20708a;
            }
            dVar.e(i10);
        }
    }

    public void l() {
        m(null);
    }

    public void m(f fVar) {
        d<? extends e> dVar = this.f20704b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f20703a.execute(new g(fVar));
        }
        this.f20703a.shutdown();
    }

    public <T extends e> long n(T t10, b<T> bVar, int i10) {
        Looper looper = (Looper) C1466a.i(Looper.myLooper());
        this.f20705c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t10, bVar, i10, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }
}
