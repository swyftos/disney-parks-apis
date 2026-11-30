package com.snap.camerakit.internal;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h21 implements dv3 {
    public final dv3 a;
    public long b;
    public Uri c;

    public h21(dv3 dv3Var) {
        dv3Var.getClass();
        this.a = dv3Var;
        this.c = Uri.EMPTY;
    }

    @Override // com.snap.camerakit.internal.nq2
    public final int a(byte[] bArr, int i, int i2) {
        int iA = this.a.a(bArr, i, i2);
        if (iA != -1) {
            this.b += (long) iA;
        }
        return iA;
    }

    @Override // com.snap.camerakit.internal.dv3
    public final long b(fi4 fi4Var) {
        this.c = fi4Var.a;
        long jB = this.a.b(fi4Var);
        Uri uriA = this.a.a();
        uriA.getClass();
        this.c = uriA;
        this.a.b();
        return jB;
    }

    @Override // com.snap.camerakit.internal.dv3
    public final void c(il4 il4Var) {
        il4Var.getClass();
        this.a.c(il4Var);
    }

    @Override // com.snap.camerakit.internal.dv3
    public final void close() {
        this.a.close();
    }

    @Override // com.snap.camerakit.internal.dv3
    public final Uri a() {
        return this.a.a();
    }

    @Override // com.snap.camerakit.internal.dv3
    public final Map b() {
        return this.a.b();
    }
}
