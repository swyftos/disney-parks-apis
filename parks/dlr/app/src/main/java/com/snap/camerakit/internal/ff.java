package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ff implements Iterable, y12 {
    public final String[] a;

    public ff(String[] strArr) {
        this.a = strArr;
    }

    public final qo5 a() {
        qo5 qo5Var = new qo5();
        ArrayList arrayList = qo5Var.a;
        String[] strArr = this.a;
        vc0.j(arrayList, "<this>");
        vc0.j(strArr, "elements");
        List listAsList = Arrays.asList(strArr);
        vc0.i(listAsList, "asList(this)");
        arrayList.addAll(listAsList);
        return qo5Var;
    }

    public final String d(String str) {
        vc0.j(str, "name");
        String[] strArr = this.a;
        int length = strArr.length - 2;
        int iB = th2.b(length, 0, -2);
        if (iB > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == iB) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String e(int i) {
        return this.a[(i * 2) + 1];
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ff) && Arrays.equals(this.a, ((ff) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int length = this.a.length / 2;
        y56[] y56VarArr = new y56[length];
        for (int i = 0; i < length; i++) {
            y56VarArr[i] = new y56(this.a[i * 2], e(i));
        }
        return new mq0(y56VarArr);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int length = this.a.length / 2;
        for (int i = 0; i < length; i++) {
            String str = this.a[i * 2];
            String strE = e(i);
            sb.append(str);
            sb.append(": ");
            if (bf3.s(str)) {
                strE = "██";
            }
            sb.append(strE);
            sb.append("\n");
        }
        String string = sb.toString();
        vc0.i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
