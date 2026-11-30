package k6;

import com.google.common.base.s;
import java.util.ArrayDeque;
import k6.e;
import k6.f;
import k6.g;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class h<I extends f, O extends g, E extends e> implements d<I, O, E> {
    private final Thread a;
    private final I[] e;
    private final O[] f;
    private int g;
    private int h;
    private I i;
    private E j;
    private boolean k;
    private boolean l;
    private int m;
    private final Object b = new Object();
    private long n = -9223372036854775807L;
    private final ArrayDeque<I> c = new ArrayDeque<>();
    private final ArrayDeque<O> d = new ArrayDeque<>();

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            h.this.r();
        }
    }

    protected h(I[] iArr, O[] oArr) {
        this.e = iArr;
        this.g = iArr.length;
        for (int i = 0; i < this.g; i++) {
            ((I[]) this.e)[i] = e();
        }
        this.f = oArr;
        this.h = oArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            ((O[]) this.f)[i2] = f();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.a = aVar;
        aVar.start();
    }

    private boolean d() {
        return !this.c.isEmpty() && this.h > 0;
    }

    private boolean i() throws InterruptedException {
        E e;
        synchronized (this.b) {
            while (!this.l && !d()) {
                try {
                    this.b.wait();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.l) {
                return false;
            }
            I iRemoveFirst = this.c.removeFirst();
            O[] oArr = this.f;
            int i = this.h - 1;
            this.h = i;
            O o = oArr[i];
            boolean z = this.k;
            this.k = false;
            if (iRemoveFirst.f()) {
                o.a(4);
            } else {
                o.b = iRemoveFirst.f;
                if (iRemoveFirst.g()) {
                    o.a(134217728);
                }
                if (!l(iRemoveFirst.f)) {
                    o.d = true;
                }
                try {
                    e = (E) h(iRemoveFirst, o, z);
                } catch (OutOfMemoryError e2) {
                    e = (E) g(e2);
                } catch (RuntimeException e3) {
                    e = (E) g(e3);
                }
                if (e != null) {
                    synchronized (this.b) {
                        this.j = e;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k) {
                        o.l();
                    } else if (o.d) {
                        this.m++;
                        o.l();
                    } else {
                        o.c = this.m;
                        this.m = 0;
                        this.d.addLast(o);
                    }
                    o(iRemoveFirst);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return true;
        }
    }

    private void m() {
        if (d()) {
            this.b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends k6.e */
    private void n() throws e, E {
        E e = this.j;
        if (e != null) {
            throw e;
        }
    }

    private void o(I i) {
        i.c();
        I[] iArr = this.e;
        int i2 = this.g;
        this.g = i2 + 1;
        iArr[i2] = i;
    }

    private void q(O o) {
        o.c();
        O[] oArr = this.f;
        int i = this.h;
        this.h = i + 1;
        oArr[i] = o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (i());
    }

    @Override // k6.d
    public final void a(long j) {
        synchronized (this.b) {
            try {
                s.y(this.g == this.e.length || this.k);
                this.n = j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // k6.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void queueInputBuffer(I i) throws e {
        synchronized (this.b) {
            n();
            s.d(i == this.i);
            this.c.addLast(i);
            m();
            this.i = null;
        }
    }

    protected abstract I e();

    protected abstract O f();

    @Override // k6.d
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                this.m = 0;
                I i = this.i;
                if (i != null) {
                    o(i);
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    o(this.c.removeFirst());
                }
                while (!this.d.isEmpty()) {
                    this.d.removeFirst().l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected abstract E g(Throwable th2);

    protected abstract E h(I i, O o, boolean z);

    @Override // k6.d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final I dequeueInputBuffer() throws e {
        I i;
        synchronized (this.b) {
            n();
            s.y(this.i == null);
            int i2 = this.g;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.e;
                int i3 = i2 - 1;
                this.g = i3;
                i = iArr[i3];
            }
            this.i = i;
        }
        return i;
    }

    @Override // k6.d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final O dequeueOutputBuffer() throws e {
        synchronized (this.b) {
            try {
                n();
                if (this.d.isEmpty()) {
                    return null;
                }
                return this.d.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected final boolean l(long j) {
        boolean z;
        synchronized (this.b) {
            long j2 = this.n;
            z = j2 == -9223372036854775807L || j >= j2;
        }
        return z;
    }

    protected void p(O o) {
        synchronized (this.b) {
            q(o);
            m();
        }
    }

    @Override // k6.d
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    protected final void s(int i) {
        s.y(this.g == this.e.length);
        for (I i2 : this.e) {
            i2.o(i);
        }
    }
}
