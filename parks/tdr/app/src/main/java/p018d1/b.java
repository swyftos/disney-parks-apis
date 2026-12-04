package p018d1;

import K0.r;
import N0.G;
import N0.v;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC0872d;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.q0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: CameraMotionRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b extends AbstractC0872d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final DecoderInputBuffer f16780r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final v f16781s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f16782t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f16783u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f16784v;

    public b() {
        super(6);
        this.f16780r = new DecoderInputBuffer(1);
        this.f16781s = new v();
    }

    private float[] s0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f16781s.S(byteBuffer.array(), byteBuffer.limit());
        this.f16781s.U(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i5 = 0; i5 < 3; i5++) {
            fArr[i5] = Float.intBitsToFloat(this.f16781s.u());
        }
        return fArr;
    }

    private void t0() {
        a aVar = this.f16783u;
        if (aVar != null) {
            aVar.n();
        }
    }

    @Override // androidx.media3.exoplayer.q0
    public int b(r rVar) {
        return "application/x-camera-motion".equals(rVar.f1908n) ? q0.w(4) : q0.w(0);
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return l();
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void e0() {
        t0();
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void h0(long j5, boolean z4) {
        this.f16784v = Long.MIN_VALUE;
        t0();
    }

    @Override // androidx.media3.exoplayer.p0
    public void i(long j5, long j6) {
        while (!l() && this.f16784v < 100000 + j5) {
            this.f16780r.k();
            if (p0(Y(), this.f16780r, 0) != -4 || this.f16780r.n()) {
                return;
            }
            long j7 = this.f16780r.f9968f;
            this.f16784v = j7;
            boolean z4 = j7 < a0();
            if (this.f16783u != null && !z4) {
                this.f16780r.u();
                float[] fArrS0 = s0((ByteBuffer) G.h(this.f16780r.f9966d));
                if (fArrS0 != null) {
                    ((a) G.h(this.f16783u)).k(this.f16784v - this.f16782t, fArrS0);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void n0(r[] rVarArr, long j5, long j6, androidx.media3.exoplayer.source.r.b bVar) {
        this.f16782t = j6;
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d, androidx.media3.exoplayer.n0.b
    public void y(int i5, Object obj) throws ExoPlaybackException {
        if (i5 == 8) {
            this.f16783u = (a) obj;
        } else {
            super.y(i5, obj);
        }
    }
}
