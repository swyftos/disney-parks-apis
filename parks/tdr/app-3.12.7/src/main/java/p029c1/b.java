package p029c1;

import J0.r;
import M0.G;
import M0.v;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC2345d;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.q0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: CameraMotionRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b extends AbstractC2345d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final DecoderInputBuffer f22992r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final v f22993s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f22994t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f22995u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f22996v;

    public b() {
        super(6);
        this.f22992r = new DecoderInputBuffer(1);
        this.f22993s = new v();
    }

    private float[] s0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f22993s.S(byteBuffer.array(), byteBuffer.limit());
        this.f22993s.U(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f22993s.u());
        }
        return fArr;
    }

    private void t0() {
        a aVar = this.f22995u;
        if (aVar != null) {
            aVar.k();
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d, androidx.media3.exoplayer.n0.b
    public void A(int i10, Object obj) throws ExoPlaybackException {
        if (i10 == 8) {
            this.f22995u = (a) obj;
        } else {
            super.A(i10, obj);
        }
    }

    @Override // androidx.media3.exoplayer.q0
    public int c(r rVar) {
        return "application/x-camera-motion".equals(rVar.f3463n) ? q0.y(4) : q0.y(0);
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return l();
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void e0() {
        t0();
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void h0(long j10, boolean z10) {
        this.f22996v = Long.MIN_VALUE;
        t0();
    }

    @Override // androidx.media3.exoplayer.p0
    public void i(long j10, long j11) {
        while (!l() && this.f22996v < 100000 + j10) {
            this.f22992r.k();
            if (p0(Y(), this.f22992r, 0) != -4 || this.f22992r.n()) {
                return;
            }
            long j12 = this.f22992r.f19320f;
            this.f22996v = j12;
            boolean z10 = j12 < a0();
            if (this.f22995u != null && !z10) {
                this.f22992r.u();
                float[] fArrS0 = s0((ByteBuffer) G.h(this.f22992r.f19318d));
                if (fArrS0 != null) {
                    ((a) G.h(this.f22995u)).c(this.f22996v - this.f22994t, fArrS0);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void n0(r[] rVarArr, long j10, long j11, androidx.media3.exoplayer.source.r.b bVar) {
        this.f22994t = j11;
    }
}
