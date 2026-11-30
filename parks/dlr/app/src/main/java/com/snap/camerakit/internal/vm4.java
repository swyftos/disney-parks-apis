package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vm4 implements Closeable {
    public final y56 a;
    public final pp3 b;
    public final String c;
    public final InputStream d;
    public final File e;

    public vm4(y56 y56Var, pp3 pp3Var, String str) {
        this.a = y56Var;
        this.b = pp3Var;
        this.c = str;
        InputStream inputStream = pp3Var.a[0];
        vc0.i(inputStream, "snapshot.getInputStream(INDEX_SNAPSHOT_FIRST)");
        this.d = inputStream;
        this.e = new File(((wz3) y56Var.a).a, str.concat(".0"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            this.b.close();
            y56 y56Var = this.a;
            String str = rq5.a;
            ((Closeable) y56Var.b).close();
            fu0.a.a("DiskLruCacheBlobStore", "Closed [" + this + ']', new Object[0]);
        } catch (Throwable th) {
            y56 y56Var2 = this.a;
            String str2 = rq5.a;
            ((Closeable) y56Var2.b).close();
            fu0.a.a("DiskLruCacheBlobStore", "Closed [" + this + ']', new Object[0]);
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlobStore.Reader(cacheKey=");
        sb.append(this.c);
        sb.append(", length=");
        return w95.a(sb, this.b.b[0], ')');
    }
}
