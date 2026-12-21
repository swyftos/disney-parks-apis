package p042d1;

import M0.C1466a;
import M0.G;
import java.io.IOException;

/* JADX INFO: renamed from: d1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BinarySearchSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC3270e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f32586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f32587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f32588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32589d;

    /* JADX INFO: renamed from: d1.e$a */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static class a implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f32590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f32591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f32592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f32593d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f32594e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f32595f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f32596g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f32590a = dVar;
            this.f32591b = j10;
            this.f32592c = j11;
            this.f32593d = j12;
            this.f32594e = j13;
            this.f32595f = j14;
            this.f32596g = j15;
        }

        @Override // p042d1.J
        public J.a d(long j10) {
            return new J.a(new K(j10, c.h(this.f32590a.a(j10), this.f32592c, this.f32593d, this.f32594e, this.f32595f, this.f32596g)));
        }

        @Override // p042d1.J
        public boolean g() {
            return true;
        }

        public long j(long j10) {
            return this.f32590a.a(j10);
        }

        @Override // p042d1.J
        public long m() {
            return this.f32591b;
        }
    }

    /* JADX INFO: renamed from: d1.e$c */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f32597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f32598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f32599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f32600d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f32601e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f32602f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f32603g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f32604h;

        protected c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f32597a = j10;
            this.f32598b = j11;
            this.f32600d = j12;
            this.f32601e = j13;
            this.f32602f = j14;
            this.f32603g = j15;
            this.f32599c = j16;
            this.f32604h = h(j11, j12, j13, j14, j15, j16);
        }

        protected static long h(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return G.p(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f32603g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f32602f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f32604h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f32597a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f32598b;
        }

        private void n() {
            this.f32604h = h(this.f32598b, this.f32600d, this.f32601e, this.f32602f, this.f32603g, this.f32599c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j10, long j11) {
            this.f32601e = j10;
            this.f32603g = j11;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j10, long j11) {
            this.f32600d = j10;
            this.f32602f = j11;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: d1.e$d */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface d {
        long a(long j10);
    }

    /* JADX INFO: renamed from: d1.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class C0317e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0317e f32605d = new C0317e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f32606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f32607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f32608c;

        private C0317e(int i10, long j10, long j11) {
            this.f32606a = i10;
            this.f32607b = j10;
            this.f32608c = j11;
        }

        public static C0317e d(long j10, long j11) {
            return new C0317e(-1, j10, j11);
        }

        public static C0317e e(long j10) {
            return new C0317e(0, -9223372036854775807L, j10);
        }

        public static C0317e f(long j10, long j11) {
            return new C0317e(-2, j10, j11);
        }
    }

    protected AbstractC3270e(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f32587b = fVar;
        this.f32589d = i10;
        this.f32586a = new a(dVar, j10, j11, j12, j13, j14, j15);
    }

    protected c a(long j10) {
        return new c(j10, this.f32586a.j(j10), this.f32586a.f32592c, this.f32586a.f32593d, this.f32586a.f32594e, this.f32586a.f32595f, this.f32586a.f32596g);
    }

    public final J b() {
        return this.f32586a;
    }

    public int c(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        while (true) {
            c cVar = (c) C1466a.i(this.f32588c);
            long j10 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j10 <= this.f32589d) {
                e(false, j10);
                return g(interfaceC3282q, j10, i10);
            }
            if (!i(interfaceC3282q, jK)) {
                return g(interfaceC3282q, jK, i10);
            }
            interfaceC3282q.f();
            C0317e c0317eA = this.f32587b.a(interfaceC3282q, cVar.m());
            int i11 = c0317eA.f32606a;
            if (i11 == -3) {
                e(false, jK);
                return g(interfaceC3282q, jK, i10);
            }
            if (i11 == -2) {
                cVar.p(c0317eA.f32607b, c0317eA.f32608c);
            } else {
                if (i11 != -1) {
                    if (i11 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(interfaceC3282q, c0317eA.f32608c);
                    e(true, c0317eA.f32608c);
                    return g(interfaceC3282q, c0317eA.f32608c, i10);
                }
                cVar.o(c0317eA.f32607b, c0317eA.f32608c);
            }
        }
    }

    public final boolean d() {
        return this.f32588c != null;
    }

    protected final void e(boolean z10, long j10) {
        this.f32588c = null;
        this.f32587b.b();
        f(z10, j10);
    }

    protected final int g(InterfaceC3282q interfaceC3282q, long j10, I i10) {
        if (j10 == interfaceC3282q.getPosition()) {
            return 0;
        }
        i10.f32501a = j10;
        return 1;
    }

    public final void h(long j10) {
        c cVar = this.f32588c;
        if (cVar == null || cVar.l() != j10) {
            this.f32588c = a(j10);
        }
    }

    protected final boolean i(InterfaceC3282q interfaceC3282q, long j10) throws IOException {
        long position = j10 - interfaceC3282q.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        interfaceC3282q.m((int) position);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: d1.e$f */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface f {
        C0317e a(InterfaceC3282q interfaceC3282q, long j10) throws IOException;

        default void b() {
        }
    }

    /* JADX INFO: renamed from: d1.e$b */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class b implements d {
        @Override // p042d1.AbstractC3270e.d
        public long a(long j10) {
            return j10;
        }
    }

    protected void f(boolean z10, long j10) {
    }
}
