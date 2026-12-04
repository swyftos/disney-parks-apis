package Z0;

import B1.l;
import B1.o;
import B1.p;
import K0.r;
import K0.y;
import N0.C0574a;
import N0.G;
import R0.m;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC0872d;
import androidx.media3.exoplayer.q0;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.checkerframework.dataflow.qual.SideEffectFree;
import v5.t;

/* JADX INFO: compiled from: TextRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i extends AbstractC0872d implements Handler.Callback {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p f5391A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f5392B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Handler f5393C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final h f5394D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final m f5395E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f5396F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f5397G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private r f5398H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f5399I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f5400J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f5401V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f5402W;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final B1.b f5403r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DecoderInputBuffer f5404s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f5405t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g f5406u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f5407v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5408w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l f5409x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private o f5410y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private p f5411z;

    public i(h hVar, Looper looper) {
        this(hVar, looper, g.f5389a);
    }

    @SideEffectFree
    private static boolean A0(r rVar) {
        return Objects.equals(rVar.f1908n, "application/x-media3-cues");
    }

    @RequiresNonNull({"this.cuesResolver"})
    private boolean B0(long j5) {
        if (this.f5396F || p0(this.f5395E, this.f5404s, 0) != -4) {
            return false;
        }
        if (this.f5404s.n()) {
            this.f5396F = true;
            return false;
        }
        this.f5404s.u();
        ByteBuffer byteBuffer = (ByteBuffer) C0574a.e(this.f5404s.f9966d);
        B1.e eVarA = this.f5403r.a(this.f5404s.f9968f, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f5404s.k();
        return this.f5405t.d(eVarA, j5);
    }

    private void C0() {
        this.f5410y = null;
        this.f5392B = -1;
        p pVar = this.f5411z;
        if (pVar != null) {
            pVar.s();
            this.f5411z = null;
        }
        p pVar2 = this.f5391A;
        if (pVar2 != null) {
            pVar2.s();
            this.f5391A = null;
        }
    }

    private void D0() {
        C0();
        ((l) C0574a.e(this.f5409x)).a();
        this.f5409x = null;
        this.f5408w = 0;
    }

    @RequiresNonNull({"this.cuesResolver"})
    private void E0(long j5) {
        boolean zB0 = B0(j5);
        long jC = this.f5405t.c(this.f5400J);
        if (jC == Long.MIN_VALUE && this.f5396F && !zB0) {
            this.f5397G = true;
        }
        if (jC != Long.MIN_VALUE && jC <= j5) {
            zB0 = true;
        }
        if (zB0) {
            t<M0.a> tVarA = this.f5405t.a(j5);
            long jB = this.f5405t.b(j5);
            I0(new M0.b(tVarA, w0(jB)));
            this.f5405t.e(jB);
        }
        this.f5400J = j5;
    }

    private void F0(long j5) throws DecoderException {
        boolean z4;
        this.f5400J = j5;
        if (this.f5391A == null) {
            ((l) C0574a.e(this.f5409x)).c(j5);
            try {
                this.f5391A = ((l) C0574a.e(this.f5409x)).b();
            } catch (SubtitleDecoderException e5) {
                x0(e5);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f5411z != null) {
            long jV0 = v0();
            z4 = false;
            while (jV0 <= j5) {
                this.f5392B++;
                jV0 = v0();
                z4 = true;
            }
        } else {
            z4 = false;
        }
        p pVar = this.f5391A;
        if (pVar != null) {
            if (pVar.n()) {
                if (!z4 && v0() == Long.MAX_VALUE) {
                    if (this.f5408w == 2) {
                        G0();
                    } else {
                        C0();
                        this.f5397G = true;
                    }
                }
            } else if (pVar.f3742b <= j5) {
                p pVar2 = this.f5411z;
                if (pVar2 != null) {
                    pVar2.s();
                }
                this.f5392B = pVar.a(j5);
                this.f5411z = pVar;
                this.f5391A = null;
                z4 = true;
            }
        }
        if (z4) {
            C0574a.e(this.f5411z);
            I0(new M0.b(this.f5411z.b(j5), w0(u0(j5))));
        }
        if (this.f5408w == 2) {
            return;
        }
        while (!this.f5396F) {
            try {
                o oVarF = this.f5410y;
                if (oVarF == null) {
                    oVarF = ((l) C0574a.e(this.f5409x)).f();
                    if (oVarF == null) {
                        return;
                    } else {
                        this.f5410y = oVarF;
                    }
                }
                if (this.f5408w == 1) {
                    oVarF.r(4);
                    ((l) C0574a.e(this.f5409x)).d(oVarF);
                    this.f5410y = null;
                    this.f5408w = 2;
                    return;
                }
                int iP0 = p0(this.f5395E, oVarF, 0);
                if (iP0 == -4) {
                    if (oVarF.n()) {
                        this.f5396F = true;
                        this.f5407v = false;
                    } else {
                        r rVar = this.f5395E.f3814b;
                        if (rVar == null) {
                            return;
                        }
                        oVarF.f183j = rVar.f1913s;
                        oVarF.u();
                        this.f5407v &= !oVarF.p();
                    }
                    if (!this.f5407v) {
                        ((l) C0574a.e(this.f5409x)).d(oVarF);
                        this.f5410y = null;
                    }
                } else if (iP0 == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e6) {
                x0(e6);
                return;
            }
        }
    }

    private void G0() {
        D0();
        y0();
    }

    private void I0(M0.b bVar) {
        Handler handler = this.f5393C;
        if (handler != null) {
            handler.obtainMessage(1, bVar).sendToTarget();
        } else {
            z0(bVar);
        }
    }

    @RequiresNonNull({"streamFormat"})
    private void s0() {
        C0574a.h(this.f5402W || Objects.equals(this.f5398H.f1908n, "application/cea-608") || Objects.equals(this.f5398H.f1908n, "application/x-mp4-cea-608") || Objects.equals(this.f5398H.f1908n, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.f5398H.f1908n + " samples (expected application/x-media3-cues).");
    }

    private void t0() {
        I0(new M0.b(t.z(), w0(this.f5400J)));
    }

    @RequiresNonNull({"subtitle"})
    @SideEffectFree
    private long u0(long j5) {
        int iA = this.f5411z.a(j5);
        if (iA == 0 || this.f5411z.i() == 0) {
            return this.f5411z.f3742b;
        }
        if (iA != -1) {
            return this.f5411z.g(iA - 1);
        }
        p pVar = this.f5411z;
        return pVar.g(pVar.i() - 1);
    }

    private long v0() {
        if (this.f5392B == -1) {
            return Long.MAX_VALUE;
        }
        C0574a.e(this.f5411z);
        if (this.f5392B >= this.f5411z.i()) {
            return Long.MAX_VALUE;
        }
        return this.f5411z.g(this.f5392B);
    }

    @SideEffectFree
    private long w0(long j5) {
        C0574a.g(j5 != -9223372036854775807L);
        C0574a.g(this.f5399I != -9223372036854775807L);
        return j5 - this.f5399I;
    }

    private void x0(SubtitleDecoderException subtitleDecoderException) {
        N0.m.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f5398H, subtitleDecoderException);
        t0();
        G0();
    }

    private void y0() {
        this.f5407v = true;
        l lVarA = this.f5406u.a((r) C0574a.e(this.f5398H));
        this.f5409x = lVarA;
        lVarA.e(a0());
    }

    private void z0(M0.b bVar) {
        this.f5394D.p(bVar.f2826a);
        this.f5394D.o(bVar);
    }

    public void H0(long j5) {
        C0574a.g(D());
        this.f5401V = j5;
    }

    @Override // androidx.media3.exoplayer.q0
    public int b(r rVar) {
        if (A0(rVar) || this.f5406u.b(rVar)) {
            return q0.w(rVar.f1893K == 0 ? 4 : 2);
        }
        return y.n(rVar.f1908n) ? q0.w(1) : q0.w(0);
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return this.f5397G;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void e0() {
        this.f5398H = null;
        this.f5401V = -9223372036854775807L;
        t0();
        this.f5399I = -9223372036854775807L;
        this.f5400J = -9223372036854775807L;
        if (this.f5409x != null) {
            D0();
        }
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "TextRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void h0(long j5, boolean z4) {
        this.f5400J = j5;
        a aVar = this.f5405t;
        if (aVar != null) {
            aVar.clear();
        }
        t0();
        this.f5396F = false;
        this.f5397G = false;
        this.f5401V = -9223372036854775807L;
        r rVar = this.f5398H;
        if (rVar == null || A0(rVar)) {
            return;
        }
        if (this.f5408w != 0) {
            G0();
            return;
        }
        C0();
        l lVar = (l) C0574a.e(this.f5409x);
        lVar.flush();
        lVar.e(a0());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        z0((M0.b) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.p0
    public void i(long j5, long j6) throws DecoderException {
        if (D()) {
            long j7 = this.f5401V;
            if (j7 != -9223372036854775807L && j5 >= j7) {
                C0();
                this.f5397G = true;
            }
        }
        if (this.f5397G) {
            return;
        }
        if (A0((r) C0574a.e(this.f5398H))) {
            C0574a.e(this.f5405t);
            E0(j5);
        } else {
            s0();
            F0(j5);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void n0(r[] rVarArr, long j5, long j6, androidx.media3.exoplayer.source.r.b bVar) {
        this.f5399I = j6;
        r rVar = rVarArr[0];
        this.f5398H = rVar;
        if (A0(rVar)) {
            this.f5405t = this.f5398H.f1890H == 1 ? new e() : new f();
            return;
        }
        s0();
        if (this.f5409x != null) {
            this.f5408w = 1;
        } else {
            y0();
        }
    }

    public i(h hVar, Looper looper, g gVar) {
        super(3);
        this.f5394D = (h) C0574a.e(hVar);
        this.f5393C = looper == null ? null : G.y(looper, this);
        this.f5406u = gVar;
        this.f5403r = new B1.b();
        this.f5404s = new DecoderInputBuffer(1);
        this.f5395E = new m();
        this.f5401V = -9223372036854775807L;
        this.f5399I = -9223372036854775807L;
        this.f5400J = -9223372036854775807L;
        this.f5402W = false;
    }
}
