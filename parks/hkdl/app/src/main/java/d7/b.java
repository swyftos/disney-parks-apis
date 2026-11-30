package d7;

import androidx.media3.exoplayer.i2;
import e6.f;
import java.nio.ByteBuffer;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b extends androidx.media3.exoplayer.a {
    private final f s;
    private final e0 t;
    private a u;
    private long v;

    public b() {
        super(6);
        this.s = new f(1);
        this.t = new e0();
    }

    private float[] s0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.t.d0(byteBuffer.array(), byteBuffer.limit());
        this.t.f0(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.t.D());
        }
        return fArr;
    }

    private void t0() {
        a aVar = this.u;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // androidx.media3.exoplayer.i2
    public int a(androidx.media3.common.a aVar) {
        return "application/x-camera-motion".equals(aVar.o) ? i2.H(4) : i2.H(0);
    }

    @Override // androidx.media3.exoplayer.h2
    public void d(long j, long j2) {
        while (!f() && this.v < 100000 + j) {
            this.s.g();
            if (p0(V(), this.s, 0) != -4 || this.s.l()) {
                return;
            }
            long j3 = this.s.f;
            this.v = j3;
            boolean z = j3 < X();
            if (this.u != null && !z) {
                this.s.t();
                float[] fArrS0 = s0((ByteBuffer) t0.i(this.s.d));
                if (fArrS0 != null) {
                    ((a) t0.i(this.u)).a(this.v - b0(), fArrS0);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void e0() {
        t0();
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.a
    protected void h0(long j, boolean z, boolean z2) {
        this.v = Long.MIN_VALUE;
        t0();
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return f();
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        return true;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void l(int i, Object obj) {
        if (i == 8) {
            this.u = (a) obj;
        } else {
            super.l(i, obj);
        }
    }
}
