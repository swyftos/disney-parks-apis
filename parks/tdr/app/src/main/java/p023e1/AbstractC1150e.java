package p023e1;

import N0.C0574a;
import N0.G;
import java.io.IOException;

/* JADX INFO: renamed from: e1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BinarySearchSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC1150e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f17079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f17080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f17081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17082d;

    /* JADX INFO: renamed from: e1.e$a */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static class a implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f17083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f17084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f17085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f17086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f17087e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f17088f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f17089g;

        public a(d dVar, long j5, long j6, long j7, long j8, long j9, long j10) {
            this.f17083a = dVar;
            this.f17084b = j5;
            this.f17085c = j6;
            this.f17086d = j7;
            this.f17087e = j8;
            this.f17088f = j9;
            this.f17089g = j10;
        }

        @Override // p023e1.J
        public J.a d(long j5) {
            return new J.a(new K(j5, c.h(this.f17083a.a(j5), this.f17085c, this.f17086d, this.f17087e, this.f17088f, this.f17089g)));
        }

        public long h(long j5) {
            return this.f17083a.a(j5);
        }

        @Override // p023e1.J
        public boolean i() {
            return true;
        }

        @Override // p023e1.J
        public long m() {
            return this.f17084b;
        }
    }

    /* JADX INFO: renamed from: e1.e$c */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f17090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f17091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f17092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f17093d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f17094e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f17095f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f17096g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f17097h;

        protected c(long j5, long j6, long j7, long j8, long j9, long j10, long j11) {
            this.f17090a = j5;
            this.f17091b = j6;
            this.f17093d = j7;
            this.f17094e = j8;
            this.f17095f = j9;
            this.f17096g = j10;
            this.f17092c = j11;
            this.f17097h = h(j6, j7, j8, j9, j10, j11);
        }

        protected static long h(long j5, long j6, long j7, long j8, long j9, long j10) {
            if (j8 + 1 >= j9 || j6 + 1 >= j7) {
                return j8;
            }
            long j11 = (long) ((j5 - j6) * ((j9 - j8) / (j7 - j6)));
            return G.p(((j11 + j8) - j10) - (j11 / 20), j8, j9 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f17096g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f17095f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f17097h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f17090a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f17091b;
        }

        private void n() {
            this.f17097h = h(this.f17091b, this.f17093d, this.f17094e, this.f17095f, this.f17096g, this.f17092c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j5, long j6) {
            this.f17094e = j5;
            this.f17096g = j6;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j5, long j6) {
            this.f17093d = j5;
            this.f17095f = j6;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: e1.e$d */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface d {
        long a(long j5);
    }

    /* JADX INFO: renamed from: e1.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class C0171e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0171e f17098d = new C0171e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f17099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f17100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f17101c;

        private C0171e(int i5, long j5, long j6) {
            this.f17099a = i5;
            this.f17100b = j5;
            this.f17101c = j6;
        }

        public static C0171e d(long j5, long j6) {
            return new C0171e(-1, j5, j6);
        }

        public static C0171e e(long j5) {
            return new C0171e(0, -9223372036854775807L, j5);
        }

        public static C0171e f(long j5, long j6) {
            return new C0171e(-2, j5, j6);
        }
    }

    protected AbstractC1150e(d dVar, f fVar, long j5, long j6, long j7, long j8, long j9, long j10, int i5) {
        this.f17080b = fVar;
        this.f17082d = i5;
        this.f17079a = new a(dVar, j5, j6, j7, j8, j9, j10);
    }

    protected c a(long j5) {
        return new c(j5, this.f17079a.h(j5), this.f17079a.f17085c, this.f17079a.f17086d, this.f17079a.f17087e, this.f17079a.f17088f, this.f17079a.f17089g);
    }

    public final J b() {
        return this.f17079a;
    }

    public int c(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        while (true) {
            c cVar = (c) C0574a.i(this.f17081c);
            long j5 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j5 <= this.f17082d) {
                e(false, j5);
                return g(interfaceC1162q, j5, i5);
            }
            if (!i(interfaceC1162q, jK)) {
                return g(interfaceC1162q, jK, i5);
            }
            interfaceC1162q.g();
            C0171e c0171eA = this.f17080b.a(interfaceC1162q, cVar.m());
            int i6 = c0171eA.f17099a;
            if (i6 == -3) {
                e(false, jK);
                return g(interfaceC1162q, jK, i5);
            }
            if (i6 == -2) {
                cVar.p(c0171eA.f17100b, c0171eA.f17101c);
            } else {
                if (i6 != -1) {
                    if (i6 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(interfaceC1162q, c0171eA.f17101c);
                    e(true, c0171eA.f17101c);
                    return g(interfaceC1162q, c0171eA.f17101c, i5);
                }
                cVar.o(c0171eA.f17100b, c0171eA.f17101c);
            }
        }
    }

    public final boolean d() {
        return this.f17081c != null;
    }

    protected final void e(boolean z4, long j5) {
        this.f17081c = null;
        this.f17080b.b();
        f(z4, j5);
    }

    protected final int g(InterfaceC1162q interfaceC1162q, long j5, I i5) {
        if (j5 == interfaceC1162q.getPosition()) {
            return 0;
        }
        i5.f16994a = j5;
        return 1;
    }

    public final void h(long j5) {
        c cVar = this.f17081c;
        if (cVar == null || cVar.l() != j5) {
            this.f17081c = a(j5);
        }
    }

    protected final boolean i(InterfaceC1162q interfaceC1162q, long j5) throws IOException {
        long position = j5 - interfaceC1162q.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        interfaceC1162q.m((int) position);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: e1.e$f */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface f {
        C0171e a(InterfaceC1162q interfaceC1162q, long j5) throws IOException;

        default void b() {
        }
    }

    /* JADX INFO: renamed from: e1.e$b */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class b implements d {
        @Override // p023e1.AbstractC1150e.d
        public long a(long j5) {
            return j5;
        }
    }

    protected void f(boolean z4, long j5) {
    }
}
