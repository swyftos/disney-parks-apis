package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vw5 extends fd {
    public final char[] e;

    public vw5(qm5 qm5Var) {
        super(qm5Var, null);
        this.e = new char[512];
        if (qm5Var.b.length != 16) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < 256; i++) {
            char[] cArr = this.e;
            char[] cArr2 = qm5Var.b;
            cArr[i] = cArr2[i >>> 4];
            cArr[i | n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER] = cArr2[i & 15];
        }
    }

    @Override // com.snap.camerakit.internal.fd
    public final int a(byte[] bArr, CharSequence charSequence) throws g3 {
        if (charSequence.length() % 2 == 1) {
            throw new g3("Invalid input length " + charSequence.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            bArr[i2] = (byte) ((this.a.a(charSequence.charAt(i)) << 4) | this.a.a(charSequence.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // com.snap.camerakit.internal.fd
    public final void d(StringBuilder sb, byte[] bArr, int i) {
        gt0.d(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & UByte.MAX_VALUE;
            sb.append(this.e[i3]);
            sb.append(this.e[i3 | n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER]);
        }
    }
}
