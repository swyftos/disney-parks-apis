package androidx.media3.common.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class n implements l {
    private ByteBuffer buffer;
    protected l.a inputAudioFormat;
    private boolean inputEnded;
    protected l.a outputAudioFormat;
    private ByteBuffer outputBuffer;
    private l.a pendingInputAudioFormat;
    private l.a pendingOutputAudioFormat;

    public n() {
        ByteBuffer byteBuffer = l.f8807a;
        this.buffer = byteBuffer;
        this.outputBuffer = byteBuffer;
        l.a aVar = l.a.f8808e;
        this.pendingInputAudioFormat = aVar;
        this.pendingOutputAudioFormat = aVar;
        this.inputAudioFormat = aVar;
        this.outputAudioFormat = aVar;
    }

    @Override // androidx.media3.common.audio.l
    public final l.a configure(l.a aVar) throws l.c {
        this.pendingInputAudioFormat = aVar;
        this.pendingOutputAudioFormat = onConfigure(aVar);
        return isActive() ? this.pendingOutputAudioFormat : l.a.f8808e;
    }

    @Override // androidx.media3.common.audio.l
    @Deprecated
    public final void flush() {
        flush(l.b.f8813b);
    }

    @Override // androidx.media3.common.audio.l
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = l.f8807a;
        return byteBuffer;
    }

    protected final boolean hasPendingOutput() {
        return this.outputBuffer.hasRemaining();
    }

    @Override // androidx.media3.common.audio.l
    public boolean isActive() {
        return this.pendingOutputAudioFormat != l.a.f8808e;
    }

    @Override // androidx.media3.common.audio.l
    public boolean isEnded() {
        return this.inputEnded && this.outputBuffer == l.f8807a;
    }

    protected l.a onConfigure(l.a aVar) throws l.c {
        return l.a.f8808e;
    }

    @Deprecated
    protected void onFlush() {
    }

    protected void onQueueEndOfStream() {
    }

    protected void onReset() {
    }

    @Override // androidx.media3.common.audio.l
    public final void queueEndOfStream() {
        this.inputEnded = true;
        onQueueEndOfStream();
    }

    protected final ByteBuffer replaceOutputBuffer(int i6) {
        if (this.buffer.capacity() < i6) {
            this.buffer = ByteBuffer.allocateDirect(i6).order(ByteOrder.nativeOrder());
        } else {
            this.buffer.clear();
        }
        ByteBuffer byteBuffer = this.buffer;
        this.outputBuffer = byteBuffer;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.l
    public final void reset() {
        ByteBuffer byteBuffer = l.f8807a;
        this.outputBuffer = byteBuffer;
        this.inputEnded = false;
        this.buffer = byteBuffer;
        l.a aVar = l.a.f8808e;
        this.pendingInputAudioFormat = aVar;
        this.pendingOutputAudioFormat = aVar;
        this.inputAudioFormat = aVar;
        this.outputAudioFormat = aVar;
        onReset();
    }

    @Override // androidx.media3.common.audio.l
    public final void flush(l.b bVar) {
        this.outputBuffer = l.f8807a;
        this.inputEnded = false;
        this.inputAudioFormat = this.pendingInputAudioFormat;
        this.outputAudioFormat = this.pendingOutputAudioFormat;
        onFlush(bVar);
    }

    protected void onFlush(l.b bVar) {
        onFlush();
    }
}
