package com.github.jknack.handlebars.internal;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class FastStringWriter extends Writer {
    private final StringBuilder buffer = new StringBuilder();

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
    }

    FastStringWriter() {
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        this.buffer.append(cArr);
    }

    @Override // java.io.Writer
    public void write(int i) throws IOException {
        this.buffer.append((char) i);
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        this.buffer.append(str);
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        this.buffer.append((CharSequence) str, i, i2 + i);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        int i3;
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return;
        }
        this.buffer.append(cArr, i, i2);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        StringBuilder sb = this.buffer;
        sb.delete(0, sb.length());
    }

    public String toString() {
        return this.buffer.toString();
    }
}
