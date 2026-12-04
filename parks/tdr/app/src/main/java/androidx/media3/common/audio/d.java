package androidx.media3.common.audio;

import N0.C0574a;
import N0.G;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: SonicAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f9888c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f9889d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f9890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AudioProcessor.a f9891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioProcessor.a f9892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioProcessor.a f9893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f9895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f9896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ShortBuffer f9897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f9898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f9899n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f9900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f9901p;

    public d() {
        AudioProcessor.a aVar = AudioProcessor.a.f9847e;
        this.f9890e = aVar;
        this.f9891f = aVar;
        this.f9892g = aVar;
        this.f9893h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f9845a;
        this.f9896k = byteBuffer;
        this.f9897l = byteBuffer.asShortBuffer();
        this.f9898m = byteBuffer;
        this.f9887b = -1;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean a() {
        if (this.f9891f.f9848a != -1) {
            return Math.abs(this.f9888c - 1.0f) >= 1.0E-4f || Math.abs(this.f9889d - 1.0f) >= 1.0E-4f || this.f9891f.f9848a != this.f9890e.f9848a;
        }
        return false;
    }

    public final long b(long j5) {
        if (this.f9900o < 1024) {
            return (long) (((double) this.f9888c) * j5);
        }
        long jL = this.f9899n - ((long) ((c) C0574a.e(this.f9895j)).l());
        int i5 = this.f9893h.f9848a;
        int i6 = this.f9892g.f9848a;
        return i5 == i6 ? G.U0(j5, jL, this.f9900o) : G.U0(j5, jL * ((long) i5), this.f9900o * ((long) i6));
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void c() {
        this.f9888c = 1.0f;
        this.f9889d = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f9847e;
        this.f9890e = aVar;
        this.f9891f = aVar;
        this.f9892g = aVar;
        this.f9893h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f9845a;
        this.f9896k = byteBuffer;
        this.f9897l = byteBuffer.asShortBuffer();
        this.f9898m = byteBuffer;
        this.f9887b = -1;
        this.f9894i = false;
        this.f9895j = null;
        this.f9899n = 0L;
        this.f9900o = 0L;
        this.f9901p = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean d() {
        if (!this.f9901p) {
            return false;
        }
        c cVar = this.f9895j;
        return cVar == null || cVar.k() == 0;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer e() {
        int iK;
        c cVar = this.f9895j;
        if (cVar != null && (iK = cVar.k()) > 0) {
            if (this.f9896k.capacity() < iK) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iK).order(ByteOrder.nativeOrder());
                this.f9896k = byteBufferOrder;
                this.f9897l = byteBufferOrder.asShortBuffer();
            } else {
                this.f9896k.clear();
                this.f9897l.clear();
            }
            cVar.j(this.f9897l);
            this.f9900o += (long) iK;
            this.f9896k.limit(iK);
            this.f9898m = this.f9896k;
        }
        ByteBuffer byteBuffer = this.f9898m;
        this.f9898m = AudioProcessor.f9845a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            c cVar = (c) C0574a.e(this.f9895j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f9899n += (long) iRemaining;
            cVar.t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        if (a()) {
            AudioProcessor.a aVar = this.f9890e;
            this.f9892g = aVar;
            AudioProcessor.a aVar2 = this.f9891f;
            this.f9893h = aVar2;
            if (this.f9894i) {
                this.f9895j = new c(aVar.f9848a, aVar.f9849b, this.f9888c, this.f9889d, aVar2.f9848a);
            } else {
                c cVar = this.f9895j;
                if (cVar != null) {
                    cVar.i();
                }
            }
        }
        this.f9898m = AudioProcessor.f9845a;
        this.f9899n = 0L;
        this.f9900o = 0L;
        this.f9901p = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void g() {
        c cVar = this.f9895j;
        if (cVar != null) {
            cVar.s();
        }
        this.f9901p = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a h(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f9850c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        int i5 = this.f9887b;
        if (i5 == -1) {
            i5 = aVar.f9848a;
        }
        this.f9890e = aVar;
        AudioProcessor.a aVar2 = new AudioProcessor.a(i5, aVar.f9849b, 2);
        this.f9891f = aVar2;
        this.f9894i = true;
        return aVar2;
    }

    public final void i(float f5) {
        if (this.f9889d != f5) {
            this.f9889d = f5;
            this.f9894i = true;
        }
    }

    public final void j(float f5) {
        if (this.f9888c != f5) {
            this.f9888c = f5;
            this.f9894i = true;
        }
    }
}
