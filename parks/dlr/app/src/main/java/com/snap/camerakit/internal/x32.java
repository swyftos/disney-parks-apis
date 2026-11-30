package com.snap.camerakit.internal;

import android.net.Uri;
import com.looksery.sdk.io.ResourceResolver;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x32 extends rc5 {
    public final ResourceResolver e;
    public Uri f;
    public FileInputStream g;
    public long h;
    public boolean i;

    public x32(ResourceResolver resourceResolver) {
        super(false);
        this.e = resourceResolver;
    }

    @Override // com.snap.camerakit.internal.nq2
    public final int a(byte[] bArr, int i, int i2) {
        int i3;
        vc0.j(bArr, "buffer");
        if (i2 == 0) {
            return 0;
        }
        long j = this.h;
        if (j == 0) {
            return -1;
        }
        if (j == -1) {
            FileInputStream fileInputStream = this.g;
            i3 = fileInputStream != null ? fileInputStream.read(bArr, i, i2) : 0;
            d(i3);
            if (i3 != -1) {
                return i3;
            }
        } else {
            int iMin = (int) Math.min(j, i2);
            FileInputStream fileInputStream2 = this.g;
            i3 = fileInputStream2 != null ? fileInputStream2.read(bArr, i, iMin) : 0;
            d(i3);
            if (i3 != -1) {
                this.h -= (long) i3;
                return i3;
            }
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.dv3
    public final long b(fi4 fi4Var) throws IOException {
        vc0.j(fi4Var, "dataSpec");
        g();
        Uri uri = fi4Var.a;
        this.f = uri;
        vc0.i(uri, "dataSpec.uri.also {\n    …  this.uri = it\n        }");
        FileInputStream fileInputStreamCreateInputStream = this.e.openResourceFd(uri).createInputStream();
        this.g = fileInputStreamCreateInputStream;
        if (fileInputStreamCreateInputStream.skip(fi4Var.e) < fi4Var.e) {
            throw new EOFException();
        }
        long jAvailable = fi4Var.f;
        if (jAvailable == -1) {
            jAvailable = fileInputStreamCreateInputStream.available();
        }
        this.h = jAvailable;
        if (jAvailable == 2147483647L) {
            this.h = -1L;
        }
        this.i = true;
        e(fi4Var);
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.dv3
    public final void close() {
        try {
            FileInputStream fileInputStream = this.g;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        } finally {
            this.f = null;
            this.g = null;
            this.h = 0L;
            if (this.i) {
                f();
                this.i = false;
            }
        }
    }

    @Override // com.snap.camerakit.internal.dv3
    public final Uri a() {
        return this.f;
    }

    @Override // com.snap.camerakit.internal.dv3
    public final Map b() {
        return bi.a;
    }
}
