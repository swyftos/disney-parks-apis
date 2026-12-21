package P0;

import M0.C1466a;
import P0.e;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: SimpleDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class f<I extends DecoderInputBuffer, O extends e, E extends DecoderException> implements d<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f9684a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I[] f9688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O[] f9689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private I f9692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private E f9693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f9695l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9696m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9685b = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f9697n = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<I> f9686c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<O> f9687d = new ArrayDeque<>();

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
        this.f9688e = iArr;
        this.f9690g = iArr.length;
        for (int i10 = 0; i10 < this.f9690g; i10++) {
            ((I[]) this.f9688e)[i10] = j();
        }
        this.f9689f = oArr;
        this.f9691h = oArr.length;
        for (int i11 = 0; i11 < this.f9691h; i11++) {
            ((O[]) this.f9689f)[i11] = k();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f9684a = aVar;
        aVar.start();
    }

    private boolean i() {
        return !this.f9686c.isEmpty() && this.f9691h > 0;
    }

    private boolean n() throws InterruptedException {
        E e10;
        synchronized (this.f9685b) {
            while (!this.f9695l && !i()) {
                try {
                    this.f9685b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f9695l) {
                return false;
            }
            I iRemoveFirst = this.f9686c.removeFirst();
            O[] oArr = this.f9689f;
            int i10 = this.f9691h - 1;
            this.f9691h = i10;
            O o10 = oArr[i10];
            boolean z10 = this.f9694k;
            this.f9694k = false;
            if (iRemoveFirst.n()) {
                o10.j(4);
            } else {
                o10.f9681b = iRemoveFirst.f19320f;
                if (iRemoveFirst.o()) {
                    o10.j(134217728);
                }
                if (!q(iRemoveFirst.f19320f)) {
                    o10.f9683d = true;
                }
                try {
                    e10 = (E) m(iRemoveFirst, o10, z10);
                } catch (OutOfMemoryError e11) {
                    e10 = (E) l(e11);
                } catch (RuntimeException e12) {
                    e10 = (E) l(e12);
                }
                if (e10 != null) {
                    synchronized (this.f9685b) {
                        this.f9693j = e10;
                    }
                    return false;
                }
            }
            synchronized (this.f9685b) {
                try {
                    if (this.f9694k) {
                        o10.s();
                    } else if (o10.f9683d) {
                        this.f9696m++;
                        o10.s();
                    } else {
                        o10.f9682c = this.f9696m;
                        this.f9696m = 0;
                        this.f9687d.addLast(o10);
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
            this.f9685b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends androidx.media3.decoder.DecoderException */
    private void s() throws E, DecoderException {
        E e10 = this.f9693j;
        if (e10 != null) {
            throw e10;
        }
    }

    private void t(I i10) {
        i10.k();
        I[] iArr = this.f9688e;
        int i11 = this.f9690g;
        this.f9690g = i11 + 1;
        iArr[i11] = i10;
    }

    private void v(O o10) {
        o10.k();
        O[] oArr = this.f9689f;
        int i10 = this.f9691h;
        this.f9691h = i10 + 1;
        oArr[i10] = o10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        do {
            try {
            } catch (InterruptedException e10) {
                throw new IllegalStateException(e10);
            }
        } while (n());
    }

    @Override // P0.d
    public void a() {
        synchronized (this.f9685b) {
            this.f9695l = true;
            this.f9685b.notify();
        }
        try {
            this.f9684a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // P0.d
    public final void e(long j10) {
        synchronized (this.f9685b) {
            try {
                C1466a.g(this.f9690g == this.f9688e.length || this.f9694k);
                this.f9697n = j10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // P0.d
    public final void flush() {
        synchronized (this.f9685b) {
            try {
                this.f9694k = true;
                this.f9696m = 0;
                I i10 = this.f9692i;
                if (i10 != null) {
                    t(i10);
                    this.f9692i = null;
                }
                while (!this.f9686c.isEmpty()) {
                    t(this.f9686c.removeFirst());
                }
                while (!this.f9687d.isEmpty()) {
                    this.f9687d.removeFirst().s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // P0.d
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void d(I i10) throws DecoderException {
        synchronized (this.f9685b) {
            s();
            C1466a.a(i10 == this.f9692i);
            this.f9686c.addLast(i10);
            r();
            this.f9692i = null;
        }
    }

    protected abstract I j();

    protected abstract O k();

    protected abstract E l(Throwable th);

    protected abstract E m(I i10, O o10, boolean z10);

    @Override // P0.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final I f() throws DecoderException {
        I i10;
        synchronized (this.f9685b) {
            s();
            C1466a.g(this.f9692i == null);
            int i11 = this.f9690g;
            if (i11 == 0) {
                i10 = null;
            } else {
                I[] iArr = this.f9688e;
                int i12 = i11 - 1;
                this.f9690g = i12;
                i10 = iArr[i12];
            }
            this.f9692i = i10;
        }
        return i10;
    }

    @Override // P0.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final O b() throws DecoderException {
        synchronized (this.f9685b) {
            try {
                s();
                if (this.f9687d.isEmpty()) {
                    return null;
                }
                return this.f9687d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final boolean q(long j10) {
        boolean z10;
        synchronized (this.f9685b) {
            long j11 = this.f9697n;
            z10 = j11 == -9223372036854775807L || j10 >= j11;
        }
        return z10;
    }

    protected void u(O o10) {
        synchronized (this.f9685b) {
            v(o10);
            r();
        }
    }

    protected final void x(int i10) {
        C1466a.g(this.f9690g == this.f9688e.length);
        for (I i11 : this.f9688e) {
            i11.t(i10);
        }
    }
}
