package v6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.i2;
import b7.d0;
import com.google.common.base.s;
import e6.u;
import h6.q0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import l6.w;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c extends androidx.media3.exoplayer.a implements Handler.Callback {
    private long A;
    private u B;
    private long C;
    private final a s;
    private final b t;
    private final Handler u;
    private final s7.b v;
    private final boolean w;
    private s7.a x;
    private boolean y;
    private boolean z;

    public c(b bVar, Looper looper) {
        this(bVar, looper, a.a);
    }

    private void Y(u uVar, List<u.a> list) {
        for (int i = 0; i < uVar.j(); i++) {
            androidx.media3.common.a wrappedMetadataFormat = uVar.e(i).getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !this.s.a(wrappedMetadataFormat)) {
                list.add(uVar.e(i));
            } else {
                s7.a aVarB = this.s.b(wrappedMetadataFormat);
                byte[] bArr = (byte[]) s.s(uVar.e(i).getWrappedMetadataBytes());
                this.v.c();
                this.v.o(bArr.length);
                ((ByteBuffer) q0.i(this.v.d)).put(bArr);
                this.v.p();
                u uVarA = aVarB.a(this.v);
                if (uVarA != null) {
                    Y(uVarA, list);
                }
            }
        }
    }

    private long Z(long j) {
        s.y(j != -9223372036854775807L);
        s.y(this.C != -9223372036854775807L);
        return j - this.C;
    }

    private void a0(u uVar) {
        Handler handler = this.u;
        if (handler != null) {
            handler.obtainMessage(1, uVar).sendToTarget();
        } else {
            b0(uVar);
        }
    }

    private void b0(u uVar) {
        this.t.onMetadata(uVar);
    }

    private boolean c0(long j) {
        boolean z;
        u uVar = this.B;
        if (uVar == null || (!this.w && uVar.b > Z(j))) {
            z = false;
        } else {
            a0(this.B);
            this.B = null;
            z = true;
        }
        if (this.y && this.B == null) {
            this.z = true;
        }
        return z;
    }

    private void d0() {
        if (this.y || this.B != null) {
            return;
        }
        this.v.c();
        w wVarB = B();
        int iV = V(wVarB, this.v, 0);
        if (iV != -4) {
            if (iV == -5) {
                this.A = ((androidx.media3.common.a) s.s(wVarB.b)).t;
                return;
            }
            return;
        }
        if (this.v.f()) {
            this.y = true;
            return;
        }
        if (this.v.f >= D()) {
            s7.b bVar = this.v;
            bVar.j = this.A;
            bVar.p();
            u uVarA = ((s7.a) q0.i(this.x)).a(this.v);
            if (uVarA != null) {
                ArrayList arrayList = new ArrayList(uVarA.j());
                Y(uVarA, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.B = new u(Z(this.v.f), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void K() {
        this.B = null;
        this.x = null;
        this.C = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.a
    protected void N(long j, boolean z, boolean z2) {
        this.B = null;
        this.y = false;
        this.z = false;
    }

    @Override // androidx.media3.exoplayer.a
    protected void T(androidx.media3.common.a[] aVarArr, long j, long j2, d0.b bVar) {
        this.x = this.s.b(aVarArr[0]);
        u uVar = this.B;
        if (uVar != null) {
            this.B = uVar.c((uVar.b + this.C) - j2);
        }
        this.C = j2;
    }

    @Override // androidx.media3.exoplayer.i2
    public int a(androidx.media3.common.a aVar) {
        if (this.s.a(aVar)) {
            return i2.create(aVar.P == 0 ? 4 : 2);
        }
        return i2.create(0);
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        b0((u) message.obj);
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

    @Override // androidx.media3.exoplayer.h2
    public void render(long j, long j2) {
        boolean zC0 = true;
        while (zC0) {
            d0();
            zC0 = c0(j);
        }
    }

    public c(b bVar, Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, Looper looper, a aVar, boolean z) {
        super(5);
        this.t = (b) s.s(bVar);
        this.u = looper == null ? null : q0.y(looper, this);
        this.s = (a) s.s(aVar);
        this.w = z;
        this.v = new s7.b();
        this.C = -9223372036854775807L;
    }
}
