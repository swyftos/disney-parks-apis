package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήήξήξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0366 {

    /* JADX INFO: renamed from: ѣ0463ѣ04630463ѣ0463, reason: contains not printable characters */
    public byte[] f11210463046304630463;

    public C0366(byte[] bArr, short s, byte b) throws C0396, SecurityException, ArrayIndexOutOfBoundsException, NullPointerException {
        if (b < 5 || b > 16) {
            C0396.m1434040F040F((short) 1);
        }
        byte[] bArr2 = new byte[b];
        this.f11210463046304630463 = bArr2;
        C0372.m1356040F040F040F(bArr, s, bArr2, (short) 0, b);
    }

    public final boolean equals(Object obj) throws SecurityException {
        if (obj != null && (obj instanceof C0366)) {
            byte[] bArr = ((C0366) obj).f11210463046304630463;
            int length = bArr.length;
            byte[] bArr2 = this.f11210463046304630463;
            if (length == bArr2.length && C0372.m1354040F040F040F(bArr, (short) 0, bArr2, (short) 0, (short) bArr2.length) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ѝ040D040D040DЍЍЍ, reason: contains not printable characters */
    public final byte m1336040D040D040D(byte[] bArr, short s) throws SecurityException, ArrayIndexOutOfBoundsException, NullPointerException {
        byte[] bArr2 = this.f11210463046304630463;
        C0372.m1356040F040F040F(bArr2, (short) 0, bArr, s, (short) bArr2.length);
        return (byte) this.f11210463046304630463.length;
    }

    /* JADX INFO: renamed from: Ѝ040DЍ040DЍЍЍ, reason: contains not printable characters */
    public final boolean m1337040D040D(C0366 c0366) throws SecurityException {
        return c0366 != null && C0372.m1354040F040F040F(this.f11210463046304630463, (short) 0, c0366.f11210463046304630463, (short) 0, (short) 5) == 0;
    }

    /* JADX INFO: renamed from: Ѝ040DЍЍ040DЍЍ, reason: contains not printable characters */
    public final boolean m1338040D040D(byte[] bArr, short s, byte b) throws SecurityException, ArrayIndexOutOfBoundsException {
        byte[] bArr2 = this.f11210463046304630463;
        return b <= bArr2.length && C0372.m1354040F040F040F(bArr, s, bArr2, (short) 0, (short) b) == 0;
    }

    /* JADX INFO: renamed from: ЍЍ040D040DЍЍЍ, reason: contains not printable characters */
    public final boolean m1339040D040D(byte[] bArr, short s, byte b) throws SecurityException, ArrayIndexOutOfBoundsException {
        byte[] bArr2 = this.f11210463046304630463;
        return b == bArr2.length && C0372.m1354040F040F040F(bArr, s, bArr2, (short) 0, (short) b) == 0;
    }

    /* JADX INFO: renamed from: ЍЍЍЍ040DЍЍ, reason: contains not printable characters */
    public final byte m1340040D(short s, byte[] bArr, short s2, byte b) throws SecurityException, ArrayIndexOutOfBoundsException, NullPointerException {
        short length = b;
        if (b == 0) {
            length = (short) (this.f11210463046304630463.length - s);
        }
        C0372.m1356040F040F040F(this.f11210463046304630463, s, bArr, s2, length);
        return (byte) length;
    }
}
