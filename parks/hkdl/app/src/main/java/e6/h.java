package e6;

import com.google.common.base.p;
import e6.e;
import e6.f;
import e6.g;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class h<I extends f, O extends g, E extends e> implements d<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f12216a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I[] f12220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O[] f12221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private I f12224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private E f12225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12226k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f12227l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12228m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f12217b = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f12229n = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<I> f12218c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<O> f12219d = new ArrayDeque<>();

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            h.this.v();
        }
    }

    protected h(I[] iArr, O[] oArr) {
        this.f12220e = iArr;
        this.f12222g = iArr.length;
        for (int i6 = 0; i6 < this.f12222g; i6++) {
            ((I[]) this.f12220e)[i6] = i();
        }
        this.f12221f = oArr;
        this.f12223h = oArr.length;
        for (int i7 = 0; i7 < this.f12223h; i7++) {
            ((O[]) this.f12221f)[i7] = j();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f12216a = aVar;
        aVar.start();
    }

    private boolean h() {
        return !this.f12218c.isEmpty() && this.f12223h > 0;
    }

    private boolean m() throws InterruptedException {
        E e7;
        synchronized (this.f12217b) {
            while (!this.f12227l && !h()) {
                try {
                    this.f12217b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f12227l) {
                return false;
            }
            I iRemoveFirst = this.f12218c.removeFirst();
            O[] oArr = this.f12221f;
            int i6 = this.f12223h - 1;
            this.f12223h = i6;
            O o6 = oArr[i6];
            boolean z6 = this.f12226k;
            this.f12226k = false;
            if (iRemoveFirst.l()) {
                o6.f(4);
            } else {
                o6.f12213b = iRemoveFirst.f12207f;
                if (iRemoveFirst.m()) {
                    o6.f(134217728);
                }
                if (!p(iRemoveFirst.f12207f)) {
                    o6.f12215d = true;
                }
                try {
                    e7 = (E) l(iRemoveFirst, o6, z6);
                } catch (OutOfMemoryError e8) {
                    e7 = (E) k(e8);
                } catch (RuntimeException e9) {
                    e7 = (E) k(e9);
                }
                if (e7 != null) {
                    synchronized (this.f12217b) {
                        this.f12225j = e7;
                    }
                    return false;
                }
            }
            synchronized (this.f12217b) {
                try {
                    if (this.f12226k) {
                        o6.r();
                    } else if (o6.f12215d) {
                        this.f12228m++;
                        o6.r();
                    } else {
                        o6.f12214c = this.f12228m;
                        this.f12228m = 0;
                        this.f12219d.addLast(o6);
                    }
                    s(iRemoveFirst);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    private void q() {
        if (h()) {
            this.f12217b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends e6.e */
    private void r() throws E, e {
        E e7 = this.f12225j;
        if (e7 != null) {
            throw e7;
        }
    }

    private void s(I i6) {
        i6.g();
        I[] iArr = this.f12220e;
        int i7 = this.f12222g;
        this.f12222g = i7 + 1;
        iArr[i7] = i6;
    }

    private void u(O o6) {
        o6.g();
        O[] oArr = this.f12221f;
        int i6 = this.f12223h;
        this.f12223h = i6 + 1;
        oArr[i6] = o6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        do {
            try {
            } catch (InterruptedException e7) {
                throw new IllegalStateException(e7);
            }
        } while (m());
    }

    @Override // e6.d
    public final void c(long j6) {
        synchronized (this.f12217b) {
            try {
                p.y(this.f12222g == this.f12220e.length || this.f12226k);
                this.f12229n = j6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // e6.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void b(I i6) throws e {
        synchronized (this.f12217b) {
            r();
            p.d(i6 == this.f12224i);
            this.f12218c.addLast(i6);
            q();
            this.f12224i = null;
        }
    }

    @Override // e6.d
    public final void flush() {
        synchronized (this.f12217b) {
            try {
                this.f12226k = true;
                this.f12228m = 0;
                I i6 = this.f12224i;
                if (i6 != null) {
                    s(i6);
                    this.f12224i = null;
                }
                while (!this.f12218c.isEmpty()) {
                    s(this.f12218c.removeFirst());
                }
                while (!this.f12219d.isEmpty()) {
                    this.f12219d.removeFirst().r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract I i();

    protected abstract O j();

    protected abstract E k(Throwable th);

    protected abstract E l(I i6, O o6, boolean z6);

    @Override // e6.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final I d() throws e {
        I i6;
        synchronized (this.f12217b) {
            r();
            p.y(this.f12224i == null);
            int i7 = this.f12222g;
            if (i7 == 0) {
                i6 = null;
            } else {
                I[] iArr = this.f12220e;
                int i8 = i7 - 1;
                this.f12222g = i8;
                i6 = iArr[i8];
            }
            this.f12224i = i6;
        }
        return i6;
    }

    @Override // e6.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final O a() throws e {
        synchronized (this.f12217b) {
            try {
                r();
                if (this.f12219d.isEmpty()) {
                    return null;
                }
                return this.f12219d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final boolean p(long j6) {
        boolean z6;
        synchronized (this.f12217b) {
            long j7 = this.f12229n;
            z6 = j7 == -9223372036854775807L || j6 >= j7;
        }
        return z6;
    }

    @Override // e6.d
    public void release() {
        synchronized (this.f12217b) {
            this.f12227l = true;
            this.f12217b.notify();
        }
        try {
            this.f12216a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    protected void t(O o6) {
        synchronized (this.f12217b) {
            u(o6);
            q();
        }
    }

    protected final void w(int i6) {
        p.y(this.f12222g == this.f12220e.length);
        for (I i7 : this.f12220e) {
            i7.s(i6);
        }
    }
}
