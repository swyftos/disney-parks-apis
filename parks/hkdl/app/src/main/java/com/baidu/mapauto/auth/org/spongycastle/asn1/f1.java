package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f1 extends r {
    public final byte[] a;

    public f1(byte[] bArr) {
        this.a = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        pVar.a(this.a, 12);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        return u1.a(this.a.length) + 1 + this.a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return com.baidu.mapauto.auth.org.spongycastle.util.a.b(this.a);
    }

    public final String toString() {
        char c;
        byte[] bArr = this.a;
        int i = com.baidu.mapauto.auth.org.spongycastle.util.d.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i4 + 1;
            byte b = bArr[i3];
            if ((b & 240) == 240) {
                i4 += 2;
                i3 += 4;
            } else {
                if ((b & 224) == 224) {
                    i3 += 3;
                } else {
                    i3 = (b & 192) == 192 ? i3 + 2 : i3 + 1;
                }
                i4 = i5;
            }
        }
        char[] cArr = new char[i4];
        int i10 = 0;
        while (i2 < bArr.length) {
            byte b2 = bArr[i2];
            if ((b2 & 240) == 240) {
                int i11 = (((((b2 & 3) << 18) | ((bArr[i2 + 1] & 63) << 12)) | ((bArr[i2 + 2] & 63) << 6)) | (bArr[i2 + 3] & 63)) - 65536;
                char c2 = (char) ((i11 >> 10) | 55296);
                c = (char) ((i11 & 1023) | 56320);
                cArr[i10] = c2;
                i2 += 4;
                i10++;
            } else if ((b2 & 224) == 224) {
                c = (char) (((b2 & 15) << 12) | ((bArr[i2 + 1] & 63) << 6) | (bArr[i2 + 2] & 63));
                i2 += 3;
            } else if ((b2 & 208) == 208 || (b2 & 192) == 192) {
                int i12 = (b2 & 31) << 6;
                byte b3 = bArr[i2 + 1];
                c = (char) (i12 | (b3 & 63));
                i2 += 2;
            } else {
                c = (char) (b2 & 255);
                i2++;
            }
            cArr[i10] = c;
            i10++;
        }
        return new String(cArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (rVar instanceof f1) {
            return com.baidu.mapauto.auth.org.spongycastle.util.a.a(this.a, ((f1) rVar).a);
        }
        return false;
    }
}
