package p6;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.i2;
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.common.base.p;
import e6.f;
import f6.d0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import x5.x;
import z5.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e extends androidx.media3.exoplayer.a {
    private int A;
    private int B;
    private androidx.media3.common.a C;
    private p6.b D;
    private f E;
    private ImageOutput F;
    private Bitmap G;
    private boolean H;
    private b I;
    private b J;
    private int K;
    private boolean L;
    private final p6.b.a s;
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

    public e(p6.b.a aVar, ImageOutput imageOutput) {
        super(4);
        this.s = aVar;
        this.F = w0(imageOutput);
        this.t = f.v();
        this.x = a.c;
        this.u = new ArrayDeque<>();
        this.z = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.A = 0;
        this.B = 1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean A0() throws x {
        if (!B0()) {
            return false;
        }
        if (!this.L) {
            return true;
        }
        if (!s0((androidx.media3.common.a) p.s(this.C))) {
            throw R(new c("Provided decoder factory can't create decoder for format."), this.C, 4005);
        }
        p6.b bVar = this.D;
        if (bVar != null) {
            bVar.release();
        }
        this.D = this.s.b();
        this.L = false;
        return true;
    }

    private void C0(long j) {
        this.y = j;
        while (!this.u.isEmpty() && j >= this.u.peek().a) {
            this.x = this.u.removeFirst();
        }
    }

    private void E0() {
        this.E = null;
        this.A = 0;
        this.z = -9223372036854775807L;
        p6.b bVar = this.D;
        if (bVar != null) {
            bVar.release();
            this.D = null;
        }
    }

    private void F0(ImageOutput imageOutput) {
        this.F = w0(imageOutput);
    }

    private boolean G0() {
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

    private boolean s0(androidx.media3.common.a aVar) {
        int iA = this.s.a(aVar);
        return iA == i2.H(4) || iA == i2.H(3);
    }

    private Bitmap t0(int i) {
        p.s(this.G);
        int width = this.G.getWidth() / ((androidx.media3.common.a) p.s(this.C)).N;
        int height = this.G.getHeight() / ((androidx.media3.common.a) p.s(this.C)).O;
        int i2 = this.C.N;
        return Bitmap.createBitmap(this.G, (i % i2) * width, (i / i2) * height, width, height);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [p6.c, androidx.media3.exoplayer.m] */
    private boolean u0(long j, long j2) throws x {
        if (this.G != null && this.I == null) {
            return false;
        }
        if (this.B == 0 && getState() != 2) {
            return false;
        }
        if (this.G == null) {
            p.s(this.D);
            d dVarA = this.D.a();
            if (dVarA == null) {
                return false;
            }
            if (((d) p.s(dVarA)).l()) {
                if (this.A == 3) {
                    E0();
                    p.s(this.C);
                    A0();
                } else {
                    ((d) p.s(dVarA)).r();
                    if (this.u.isEmpty()) {
                        this.w = true;
                    }
                }
                return false;
            }
            p.t(dVarA.e, "Non-EOS buffer came back from the decoder without bitmap.");
            this.G = dVarA.e;
            ((d) p.s(dVarA)).r();
        }
        if (!this.H || this.G == null || this.I == null) {
            return false;
        }
        p.s(this.C);
        androidx.media3.common.a aVar = this.C;
        int i = aVar.N;
        boolean z = ((i == 1 && aVar.O == 1) || i == -1 || aVar.O == -1) ? false : true;
        if (!this.I.d()) {
            b bVar = this.I;
            bVar.e(z ? t0(bVar.c()) : (Bitmap) p.s(this.G));
        }
        if (!D0(j, j2, (Bitmap) p.s(this.I.b()), this.I.a())) {
            return false;
        }
        C0(((b) p.s(this.I)).a());
        this.B = 3;
        if (!z || ((b) p.s(this.I)).c() == (((androidx.media3.common.a) p.s(this.C)).O * ((androidx.media3.common.a) p.s(this.C)).N) - 1) {
            this.G = null;
        }
        this.I = this.J;
        this.J = null;
        return true;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [p6.c] */
    private boolean v0(long j) {
        if (this.H && this.I != null) {
            return false;
        }
        d0 d0VarV = V();
        p6.b bVar = this.D;
        if (bVar == null || this.A == 3 || this.v) {
            return false;
        }
        if (this.E == null) {
            f fVar = (f) bVar.d();
            this.E = fVar;
            if (fVar == null) {
                return false;
            }
        }
        if (this.A == 2) {
            p.s(this.E);
            this.E.q(4);
            ((p6.b) p.s(this.D)).b(this.E);
            this.E = null;
            this.A = 3;
            return false;
        }
        int iP0 = p0(d0VarV, this.E, 0);
        if (iP0 == -5) {
            this.C = (androidx.media3.common.a) p.s(d0VarV.b);
            this.L = true;
            this.A = 2;
            return true;
        }
        if (iP0 != -4) {
            if (iP0 == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.E.t();
        ByteBuffer byteBuffer = this.E.d;
        boolean z = (byteBuffer != null && byteBuffer.remaining() > 0) || ((f) p.s(this.E)).l();
        if (z) {
            ((f) p.s(this.E)).b = this.C;
            ((p6.b) p.s(this.D)).b((f) p.s(this.E));
            this.K = 0;
        }
        z0(j, (f) p.s(this.E));
        if (((f) p.s(this.E)).l()) {
            this.v = true;
            this.E = null;
            return false;
        }
        this.z = Math.max(this.z, ((f) p.s(this.E)).f);
        if (z) {
            this.E = null;
        } else {
            ((f) p.s(this.E)).g();
        }
        return !this.H;
    }

    private static ImageOutput w0(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.a : imageOutput;
    }

    private boolean x0(b bVar) {
        return ((androidx.media3.common.a) p.s(this.C)).N == -1 || this.C.O == -1 || bVar.c() == (((androidx.media3.common.a) p.s(this.C)).O * this.C.N) - 1;
    }

    private void y0(int i) {
        this.B = Math.min(this.B, i);
    }

    private void z0(long j, f fVar) {
        boolean z = true;
        if (fVar.l()) {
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
            boolean zX0 = x0((b) p.s(this.J));
            if (!z2 && !z3 && !zX0) {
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

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected boolean B0() {
        return true;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected boolean D0(long j, long j2, Bitmap bitmap, long j3) {
        long j4 = j3 - j;
        if (!G0() && j4 >= 30000) {
            return false;
        }
        this.F.onImageAvailable(j3 - this.x.b, bitmap);
        return true;
    }

    @Override // androidx.media3.exoplayer.i2
    public int a(androidx.media3.common.a aVar) {
        return this.s.a(aVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.h2
    public void d(long j, long j2) throws x {
        if (this.w) {
            return;
        }
        if (this.C == null) {
            d0 d0VarV = V();
            this.t.g();
            int iP0 = p0(d0VarV, this.t, 2);
            if (iP0 != -5) {
                if (iP0 == -4) {
                    p.y(this.t.l());
                    this.v = true;
                    this.w = true;
                    return;
                }
                return;
            }
            this.C = (androidx.media3.common.a) p.s(d0VarV.b);
            this.L = true;
        }
        if (this.D != null || A0()) {
            try {
                p0.a("drainAndFeedDecoder");
                while (u0(j, j2)) {
                }
                while (v0(j)) {
                }
                p0.b();
            } catch (c e) {
                throw R(e, null, 4003);
            }
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void e0() {
        this.C = null;
        this.x = a.c;
        this.u.clear();
        E0();
        this.F.onDisabled();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a
    protected void f0(boolean z, boolean z2) {
        this.B = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "ImageRenderer";
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a
    protected void h0(long j, boolean z, boolean z2) {
        y0(1);
        this.w = false;
        this.v = false;
        this.G = null;
        this.I = null;
        this.J = null;
        this.H = false;
        this.E = null;
        p6.b bVar = this.D;
        if (bVar != null) {
            bVar.flush();
        }
        this.u.clear();
    }

    @Override // androidx.media3.exoplayer.a
    protected void i0() {
        E0();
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

    @Override // androidx.media3.exoplayer.a
    protected void k0() {
        E0();
        y0(1);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void l(int i, Object obj) {
        if (i != 15) {
            super.l(i, obj);
        } else {
            F0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L15;
     */
    @Override // androidx.media3.exoplayer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n0(androidx.media3.common.a[] aVarArr, long j, long j2, z6.d0.b bVar) {
        super.n0(aVarArr, j, j2, bVar);
        if (this.x.b != -9223372036854775807L) {
            if (this.u.isEmpty()) {
                long j3 = this.z;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.y;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            this.u.add(new a(this.z, j2));
            return;
        }
        this.x = new a(-9223372036854775807L, j2);
    }
}
