package ue;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface a extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    byte[] read(long j);

    void write(byte[] bArr);
}
