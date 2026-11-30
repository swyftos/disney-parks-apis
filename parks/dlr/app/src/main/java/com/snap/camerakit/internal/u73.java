package com.snap.camerakit.internal;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u73 implements gh {
    public final File a;
    public final gr b;
    public volatile boolean c;
    public final FileInputStream d;
    public final int e;

    public u73(File file, gr grVar) {
        vc0.j(file, "file");
        vc0.j(grVar, "originUri");
        this.a = file;
        this.b = grVar;
        this.d = new FileInputStream(file);
        this.e = 1;
    }

    @Override // com.snap.camerakit.internal.gh
    public final List a(String str) {
        return y7.a;
    }

    @Override // com.snap.camerakit.internal.gh
    public final InputStream b(String str) throws IOException {
        vc0.j(str, "uri");
        if (!this.c) {
            return new kw2(this.d);
        }
        throw new IOException(new IllegalStateException("openResource: resource to [" + this.b + "] has been disposed already"));
    }

    @Override // com.snap.camerakit.internal.gh
    public final g7 c(String str) {
        vc0.j(str, "uri");
        return new g7(this.a.length(), this.a.lastModified());
    }

    @Override // com.snap.camerakit.internal.gh
    public final boolean d(String str) {
        vc0.j(str, "uri");
        return h(str);
    }

    @Override // com.snap.camerakit.internal.gh
    public final u06 e(String str) {
        return u06.REGULAR;
    }

    @Override // com.snap.camerakit.internal.gh
    public final String f(String str) {
        String strA;
        vc0.j(str, "uri");
        gr grVar = this.b;
        i06 i06Var = grVar instanceof i06 ? (i06) grVar : null;
        if (i06Var != null && (strA = i06Var.a()) != null) {
            return strA;
        }
        throw new IllegalArgumentException("Unexpected empty Uri: " + grVar);
    }

    @Override // com.snap.camerakit.internal.gh
    public final AssetFileDescriptor g(String str) throws IOException {
        if (!this.c) {
            return new AssetFileDescriptor(ParcelFileDescriptor.open(this.a, 268435456), 0L, -1L);
        }
        throw new IOException(new IllegalStateException("openResourceFd: resource to [" + this.b + "] has been disposed already"));
    }

    @Override // com.snap.camerakit.internal.gh
    public final boolean h(String str) {
        String strA;
        vc0.j(str, "uri");
        if (!this.c) {
            gr grVar = this.b;
            i06 i06Var = grVar instanceof i06 ? (i06) grVar : null;
            if (i06Var == null || (strA = i06Var.a()) == null) {
                throw new IllegalArgumentException("Unexpected empty Uri: " + grVar);
            }
            if (rn.r(str, strA, false)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.gh
    public final int j() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileResourceOpener(file=");
        sb.append(this.a);
        sb.append(", originUri=");
        sb.append(this.b);
        sb.append(", disposed=");
        sb.append(this.c);
        sb.append(", inputStream=");
        sb.append(this.d);
        sb.append(", resourceCount=");
        return uh0.a(sb, this.e, ')');
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        boolean z = this.c;
        this.c = true;
        if (z) {
            return;
        }
        FileInputStream fileInputStream = this.d;
        Closeable closeable = ki1.a;
        vc0.j(fileInputStream, "<this>");
        try {
            fileInputStream.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            fu0.a.d("Closeables", e2, "Failure while closing " + fileInputStream, new Object[0]);
        }
    }
}
