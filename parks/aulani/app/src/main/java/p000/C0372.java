package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήξήήήξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0372 {
    /* JADX INFO: renamed from: Џ040F040F040FЏ040FЏ, reason: contains not printable characters */
    public static final short m1352040F040F040F040F(byte[] bArr, short s, byte[] bArr2, short s2, short s3) throws ArrayIndexOutOfBoundsException, NullPointerException {
        byte[] bArr3 = new byte[s3];
        int i = s + s3;
        int i2 = 0;
        for (int i3 = s; i3 < i; i3++) {
            bArr3[i2] = bArr[i3];
            i2++;
        }
        int i4 = s2;
        int i5 = 0;
        while (i5 < s3) {
            bArr2[i4] = bArr3[i5];
            bArr3[i5] = 0;
            i5++;
            i4++;
        }
        return (short) (s2 + s3);
    }

    /* JADX INFO: renamed from: Џ040F040FЏ040F040FЏ, reason: contains not printable characters */
    public static final short m1353040F040F040F040F(byte[] bArr, short s, short s2) throws C0364, ArrayIndexOutOfBoundsException, NullPointerException {
        bArr[s] = (byte) (s2 >> 8);
        bArr[s + 1] = (byte) s2;
        return (short) (s + 2);
    }

    /* JADX INFO: renamed from: Џ040FЏ040FЏ040FЏ, reason: contains not printable characters */
    public static final byte m1354040F040F040F(byte[] bArr, short s, byte[] bArr2, short s2, short s3) throws ArrayIndexOutOfBoundsException, NullPointerException {
        if (s3 < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (s3 != 0) {
            byte b = bArr[(s + s3) - 1];
            byte b2 = bArr2[(s2 + s3) - 1];
        }
        for (short s4 = 0; s4 < s3; s4 = (short) (s4 + 1)) {
            byte b3 = bArr[s + s4];
            byte b4 = bArr2[s2 + s4];
            if (b3 != b4) {
                return (byte) (b3 < b4 ? -1 : 1);
            }
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: Џ040FЏЏ040F040FЏ, reason: contains not printable characters */
    public static final short m1355040F040F040F(byte[] bArr, short s) throws ArrayIndexOutOfBoundsException, NullPointerException {
        return (short) ((bArr[s] << 8) + (bArr[s + 1] & 255));
    }

    /* JADX INFO: renamed from: ЏЏ040F040FЏ040FЏ, reason: contains not printable characters */
    public static final short m1356040F040F040F(byte[] bArr, short s, byte[] bArr2, short s2, short s3) throws C0364, ArrayIndexOutOfBoundsException, NullPointerException {
        return m1352040F040F040F040F(bArr, s, bArr2, s2, s3);
    }

    /* JADX INFO: renamed from: ЏЏ040FЏ040F040FЏ, reason: contains not printable characters */
    public static final short m1357040F040F040F(byte b, byte b2) {
        return (short) ((b << 8) + (b2 & 255));
    }

    /* JADX INFO: renamed from: ЏЏЏЏ040F040FЏ, reason: contains not printable characters */
    public static final short m1358040F040F(byte[] bArr, short s, short s2, byte b) throws ArrayIndexOutOfBoundsException, NullPointerException {
        if (s2 < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        while (s2 > 0) {
            bArr[s] = b;
            s2 = (short) (s2 - 1);
            s = (short) (s + 1);
        }
        return (short) (s + s2);
    }
}
