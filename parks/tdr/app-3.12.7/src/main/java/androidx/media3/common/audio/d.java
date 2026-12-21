package androidx.media3.common.audio;

import M0.C1466a;
import M0.G;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: SonicAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f19240c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f19241d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f19242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AudioProcessor.a f19243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioProcessor.a f19244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioProcessor.a f19245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f19247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f19248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ShortBuffer f19249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f19250m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f19251n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f19252o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f19253p;

    public d() {
        AudioProcessor.a aVar = AudioProcessor.a.f19199e;
        this.f19242e = aVar;
        this.f19243f = aVar;
        this.f19244g = aVar;
        this.f19245h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f19197a;
        this.f19248k = byteBuffer;
        this.f19249l = byteBuffer.asShortBuffer();
        this.f19250m = byteBuffer;
        this.f19239b = -1;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean a() {
        if (this.f19243f.f19200a != -1) {
            return Math.abs(this.f19240c - 1.0f) >= 1.0E-4f || Math.abs(this.f19241d - 1.0f) >= 1.0E-4f || this.f19243f.f19200a != this.f19242e.f19200a;
        }
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void b() {
        this.f19240c = 1.0f;
        this.f19241d = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f19199e;
        this.f19242e = aVar;
        this.f19243f = aVar;
        this.f19244g = aVar;
        this.f19245h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f19197a;
        this.f19248k = byteBuffer;
        this.f19249l = byteBuffer.asShortBuffer();
        this.f19250m = byteBuffer;
        this.f19239b = -1;
        this.f19246i = false;
        this.f19247j = null;
        this.f19251n = 0L;
        this.f19252o = 0L;
        this.f19253p = false;
    }

    public final long c(long j10) {
        if (this.f19252o < 1024) {
            return (long) (((double) this.f19240c) * j10);
        }
        long jL = this.f19251n - ((long) ((c) C1466a.e(this.f19247j)).l());
        int i10 = this.f19245h.f19200a;
        int i11 = this.f19244g.f19200a;
        return i10 == i11 ? G.U0(j10, jL, this.f19252o) : G.U0(j10, jL * ((long) i10), this.f19252o * ((long) i11));
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean d() {
        if (!this.f19253p) {
            return false;
        }
        c cVar = this.f19247j;
        return cVar == null || cVar.k() == 0;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer e() {
        int iK;
        c cVar = this.f19247j;
        if (cVar != null && (iK = cVar.k()) > 0) {
            if (this.f19248k.capacity() < iK) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iK).order(ByteOrder.nativeOrder());
                this.f19248k = byteBufferOrder;
                this.f19249l = byteBufferOrder.asShortBuffer();
            } else {
                this.f19248k.clear();
                this.f19249l.clear();
            }
            cVar.j(this.f19249l);
            this.f19252o += (long) iK;
            this.f19248k.limit(iK);
            this.f19250m = this.f19248k;
        }
        ByteBuffer byteBuffer = this.f19250m;
        this.f19250m = AudioProcessor.f19197a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            c cVar = (c) C1466a.e(this.f19247j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f19251n += (long) iRemaining;
            cVar.t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        if (a()) {
            AudioProcessor.a aVar = this.f19242e;
            this.f19244g = aVar;
            AudioProcessor.a aVar2 = this.f19243f;
            this.f19245h = aVar2;
            if (this.f19246i) {
                this.f19247j = new c(aVar.f19200a, aVar.f19201b, this.f19240c, this.f19241d, aVar2.f19200a);
            } else {
                c cVar = this.f19247j;
                if (cVar != null) {
                    cVar.i();
                }
            }
        }
        this.f19250m = AudioProcessor.f19197a;
        this.f19251n = 0L;
        this.f19252o = 0L;
        this.f19253p = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void g() {
        c cVar = this.f19247j;
        if (cVar != null) {
            cVar.s();
        }
        this.f19253p = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a h(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f19202c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        int i10 = this.f19239b;
        if (i10 == -1) {
            i10 = aVar.f19200a;
        }
        this.f19242e = aVar;
        AudioProcessor.a aVar2 = new AudioProcessor.a(i10, aVar.f19201b, 2);
        this.f19243f = aVar2;
        this.f19246i = true;
        return aVar2;
    }

    public final void i(float f10) {
        if (this.f19241d != f10) {
            this.f19241d = f10;
            this.f19246i = true;
        }
    }

    public final void j(float f10) {
        if (this.f19240c != f10) {
            this.f19240c = f10;
            this.f19246i = true;
        }
    }
}
