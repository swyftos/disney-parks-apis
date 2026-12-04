package Q0;

import N0.C0574a;
import Q0.e;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: SimpleDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class f<I extends DecoderInputBuffer, O extends e, E extends DecoderException> implements d<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f3745a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I[] f3749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O[] f3750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private I f3753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private E f3754j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3755k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3756l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3757m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3746b = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f3758n = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<I> f3747c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<O> f3748d = new ArrayDeque<>();

    /* JADX INFO: compiled from: SimpleDecoder.java */
    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            f.this.w();
        }
    }

    protected f(I[] iArr, O[] oArr) {
        this.f3749e = iArr;
        this.f3751g = iArr.length;
        for (int i5 = 0; i5 < this.f3751g; i5++) {
            ((I[]) this.f3749e)[i5] = j();
        }
        this.f3750f = oArr;
        this.f3752h = oArr.length;
        for (int i6 = 0; i6 < this.f3752h; i6++) {
            ((O[]) this.f3750f)[i6] = k();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f3745a = aVar;
        aVar.start();
    }

    private boolean i() {
        return !this.f3747c.isEmpty() && this.f3752h > 0;
    }

    private boolean n() throws InterruptedException {
        E e5;
        synchronized (this.f3746b) {
            while (!this.f3756l && !i()) {
                try {
                    this.f3746b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f3756l) {
                return false;
            }
            I iRemoveFirst = this.f3747c.removeFirst();
            O[] oArr = this.f3750f;
            int i5 = this.f3752h - 1;
            this.f3752h = i5;
            O o5 = oArr[i5];
            boolean z4 = this.f3755k;
            this.f3755k = false;
            if (iRemoveFirst.n()) {
                o5.j(4);
            } else {
                o5.f3742b = iRemoveFirst.f9968f;
                if (iRemoveFirst.o()) {
                    o5.j(134217728);
                }
                if (!q(iRemoveFirst.f9968f)) {
                    o5.f3744d = true;
                }
                try {
                    e5 = (E) m(iRemoveFirst, o5, z4);
                } catch (OutOfMemoryError e6) {
                    e5 = (E) l(e6);
                } catch (RuntimeException e7) {
                    e5 = (E) l(e7);
                }
                if (e5 != null) {
                    synchronized (this.f3746b) {
                        this.f3754j = e5;
                    }
                    return false;
                }
            }
            synchronized (this.f3746b) {
                try {
                    if (this.f3755k) {
                        o5.s();
                    } else if (o5.f3744d) {
                        this.f3757m++;
                        o5.s();
                    } else {
                        o5.f3743c = this.f3757m;
                        this.f3757m = 0;
                        this.f3748d.addLast(o5);
                    }
                    t(iRemoveFirst);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    private void r() {
        if (i()) {
            this.f3746b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends androidx.media3.decoder.DecoderException */
    private void s() throws E, DecoderException {
        E e5 = this.f3754j;
        if (e5 != null) {
            throw e5;
        }
    }

    private void t(I i5) {
        i5.k();
        I[] iArr = this.f3749e;
        int i6 = this.f3751g;
        this.f3751g = i6 + 1;
        iArr[i6] = i5;
    }

    private void v(O o5) {
        o5.k();
        O[] oArr = this.f3750f;
        int i5 = this.f3752h;
        this.f3752h = i5 + 1;
        oArr[i5] = o5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        do {
            try {
            } catch (InterruptedException e5) {
                throw new IllegalStateException(e5);
            }
        } while (n());
    }

    @Override // Q0.d
    public void a() {
        synchronized (this.f3746b) {
            this.f3756l = true;
            this.f3746b.notify();
        }
        try {
            this.f3745a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // Q0.d
    public final void e(long j5) {
        synchronized (this.f3746b) {
            try {
                C0574a.g(this.f3751g == this.f3749e.length || this.f3755k);
                this.f3758n = j5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Q0.d
    public final void flush() {
        synchronized (this.f3746b) {
            try {
                this.f3755k = true;
                this.f3757m = 0;
                I i5 = this.f3753i;
                if (i5 != null) {
                    t(i5);
                    this.f3753i = null;
                }
                while (!this.f3747c.isEmpty()) {
                    t(this.f3747c.removeFirst());
                }
                while (!this.f3748d.isEmpty()) {
                    this.f3748d.removeFirst().s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Q0.d
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void d(I i5) throws DecoderException {
        synchronized (this.f3746b) {
            s();
            C0574a.a(i5 == this.f3753i);
            this.f3747c.addLast(i5);
            r();
            this.f3753i = null;
        }
    }

    protected abstract I j();

    protected abstract O k();

    protected abstract E l(Throwable th);

    protected abstract E m(I i5, O o5, boolean z4);

    @Override // Q0.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final I f() throws DecoderException {
        I i5;
        synchronized (this.f3746b) {
            s();
            C0574a.g(this.f3753i == null);
            int i6 = this.f3751g;
            if (i6 == 0) {
                i5 = null;
            } else {
                I[] iArr = this.f3749e;
                int i7 = i6 - 1;
                this.f3751g = i7;
                i5 = iArr[i7];
            }
            this.f3753i = i5;
        }
        return i5;
    }

    @Override // Q0.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final O b() throws DecoderException {
        synchronized (this.f3746b) {
            try {
                s();
                if (this.f3748d.isEmpty()) {
                    return null;
                }
                return this.f3748d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final boolean q(long j5) {
        boolean z4;
        synchronized (this.f3746b) {
            long j6 = this.f3758n;
            z4 = j6 == -9223372036854775807L || j5 >= j6;
        }
        return z4;
    }

    protected void u(O o5) {
        synchronized (this.f3746b) {
            v(o5);
            r();
        }
    }

    protected final void x(int i5) {
        C0574a.g(this.f3751g == this.f3749e.length);
        for (I i6 : this.f3749e) {
            i6.t(i5);
        }
    }
}
