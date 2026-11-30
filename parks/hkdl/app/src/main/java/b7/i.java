package b7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.i2;
import b8.k;
import b8.l;
import b8.m;
import b8.p;
import b8.q;
import com.google.common.collect.j0;
import f6.d0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i extends androidx.media3.exoplayer.a implements Handler.Callback {
    private q A;
    private q B;
    private int C;
    private final Handler D;
    private final h E;
    private final d0 F;
    private boolean G;
    private boolean H;
    private androidx.media3.common.a I;
    private long J;
    private long K;
    private boolean L;
    private final b8.b s;
    private final e6.f t;
    private a u;
    private final g v;
    private boolean w;
    private int x;
    private l y;
    private p z;

    public i(h hVar, Looper looper) {
        this(hVar, looper, g.a);
    }

    private void A0() {
        this.w = true;
        l lVarB = this.v.b((androidx.media3.common.a) com.google.common.base.p.s(this.I));
        this.y = lVarB;
        lVarB.c(X());
    }

    private void B0(y5.c cVar) {
        this.E.onCues((List<y5.a>) cVar.a);
        this.E.onCues(cVar);
    }

    private static boolean C0(androidx.media3.common.a aVar) {
        return Objects.equals(aVar.o, "application/x-media3-cues");
    }

    private boolean D0(long j) {
        if (this.G || p0(this.F, this.t, 0) != -4) {
            return false;
        }
        if (this.t.l()) {
            this.G = true;
            return false;
        }
        this.t.t();
        ByteBuffer byteBuffer = (ByteBuffer) com.google.common.base.p.s(this.t.d);
        b8.e eVarA = this.s.a(this.t.f, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.t.g();
        return this.u.e(eVarA, j);
    }

    private void E0() {
        this.z = null;
        this.C = -1;
        q qVar = this.A;
        if (qVar != null) {
            qVar.r();
            this.A = null;
        }
        q qVar2 = this.B;
        if (qVar2 != null) {
            qVar2.r();
            this.B = null;
        }
    }

    private void F0() {
        E0();
        ((l) com.google.common.base.p.s(this.y)).release();
        this.y = null;
        this.x = 0;
    }

    private void G0(long j) {
        boolean zD0 = D0(j);
        long jB = this.u.b(this.J);
        if (jB == Long.MIN_VALUE && this.G && !zD0) {
            this.H = true;
        }
        if (jB != Long.MIN_VALUE && jB <= j) {
            zD0 = true;
        }
        if (zD0) {
            j0<y5.a> j0VarA = this.u.a(j);
            long jD = this.u.d(j);
            K0(new y5.c(j0VarA, x0(jD)));
            this.u.c(jD);
        }
        this.J = j;
    }

    private void H0(long j) {
        boolean z;
        this.J = j;
        if (this.B == null) {
            ((l) com.google.common.base.p.s(this.y)).f(j);
            try {
                this.B = (q) ((l) com.google.common.base.p.s(this.y)).a();
            } catch (m e) {
                y0(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.A != null) {
            long jW0 = w0();
            z = false;
            while (jW0 <= j) {
                this.C++;
                jW0 = w0();
                z = true;
            }
        } else {
            z = false;
        }
        q qVar = this.B;
        if (qVar != null) {
            if (qVar.l()) {
                if (!z && w0() == Long.MAX_VALUE) {
                    if (this.x == 2) {
                        I0();
                    } else {
                        E0();
                        this.H = true;
                    }
                }
            } else if (((e6.g) qVar).b <= j) {
                q qVar2 = this.A;
                if (qVar2 != null) {
                    qVar2.r();
                }
                this.C = qVar.d(j);
                this.A = qVar;
                this.B = null;
                z = true;
            }
        }
        if (z) {
            com.google.common.base.p.s(this.A);
            K0(new y5.c(this.A.e(j), x0(v0(j))));
        }
        if (this.x == 2) {
            return;
        }
        while (!this.G) {
            try {
                p pVar = this.z;
                if (pVar == null) {
                    pVar = (p) ((l) com.google.common.base.p.s(this.y)).d();
                    if (pVar == null) {
                        return;
                    } else {
                        this.z = pVar;
                    }
                }
                if (this.x == 1) {
                    pVar.q(4);
                    ((l) com.google.common.base.p.s(this.y)).b(pVar);
                    this.z = null;
                    this.x = 2;
                    return;
                }
                int iP0 = p0(this.F, pVar, 0);
                if (iP0 == -4) {
                    if (pVar.l()) {
                        this.G = true;
                        this.w = false;
                    } else {
                        androidx.media3.common.a aVar = this.F.b;
                        if (aVar == null) {
                            return;
                        }
                        pVar.j = aVar.t;
                        pVar.t();
                        this.w &= !pVar.n();
                    }
                    if (!this.w) {
                        ((l) com.google.common.base.p.s(this.y)).b(pVar);
                        this.z = null;
                    }
                } else if (iP0 == -3) {
                    return;
                }
            } catch (m e2) {
                y0(e2);
                return;
            }
        }
    }

    private void I0() {
        F0();
        A0();
    }

    private void K0(y5.c cVar) {
        Handler handler = this.D;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            B0(cVar);
        }
    }

    private void s0() {
        com.google.common.base.p.E(this.L || Objects.equals(this.I.o, "application/cea-608") || Objects.equals(this.I.o, "application/x-mp4-cea-608") || Objects.equals(this.I.o, "application/cea-708"), "Legacy decoding is disabled, can't handle %s samples (expected %s).", this.I.o, "application/x-media3-cues");
    }

    private void t0() {
        K0(new y5.c(j0.w(), x0(this.J)));
    }

    private long v0(long j) {
        int iD = this.A.d(j);
        if (iD == 0 || this.A.c() == 0) {
            return ((e6.g) this.A).b;
        }
        if (iD != -1) {
            return this.A.b(iD - 1);
        }
        q qVar = this.A;
        return qVar.b(qVar.c() - 1);
    }

    private long w0() {
        if (this.C == -1) {
            return Long.MAX_VALUE;
        }
        com.google.common.base.p.s(this.A);
        if (this.C >= this.A.c()) {
            return Long.MAX_VALUE;
        }
        return this.A.b(this.C);
    }

    private long x0(long j) {
        com.google.common.base.p.y(j != -9223372036854775807L);
        return j - b0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y0(m mVar) {
        v.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.I, mVar);
        t0();
        I0();
    }

    private static boolean z0(k kVar, long j) {
        return kVar != null && kVar.c() > 0 && kVar.b(kVar.c() - 1) > j;
    }

    public void J0(long j) {
        com.google.common.base.p.y(o());
        this.K = j;
    }

    @Override // androidx.media3.exoplayer.i2
    public int a(androidx.media3.common.a aVar) {
        if (C0(aVar) || this.v.a(aVar)) {
            return i2.H(aVar.P == 0 ? 4 : 2);
        }
        return x5.v.s(aVar.o) ? i2.H(1) : i2.H(0);
    }

    @Override // androidx.media3.exoplayer.h2
    public void d(long j, long j2) {
        if (o()) {
            long j3 = this.K;
            if (j3 != -9223372036854775807L && j >= j3) {
                E0();
                this.H = true;
            }
        }
        if (this.H) {
            return;
        }
        if (C0((androidx.media3.common.a) com.google.common.base.p.s(this.I))) {
            com.google.common.base.p.s(this.u);
            G0(j);
        } else {
            s0();
            H0(j);
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void e0() {
        this.I = null;
        this.K = -9223372036854775807L;
        t0();
        this.J = -9223372036854775807L;
        if (this.y != null) {
            F0();
        }
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "TextRenderer";
    }

    @Override // androidx.media3.exoplayer.a
    protected void h0(long j, boolean z, boolean z2) {
        this.J = j;
        a aVar = this.u;
        if (aVar != null) {
            aVar.clear();
        }
        t0();
        this.G = false;
        this.H = false;
        this.K = -9223372036854775807L;
        androidx.media3.common.a aVar2 = this.I;
        if (aVar2 == null || C0(aVar2)) {
            return;
        }
        if (this.x != 0) {
            I0();
            return;
        }
        E0();
        l lVar = (l) com.google.common.base.p.s(this.y);
        lVar.flush();
        lVar.c(X());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        B0((y5.c) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return this.H;
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        androidx.media3.common.a aVar = this.I;
        if (aVar == null) {
            return true;
        }
        if (!C0((androidx.media3.common.a) com.google.common.base.p.s(aVar))) {
            return !this.H && (!this.G || z0(this.A, this.J) || z0(this.B, this.J) || this.z == null);
        }
        if (((a) com.google.common.base.p.s(this.u)).b(this.J) != Long.MIN_VALUE) {
            return true;
        }
        try {
            I();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void n0(androidx.media3.common.a[] aVarArr, long j, long j2, z6.d0.b bVar) {
        androidx.media3.common.a aVar = aVarArr[0];
        this.I = aVar;
        if (C0(aVar)) {
            this.u = this.I.M == 1 ? new e() : new f();
            return;
        }
        s0();
        if (this.y != null) {
            this.x = 1;
        } else {
            A0();
        }
    }

    @Deprecated
    public void u0(boolean z) {
        this.L = z;
    }

    public i(h hVar, Looper looper, g gVar) {
        super(3);
        this.E = (h) com.google.common.base.p.s(hVar);
        this.D = looper == null ? null : t0.y(looper, this);
        this.v = gVar;
        this.s = new b8.b();
        this.t = new e6.f(1);
        this.F = new d0();
        this.K = -9223372036854775807L;
        this.J = -9223372036854775807L;
        this.L = false;
    }
}
