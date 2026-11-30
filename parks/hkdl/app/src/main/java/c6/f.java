package c6;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface f {

    public interface a {
        f a();
    }

    void close() throws IOException;

    void open(k kVar) throws IOException;

    void write(byte[] bArr, int i6, int i7) throws IOException;
}
