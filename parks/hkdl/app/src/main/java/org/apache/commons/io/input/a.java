package org.apache.commons.io.input;

import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a extends f {
    @Deprecated
    public a(InputStream inputStream) {
        super(inputStream);
    }

    public static a a(InputStream inputStream) {
        return new a(inputStream);
    }

    @Override // org.apache.commons.io.input.f, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((FilterInputStream) this).in = b.a;
    }
}
