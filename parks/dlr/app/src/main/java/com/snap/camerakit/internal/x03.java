package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x03 {
    public final ArrayList a;
    public final int b;
    public final float c;
    public final String d;

    public x03(ArrayList arrayList, int i, float f, String str) {
        this.a = arrayList;
        this.b = i;
        this.c = f;
        this.d = str;
    }

    public static x03 a(t70 t70Var) throws z11 {
        float f;
        String str;
        try {
            t70Var.l(t70Var.b + 4);
            int iP = (t70Var.p() & 3) + 1;
            if (iP == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iP2 = t70Var.p() & 31;
            for (int i = 0; i < iP2; i++) {
                int iU = t70Var.u();
                int i2 = t70Var.b;
                t70Var.l(i2 + iU);
                byte[] bArr = t70Var.a;
                byte[] bArr2 = new byte[iU + 4];
                System.arraycopy(nm2.a, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i2, bArr2, 4, iU);
                arrayList.add(bArr2);
            }
            int iP3 = t70Var.p();
            for (int i3 = 0; i3 < iP3; i3++) {
                int iU2 = t70Var.u();
                int i4 = t70Var.b;
                t70Var.l(i4 + iU2);
                byte[] bArr3 = t70Var.a;
                byte[] bArr4 = new byte[iU2 + 4];
                System.arraycopy(nm2.a, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i4, bArr4, 4, iU2);
                arrayList.add(bArr4);
            }
            if (iP2 > 0) {
                as5 as5VarB = c26.b((byte[]) arrayList.get(0), iP, ((byte[]) arrayList.get(0)).length);
                f = as5VarB.d;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(as5VarB.a), Integer.valueOf(as5VarB.b), Integer.valueOf(as5VarB.c));
            } else {
                f = 1.0f;
                str = null;
            }
            return new x03(arrayList, iP, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new z11("Error parsing AVC config", e, true, 1);
        }
    }
}
