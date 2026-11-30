package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fd0 {
    public static void a(nc3 nc3Var, byte[] bArr) {
        long j;
        vc0.j(nc3Var, "cursor");
        vc0.j(bArr, "key");
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = nc3Var.e;
            int i2 = nc3Var.f;
            int i3 = nc3Var.g;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
            long j2 = nc3Var.d;
            ox3 ox3Var = nc3Var.a;
            vc0.d(ox3Var);
            if (j2 == ox3Var.b) {
                throw new IllegalStateException("no more bytes");
            }
            j = nc3Var.d;
        } while (nc3Var.c(j == -1 ? 0L : j + ((long) (nc3Var.g - nc3Var.f))) != -1);
    }
}
