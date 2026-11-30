package dc0;

import cc0.m;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a {
    private final byte[] a;

    private a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.a = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
    }

    public static a a(byte[] bArr) {
        if (bArr != null) {
            return b(bArr, 0, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public static a b(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("data must be non-null");
        }
        if (i + i2 > bArr.length) {
            i2 = bArr.length - i;
        }
        return new a(bArr, i, i2);
    }

    public int c() {
        return this.a.length;
    }

    public byte[] d() {
        byte[] bArr = this.a;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return Arrays.equals(((a) obj).a, this.a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public String toString() {
        return "Bytes(" + m.b(this.a) + ")";
    }
}
