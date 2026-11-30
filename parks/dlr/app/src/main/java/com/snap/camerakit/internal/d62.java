package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d62 extends vm1 {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public boolean n;

    @Override // com.snap.camerakit.internal.vm1
    public final long a(t70 t70Var) {
        int i;
        int i2;
        byte[] bArr = t70Var.a;
        byte b = bArr[0];
        int i3 = b & UByte.MAX_VALUE;
        int i4 = b & 3;
        if (i4 != 0) {
            i = 2;
            if (i4 != 1 && i4 != 2) {
                i = bArr[1] & 63;
            }
        } else {
            i = 1;
        }
        int i5 = i3 >> 3;
        int i6 = i5 & 3;
        if (i5 >= 16) {
            i2 = 2500 << i6;
        } else if (i5 >= 12) {
            i2 = 10000 << (i5 & 1);
        } else {
            i2 = i6 == 3 ? 60000 : 10000 << i6;
        }
        return (((long) this.i) * (((long) i) * ((long) i2))) / 1000000;
    }

    @Override // com.snap.camerakit.internal.vm1
    public final void c(boolean z) {
        super.c(z);
        if (z) {
            this.n = false;
        }
    }

    @Override // com.snap.camerakit.internal.vm1
    public final boolean d(t70 t70Var, long j, o21 o21Var) {
        if (this.n) {
            o21Var.a.getClass();
            boolean z = t70Var.a() == 1332770163;
            t70Var.l(0);
            return z;
        }
        byte[] bArrCopyOf = Arrays.copyOf(t70Var.a, t70Var.c);
        int i = bArrCopyOf[9] & UByte.MAX_VALUE;
        ArrayList arrayListA = xf2.a(bArrCopyOf);
        s54 s54Var = new s54();
        s54Var.k = "audio/opus";
        s54Var.x = i;
        s54Var.y = 48000;
        s54Var.m = arrayListA;
        o21Var.a = new th4(s54Var);
        this.n = true;
        return true;
    }
}
