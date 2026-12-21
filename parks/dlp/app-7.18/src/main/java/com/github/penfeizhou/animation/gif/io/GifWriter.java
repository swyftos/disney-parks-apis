package com.github.penfeizhou.animation.gif.io;

import com.github.penfeizhou.animation.io.Writer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class GifWriter implements Writer {
    protected IntBuffer intBuffer;

    @Override // com.github.penfeizhou.animation.io.Writer
    public void close() {
    }

    @Override // com.github.penfeizhou.animation.io.Writer
    public void putByte(byte b) {
    }

    @Override // com.github.penfeizhou.animation.io.Writer
    public void putBytes(byte[] bArr) {
    }

    @Override // com.github.penfeizhou.animation.io.Writer
    public byte[] toByteArray() {
        return null;
    }

    public GifWriter() {
        reset(10240);
    }

    @Override // com.github.penfeizhou.animation.io.Writer
    public int position() {
        return this.intBuffer.position();
    }

    @Override // com.github.penfeizhou.animation.io.Writer
    public void skip(int i) {
        this.intBuffer.position(i + position());
    }

    @Override // com.github.penfeizhou.animation.io.Writer
    public void reset(int i) {
        IntBuffer intBuffer = this.intBuffer;
        if (intBuffer == null || i > intBuffer.capacity()) {
            this.intBuffer = IntBuffer.allocate(i);
        }
        this.intBuffer.clear();
        this.intBuffer.limit(i);
        this.intBuffer.position(0);
    }

    public int[] asIntArray() {
        return this.intBuffer.array();
    }

    public IntBuffer asBuffer() {
        return this.intBuffer;
    }
}
