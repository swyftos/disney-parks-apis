package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class np4 implements Cloneable {
    public Object a;
    public ArrayList b = new ArrayList();

    public final int a() {
        if (this.a != null) {
            throw null;
        }
        int iA = 0;
        for (uj2 uj2Var : this.b) {
            iA += py4.a(uj2Var.a) + uj2Var.b.length;
        }
        return iA;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final np4 clone() {
        np4 np4Var = new np4();
        try {
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                np4Var.b = null;
            } else {
                np4Var.b.addAll(arrayList);
            }
            Object obj = this.a;
            if (obj != null) {
                if (obj instanceof dx2) {
                    np4Var.a = ((dx2) obj).clone();
                    return np4Var;
                }
                if (obj instanceof byte[]) {
                    np4Var.a = ((byte[]) obj).clone();
                    return np4Var;
                }
                int i = 0;
                if (obj instanceof byte[][]) {
                    byte[][] bArr = (byte[][]) obj;
                    byte[][] bArr2 = new byte[bArr.length][];
                    np4Var.a = bArr2;
                    while (i < bArr.length) {
                        bArr2[i] = (byte[]) bArr[i].clone();
                        i++;
                    }
                } else {
                    if (obj instanceof boolean[]) {
                        np4Var.a = ((boolean[]) obj).clone();
                        return np4Var;
                    }
                    if (obj instanceof int[]) {
                        np4Var.a = ((int[]) obj).clone();
                        return np4Var;
                    }
                    if (obj instanceof long[]) {
                        np4Var.a = ((long[]) obj).clone();
                        return np4Var;
                    }
                    if (obj instanceof float[]) {
                        np4Var.a = ((float[]) obj).clone();
                        return np4Var;
                    }
                    if (obj instanceof double[]) {
                        np4Var.a = ((double[]) obj).clone();
                        return np4Var;
                    }
                    if (obj instanceof dx2[]) {
                        dx2[] dx2VarArr = (dx2[]) obj;
                        dx2[] dx2VarArr2 = new dx2[dx2VarArr.length];
                        np4Var.a = dx2VarArr2;
                        while (i < dx2VarArr.length) {
                            dx2VarArr2[i] = dx2VarArr[i].clone();
                            i++;
                        }
                    }
                }
            }
            return np4Var;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        ArrayList arrayList;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof np4)) {
            return false;
        }
        np4 np4Var = (np4) obj;
        if (this.a != null && np4Var.a != null) {
            throw null;
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 != null && (arrayList = np4Var.b) != null) {
            return arrayList2.equals(arrayList);
        }
        try {
            int iA = a();
            byte[] bArr = new byte[iA];
            py4 py4Var = new py4(bArr, 0, iA);
            if (this.a != null) {
                throw null;
            }
            for (uj2 uj2Var : this.b) {
                py4Var.F(uj2Var.a);
                py4Var.m(uj2Var.b);
            }
            int iA2 = np4Var.a();
            byte[] bArr2 = new byte[iA2];
            py4 py4Var2 = new py4(bArr2, 0, iA2);
            if (np4Var.a != null) {
                throw null;
            }
            for (uj2 uj2Var2 : np4Var.b) {
                py4Var2.F(uj2Var2.a);
                py4Var2.m(uj2Var2.b);
            }
            return Arrays.equals(bArr, bArr2);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public final int hashCode() {
        try {
            int iA = a();
            byte[] bArr = new byte[iA];
            py4 py4Var = new py4(bArr, 0, iA);
            if (this.a != null) {
                throw null;
            }
            for (uj2 uj2Var : this.b) {
                py4Var.F(uj2Var.a);
                py4Var.m(uj2Var.b);
            }
            return n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER + Arrays.hashCode(bArr);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
