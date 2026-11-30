package r6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.i2;
import com.google.common.base.p;
import e6.f;
import f6.d0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import x5.u;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c extends androidx.media3.exoplayer.a implements Handler.Callback {
    private long A;
    private u B;
    private long C;
    private final a s;
    private final b t;
    private final Handler u;
    private final n7.b v;
    private final boolean w;
    private n7.a x;
    private boolean y;
    private boolean z;

    public c(b bVar, Looper looper) {
        this(bVar, looper, a.a);
    }

    private void s0(u uVar, List<u.a> list) {
        for (int i = 0; i < uVar.j(); i++) {
            androidx.media3.common.a aVarB = uVar.e(i).b();
            if (aVarB == null || !this.s.a(aVarB)) {
                list.add(uVar.e(i));
            } else {
                n7.a aVarB2 = this.s.b(aVarB);
                byte[] bArr = (byte[]) p.s(uVar.e(i).a());
                this.v.g();
                this.v.s(bArr.length);
                ((ByteBuffer) t0.i(((f) this.v).d)).put(bArr);
                this.v.t();
                u uVarA = aVarB2.a(this.v);
                if (uVarA != null) {
                    s0(uVarA, list);
                }
            }
        }
    }

    private long t0(long j) {
        p.y(j != -9223372036854775807L);
        p.y(this.C != -9223372036854775807L);
        return j - this.C;
    }

    private void u0(u uVar) {
        Handler handler = this.u;
        if (handler != null) {
            handler.obtainMessage(1, uVar).sendToTarget();
        } else {
            v0(uVar);
        }
    }

    private void v0(u uVar) {
        this.t.onMetadata(uVar);
    }

    private boolean w0(long j) {
        boolean z;
        u uVar = this.B;
        if (uVar == null || (!this.w && uVar.b > t0(j))) {
            z = false;
        } else {
            u0(this.B);
            this.B = null;
            z = true;
        }
        if (this.y && this.B == null) {
            this.z = true;
        }
        return z;
    }

    private void x0() {
        if (this.y || this.B != null) {
            return;
        }
        this.v.g();
        d0 d0VarV = V();
        int iP0 = p0(d0VarV, this.v, 0);
        if (iP0 != -4) {
            if (iP0 == -5) {
                this.A = ((androidx.media3.common.a) p.s(d0VarV.b)).t;
                return;
            }
            return;
        }
        if (this.v.l()) {
            this.y = true;
            return;
        }
        if (((f) this.v).f >= X()) {
            n7.b bVar = this.v;
            bVar.j = this.A;
            bVar.t();
            u uVarA = ((n7.a) t0.i(this.x)).a(this.v);
            if (uVarA != null) {
                ArrayList arrayList = new ArrayList(uVarA.j());
                s0(uVarA, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.B = new u(t0(((f) this.v).f), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.i2
    public int a(androidx.media3.common.a aVar) {
        if (this.s.a(aVar)) {
            return i2.H(aVar.P == 0 ? 4 : 2);
        }
        return i2.H(0);
    }

    @Override // androidx.media3.exoplayer.h2
    public void d(long j, long j2) {
        boolean zW0 = true;
        while (zW0) {
            x0();
            zW0 = w0(j);
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void e0() {
        this.B = null;
        this.x = null;
        this.C = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // androidx.media3.exoplayer.a
    protected void h0(long j, boolean z, boolean z2) {
        this.B = null;
        this.y = false;
        this.z = false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        v0((u) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return this.z;
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.a
    protected void n0(androidx.media3.common.a[] aVarArr, long j, long j2, z6.d0.b bVar) {
        this.x = this.s.b(aVarArr[0]);
        u uVar = this.B;
        if (uVar != null) {
            this.B = uVar.c((uVar.b + this.C) - j2);
        }
        this.C = j2;
    }

    public c(b bVar, Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, Looper looper, a aVar, boolean z) {
        super(5);
        this.t = (b) p.s(bVar);
        this.u = looper == null ? null : t0.y(looper, this);
        this.s = (a) p.s(aVar);
        this.w = z;
        this.v = new n7.b();
        this.C = -9223372036854775807L;
    }
}
