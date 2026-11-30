package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class b extends InputStream {
    public static final b a;

    @Deprecated
    public static final b b;

    static {
        b bVar = new b();
        a = bVar;
        b = bVar;
    }

    @Override // java.io.InputStream
    public int read() {
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return -1;
    }
}
