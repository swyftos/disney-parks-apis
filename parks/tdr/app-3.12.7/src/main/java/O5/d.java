package O5;

import F5.f;
import I5.o;
import K5.A;
import W4.C2003k;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p071f4.h;
import p071f4.j;

/* JADX INFO: compiled from: ReportQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f9479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f9480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BlockingQueue<Runnable> f9483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ThreadPoolExecutor f9484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h<A> f9485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final I5.A f9486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9487i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f9488j;

    /* JADX INFO: compiled from: ReportQueue.java */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f9489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C2003k<o> f9490b;

        @Override // java.lang.Runnable
        public void run() {
            d.this.l(this.f9489a, this.f9490b);
            d.this.f9486h.c();
            double dF = d.this.f();
            f.f().b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dF / 1000.0d)) + " s for report: " + this.f9489a.d());
            d.m(dF);
        }

        private b(o oVar, C2003k<o> c2003k) {
            this.f9489a = oVar;
            this.f9490b = c2003k;
        }
    }

    d(h<A> hVar, P5.d dVar, I5.A a10) {
        this(dVar.f9790f, dVar.f9791g, ((long) dVar.f9792h) * 1000, hVar, a10);
    }

    public static /* synthetic */ void a(C2003k c2003k, o oVar, Exception exc) {
        if (exc != null) {
            c2003k.d(exc);
        } else {
            c2003k.e(oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double f() {
        return Math.min(3600000.0d, (60000.0d / this.f9479a) * Math.pow(this.f9480b, g()));
    }

    private int g() {
        if (this.f9488j == 0) {
            this.f9488j = k();
        }
        int iK = (int) ((k() - this.f9488j) / this.f9481c);
        int iMin = j() ? Math.min(100, this.f9487i + iK) : Math.max(0, this.f9487i - iK);
        if (this.f9487i != iMin) {
            this.f9487i = iMin;
            this.f9488j = k();
        }
        return iMin;
    }

    private boolean i() {
        return this.f9483e.size() < this.f9482d;
    }

    private boolean j() {
        return this.f9483e.size() == this.f9482d;
    }

    private long k() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final o oVar, final C2003k<o> c2003k) {
        f.f().b("Sending report through Google DataTransport: " + oVar.d());
        this.f9485g.a(p071f4.d.h(oVar.b()), new j() { // from class: O5.c
            @Override // p071f4.j
            public final void a(Exception exc) {
                d.a(c2003k, oVar, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(double d10) {
        try {
            Thread.sleep((long) d10);
        } catch (InterruptedException unused) {
        }
    }

    C2003k<o> h(o oVar, boolean z10) {
        synchronized (this.f9483e) {
            try {
                C2003k<o> c2003k = new C2003k<>();
                if (!z10) {
                    l(oVar, c2003k);
                    return c2003k;
                }
                this.f9486h.b();
                if (!i()) {
                    g();
                    f.f().b("Dropping report due to queue being full: " + oVar.d());
                    this.f9486h.a();
                    c2003k.e(oVar);
                    return c2003k;
                }
                f.f().b("Enqueueing report: " + oVar.d());
                f.f().b("Queue size: " + this.f9483e.size());
                this.f9484f.execute(new b(oVar, c2003k));
                f.f().b("Closing task for report: " + oVar.d());
                c2003k.e(oVar);
                return c2003k;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    d(double d10, double d11, long j10, h<A> hVar, I5.A a10) {
        this.f9479a = d10;
        this.f9480b = d11;
        this.f9481c = j10;
        this.f9485g = hVar;
        this.f9486h = a10;
        int i10 = (int) d10;
        this.f9482d = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.f9483e = arrayBlockingQueue;
        this.f9484f = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f9487i = 0;
        this.f9488j = 0L;
    }
}
