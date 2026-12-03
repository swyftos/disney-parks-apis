package V0;

import K0.r;
import N0.C;
import N0.C0574a;
import R0.m;
import android.graphics.Bitmap;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC0872d;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.q0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: ImageRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e extends AbstractC0872d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f4536A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private r f4537B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private c f4538C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private DecoderInputBuffer f4539D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ImageOutput f4540E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Bitmap f4541F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f4542G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private b f4543H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private b f4544I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f4545J;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c.a f4546r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DecoderInputBuffer f4547s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ArrayDeque<a> f4548t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f4549u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f4550v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f4551w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f4552x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f4553y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f4554z;

    /* JADX INFO: compiled from: ImageRenderer.java */
    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f4555c = new a(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4557b;

        public a(long j5, long j6) {
            this.f4556a = j5;
            this.f4557b = j6;
        }
    }

    /* JADX INFO: compiled from: ImageRenderer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f4559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f4560c;

        public b(int i5, long j5) {
            this.f4558a = i5;
            this.f4559b = j5;
        }

        public long a() {
            return this.f4559b;
        }

        public Bitmap b() {
            return this.f4560c;
        }

        public int c() {
            return this.f4558a;
        }

        public boolean d() {
            return this.f4560c != null;
        }

        public void e(Bitmap bitmap) {
            this.f4560c = bitmap;
        }
    }

    public e(c.a aVar, ImageOutput imageOutput) {
        super(4);
        this.f4546r = aVar;
        this.f4540E = w0(imageOutput);
        this.f4547s = DecoderInputBuffer.w();
        this.f4551w = a.f4555c;
        this.f4548t = new ArrayDeque<>();
        this.f4553y = -9223372036854775807L;
        this.f4552x = -9223372036854775807L;
        this.f4554z = 0;
        this.f4536A = 1;
    }

    private void A0(long j5, DecoderInputBuffer decoderInputBuffer) {
        boolean z4 = true;
        if (decoderInputBuffer.n()) {
            this.f4542G = true;
            return;
        }
        b bVar = new b(this.f4545J, decoderInputBuffer.f9968f);
        this.f4544I = bVar;
        this.f4545J++;
        if (!this.f4542G) {
            long jA = bVar.a();
            boolean z5 = jA - 30000 <= j5 && j5 <= 30000 + jA;
            b bVar2 = this.f4543H;
            boolean z6 = bVar2 != null && bVar2.a() <= j5 && j5 < jA;
            boolean zY0 = y0((b) C0574a.i(this.f4544I));
            if (!z5 && !z6 && !zY0) {
                z4 = false;
            }
            this.f4542G = z4;
            if (z6 && !z5) {
                return;
            }
        }
        this.f4543H = this.f4544I;
        this.f4544I = null;
    }

    private void B0(long j5) {
        this.f4552x = j5;
        while (!this.f4548t.isEmpty() && j5 >= this.f4548t.peek().f4556a) {
            this.f4551w = this.f4548t.removeFirst();
        }
    }

    private void D0() {
        this.f4539D = null;
        this.f4554z = 0;
        this.f4553y = -9223372036854775807L;
        c cVar = this.f4538C;
        if (cVar != null) {
            cVar.a();
            this.f4538C = null;
        }
    }

    private void E0(ImageOutput imageOutput) {
        this.f4540E = w0(imageOutput);
    }

    private boolean F0() {
        boolean z4 = getState() == 2;
        int i5 = this.f4536A;
        if (i5 == 0) {
            return z4;
        }
        if (i5 == 1) {
            return true;
        }
        if (i5 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    private boolean s0(r rVar) {
        int iB = this.f4546r.b(rVar);
        return iB == q0.w(4) || iB == q0.w(3);
    }

    private Bitmap t0(int i5) {
        C0574a.i(this.f4541F);
        int width = this.f4541F.getWidth() / ((r) C0574a.i(this.f4537B)).f1891I;
        int height = this.f4541F.getHeight() / ((r) C0574a.i(this.f4537B)).f1892J;
        int i6 = this.f4537B.f1891I;
        return Bitmap.createBitmap(this.f4541F, (i5 % i6) * width, (i5 / i6) * height, width, height);
    }

    private boolean u0(long j5, long j6) throws ExoPlaybackException, ImageDecoderException {
        if (this.f4541F != null && this.f4543H == null) {
            return false;
        }
        if (this.f4536A == 0 && getState() != 2) {
            return false;
        }
        if (this.f4541F == null) {
            C0574a.i(this.f4538C);
            d dVarB = this.f4538C.b();
            if (dVarB == null) {
                return false;
            }
            if (((d) C0574a.i(dVarB)).n()) {
                if (this.f4554z == 3) {
                    D0();
                    C0574a.i(this.f4537B);
                    x0();
                } else {
                    ((d) C0574a.i(dVarB)).s();
                    if (this.f4548t.isEmpty()) {
                        this.f4550v = true;
                    }
                }
                return false;
            }
            C0574a.j(dVarB.f4535e, "Non-EOS buffer came back from the decoder without bitmap.");
            this.f4541F = dVarB.f4535e;
            ((d) C0574a.i(dVarB)).s();
        }
        if (!this.f4542G || this.f4541F == null || this.f4543H == null) {
            return false;
        }
        C0574a.i(this.f4537B);
        r rVar = this.f4537B;
        int i5 = rVar.f1891I;
        boolean z4 = ((i5 == 1 && rVar.f1892J == 1) || i5 == -1 || rVar.f1892J == -1) ? false : true;
        if (!this.f4543H.d()) {
            b bVar = this.f4543H;
            bVar.e(z4 ? t0(bVar.c()) : (Bitmap) C0574a.i(this.f4541F));
        }
        if (!C0(j5, j6, (Bitmap) C0574a.i(this.f4543H.b()), this.f4543H.a())) {
            return false;
        }
        B0(((b) C0574a.i(this.f4543H)).a());
        this.f4536A = 3;
        if (!z4 || ((b) C0574a.i(this.f4543H)).c() == (((r) C0574a.i(this.f4537B)).f1892J * ((r) C0574a.i(this.f4537B)).f1891I) - 1) {
            this.f4541F = null;
        }
        this.f4543H = this.f4544I;
        this.f4544I = null;
        return true;
    }

    private boolean v0(long j5) throws DecoderException {
        if (this.f4542G && this.f4543H != null) {
            return false;
        }
        m mVarY = Y();
        c cVar = this.f4538C;
        if (cVar == null || this.f4554z == 3 || this.f4549u) {
            return false;
        }
        if (this.f4539D == null) {
            DecoderInputBuffer decoderInputBufferF = cVar.f();
            this.f4539D = decoderInputBufferF;
            if (decoderInputBufferF == null) {
                return false;
            }
        }
        if (this.f4554z == 2) {
            C0574a.i(this.f4539D);
            this.f4539D.r(4);
            ((c) C0574a.i(this.f4538C)).g(this.f4539D);
            this.f4539D = null;
            this.f4554z = 3;
            return false;
        }
        int iP0 = p0(mVarY, this.f4539D, 0);
        if (iP0 == -5) {
            this.f4537B = (r) C0574a.i(mVarY.f3814b);
            this.f4554z = 2;
            return true;
        }
        if (iP0 != -4) {
            if (iP0 == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.f4539D.u();
        boolean z4 = ((ByteBuffer) C0574a.i(this.f4539D.f9966d)).remaining() > 0 || ((DecoderInputBuffer) C0574a.i(this.f4539D)).n();
        if (z4) {
            ((c) C0574a.i(this.f4538C)).g((DecoderInputBuffer) C0574a.i(this.f4539D));
            this.f4545J = 0;
        }
        A0(j5, (DecoderInputBuffer) C0574a.i(this.f4539D));
        if (((DecoderInputBuffer) C0574a.i(this.f4539D)).n()) {
            this.f4549u = true;
            this.f4539D = null;
            return false;
        }
        this.f4553y = Math.max(this.f4553y, ((DecoderInputBuffer) C0574a.i(this.f4539D)).f9968f);
        if (z4) {
            this.f4539D = null;
        } else {
            ((DecoderInputBuffer) C0574a.i(this.f4539D)).k();
        }
        return !this.f4542G;
    }

    private static ImageOutput w0(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.f10745a : imageOutput;
    }

    @EnsuresNonNull({"decoder"})
    @RequiresNonNull({"inputFormat"})
    private void x0() throws ExoPlaybackException {
        if (!s0(this.f4537B)) {
            throw U(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.f4537B, 4005);
        }
        c cVar = this.f4538C;
        if (cVar != null) {
            cVar.a();
        }
        this.f4538C = this.f4546r.a();
    }

    private boolean y0(b bVar) {
        return ((r) C0574a.i(this.f4537B)).f1891I == -1 || this.f4537B.f1892J == -1 || bVar.c() == (((r) C0574a.i(this.f4537B)).f1892J * this.f4537B.f1891I) - 1;
    }

    private void z0(int i5) {
        this.f4536A = Math.min(this.f4536A, i5);
    }

    protected boolean C0(long j5, long j6, Bitmap bitmap, long j7) throws ExoPlaybackException {
        long j8 = j7 - j5;
        if (!F0() && j8 >= 30000) {
            return false;
        }
        this.f4540E.onImageAvailable(j7 - this.f4551w.f4557b, bitmap);
        return true;
    }

    @Override // androidx.media3.exoplayer.q0
    public int b(r rVar) {
        return this.f4546r.b(rVar);
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return this.f4550v;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        int i5 = this.f4536A;
        if (i5 != 3) {
            return i5 == 0 && this.f4542G;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void e0() {
        this.f4537B = null;
        this.f4551w = a.f4555c;
        this.f4548t.clear();
        D0();
        this.f4540E.a();
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void f0(boolean z4, boolean z5) throws ExoPlaybackException {
        this.f4536A = z5 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void h0(long j5, boolean z4) throws ExoPlaybackException {
        z0(1);
        this.f4550v = false;
        this.f4549u = false;
        this.f4541F = null;
        this.f4543H = null;
        this.f4544I = null;
        this.f4542G = false;
        this.f4539D = null;
        c cVar = this.f4538C;
        if (cVar != null) {
            cVar.flush();
        }
        this.f4548t.clear();
    }

    @Override // androidx.media3.exoplayer.p0
    public void i(long j5, long j6) throws ExoPlaybackException {
        if (this.f4550v) {
            return;
        }
        if (this.f4537B == null) {
            m mVarY = Y();
            this.f4547s.k();
            int iP0 = p0(mVarY, this.f4547s, 2);
            if (iP0 != -5) {
                if (iP0 == -4) {
                    C0574a.g(this.f4547s.n());
                    this.f4549u = true;
                    this.f4550v = true;
                    return;
                }
                return;
            }
            this.f4537B = (r) C0574a.i(mVarY.f3814b);
            x0();
        }
        try {
            C.a("drainAndFeedDecoder");
            while (u0(j5, j6)) {
            }
            while (v0(j5)) {
            }
            C.b();
        } catch (ImageDecoderException e5) {
            throw U(e5, null, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void i0() {
        D0();
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void k0() {
        D0();
        z0(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L15;
     */
    @Override // androidx.media3.exoplayer.AbstractC0872d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n0(r[] rVarArr, long j5, long j6, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
        super.n0(rVarArr, j5, j6, bVar);
        if (this.f4551w.f4557b != -9223372036854775807L) {
            if (this.f4548t.isEmpty()) {
                long j7 = this.f4553y;
                if (j7 != -9223372036854775807L) {
                    long j8 = this.f4552x;
                    if (j8 != -9223372036854775807L) {
                    }
                }
            }
            this.f4548t.add(new a(this.f4553y, j6));
            return;
        }
        this.f4551w = new a(-9223372036854775807L, j6);
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d, androidx.media3.exoplayer.n0.b
    public void y(int i5, Object obj) throws ExoPlaybackException {
        if (i5 != 15) {
            super.y(i5, obj);
        } else {
            E0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }
}
