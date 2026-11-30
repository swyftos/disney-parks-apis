package org.chromium.net.impl;

import android.net.http.UploadDataProvider;
import android.net.http.UploadDataSink;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class q extends UploadDataProvider {
    private final org.chromium.net.h0 a;

    public q(org.chromium.net.h0 h0Var) {
        Objects.requireNonNull(h0Var, "Invalid UploadDataProvider.");
        this.a = h0Var;
    }

    @Override // android.net.http.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // android.net.http.UploadDataProvider
    public long getLength() throws IOException {
        return this.a.a();
    }

    @Override // android.net.http.UploadDataProvider
    public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        this.a.b(new r(uploadDataSink), byteBuffer);
    }

    @Override // android.net.http.UploadDataProvider
    public void rewind(UploadDataSink uploadDataSink) throws IOException {
        this.a.f(new r(uploadDataSink));
    }
}
