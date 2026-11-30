package d7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.i2;
import b7.d0;
import com.google.common.base.s;
import com.google.common.collect.y0;
import e6.v;
import g8.k;
import g8.l;
import g8.m;
import g8.p;
import g8.q;
import h6.q0;
import h6.t;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import l6.y;

/* JADX INFO: loaded from: classes13.dex */
public final class i extends androidx.media3.exoplayer.a implements Handler.Callback {
    private q A;
    private q B;
    private int C;
    private final Handler D;
    private final h E;
    private final y F;
    private boolean G;
    private boolean H;
    private androidx.media3.common.a I;
    private long J;
    private long K;
    private boolean L;
    private final g8.b s;
    private final k6.f t;
    private a u;
    private final g v;
    private boolean w;
    private int x;
    private l y;
    private p z;

    public i(h hVar, Looper looper) {
        this(hVar, looper, g.a);
    }

    private void Y() {
        s.E(this.L || Objects.equals(this.I.o, "application/cea-608") || Objects.equals(this.I.o, "application/x-mp4-cea-608") || Objects.equals(this.I.o, "application/cea-708"), "Legacy decoding is disabled, can't handle %s samples (expected %s).", this.I.o, "application/x-media3-cues");
    }

    private void Z() {
        p0(new g6.c(y0.x(), c0(this.J)));
    }

    private long a0(long j) {
        int nextEventTimeIndex = this.A.getNextEventTimeIndex(j);
        if (nextEventTimeIndex == 0 || this.A.getEventTimeCount() == 0) {
            return this.A.b;
        }
        if (nextEventTimeIndex != -1) {
            return this.A.getEventTime(nextEventTimeIndex - 1);
        }
        q qVar = this.A;
        return qVar.getEventTime(qVar.getEventTimeCount() - 1);
    }

    private long b0() {
        if (this.C == -1) {
            return Long.MAX_VALUE;
        }
        s.s(this.A);
        if (this.C >= this.A.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.A.getEventTime(this.C);
    }

    private long c0(long j) {
        s.y(j != -9223372036854775807L);
        return j - H();
    }

    private void d0(m mVar) {
        t.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.I, mVar);
        Z();
        n0();
    }

    private static boolean e0(k kVar, long j) {
        return kVar != null && kVar.getEventTimeCount() > 0 && kVar.getEventTime(kVar.getEventTimeCount() - 1) > j;
    }

    private void f0() {
        this.w = true;
        l lVarB = this.v.b((androidx.media3.common.a) s.s(this.I));
        this.y = lVarB;
        lVarB.a(D());
    }

    private void g0(g6.c cVar) {
        this.E.onCues((List<g6.a>) cVar.a);
        this.E.onCues(cVar);
    }

    private static boolean h0(androidx.media3.common.a aVar) {
        return Objects.equals(aVar.o, "application/x-media3-cues");
    }

