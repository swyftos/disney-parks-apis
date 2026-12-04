package R5;

import I5.f;
import L5.o;
import N5.A;
import X4.C0767k;
import g4.h;
import g4.j;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ReportQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class d {
    private final double a;
    private final double b;
    private final long c;
    private final int d;
    private final BlockingQueue<Runnable> e;
    private final ThreadPoolExecutor f;
    private final h<A> g;
    private final L5.A h;
    private int i;
    private long j;

    /* JADX INFO: compiled from: ReportQueue.java */
    private final class b implements Runnable {
        private final o a;
        private final C0767k<o> b;

        @Override // java.lang.Runnable
        public void run() {
            d.this.l(this.a, this.b);
            d.this.h.c();
            double dF = d.this.f();
            f.f().b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dF / 1000.0d)) + " s for report: " + this.a.d());
            d.m(dF);
        }

        private b(o oVar, C0767k<o> c0767k) {
            this.a = oVar;
            this.b = c0767k;
        }
    }

    d(h<A> hVar, S5.d dVar, L5.A a2) {
        this(dVar.f, dVar.g, ((long) dVar.h) * 1000, hVar, a2);
    }

    public static /* synthetic */ void a(C0767k c0767k, o oVar, Exception exc) {
        if (exc != null) {
            c0767k.d(exc);
        } else {
            c0767k.e(oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double f() {
        return Math.min(3600000.0d, (60000.0d / this.a) * Math.pow(this.b, g()));
    }

    private int g() {
        if (this.j == 0) {
            this.j = k();
        }
        int iK = (int) ((k() - this.j) / this.c);
        int iMin = j() ? Math.min(100, this.i + iK) : Math.max(0, this.i - iK);
        if (this.i != iMin) {
            this.i = iMin;
            this.j = k();
        }
        return iMin;
    }

    private boolean i() {
        return this.e.size() < this.d;
    }

    private boolean j() {
        return this.e.size() == this.d;
    }

    private long k() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final o oVar, final C0767k<o> c0767k) {
        f.f().b("Sending report through Google DataTransport: " + oVar.d());
        this.g.b(g4.d.h(oVar.b()), new j() { // from class: R5.c
            public final void a(Exception exc) {
                d.a(c0767k, oVar, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(double d) {
        try {
            Thread.sleep((long) d);
        } catch (InterruptedException unused) {
        }
    }

    C0767k<o> h(o oVar, boolean z) {
        synchronized (this.e) {
            try {
                C0767k<o> c0767k = new C0767k<>();
                if (!z) {
                    l(oVar, c0767k);
                    return c0767k;
                }
                this.h.b();
                if (!i()) {
                    g();
                    f.f().b("Dropping report due to queue being full: " + oVar.d());
                    this.h.a();
                    c0767k.e(oVar);
                    return c0767k;
                }
                f.f().b("Enqueueing report: " + oVar.d());
                f.f().b("Queue size: " + this.e.size());
                this.f.execute(new b(oVar, c0767k));
                f.f().b("Closing task for report: " + oVar.d());
                c0767k.e(oVar);
                return c0767k;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    d(double d, double d2, long j, h<A> hVar, L5.A a2) {
        this.a = d;
        this.b = d2;
        this.c = j;
        this.g = hVar;
        this.h = a2;
        int i = (int) d;
        this.d = i;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        this.e = arrayBlockingQueue;
        this.f = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.i = 0;
        this.j = 0L;
    }
}
