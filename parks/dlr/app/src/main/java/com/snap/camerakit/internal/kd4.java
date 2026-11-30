package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.util.Arrays;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kd4 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public kd4 f;
    public kd4 g;

    public kd4() {
        this.a = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
        this.e = true;
        this.d = false;
    }

    public final kd4 a() {
        kd4 kd4Var = this.f;
        if (kd4Var == this) {
            kd4Var = null;
        }
        kd4 kd4Var2 = this.g;
        vc0.d(kd4Var2);
        kd4Var2.f = this.f;
        kd4 kd4Var3 = this.f;
        vc0.d(kd4Var3);
        kd4Var3.g = this.g;
        this.f = null;
        this.g = null;
        return kd4Var;
    }

    public final kd4 b(kd4 kd4Var) {
        vc0.j(kd4Var, "segment");
        kd4Var.g = this;
        kd4Var.f = this.f;
        kd4 kd4Var2 = this.f;
        vc0.d(kd4Var2);
        kd4Var2.g = kd4Var;
        this.f = kd4Var;
        return kd4Var;
    }

    public final void c(kd4 kd4Var, int i) {
        vc0.j(kd4Var, "sink");
        if (!kd4Var.e) {
            throw new IllegalStateException("only owner can write");
        }
        int i2 = kd4Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (kd4Var.d) {
                throw new IllegalArgumentException();
            }
            int i4 = kd4Var.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = kd4Var.a;
            az2.b(bArr, bArr, i4, i2, 2);
            kd4Var.c -= kd4Var.b;
            kd4Var.b = 0;
        }
        byte[] bArr2 = this.a;
        byte[] bArr3 = kd4Var.a;
        int i5 = kd4Var.c;
        int i6 = this.b;
        vc0.j(bArr2, "<this>");
        vc0.j(bArr3, "destination");
        System.arraycopy(bArr2, i6, bArr3, i5, (i6 + i) - i6);
        kd4Var.c += i;
        this.b += i;
    }

    public final kd4 d() {
        byte[] bArr = this.a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        vc0.i(bArrCopyOf, "copyOf(this, size)");
        return new kd4(bArrCopyOf, this.b, this.c, false, true);
    }

    public kd4(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }
}
