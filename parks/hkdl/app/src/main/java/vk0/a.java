package vk0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.twobigears.audio360.Audio360;
import com.twobigears.audio360.ChannelMap;
import com.twobigears.audio360.PlayState;
import com.twobigears.audio360.SpatDecoderQueue;
import h6.v;
import java.nio.ByteBuffer;
import x5.y;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public class a implements v {
    private SpatDecoderQueue a;
    private ChannelMap b;
    private int c;
    private long f;
    private v.d g;
    private long h;
    private int i;
    private int j;
    private long k;
    private long l;
    private long d = 0;
    private int e = 0;
    private final long[] m = new long[10];

    public a(SpatDecoderQueue spatDecoderQueue, ChannelMap channelMap, double d) {
        this.a = spatDecoderQueue;
        this.b = channelMap;
        this.h = G(d);
    }

    private long B(long j) {
        return (j * 1000000) / 48000;
    }

    private long C() {
        return B(this.a.getNumSamplesDequeuedPerChannel().longValue());
    }

    private long D() {
        return (this.f / ((long) this.c)) / 2;
    }

    private boolean E() {
        return this.e != 0;
    }

    private void F() {
        long jC = C();
        if (jC == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.l < 30000) {
            return;
        }
        long[] jArr = this.m;
        int i = this.i;
        jArr[i] = jC - jNanoTime;
        this.i = (i + 1) % 10;
        int i2 = this.j;
        if (i2 < 10) {
            this.j = i2 + 1;
        }
        this.l = jNanoTime;
        this.k = 0L;
        int i3 = 0;
        while (true) {
            int i4 = this.j;
            if (i3 >= i4) {
                return;
            }
            this.k += this.m[i3] / ((long) i4);
            i3++;
        }
    }

    private long G(double d) {
        return (long) (d * 1000.0d);
    }

    private void H() {
        this.k = 0L;
        this.j = 0;
        this.i = 0;
        this.l = 0L;
    }

    public void A(boolean z) {
    }

    public boolean a(androidx.media3.common.a aVar) {
        return o(aVar) != 0;
    }

    public void b(y yVar) {
    }

    public y c() {
        return y.d;
    }

    public void d(float f) {
        this.a.setVolume(f, 0.0f);
    }

    public void flush() {
        reset();
    }

    public boolean isEnded() {
        return this.a.getEndOfStreamStatus() && !r();
    }

    public void j() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: h6.v$b */
    public void l(androidx.media3.common.a aVar, int i, int[] iArr) throws v.b {
        if (aVar.I != 2) {
            throw new v.b("Incompatible bit depth", aVar);
        }
        if (aVar.H != 48000) {
            throw new v.b("Incompatible sample rate", aVar);
        }
        int numChannelsForMap = Audio360.getNumChannelsForMap(this.b);
        int i2 = aVar.G;
        if (numChannelsForMap == i2) {
            this.c = i2;
            reset();
            return;
        }
        throw new v.b("Incorrect number of channels for defined ChannelMap. The stream has " + aVar.G + " channels, expected " + numChannelsForMap + " channels.", aVar);
    }

    public void m() {
    }

    public void n(x5.c cVar) {
    }

    public int o(androidx.media3.common.a aVar) {
        return (aVar.G > 18 || !t0.J0(aVar.I)) ? 0 : 2;
    }

    public void p(v.d dVar) {
        this.g = dVar;
    }

    public void pause() {
        this.a.pause();
        H();
    }

    public void play() {
        this.a.play();
    }

    public boolean r() {
        return this.a.getFreeSpaceInQueue(this.b) != this.a.getQueueSize(this.b);
    }

    public void reset() {
        this.a.flushQueue();
        this.d = 0L;
        this.e = 0;
        this.f = 0L;
        H();
    }

    public void s(int i) {
    }

    public void u(x5.d dVar) {
    }

    public boolean v(ByteBuffer byteBuffer, long j, int i) throws v.c, v.f {
        if (!byteBuffer.hasRemaining()) {
            return true;
        }
        if (this.e == 0) {
            this.d = Math.max(0L, j);
            this.e = 1;
        } else {
            long jB = this.d + B(D());
            if (this.e == 1 && Math.abs(jB - j) > 200000) {
                LogInstrumentation.e("Audio360Sink", "Discontinuity detected [expected " + jB + ", got " + j + "]");
                this.e = 2;
            }
            if (this.e == 2) {
                this.d += j - jB;
                this.e = 1;
                v.d dVar = this.g;
                if (dVar != null) {
                    dVar.i();
                }
            }
        }
        int iRemaining = byteBuffer.remaining() / 2;
        if (this.a.getFreeSpaceInQueue(this.b) < iRemaining) {
            return false;
        }
        this.f += (long) byteBuffer.remaining();
        this.a.enqueueDataInt16(byteBuffer, iRemaining, this.b);
        return true;
    }

    public void w() throws v.f {
        this.a.setEndOfStream(true);
    }

    public long x(boolean z) {
        if (!E()) {
            return Long.MIN_VALUE;
        }
        if (this.a.getPlayState() == PlayState.PLAYING) {
            F();
        }
        long jC = this.j == 0 ? C() : (System.nanoTime() / 1000) + this.k;
        if (!z) {
            jC -= this.h;
        }
        return this.d + jC;
    }

    public void z() {
        if (this.e == 1) {
            this.e = 2;
        }
    }
}
