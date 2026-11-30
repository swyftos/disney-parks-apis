package com.snap.camerakit.internal;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class cy3 implements Iterable, Serializable {
    public static final a33 b = new a33(bh5.b);
    public static final u82 c;
    public int a = 0;

    static {
        c = o36.a() ? new bd3() : new uo1();
    }

    public static int a(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(ax3.a("Beginning index: ", i, " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i + ", " + i2);
        }
        throw new IndexOutOfBoundsException("End index: " + i2 + " >= " + i3);
    }

    public abstract String d(Charset charset);

    public abstract void e(byte[] bArr, int i);

    public abstract byte f(int i);

    public abstract byte g(int i);

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        a33 a33Var = (a33) this;
        byte[] bArr = a33Var.d;
        int iH = a33Var.h();
        int i2 = size;
        for (int i3 = iH; i3 < iH + size; i3++) {
            i2 = (i2 * 31) + bArr[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public abstract int size();

    public final String toString() {
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = gh2.a(this);
        } else {
            StringBuilder sb = new StringBuilder();
            a33 a33Var = (a33) this;
            int iA = a(0, 47, a33Var.size());
            sb.append(gh2.a(iA == 0 ? b : new sy1(a33Var.d, a33Var.h(), iA)));
            sb.append("...");
            string = sb.toString();
        }
        return "<ByteString@" + hexString + " size=" + size + " contents=\"" + string + "\">";
    }
}
