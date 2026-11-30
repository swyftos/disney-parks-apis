package t6;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.i2;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.m;
import com.google.common.base.s;
import h6.m0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import k6.f;
import l6.y;

/* JADX INFO: loaded from: classes13.dex */
public class e extends androidx.media3.exoplayer.a {
    private int A;
    private int B;
    private androidx.media3.common.a C;
    private t6.b D;
    private f E;
    private ImageOutput F;
    private Bitmap G;
    private boolean H;
    private b I;
    private b J;
    private int K;
    private boolean L;
    private final t6.b.a s;
    private final f t;
    private final ArrayDeque<a> u;
    private boolean v;
    private boolean w;
    private a x;
    private long y;
    private long z;

    private static final class a {
        public static final a c = new a(-9223372036854775807L, -9223372036854775807L);
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    private static class b {
        private final int a;
        private final long b;
        private Bitmap c;

        public b(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public long a() {
            return this.b;
        }

        public Bitmap b() {
            return this.c;
        }

        public int c() {
            return this.a;
        }

        public boolean d() {
            return this.c != null;
        }

        public void e(Bitmap bitmap) {
            this.c = bitmap;
        }
    }

    public e(t6.b.a aVar, ImageOutput imageOutput) {
        super(4);
        this.s = aVar;
        this.F = c0(imageOutput);
        this.t = f.r();
        this.x = a.c;
        this.u = new ArrayDeque<>();
        this.z = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.A = 0;
        this.B = 1;
    }

    private boolean Y(androidx.media3.common.a aVar) {
        int iA = this.s.a(aVar);
        return iA == i2.create(4) || iA == i2.create(3);
    }

    private Bitmap Z(int i) {
        s.s(this.G);
        int width = this.G.getWidth() / ((androidx.media3.common.a) s.s(this.C)).N;
        int height = this.G.getHeight() / ((androidx.media3.common.a) s.s(this.C)).O;
        int i2 = this.C.N;
        return Bitmap.createBitmap(this.G, (i % i2) * width, (i / i2) * height, width, height);
    }

    private boolean a0(long j, long j2) throws c, m {
        if (this.G != null && this.I == null) {
            return false;
        }
        if (this.B == 0 && getState() != 2) {
            return false;
        }
        if (this.G == null) {
            s.s(this.D);
            d dVarDequeueOutputBuffer = this.D.dequeueOutputBuffer();
            if (dVarDequeueOutputBuffer == null) {
                return false;
            }
            if (((d) s.s(dVarDequeueOutputBuffer)).f()) {
                if (this.A == 3) {
                    k0();
                    s.s(this.C);
                    g0();
                } else {
                    ((d) s.s(dVarDequeueOutputBuffer)).n();
                    if (this.u.isEmpty()) {
                        this.w = true;
                    }
                }
                return false;
            }
            s.t(dVarDequeueOutputBuffer.e, "Non-EOS buffer came back from the decoder without bitmap.");
            this.G = dVarDequeueOutputBuffer.e;
            ((d) s.s(dVarDequeueOutputBuffer)).n();
        }
        if (!this.H || this.G == null || this.I == null) {
            return false;
        }
        s.s(this.C);
        androidx.media3.common.a aVar = this.C;
        int i = aVar.N;
        boolean z = ((i == 1 && aVar.O == 1) || i == -1 || aVar.O == -1) ? false : true;
        if (!this.I.d()) {
            b bVar = this.I;
            bVar.e(z ? Z(bVar.c()) : (Bitmap) s.s(this.G));
        }
        if (!j0(j, j2, (Bitmap) s.s(this.I.b()), this.I.a())) {
            return false;
        }
        i0(((b) s.s(this.I)).a());
        this.B = 3;
        if (!z || ((b) s.s(this.I)).c() == (((androidx.media3.common.a) s.s(this.C)).O * ((androidx.media3.common.a) s.s(this.C)).N) - 1) {
            this.G = null;
        }
        this.I = this.J;
        this.J = null;
        return true;
    }

    private boolean b0(long j) throws k6.e {
        if (this.H && this.I != null) {
            return false;
        }
        y yVarB = B();
        t6.b bVar = this.D;
        if (bVar == null || this.A == 3 || this.v) {
            return false;
        }
        if (this.E == null) {
            f fVarDequeueInputBuffer = bVar.dequeueInputBuffer();
            this.E = fVarDequeueInputBuffer;
            if (fVarDequeueInputBuffer == null) {
                return false;
            }
        }
        if (this.A == 2) {
            s.s(this.E);
            this.E.k(4);
            ((t6.b) s.s(this.D)).b(this.E);
            this.E = null;
            this.A = 3;
            return false;
        }
        int iV = V(yVarB, this.E, 0);
        if (iV == -5) {
            this.C = (androidx.media3.common.a) s.s(yVarB.b);
            this.L = true;
            this.A = 2;
            return true;
        }
        if (iV != -4) {
            if (iV == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.E.p();
        ByteBuffer byteBuffer = this.E.d;
        boolean z = (byteBuffer != null && byteBuffer.remaining() > 0) || ((f) s.s(this.E)).f();
        if (z) {
            ((f) s.s(this.E)).b = this.C;
            ((t6.b) s.s(this.D)).b((f) s.s(this.E));
            this.K = 0;
        }
        f0(j, (f) s.s(this.E));
        if (((f) s.s(this.E)).f()) {
            this.v = true;
            this.E = null;
            return false;
        }
        this.z = Math.max(this.z, ((f) s.s(this.E)).f);
        if (z) {
            this.E = null;
        } else {
            ((f) s.s(this.E)).c();
        }
        return !this.H;
    }

    private static ImageOutput c0(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.a : imageOutput;
    }

    private boolean d0(b bVar) {
        return ((androidx.media3.common.a) s.s(this.C)).N == -1 || this.C.O == -1 || bVar.c() == (((androidx.media3.common.a) s.s(this.C)).O * this.C.N) - 1;
    }

    private void e0(int i) {
        this.B = Math.min(this.B, i);
    }

    private void f0(long j, f fVar) {
        boolean z = true;
        if (fVar.f()) {
            this.H = true;
            return;
        }
        b bVar = new b(this.K, fVar.f);
        this.J = bVar;
        this.K++;
        if (!this.H) {
            long jA = bVar.a();
            boolean z2 = jA - 30000 <= j && j <= 30000 + jA;
            b bVar2 = this.I;
            boolean z3 = bVar2 != null && bVar2.a() <= j && j < jA;
            boolean zD0 = d0((b) s.s(this.J));
            if (!z2 && !z3 && !zD0) {
                z = false;
            }
            this.H = z;
            if (z3 && !z2) {
                return;
            }
        }
        this.I = this.J;
        this.J = null;
    }

    private boolean g0() throws m {
        if (!h0()) {
            return false;
        }
        if (!this.L) {
            return true;
        }
        if (!Y((androidx.media3.common.a) s.s(this.C))) {
            throw x(new c("Provided decoder factory can't create decoder for format."), this.C, 4005);
        }
        t6.b bVar = this.D;
        if (bVar != null) {
            bVar.release();
        }
        this.D = this.s.b();
        this.L = false;
        return true;
    }

    private void i0(long j) {
        this.y = j;
        while (!this.u.isEmpty() && j >= this.u.peek().a) {
            this.x = this.u.removeFirst();
        }
    }

    private void k0() {
        this.E = null;
        this.A = 0;
        this.z = -9223372036854775807L;
        t6.b bVar = this.D;
        if (bVar != null) {
            bVar.release();
            this.D = null;
        }
    }

    private void l0(ImageOutput imageOutput) {
        this.F = c0(imageOutput);
    }

    private boolean m0() {
        boolean z = getState() == 2;
        int i = this.B;
        if (i == 0) {
            return z;
        }
        if (i == 1) {
            return true;
        }
        if (i == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.a
    protected void K() {
        this.C = null;
        this.x = a.c;
        this.u.clear();
        k0();
        this.F.onDisabled();
    }

    @Override // androidx.media3.exoplayer.a
    protected void L(boolean z, boolean z2) throws m {
        this.B = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.a
    protected void N(long j, boolean z, boolean z2) throws m {
        e0(1);
        this.w = false;
        this.v = false;
        this.G = null;
        this.I = null;
        this.J = null;
        this.H = false;
        this.E = null;
        t6.b bVar = this.D;
        if (bVar != null) {
            bVar.flush();
        }
        this.u.clear();
    }

    @Override // androidx.media3.exoplayer.a
    protected void O() {
        k0();
    }

    @Override // androidx.media3.exoplayer.a
    protected void Q() {
        k0();
        e0(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L15;
     */
    @Override // androidx.media3.exoplayer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void T(androidx.media3.common.a[] r5, long r6, long r8, b7.d0.b r10) throws androidx.media3.exoplayer.m {
        /*
            r4 = this;
            super.T(r5, r6, r8, r10)
            t6.e$a r5 = r4.x
            long r5 = r5.b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L36
            java.util.ArrayDeque<t6.e$a> r5 = r4.u
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L29
            long r5 = r4.z
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto L36
            long r2 = r4.y
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L29
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 < 0) goto L29
            goto L36
        L29:
            java.util.ArrayDeque<t6.e$a> r5 = r4.u
            t6.e$a r6 = new t6.e$a
            long r0 = r4.z
            r6.<init>(r0, r8)
            r5.add(r6)
            return
        L36:
            t6.e$a r5 = new t6.e$a
            r5.<init>(r0, r8)
            r4.x = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.e.T(androidx.media3.common.a[], long, long, b7.d0$b):void");
    }

    @Override // androidx.media3.exoplayer.i2
    public int a(androidx.media3.common.a aVar) {
        return this.s.a(aVar);
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "ImageRenderer";
    }

    protected boolean h0() throws m {
        return true;
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void handleMessage(int i, Object obj) throws m {
        if (i != 15) {
            super.handleMessage(i, obj);
        } else {
            l0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return this.w;
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        int i = this.B;
        if (i != 3) {
            return i == 0 && this.H;
        }
        return true;
    }

    protected boolean j0(long j, long j2, Bitmap bitmap, long j3) throws m {
        long j4 = j3 - j;
        if (!m0() && j4 >= 30000) {
            return false;
        }
        this.F.onImageAvailable(j3 - this.x.b, bitmap);
        return true;
    }

    @Override // androidx.media3.exoplayer.h2
    public void render(long j, long j2) throws m {
        if (this.w) {
            return;
        }
        if (this.C == null) {
            y yVarB = B();
            this.t.c();
            int iV = V(yVarB, this.t, 2);
            if (iV != -5) {
                if (iV == -4) {
                    s.y(this.t.f());
                    this.v = true;
                    this.w = true;
                    return;
                }
                return;
            }
            this.C = (androidx.media3.common.a) s.s(yVarB.b);
            this.L = true;
        }
        if (this.D != null || g0()) {
            try {
                m0.a("drainAndFeedDecoder");
                while (a0(j, j2)) {
                }
                while (b0(j)) {
                }
                m0.b();
            } catch (c e) {
                throw x(e, null, 4003);
            }
        }
    }
}
