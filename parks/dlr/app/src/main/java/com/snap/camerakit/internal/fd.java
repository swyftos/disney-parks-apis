package com.snap.camerakit.internal;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class fd {
    public static final p66 c = new p66(new qm5("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray()), '=');
    public static final vw5 d;
    public final qm5 a;
    public final Character b;

    static {
        new p66(new qm5("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray()), '=');
        new fd(new qm5("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567".toCharArray()), '=');
        new fd(new qm5("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV".toCharArray()), '=');
        d = new vw5(new qm5("base16()", "0123456789ABCDEF".toCharArray()));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public fd(qm5 qm5Var, Character ch) {
        boolean z;
        qm5Var.getClass();
        this.a = qm5Var;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = qm5Var.g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        gt0.e(ch, "Padding character %s was already in alphabet", z);
        this.b = ch;
    }

    public int a(byte[] bArr, CharSequence charSequence) throws g3 {
        qm5 qm5Var;
        CharSequence charSequenceB = b(charSequence);
        qm5 qm5Var2 = this.a;
        if (!qm5Var2.h[charSequenceB.length() % qm5Var2.e]) {
            throw new g3("Invalid input length " + charSequenceB.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceB.length()) {
            long jA = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                qm5Var = this.a;
                if (i3 >= qm5Var.e) {
                    break;
                }
                jA <<= qm5Var.d;
                if (i + i3 < charSequenceB.length()) {
                    jA |= (long) this.a.a(charSequenceB.charAt(i4 + i));
                    i4++;
                }
                i3++;
            }
            int i5 = qm5Var.f;
            int i6 = (i5 * 8) - (i4 * qm5Var.d);
            int i7 = (i5 - 1) * 8;
            while (i7 >= i6) {
                bArr[i2] = (byte) ((jA >>> i7) & 255);
                i7 -= 8;
                i2++;
            }
            i += this.a.e;
        }
        return i2;
    }

    public final CharSequence b(CharSequence charSequence) {
        charSequence.getClass();
        Character ch = this.b;
        if (ch == null) {
            return charSequence;
        }
        char cCharValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final String c(byte[] bArr) {
        int length = bArr.length;
        gt0.d(0, length, bArr.length);
        qm5 qm5Var = this.a;
        StringBuilder sb = new StringBuilder(t02.a(length, qm5Var.f, RoundingMode.CEILING) * qm5Var.e);
        try {
            d(sb, bArr, length);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public void d(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        gt0.d(0, i, bArr.length);
        while (i2 < i) {
            e(sb, bArr, i2, Math.min(this.a.f, i - i2));
            i2 += this.a.f;
        }
    }

    public final void e(StringBuilder sb, byte[] bArr, int i, int i2) {
        gt0.d(i, i + i2, bArr.length);
        if (i2 > this.a.f) {
            throw new IllegalArgumentException();
        }
        int i3 = 0;
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | ((long) (bArr[i + i4] & UByte.MAX_VALUE))) << 8;
        }
        int i5 = ((i2 + 1) * 8) - this.a.d;
        while (i3 < i2 * 8) {
            qm5 qm5Var = this.a;
            sb.append(qm5Var.b[((int) (j >>> (i5 - i3))) & qm5Var.c]);
            i3 += this.a.d;
        }
        if (this.b != null) {
            while (i3 < this.a.f * 8) {
                sb.append(this.b.charValue());
                i3 += this.a.d;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fd) {
            fd fdVar = (fd) obj;
            if (this.a.equals(fdVar.a) && ur3.a(this.b, fdVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] f(String str) {
        try {
            CharSequence charSequenceB = b(str);
            int length = (int) (((((long) this.a.d) * ((long) charSequenceB.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int iA = a(bArr, charSequenceB);
            if (iA == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iA];
            System.arraycopy(bArr, 0, bArr2, 0, iA);
            return bArr2;
        } catch (g3 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b}) ^ Arrays.hashCode(this.a.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.a.a);
        if (8 % this.a.d != 0) {
            if (this.b == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.b);
                sb.append("')");
            }
        }
        return sb.toString();
    }
}
