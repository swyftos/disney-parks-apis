package androidx.media3.common.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: BaseAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AudioProcessor.a f9858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AudioProcessor.a f9859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f9860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f9861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f9862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f9863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9864h;

    public b() {
        ByteBuffer byteBuffer = AudioProcessor.f9845a;
        this.f9862f = byteBuffer;
        this.f9863g = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f9847e;
        this.f9860d = aVar;
        this.f9861e = aVar;
        this.f9858b = aVar;
        this.f9859c = aVar;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean a() {
        return this.f9861e != AudioProcessor.a.f9847e;
    }

    protected final boolean b() {
        return this.f9863g.hasRemaining();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void c() {
        flush();
        this.f9862f = AudioProcessor.f9845a;
        AudioProcessor.a aVar = AudioProcessor.a.f9847e;
        this.f9860d = aVar;
        this.f9861e = aVar;
        this.f9858b = aVar;
        this.f9859c = aVar;
        l();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean d() {
        return this.f9864h && this.f9863g == AudioProcessor.f9845a;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.f9863g;
        this.f9863g = AudioProcessor.f9845a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        this.f9863g = AudioProcessor.f9845a;
        this.f9864h = false;
        this.f9858b = this.f9860d;
        this.f9859c = this.f9861e;
        j();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void g() {
        this.f9864h = true;
        k();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a h(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        this.f9860d = aVar;
        this.f9861e = i(aVar);
        return a() ? this.f9861e : AudioProcessor.a.f9847e;
    }

    protected abstract AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException;

    protected final ByteBuffer m(int i5) {
        if (this.f9862f.capacity() < i5) {
            this.f9862f = ByteBuffer.allocateDirect(i5).order(ByteOrder.nativeOrder());
        } else {
            this.f9862f.clear();
        }
        ByteBuffer byteBuffer = this.f9862f;
        this.f9863g = byteBuffer;
        return byteBuffer;
    }

    protected void j() {
    }

    protected void k() {
    }

    protected void l() {
    }
}
