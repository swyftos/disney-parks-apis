package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class na4 implements Closeable {
    public final y56 a;
    public final t43 b;
    public final String c;
    public final OutputStream d;

    public na4(y56 y56Var, t43 t43Var, String str) {
        OutputStream vu2Var;
        FileOutputStream fileOutputStream;
        this.a = y56Var;
        this.b = t43Var;
        this.c = str;
        synchronized (t43Var.d) {
            try {
                ve3 ve3Var = t43Var.a;
                if (ve3Var.d != t43Var) {
                    throw new IllegalStateException();
                }
                if (!ve3Var.c) {
                    t43Var.b[0] = true;
                }
                File fileB = ve3Var.b(0);
                try {
                    fileOutputStream = new FileOutputStream(fileB);
                } catch (FileNotFoundException unused) {
                    t43Var.d.a.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileB);
                    } catch (FileNotFoundException unused2) {
                        vu2Var = wz3.p;
                    }
                }
                vu2Var = new vu2(t43Var, fileOutputStream);
            } catch (Throwable th) {
                throw th;
            }
        }
        vc0.i(vu2Var, "editor.newOutputStream(INDEX_SNAPSHOT_FIRST)");
        this.d = vu2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            t43 t43Var = this.b;
            if (t43Var.c) {
                wz3.b(t43Var.d, t43Var, false);
                t43Var.d.D(t43Var.a.a);
            } else {
                wz3.b(t43Var.d, t43Var, true);
            }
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
        return vd5.a(new StringBuilder("BlobStore.Writer(cacheKey="), this.c, ')');
    }
}
