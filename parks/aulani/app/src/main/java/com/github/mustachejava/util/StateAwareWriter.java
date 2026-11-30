package com.github.mustachejava.util;

import com.github.mustachejava.util.State;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class StateAwareWriter<T extends State> extends Writer {
    private T state;
    private Writer writer;

    public StateAwareWriter(Writer writer, T t) {
        this.writer = writer;
        this.state = t;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        this.state.nextState(cArr, i, i2);
        this.writer.write(cArr, i, i2);
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.writer.flush();
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
        this.writer.close();
    }
}
