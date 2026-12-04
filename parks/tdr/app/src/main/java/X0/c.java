package X0;

import K0.r;
import K0.x;
import N0.C0574a;
import N0.G;
import R0.m;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC0872d;
import androidx.media3.exoplayer.q0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: MetadataRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends AbstractC0872d implements Handler.Callback {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private x f4933A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f4934B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a f4935r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f4936s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Handler f4937t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p067n1.b f4938u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f4939v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p067n1.a f4940w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f4941x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f4942y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f4943z;

    public c(b bVar, Looper looper) {
        this(bVar, looper, a.f4932a);
    }

    private void s0(x xVar, List<x.b> list) {
        for (int i5 = 0; i5 < xVar.e(); i5++) {
            r rVarN = xVar.d(i5).n();
            if (rVarN == null || !this.f4935r.b(rVarN)) {
                list.add(xVar.d(i5));
            } else {
                p067n1.a aVarA = this.f4935r.a(rVarN);
                byte[] bArr = (byte[]) C0574a.e(xVar.d(i5).V());
                this.f4938u.k();
                this.f4938u.t(bArr.length);
                ((ByteBuffer) G.h(this.f4938u.f9966d)).put(bArr);
                this.f4938u.u();
                x xVarA = aVarA.a(this.f4938u);
                if (xVarA != null) {
                    s0(xVarA, list);
                }
            }
        }
    }

    @SideEffectFree
    private long t0(long j5) {
        C0574a.g(j5 != -9223372036854775807L);
        C0574a.g(this.f4934B != -9223372036854775807L);
        return j5 - this.f4934B;
    }

    private void u0(x xVar) {
        Handler handler = this.f4937t;
        if (handler != null) {
            handler.obtainMessage(1, xVar).sendToTarget();
        } else {
            v0(xVar);
        }
    }

    private void v0(x xVar) {
        this.f4936s.v(xVar);
    }

    private boolean w0(long j5) {
        boolean z4;
        x xVar = this.f4933A;
        if (xVar == null || (!this.f4939v && xVar.f2214b > t0(j5))) {
            z4 = false;
        } else {
            u0(this.f4933A);
            this.f4933A = null;
            z4 = true;
        }
        if (this.f4941x && this.f4933A == null) {
            this.f4942y = true;
        }
        return z4;
    }

    private void x0() {
        if (this.f4941x || this.f4933A != null) {
            return;
        }
        this.f4938u.k();
        m mVarY = Y();
        int iP0 = p0(mVarY, this.f4938u, 0);
        if (iP0 != -4) {
            if (iP0 == -5) {
                this.f4943z = ((r) C0574a.e(mVarY.f3814b)).f1913s;
                return;
            }
            return;
        }
        if (this.f4938u.n()) {
            this.f4941x = true;
            return;
        }
        if (this.f4938u.f9968f >= a0()) {
            p067n1.b bVar = this.f4938u;
            bVar.f19035j = this.f4943z;
            bVar.u();
            x xVarA = ((p067n1.a) G.h(this.f4940w)).a(this.f4938u);
            if (xVarA != null) {
                ArrayList arrayList = new ArrayList(xVarA.e());
                s0(xVarA, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f4933A = new x(t0(this.f4938u.f9968f), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.q0
    public int b(r rVar) {
        if (this.f4935r.b(rVar)) {
            return q0.w(rVar.f1893K == 0 ? 4 : 2);
        }
        return q0.w(0);
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return this.f4942y;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void e0() {
        this.f4933A = null;
        this.f4940w = null;
        this.f4934B = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void h0(long j5, boolean z4) {
        this.f4933A = null;
        this.f4941x = false;
        this.f4942y = false;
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
    public void i(long j5, long j6) {
        boolean zW0 = true;
        while (zW0) {
            x0();
            zW0 = w0(j5);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void n0(r[] rVarArr, long j5, long j6, androidx.media3.exoplayer.source.r.b bVar) {
        this.f4940w = this.f4935r.a(rVarArr[0]);
        x xVar = this.f4933A;
        if (xVar != null) {
            this.f4933A = xVar.c((xVar.f2214b + this.f4934B) - j6);
        }
        this.f4934B = j6;
    }

    public c(b bVar, Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, Looper looper, a aVar, boolean z4) {
        super(5);
        this.f4936s = (b) C0574a.e(bVar);
        this.f4937t = looper == null ? null : G.y(looper, this);
        this.f4935r = (a) C0574a.e(aVar);
        this.f4939v = z4;
        this.f4938u = new p067n1.b();
        this.f4934B = -9223372036854775807L;
    }
}
