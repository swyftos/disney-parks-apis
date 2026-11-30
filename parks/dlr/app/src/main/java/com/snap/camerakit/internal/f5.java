package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f5 {
    public final String[] a;

    public f5(vy5 vy5Var) {
        ArrayList arrayList = vy5Var.a;
        this.a = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int length = this.a.length / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String str2 = null;
            if (i2 >= 0) {
                String[] strArr = this.a;
                if (i2 >= strArr.length) {
                    str = null;
                } else {
                    str = strArr[i2];
                }
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(": ");
            int i3 = i2 + 1;
            if (i3 >= 0) {
                String[] strArr2 = this.a;
                if (i3 < strArr2.length) {
                    str2 = strArr2[i3];
                }
            }
            sb.append(str2);
            sb.append("\n");
        }
        return sb.toString();
    }
}
