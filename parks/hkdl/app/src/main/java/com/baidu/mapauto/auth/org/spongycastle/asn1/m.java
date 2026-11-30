package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m extends r {
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public final String a;
    public byte[] b;

    public static class a {
        public final int a;
        public final byte[] b;

        public a(byte[] bArr) {
            this.a = com.baidu.mapauto.auth.org.spongycastle.util.a.b(bArr);
            this.b = bArr;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return com.baidu.mapauto.auth.org.spongycastle.util.a.a(this.b, ((a) obj).b);
            }
            return false;
        }

        public final int hashCode() {
            return this.a;
        }
    }

    public m(byte[] bArr) {
        boolean z;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z2 = true;
        long j = 0;
        BigInteger bigIntegerShiftLeft = null;
        for (int i = 0; i != bArr.length; i++) {
            byte b = bArr[i];
            if (j <= 72057594037927808L) {
                z = z2;
                long j2 = j + ((long) (b & 127));
                if ((b & 128) == 0) {
                    if (z) {
                        if (j2 < 40) {
                            stringBuffer.append('0');
                        } else if (j2 < 80) {
                            stringBuffer.append('1');
                            j2 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j2 -= 80;
                        }
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                    z2 = z;
                }
            } else {
                z = z2;
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j) : bigIntegerShiftLeft).or(BigInteger.valueOf(b & 127));
                if ((b & 128) == 0) {
                    if (z) {
                        stringBuffer.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(bigIntegerOr);
                    j = 0;
                    bigIntegerShiftLeft = null;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                    z2 = z;
                }
            }
        }
        this.a = stringBuffer.toString();
        this.b = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i = iBitLength - 1;
        for (int i2 = i; i2 >= 0; i2--) {
            bArr[i2] = (byte) ((bigInteger.intValue() & 127) | BmTrackAnimation.TRACK_MOVE_FORWARD);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i] = (byte) (bArr[i] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        int length = i().length;
        return u1.a(length) + 1 + length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return this.a.hashCode();
    }

    public final synchronized byte[] i() {
        String strSubstring;
        int i;
        String strSubstring2;
        int i2;
        String strSubstring3;
        try {
            if (this.b == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                String str = this.a;
                int i3 = 46;
                int iIndexOf = str.indexOf(46, 0);
                if (iIndexOf == -1) {
                    strSubstring = str.substring(0);
                    i = -1;
                } else {
                    strSubstring = str.substring(0, iIndexOf);
                    i = iIndexOf + 1;
                }
                int i4 = Integer.parseInt(strSubstring) * 40;
                if (i == -1) {
                    i2 = i;
                    strSubstring2 = null;
                } else {
                    int iIndexOf2 = str.indexOf(46, i);
                    if (iIndexOf2 == -1) {
                        strSubstring2 = str.substring(i);
                        i2 = -1;
                    } else {
                        strSubstring2 = str.substring(i, iIndexOf2);
                        i2 = iIndexOf2 + 1;
                    }
                }
                if (strSubstring2.length() <= 18) {
                    long j = Long.parseLong(strSubstring2) + ((long) i4);
                    byte[] bArr = new byte[9];
                    bArr[8] = (byte) (((int) j) & 127);
                    int i5 = 8;
                    while (j >= 128) {
                        j >>= 7;
                        i5--;
                        bArr[i5] = (byte) ((((int) j) & 127) | BmTrackAnimation.TRACK_MOVE_FORWARD);
                    }
                    byteArrayOutputStream.write(bArr, i5, 9 - i5);
                } else {
                    a(byteArrayOutputStream, new BigInteger(strSubstring2).add(BigInteger.valueOf(i4)));
                }
                int i10 = i2;
                while (i10 != -1) {
                    if (i10 == -1) {
                        strSubstring3 = null;
                    } else {
                        int iIndexOf3 = str.indexOf(i3, i10);
                        if (iIndexOf3 == -1) {
                            strSubstring3 = str.substring(i10);
                            i10 = -1;
                        } else {
                            String strSubstring4 = str.substring(i10, iIndexOf3);
                            i10 = iIndexOf3 + 1;
                            strSubstring3 = strSubstring4;
                        }
                    }
                    if (strSubstring3.length() <= 18) {
                        long j2 = Long.parseLong(strSubstring3);
                        byte[] bArr2 = new byte[9];
                        bArr2[8] = (byte) (((int) j2) & 127);
                        int i11 = 8;
                        while (j2 >= 128) {
                            j2 >>= 7;
                            i11--;
                            bArr2[i11] = (byte) ((((int) j2) & 127) | BmTrackAnimation.TRACK_MOVE_FORWARD);
                        }
                        byteArrayOutputStream.write(bArr2, i11, 9 - i11);
                    } else {
                        a(byteArrayOutputStream, new BigInteger(strSubstring3));
                    }
                    i3 = 46;
                }
                this.b = byteArrayOutputStream.toByteArray();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.b;
    }

    public final String toString() {
        return this.a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (rVar == this) {
            return true;
        }
        if (rVar instanceof m) {
            return this.a.equals(((m) rVar).a);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        byte[] bArrI = i();
        pVar.a(6);
        pVar.b(bArrI.length);
        pVar.a.write(bArrI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static m a(d dVar) {
        if (dVar == 0 || (dVar instanceof m)) {
            return (m) dVar;
        }
        if (dVar.c() instanceof m) {
            return (m) dVar.c();
        }
        if (dVar instanceof byte[]) {
            try {
                return (m) r.a((byte[]) dVar);
            } catch (IOException e) {
                StringBuilder sbA = com.baidu.mapauto.auth.b.a("failed to construct object identifier from byte[]: ");
                sbA.append(e.getMessage());
                throw new IllegalArgumentException(sbA.toString());
            }
        }
        StringBuilder sbA2 = com.baidu.mapauto.auth.b.a("illegal object in getInstance: ");
        sbA2.append(dVar.getClass().getName());
        throw new IllegalArgumentException(sbA2.toString());
    }
}
