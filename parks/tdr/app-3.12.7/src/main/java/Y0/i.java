package Y0;

import A1.l;
import A1.o;
import A1.p;
import J0.r;
import J0.y;
import M0.C1466a;
import M0.G;
import Q0.m;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC2345d;
import androidx.media3.exoplayer.q0;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.checkerframework.dataflow.qual.SideEffectFree;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: TextRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i extends AbstractC2345d implements Handler.Callback {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p f13558A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f13559B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Handler f13560C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final h f13561D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final m f13562E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f13563F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f13564G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private r f13565H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f13566I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f13567J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f13568V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f13569W;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final A1.b f13570r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DecoderInputBuffer f13571s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f13572t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g f13573u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f13574v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f13575w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l f13576x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private o f13577y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private p f13578z;

    public i(h hVar, Looper looper) {
        this(hVar, looper, g.f13556a);
    }

    @SideEffectFree
    private static boolean A0(r rVar) {
        return Objects.equals(rVar.f3463n, "application/x-media3-cues");
    }

    @RequiresNonNull({"this.cuesResolver"})
    private boolean B0(long j10) {
        if (this.f13563F || p0(this.f13562E, this.f13571s, 0) != -4) {
            return false;
        }
        if (this.f13571s.n()) {
            this.f13563F = true;
            return false;
        }
        this.f13571s.u();
        ByteBuffer byteBuffer = (ByteBuffer) C1466a.e(this.f13571s.f19318d);
        A1.e eVarA = this.f13570r.a(this.f13571s.f19320f, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f13571s.k();
        return this.f13572t.c(eVarA, j10);
    }

    private void C0() {
        this.f13577y = null;
        this.f13559B = -1;
        p pVar = this.f13578z;
        if (pVar != null) {
            pVar.s();
            this.f13578z = null;
        }
        p pVar2 = this.f13558A;
        if (pVar2 != null) {
            pVar2.s();
            this.f13558A = null;
        }
    }

    private void D0() {
        C0();
        ((l) C1466a.e(this.f13576x)).a();
        this.f13576x = null;
        this.f13575w = 0;
    }

    @RequiresNonNull({"this.cuesResolver"})
    private void E0(long j10) {
        boolean zB0 = B0(j10);
        long jD = this.f13572t.d(this.f13567J);
        if (jD == Long.MIN_VALUE && this.f13563F && !zB0) {
            this.f13564G = true;
        }
        if (jD != Long.MIN_VALUE && jD <= j10) {
            zB0 = true;
        }
        if (zB0) {
            AbstractC5173t<L0.a> abstractC5173tA = this.f13572t.a(j10);
            long jB = this.f13572t.b(j10);
            I0(new L0.b(abstractC5173tA, w0(jB)));
            this.f13572t.e(jB);
        }
        this.f13567J = j10;
    }

    private void F0(long j10) throws DecoderException {
        boolean z10;
        this.f13567J = j10;
        if (this.f13558A == null) {
            ((l) C1466a.e(this.f13576x)).c(j10);
            try {
                this.f13558A = ((l) C1466a.e(this.f13576x)).b();
            } catch (SubtitleDecoderException e10) {
                x0(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f13578z != null) {
            long jV0 = v0();
            z10 = false;
            while (jV0 <= j10) {
                this.f13559B++;
                jV0 = v0();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        p pVar = this.f13558A;
        if (pVar != null) {
            if (pVar.n()) {
                if (!z10 && v0() == Long.MAX_VALUE) {
                    if (this.f13575w == 2) {
                        G0();
                    } else {
                        C0();
                        this.f13564G = true;
                    }
                }
            } else if (pVar.f9681b <= j10) {
                p pVar2 = this.f13578z;
                if (pVar2 != null) {
                    pVar2.s();
                }
                this.f13559B = pVar.a(j10);
                this.f13578z = pVar;
                this.f13558A = null;
                z10 = true;
            }
        }
        if (z10) {
            C1466a.e(this.f13578z);
            I0(new L0.b(this.f13578z.b(j10), w0(u0(j10))));
        }
        if (this.f13575w == 2) {
            return;
        }
        while (!this.f13563F) {
            try {
                o oVarF = this.f13577y;
                if (oVarF == null) {
                    oVarF = ((l) C1466a.e(this.f13576x)).f();
                    if (oVarF == null) {
                        return;
                    } else {
                        this.f13577y = oVarF;
                    }
                }
                if (this.f13575w == 1) {
                    oVarF.r(4);
                    ((l) C1466a.e(this.f13576x)).d(oVarF);
                    this.f13577y = null;
                    this.f13575w = 2;
                    return;
                }
                int iP0 = p0(this.f13562E, oVarF, 0);
                if (iP0 == -4) {
                    if (oVarF.n()) {
                        this.f13563F = true;
                        this.f13574v = false;
                    } else {
                        r rVar = this.f13562E.f10027b;
                        if (rVar == null) {
                            return;
                        }
                        oVarF.f77j = rVar.f3468s;
                        oVarF.u();
                        this.f13574v &= !oVarF.p();
                    }
                    if (!this.f13574v) {
                        ((l) C1466a.e(this.f13576x)).d(oVarF);
                        this.f13577y = null;
                    }
                } else if (iP0 == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e11) {
                x0(e11);
                return;
            }
        }
    }

    private void G0() {
        D0();
        y0();
    }

    private void I0(L0.b bVar) {
        Handler handler = this.f13560C;
        if (handler != null) {
            handler.obtainMessage(1, bVar).sendToTarget();
        } else {
            z0(bVar);
        }
    }

    @RequiresNonNull({"streamFormat"})
    private void s0() {
        C1466a.h(this.f13569W || Objects.equals(this.f13565H.f3463n, "application/cea-608") || Objects.equals(this.f13565H.f3463n, "application/x-mp4-cea-608") || Objects.equals(this.f13565H.f3463n, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.f13565H.f3463n + " samples (expected application/x-media3-cues).");
    }

    private void t0() {
        I0(new L0.b(AbstractC5173t.B(), w0(this.f13567J)));
    }

    @RequiresNonNull({"subtitle"})
    @SideEffectFree
    private long u0(long j10) {
        int iA = this.f13578z.a(j10);
        if (iA == 0 || this.f13578z.i() == 0) {
            return this.f13578z.f9681b;
        }
        if (iA != -1) {
            return this.f13578z.g(iA - 1);
        }
        p pVar = this.f13578z;
        return pVar.g(pVar.i() - 1);
    }

    private long v0() {
        if (this.f13559B == -1) {
            return Long.MAX_VALUE;
        }
        C1466a.e(this.f13578z);
        if (this.f13559B >= this.f13578z.i()) {
            return Long.MAX_VALUE;
        }
        return this.f13578z.g(this.f13559B);
    }

    @SideEffectFree
    private long w0(long j10) {
        C1466a.g(j10 != -9223372036854775807L);
        C1466a.g(this.f13566I != -9223372036854775807L);
        return j10 - this.f13566I;
    }

    private void x0(SubtitleDecoderException subtitleDecoderException) {
        M0.m.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f13565H, subtitleDecoderException);
        t0();
        G0();
    }

    private void y0() {
        this.f13574v = true;
        l lVarA = this.f13573u.a((r) C1466a.e(this.f13565H));
        this.f13576x = lVarA;
        lVarA.e(a0());
    }

    private void z0(L0.b bVar) {
        this.f13561D.n(bVar.f5149a);
        this.f13561D.q(bVar);
    }

    public void H0(long j10) {
        C1466a.g(E());
        this.f13568V = j10;
    }

    @Override // androidx.media3.exoplayer.q0
    public int c(r rVar) {
        if (A0(rVar) || this.f13573u.c(rVar)) {
            return q0.y(rVar.f3448K == 0 ? 4 : 2);
        }
        return y.n(rVar.f3463n) ? q0.y(1) : q0.y(0);
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return this.f13564G;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void e0() {
        this.f13565H = null;
        this.f13568V = -9223372036854775807L;
        t0();
        this.f13566I = -9223372036854775807L;
        this.f13567J = -9223372036854775807L;
        if (this.f13576x != null) {
            D0();
        }
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "TextRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void h0(long j10, boolean z10) {
        this.f13567J = j10;
        a aVar = this.f13572t;
        if (aVar != null) {
            aVar.clear();
        }
        t0();
        this.f13563F = false;
        this.f13564G = false;
        this.f13568V = -9223372036854775807L;
        r rVar = this.f13565H;
        if (rVar == null || A0(rVar)) {
            return;
        }
        if (this.f13575w != 0) {
            G0();
            return;
        }
        C0();
        l lVar = (l) C1466a.e(this.f13576x);
        lVar.flush();
        lVar.e(a0());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        z0((L0.b) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.p0
    public void i(long j10, long j11) throws DecoderException {
        if (E()) {
            long j12 = this.f13568V;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                C0();
                this.f13564G = true;
            }
        }
        if (this.f13564G) {
            return;
        }
        if (A0((r) C1466a.e(this.f13565H))) {
            C1466a.e(this.f13572t);
            E0(j10);
        } else {
            s0();
            F0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void n0(r[] rVarArr, long j10, long j11, androidx.media3.exoplayer.source.r.b bVar) {
        this.f13566I = j11;
        r rVar = rVarArr[0];
        this.f13565H = rVar;
        if (A0(rVar)) {
            this.f13572t = this.f13565H.f3445H == 1 ? new e() : new f();
            return;
        }
        s0();
        if (this.f13576x != null) {
            this.f13575w = 1;
        } else {
            y0();
        }
    }

    public i(h hVar, Looper looper, g gVar) {
        super(3);
        this.f13561D = (h) C1466a.e(hVar);
        this.f13560C = looper == null ? null : G.y(looper, this);
        this.f13573u = gVar;
        this.f13570r = new A1.b();
        this.f13571s = new DecoderInputBuffer(1);
        this.f13562E = new m();
        this.f13568V = -9223372036854775807L;
        this.f13566I = -9223372036854775807L;
        this.f13567J = -9223372036854775807L;
        this.f13569W = false;
    }
}
