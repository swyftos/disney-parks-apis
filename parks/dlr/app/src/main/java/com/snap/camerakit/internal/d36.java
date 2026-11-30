package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class d36 {
    /* JADX WARN: Code duplicated, block: B:14:0x003a A[LOOP:0: B:3:0x0001->B:14:0x003a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:17:0x003c A[EDGE_INSN: B:17:0x003c->B:15:0x003c BREAK  A[LOOP:0: B:3:0x0001->B:14:0x003a], SYNTHETIC] */
    public static int a(fj5 fj5Var, byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i + i3;
            int i5 = i2 - i3;
            h23 h23Var = (h23) fj5Var;
            h23Var.e(i5);
            int i6 = h23Var.g;
            int i7 = h23Var.f;
            int i8 = i6 - i7;
            if (i8 == 0) {
                iMin = h23Var.d(h23Var.e, i7, i5, 0, true);
                if (iMin == -1) {
                    iMin = -1;
                } else {
                    h23Var.g += iMin;
                }
                if (iMin == -1) {
                    break;
                }
                i3 += iMin;
            } else {
                iMin = Math.min(i5, i8);
            }
            System.arraycopy(h23Var.e, h23Var.f, bArr, i4, iMin);
            h23Var.f += iMin;
            if (iMin == -1) {
                break;
                break;
            }
            i3 += iMin;
        }
        return i3;
    }

    public static void b(String str, boolean z) throws z11 {
        if (!z) {
            throw new z11(str, null, true, 1);
        }
    }
}
