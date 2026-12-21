package W0;

import J0.r;
import J0.x;
import M0.C1466a;
import M0.G;
import Q0.m;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC2345d;
import androidx.media3.exoplayer.q0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: MetadataRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends AbstractC2345d implements Handler.Callback {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private x f12428A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f12429B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a f12430r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f12431s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Handler f12432t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p160m1.b f12433u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f12434v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p160m1.a f12435w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f12436x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f12437y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f12438z;

    public c(b bVar, Looper looper) {
        this(bVar, looper, a.f12427a);
    }

    private void s0(x xVar, List<x.b> list) {
        for (int i10 = 0; i10 < xVar.e(); i10++) {
            r rVarN = xVar.d(i10).n();
            if (rVarN == null || !this.f12430r.c(rVarN)) {
                list.add(xVar.d(i10));
            } else {
                p160m1.a aVarA = this.f12430r.a(rVarN);
                byte[] bArr = (byte[]) C1466a.e(xVar.d(i10).V());
                this.f12433u.k();
                this.f12433u.t(bArr.length);
                ((ByteBuffer) G.h(this.f12433u.f19318d)).put(bArr);
                this.f12433u.u();
                x xVarA = aVarA.a(this.f12433u);
                if (xVarA != null) {
                    s0(xVarA, list);
                }
            }
        }
    }

    @SideEffectFree
    private long t0(long j10) {
        C1466a.g(j10 != -9223372036854775807L);
        C1466a.g(this.f12429B != -9223372036854775807L);
        return j10 - this.f12429B;
    }

    private void u0(x xVar) {
        Handler handler = this.f12432t;
        if (handler != null) {
            handler.obtainMessage(1, xVar).sendToTarget();
        } else {
            v0(xVar);
        }
    }

    private void v0(x xVar) {
        this.f12431s.l(xVar);
    }

    private boolean w0(long j10) {
        boolean z10;
        x xVar = this.f12428A;
        if (xVar == null || (!this.f12434v && xVar.f3769b > t0(j10))) {
            z10 = false;
        } else {
            u0(this.f12428A);
            this.f12428A = null;
            z10 = true;
        }
        if (this.f12436x && this.f12428A == null) {
            this.f12437y = true;
        }
        return z10;
    }

    private void x0() {
        if (this.f12436x || this.f12428A != null) {
            return;
        }
        this.f12433u.k();
        m mVarY = Y();
        int iP0 = p0(mVarY, this.f12433u, 0);
        if (iP0 != -4) {
            if (iP0 == -5) {
                this.f12438z = ((r) C1466a.e(mVarY.f10027b)).f3468s;
                return;
            }
            return;
        }
        if (this.f12433u.n()) {
            this.f12436x = true;
            return;
        }
        if (this.f12433u.f19320f >= a0()) {
            p160m1.b bVar = this.f12433u;
            bVar.f47780j = this.f12438z;
            bVar.u();
            x xVarA = ((p160m1.a) G.h(this.f12435w)).a(this.f12433u);
            if (xVarA != null) {
                ArrayList arrayList = new ArrayList(xVarA.e());
                s0(xVarA, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f12428A = new x(t0(this.f12433u.f19320f), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.q0
    public int c(r rVar) {
        if (this.f12430r.c(rVar)) {
            return q0.y(rVar.f3448K == 0 ? 4 : 2);
        }
        return q0.y(0);
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return this.f12437y;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void e0() {
        this.f12428A = null;
        this.f12435w = null;
        this.f12429B = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void h0(long j10, boolean z10) {
        this.f12428A = null;
        this.f12436x = false;
        this.f12437y = false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        v0((x) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.p0
    public void i(long j10, long j11) {
        boolean zW0 = true;
        while (zW0) {
            x0();
            zW0 = w0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void n0(r[] rVarArr, long j10, long j11, androidx.media3.exoplayer.source.r.b bVar) {
        this.f12435w = this.f12430r.a(rVarArr[0]);
        x xVar = this.f12428A;
        if (xVar != null) {
            this.f12428A = xVar.c((xVar.f3769b + this.f12429B) - j11);
        }
        this.f12429B = j11;
    }

    public c(b bVar, Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, Looper looper, a aVar, boolean z10) {
        super(5);
        this.f12431s = (b) C1466a.e(bVar);
        this.f12432t = looper == null ? null : G.y(looper, this);
        this.f12430r = (a) C1466a.e(aVar);
        this.f12434v = z10;
        this.f12433u = new p160m1.b();
        this.f12429B = -9223372036854775807L;
    }
}
