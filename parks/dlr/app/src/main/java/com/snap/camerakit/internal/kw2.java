package com.snap.camerakit.internal;

import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kw2 extends FilterInputStream {
    public final FileInputStream a;
    public long b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw2(FileInputStream fileInputStream) {
        super(fileInputStream);
        vc0.j(fileInputStream, "fileInputStream");
        this.a = fileInputStream;
        this.b = -1L;
        mark(fileInputStream.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        reset();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        long jPosition;
        try {
            jPosition = this.a.getChannel().position();
        } catch (IOException unused) {
            jPosition = -1;
        }
        this.b = jPosition;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        if (this.b == -1) {
            throw new IOException("not marked");
        }
        this.a.getChannel().position(this.b);
    }
}
