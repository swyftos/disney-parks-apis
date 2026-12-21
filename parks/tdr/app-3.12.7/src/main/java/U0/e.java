package U0;

import J0.r;
import M0.C;
import M0.C1466a;
import Q0.m;
import android.graphics.Bitmap;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC2345d;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.q0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: ImageRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e extends AbstractC2345d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f11557A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private r f11558B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private c f11559C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private DecoderInputBuffer f11560D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ImageOutput f11561E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Bitmap f11562F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f11563G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private b f11564H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private b f11565I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f11566J;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c.a f11567r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DecoderInputBuffer f11568s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ArrayDeque<a> f11569t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f11570u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f11571v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f11572w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f11573x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f11574y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f11575z;

    /* JADX INFO: compiled from: ImageRenderer.java */
    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f11576c = new a(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f11577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11578b;

        public a(long j10, long j11) {
            this.f11577a = j10;
            this.f11578b = j11;
        }
    }

    /* JADX INFO: compiled from: ImageRenderer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f11580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f11581c;

        public b(int i10, long j10) {
            this.f11579a = i10;
            this.f11580b = j10;
        }

        public long a() {
            return this.f11580b;
        }

        public Bitmap b() {
            return this.f11581c;
        }

        public int c() {
            return this.f11579a;
        }

        public boolean d() {
            return this.f11581c != null;
        }

        public void e(Bitmap bitmap) {
            this.f11581c = bitmap;
        }
    }

    public e(c.a aVar, ImageOutput imageOutput) {
        super(4);
        this.f11567r = aVar;
        this.f11561E = w0(imageOutput);
        this.f11568s = DecoderInputBuffer.w();
        this.f11572w = a.f11576c;
        this.f11569t = new ArrayDeque<>();
        this.f11574y = -9223372036854775807L;
        this.f11573x = -9223372036854775807L;
        this.f11575z = 0;
        this.f11557A = 1;
    }

    private void A0(long j10, DecoderInputBuffer decoderInputBuffer) {
        boolean z10 = true;
        if (decoderInputBuffer.n()) {
            this.f11563G = true;
            return;
        }
        b bVar = new b(this.f11566J, decoderInputBuffer.f19320f);
        this.f11565I = bVar;
        this.f11566J++;
        if (!this.f11563G) {
            long jA = bVar.a();
            boolean z11 = jA - 30000 <= j10 && j10 <= 30000 + jA;
            b bVar2 = this.f11564H;
            boolean z12 = bVar2 != null && bVar2.a() <= j10 && j10 < jA;
            boolean zY0 = y0((b) C1466a.i(this.f11565I));
            if (!z11 && !z12 && !zY0) {
                z10 = false;
            }
            this.f11563G = z10;
            if (z12 && !z11) {
                return;
            }
        }
        this.f11564H = this.f11565I;
        this.f11565I = null;
    }

    private void B0(long j10) {
        this.f11573x = j10;
        while (!this.f11569t.isEmpty() && j10 >= this.f11569t.peek().f11577a) {
            this.f11572w = this.f11569t.removeFirst();
        }
    }

    private void D0() {
        this.f11560D = null;
        this.f11575z = 0;
        this.f11574y = -9223372036854775807L;
        c cVar = this.f11559C;
        if (cVar != null) {
            cVar.a();
            this.f11559C = null;
        }
    }

    private void E0(ImageOutput imageOutput) {
        this.f11561E = w0(imageOutput);
    }

    private boolean F0() {
        boolean z10 = getState() == 2;
        int i10 = this.f11557A;
        if (i10 == 0) {
            return z10;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    private boolean s0(r rVar) {
        int iC = this.f11567r.c(rVar);
        return iC == q0.y(4) || iC == q0.y(3);
    }

    private Bitmap t0(int i10) {
        C1466a.i(this.f11562F);
        int width = this.f11562F.getWidth() / ((r) C1466a.i(this.f11558B)).f3446I;
        int height = this.f11562F.getHeight() / ((r) C1466a.i(this.f11558B)).f3447J;
        int i11 = this.f11558B.f3446I;
        return Bitmap.createBitmap(this.f11562F, (i10 % i11) * width, (i10 / i11) * height, width, height);
    }

    private boolean u0(long j10, long j11) throws ExoPlaybackException, ImageDecoderException {
        if (this.f11562F != null && this.f11564H == null) {
            return false;
        }
        if (this.f11557A == 0 && getState() != 2) {
            return false;
        }
        if (this.f11562F == null) {
            C1466a.i(this.f11559C);
            d dVarB = this.f11559C.b();
            if (dVarB == null) {
                return false;
            }
            if (((d) C1466a.i(dVarB)).n()) {
                if (this.f11575z == 3) {
                    D0();
                    C1466a.i(this.f11558B);
                    x0();
                } else {
                    ((d) C1466a.i(dVarB)).s();
                    if (this.f11569t.isEmpty()) {
                        this.f11571v = true;
                    }
                }
                return false;
            }
            C1466a.j(dVarB.f11556e, "Non-EOS buffer came back from the decoder without bitmap.");
            this.f11562F = dVarB.f11556e;
            ((d) C1466a.i(dVarB)).s();
        }
        if (!this.f11563G || this.f11562F == null || this.f11564H == null) {
            return false;
        }
        C1466a.i(this.f11558B);
        r rVar = this.f11558B;
        int i10 = rVar.f3446I;
        boolean z10 = ((i10 == 1 && rVar.f3447J == 1) || i10 == -1 || rVar.f3447J == -1) ? false : true;
        if (!this.f11564H.d()) {
            b bVar = this.f11564H;
            bVar.e(z10 ? t0(bVar.c()) : (Bitmap) C1466a.i(this.f11562F));
        }
        if (!C0(j10, j11, (Bitmap) C1466a.i(this.f11564H.b()), this.f11564H.a())) {
            return false;
        }
        B0(((b) C1466a.i(this.f11564H)).a());
        this.f11557A = 3;
        if (!z10 || ((b) C1466a.i(this.f11564H)).c() == (((r) C1466a.i(this.f11558B)).f3447J * ((r) C1466a.i(this.f11558B)).f3446I) - 1) {
            this.f11562F = null;
        }
        this.f11564H = this.f11565I;
        this.f11565I = null;
        return true;
    }

    private boolean v0(long j10) throws DecoderException {
        if (this.f11563G && this.f11564H != null) {
            return false;
        }
        m mVarY = Y();
        c cVar = this.f11559C;
        if (cVar == null || this.f11575z == 3 || this.f11570u) {
            return false;
        }
        if (this.f11560D == null) {
            DecoderInputBuffer decoderInputBufferF = cVar.f();
            this.f11560D = decoderInputBufferF;
            if (decoderInputBufferF == null) {
                return false;
            }
        }
        if (this.f11575z == 2) {
            C1466a.i(this.f11560D);
            this.f11560D.r(4);
            ((c) C1466a.i(this.f11559C)).g(this.f11560D);
            this.f11560D = null;
            this.f11575z = 3;
            return false;
        }
        int iP0 = p0(mVarY, this.f11560D, 0);
        if (iP0 == -5) {
            this.f11558B = (r) C1466a.i(mVarY.f10027b);
            this.f11575z = 2;
            return true;
        }
        if (iP0 != -4) {
            if (iP0 == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.f11560D.u();
        boolean z10 = ((ByteBuffer) C1466a.i(this.f11560D.f19318d)).remaining() > 0 || ((DecoderInputBuffer) C1466a.i(this.f11560D)).n();
        if (z10) {
            ((c) C1466a.i(this.f11559C)).g((DecoderInputBuffer) C1466a.i(this.f11560D));
            this.f11566J = 0;
        }
        A0(j10, (DecoderInputBuffer) C1466a.i(this.f11560D));
        if (((DecoderInputBuffer) C1466a.i(this.f11560D)).n()) {
            this.f11570u = true;
            this.f11560D = null;
            return false;
        }
        this.f11574y = Math.max(this.f11574y, ((DecoderInputBuffer) C1466a.i(this.f11560D)).f19320f);
        if (z10) {
            this.f11560D = null;
        } else {
            ((DecoderInputBuffer) C1466a.i(this.f11560D)).k();
        }
        return !this.f11563G;
    }

    private static ImageOutput w0(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.f20097a : imageOutput;
    }

    @EnsuresNonNull({"decoder"})
    @RequiresNonNull({"inputFormat"})
    private void x0() throws ExoPlaybackException {
        if (!s0(this.f11558B)) {
            throw U(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.f11558B, 4005);
        }
        c cVar = this.f11559C;
        if (cVar != null) {
            cVar.a();
        }
        this.f11559C = this.f11567r.a();
    }

    private boolean y0(b bVar) {
        return ((r) C1466a.i(this.f11558B)).f3446I == -1 || this.f11558B.f3447J == -1 || bVar.c() == (((r) C1466a.i(this.f11558B)).f3447J * this.f11558B.f3446I) - 1;
    }

    private void z0(int i10) {
        this.f11557A = Math.min(this.f11557A, i10);
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d, androidx.media3.exoplayer.n0.b
    public void A(int i10, Object obj) throws ExoPlaybackException {
        if (i10 != 15) {
            super.A(i10, obj);
        } else {
            E0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }

    protected boolean C0(long j10, long j11, Bitmap bitmap, long j12) throws ExoPlaybackException {
        long j13 = j12 - j10;
        if (!F0() && j13 >= 30000) {
            return false;
        }
        this.f11561E.onImageAvailable(j12 - this.f11572w.f11578b, bitmap);
        return true;
    }

    @Override // androidx.media3.exoplayer.q0
    public int c(r rVar) {
        return this.f11567r.c(rVar);
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return this.f11571v;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        int i10 = this.f11557A;
        if (i10 != 3) {
            return i10 == 0 && this.f11563G;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void e0() {
        this.f11558B = null;
        this.f11572w = a.f11576c;
        this.f11569t.clear();
        D0();
        this.f11561E.a();
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void f0(boolean z10, boolean z11) throws ExoPlaybackException {
        this.f11557A = z11 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void h0(long j10, boolean z10) throws ExoPlaybackException {
        z0(1);
        this.f11571v = false;
        this.f11570u = false;
        this.f11562F = null;
        this.f11564H = null;
        this.f11565I = null;
        this.f11563G = false;
        this.f11560D = null;
        c cVar = this.f11559C;
        if (cVar != null) {
            cVar.flush();
        }
        this.f11569t.clear();
    }

    @Override // androidx.media3.exoplayer.p0
    public void i(long j10, long j11) throws ExoPlaybackException {
        if (this.f11571v) {
            return;
        }
        if (this.f11558B == null) {
            m mVarY = Y();
            this.f11568s.k();
            int iP0 = p0(mVarY, this.f11568s, 2);
            if (iP0 != -5) {
                if (iP0 == -4) {
                    C1466a.g(this.f11568s.n());
                    this.f11570u = true;
                    this.f11571v = true;
                    return;
                }
                return;
            }
            this.f11558B = (r) C1466a.i(mVarY.f10027b);
            x0();
        }
        try {
            C.a("drainAndFeedDecoder");
            while (u0(j10, j11)) {
            }
            while (v0(j10)) {
            }
            C.b();
        } catch (ImageDecoderException e10) {
            throw U(e10, null, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void i0() {
        D0();
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void k0() {
        D0();
        z0(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L15;
     */
    @Override // androidx.media3.exoplayer.AbstractC2345d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n0(r[] rVarArr, long j10, long j11, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
        super.n0(rVarArr, j10, j11, bVar);
        if (this.f11572w.f11578b != -9223372036854775807L) {
            if (this.f11569t.isEmpty()) {
                long j12 = this.f11574y;
                if (j12 != -9223372036854775807L) {
                    long j13 = this.f11573x;
                    if (j13 != -9223372036854775807L) {
                    }
                }
            }
            this.f11569t.add(new a(this.f11574y, j11));
            return;
        }
        this.f11572w = new a(-9223372036854775807L, j11);
    }
}
