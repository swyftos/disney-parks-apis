package androidx.media3.common.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: BaseAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class b implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AudioProcessor.a f19210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AudioProcessor.a f19211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f19212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f19213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f19214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f19215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19216h;

    public b() {
        ByteBuffer byteBuffer = AudioProcessor.f19197a;
        this.f19214f = byteBuffer;
        this.f19215g = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f19199e;
        this.f19212d = aVar;
        this.f19213e = aVar;
        this.f19210b = aVar;
        this.f19211c = aVar;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean a() {
        return this.f19213e != AudioProcessor.a.f19199e;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void b() {
        flush();
        this.f19214f = AudioProcessor.f19197a;
        AudioProcessor.a aVar = AudioProcessor.a.f19199e;
        this.f19212d = aVar;
        this.f19213e = aVar;
        this.f19210b = aVar;
        this.f19211c = aVar;
        l();
    }

    protected final boolean c() {
        return this.f19215g.hasRemaining();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean d() {
        return this.f19216h && this.f19215g == AudioProcessor.f19197a;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.f19215g;
        this.f19215g = AudioProcessor.f19197a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        this.f19215g = AudioProcessor.f19197a;
        this.f19216h = false;
        this.f19210b = this.f19212d;
        this.f19211c = this.f19213e;
        j();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void g() {
        this.f19216h = true;
        k();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a h(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        this.f19212d = aVar;
        this.f19213e = i(aVar);
        return a() ? this.f19213e : AudioProcessor.a.f19199e;
    }

    protected abstract AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException;

    protected final ByteBuffer m(int i10) {
        if (this.f19214f.capacity() < i10) {
            this.f19214f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f19214f.clear();
        }
        ByteBuffer byteBuffer = this.f19214f;
        this.f19215g = byteBuffer;
        return byteBuffer;
    }

    protected void j() {
    }

    protected void k() {
    }

    protected void l() {
    }
}