    private boolean i0(long j) {
        if (this.G || V(this.F, this.t, 0) != -4) {
            return false;
        }
        if (this.t.f()) {
            this.G = true;
            return false;
        }
        this.t.p();
        ByteBuffer byteBuffer = (ByteBuffer) s.s(this.t.d);
        g8.e eVarA = this.s.a(this.t.f, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.t.c();
        return this.u.b(eVarA, j);
    }

    private void j0() {
        this.z = null;
        this.C = -1;
        q qVar = this.A;
        if (qVar != null) {
            qVar.n();
            this.A = null;
        }
        q qVar2 = this.B;
        if (qVar2 != null) {
            qVar2.n();
            this.B = null;
        }
    }

    private void k0() {
        j0();
        ((l) s.s(this.y)).release();
        this.y = null;
        this.x = 0;
    }

    private void l0(long j) {
        boolean zI0 = i0(j);
        long jC = this.u.c(this.J);
        if (jC == Long.MIN_VALUE && this.G && !zI0) {
            this.H = true;
        }
        if (jC != Long.MIN_VALUE && jC <= j) {
            zI0 = true;
        }
        if (zI0) {
            y0<g6.a> y0VarA = this.u.a(j);
            long jE = this.u.e(j);
            p0(new g6.c(y0VarA, c0(jE)));
            this.u.d(jE);
        }
        this.J = j;
    }

    private void m0(long j) throws k6.e {
        boolean z;
        this.J = j;
        if (this.B == null) {
            ((l) s.s(this.y)).setPositionUs(j);
            try {
                this.B = ((l) s.s(this.y)).dequeueOutputBuffer();
            } catch (m e) {
                d0(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.A != null) {
            long jB0 = b0();
            z = false;
            while (jB0 <= j) {
                this.C++;
                jB0 = b0();
                z = true;
            }
        } else {
            z = false;
        }
        q qVar = this.B;
        if (qVar != null) {
            if (qVar.f()) {
                if (!z && b0() == Long.MAX_VALUE) {
                    if (this.x == 2) {
                        n0();
                    } else {
                        j0();
                        this.H = true;
                    }
                }
            } else if (qVar.b <= j) {
                q qVar2 = this.A;
                if (qVar2 != null) {
                    qVar2.n();
                }
                this.C = qVar.getNextEventTimeIndex(j);
                this.A = qVar;
                this.B = null;
                z = true;
            }
        }
        if (z) {
            s.s(this.A);
            p0(new g6.c(this.A.getCues(j), c0(a0(j))));
        }
        if (this.x == 2) {
            return;
        }
        while (!this.G) {
            try {
                p pVarDequeueInputBuffer = this.z;
                if (pVarDequeueInputBuffer == null) {
                    pVarDequeueInputBuffer = ((l) s.s(this.y)).dequeueInputBuffer();
                    if (pVarDequeueInputBuffer == null) {
                        return;
                    } else {
                        this.z = pVarDequeueInputBuffer;
                    }
                }
                if (this.x == 1) {
                    pVarDequeueInputBuffer.k(4);
                    ((l) s.s(this.y)).queueInputBuffer(pVarDequeueInputBuffer);
                    this.z = null;
                    this.x = 2;
                    return;
                }
                int iV = V(this.F, pVarDequeueInputBuffer, 0);
                if (iV == -4) {
                    if (pVarDequeueInputBuffer.f()) {
                        this.G = true;
                        this.w = false;
                    } else {
                        androidx.media3.common.a aVar = this.F.b;
                        if (aVar == null) {
                            return;
                        }
                        pVarDequeueInputBuffer.j = aVar.t;
                        pVarDequeueInputBuffer.p();
                        this.w &= !pVarDequeueInputBuffer.h();
                    }
                    if (!this.w) {
                        ((l) s.s(this.y)).queueInputBuffer(pVarDequeueInputBuffer);
                        this.z = null;
                    }
                } else if (iV == -3) {
                    return;
                }
            } catch (m e2) {
                d0(e2);
                return;
            }
        }
    }

    private void n0() {
        k0();
        f0();
    }

    private void p0(g6.c cVar) {
        Handler handler = this.D;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            g0(cVar);
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void K() {
        this.I = null;
        this.K = -9223372036854775807L;
        Z();
        this.J = -9223372036854775807L;
        if (this.y != null) {
            k0();
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void N(long j, boolean z, boolean z2) {
        this.J = j;
        a aVar = this.u;
        if (aVar != null) {
            aVar.clear();
        }
        Z();
        this.G = false;
        this.H = false;
        this.K = -9223372036854775807L;
        androidx.media3.common.a aVar2 = this.I;
        if (aVar2 == null || h0(aVar2)) {
            return;
        }
        if (this.x != 0) {
            n0();
            return;
        }
        j0();
        l lVar = (l) s.s(this.y);
        lVar.flush();
        lVar.a(D());
    }

    @Override // androidx.media3.exoplayer.a
    protected void T(androidx.media3.common.a[] aVarArr, long j, long j2, d0.b bVar) {
        androidx.media3.common.a aVar = aVarArr[0];
        this.I = aVar;
        if (h0(aVar)) {
            this.u = this.I.M == 1 ? new e() : new f();
            return;
        }
        Y();
        if (this.y != null) {
            this.x = 1;
        } else {
            f0();
        }
    }

    @Override // androidx.media3.exoplayer.i2
    public int a(androidx.media3.common.a aVar) {
        if (h0(aVar) || this.v.a(aVar)) {
            return i2.create(aVar.P == 0 ? 4 : 2);
        }
        return v.s(aVar.o) ? i2.create(1) : i2.create(0);
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        g0((g6.c) message.obj);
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
        if (!h0((androidx.media3.common.a) s.s(aVar))) {
            return !this.H && (!this.G || e0(this.A, this.J) || e0(this.B, this.J) || this.z == null);
        }
        if (((a) s.s(this.u)).c(this.J) != Long.MIN_VALUE) {
            return true;
        }
        try {
            maybeThrowStreamError();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public void o0(long j) {
        s.y(isCurrentStreamFinal());
        this.K = j;
    }

    @Override // androidx.media3.exoplayer.h2
    public void render(long j, long j2) throws k6.e {
        if (isCurrentStreamFinal()) {
            long j3 = this.K;
            if (j3 != -9223372036854775807L && j >= j3) {
                j0();
                this.H = true;
            }
        }
        if (this.H) {
            return;
        }
        if (h0((androidx.media3.common.a) s.s(this.I))) {
            s.s(this.u);
            l0(j);
        } else {
            Y();
            m0(j);
        }
    }

    public i(h hVar, Looper looper, g gVar) {
        super(3);
        this.E = (h) s.s(hVar);
        this.D = looper == null ? null : q0.y(looper, this);
        this.v = gVar;
        this.s = new g8.b();
        this.t = new k6.f(1);
        this.F = new y();
        this.K = -9223372036854775807L;
        this.J = -9223372036854775807L;
        this.L = false;
    }
}
