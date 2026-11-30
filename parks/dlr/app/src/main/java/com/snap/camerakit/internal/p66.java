package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p66 extends fd {
    public p66(qm5 qm5Var, Character ch) {
        super(qm5Var, ch);
        if (qm5Var.b.length != 64) {
            throw new IllegalArgumentException();
        }
    }

    @Override // com.snap.camerakit.internal.fd
    public final int a(byte[] bArr, CharSequence charSequence) throws g3 {
        CharSequence charSequenceB = b(charSequence);
        qm5 qm5Var = this.a;
        if (!qm5Var.h[charSequenceB.length() % qm5Var.e]) {
            throw new g3("Invalid input length " + charSequenceB.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceB.length()) {
            int i3 = i + 2;
            int iA = (this.a.a(charSequenceB.charAt(i)) << 18) | (this.a.a(charSequenceB.charAt(i + 1)) << 12);
            int i4 = i2 + 1;
            bArr[i2] = (byte) (iA >>> 16);
            if (i3 < charSequenceB.length()) {
                int i5 = i + 3;
                int iA2 = iA | (this.a.a(charSequenceB.charAt(i3)) << 6);
                int i6 = i2 + 2;
                bArr[i4] = (byte) ((iA2 >>> 8) & 255);
                if (i5 < charSequenceB.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((iA2 | this.a.a(charSequenceB.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i2 = i4;
                i = i3;
            }
        }
        return i2;
    }

    @Override // com.snap.camerakit.internal.fd
    public final void d(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        gt0.d(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i2] & UByte.MAX_VALUE) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & UByte.MAX_VALUE);
            sb.append(this.a.b[i6 >>> 18]);
            sb.append(this.a.b[(i6 >>> 12) & 63]);
            sb.append(this.a.b[(i6 >>> 6) & 63]);
            sb.append(this.a.b[i6 & 63]);
        }
        if (i2 < i) {
            e(sb, bArr, i2, i - i2);
        }
    }
}
