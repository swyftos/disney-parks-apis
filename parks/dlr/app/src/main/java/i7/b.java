package i7;

import androidx.media3.exoplayer.i2;
import androidx.media3.exoplayer.m;
import h6.c0;
import h6.q0;
import java.nio.ByteBuffer;
import k6.f;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b extends androidx.media3.exoplayer.a {
    private final f s;
    private final c0 t;
    private a u;
    private long v;

    public b() {
        super(6);
        this.s = new f(1);
        this.t = new c0();
    }

    private float[] Y(ByteBuffer byteBuffer) {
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

    private void Z() {
        a aVar = this.u;
        if (aVar != null) {
            aVar.onCameraMotionReset();
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void K() {
        Z();
    }

    @Override // androidx.media3.exoplayer.a
    protected void N(long j, boolean z, boolean z2) {
        this.v = Long.MIN_VALUE;
        Z();
    }

    @Override // androidx.media3.exoplayer.i2
    public int a(androidx.media3.common.a aVar) {
        return "application/x-camera-motion".equals(aVar.o) ? i2.create(4) : i2.create(0);
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void handleMessage(int i, Object obj) throws m {
        if (i == 8) {
            this.u = (a) obj;
        } else {
            super.handleMessage(i, obj);
        }
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.h2
    public void render(long j, long j2) {
        while (!hasReadStreamToEnd() && this.v < 100000 + j) {
            this.s.c();
            if (V(B(), this.s, 0) != -4 || this.s.f()) {
                return;
            }
            long j3 = this.s.f;
            this.v = j3;
            boolean z = j3 < D();
            if (this.u != null && !z) {
                this.s.p();
                float[] fArrY = Y((ByteBuffer) q0.i(this.s.d));
                if (fArrY != null) {
                    ((a) q0.i(this.u)).onCameraMotion(this.v - H(), fArrY);
                }
            }
        }
    }
}
