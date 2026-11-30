package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class nm2 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final String[] b = {Utils.Str.EMPTY_STRING, "A", "B", "C"};

    public static String a(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        Object[] objArr = {b[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i4)};
        int i5 = up3.a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i6 = 0; i6 < length; i6++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i6])));
        }
        return sb.toString();
    }
}
