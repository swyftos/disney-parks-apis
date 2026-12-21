package Gb;

import android.annotation.TargetApi;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.util.Arrays;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Identifier.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class c implements Comparable<c>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f2384b = Pattern.compile("^0x[0-9A-Fa-f]*$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f2385c = Pattern.compile("^[0-9A-Fa-f]*$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f2386d = Pattern.compile("^0|[1-9][0-9]*$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f2387e = Pattern.compile("^[0-9A-Fa-f]{8}-?[0-9A-Fa-f]{4}-?[0-9A-Fa-f]{4}-?[0-9A-Fa-f]{4}-?[0-9A-Fa-f]{12}$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char[] f2388f = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f2389a;

    protected c(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("Identifiers cannot be constructed from null pointers but \"value\" is null.");
        }
        this.f2389a = bArr;
    }

    @TargetApi(9)
    public static c b(byte[] bArr, int i10, int i11, boolean z10) {
        if (bArr == null) {
            throw new NullPointerException("Identifiers cannot be constructed from null pointers but \"bytes\" is null.");
        }
        if (i10 < 0 || i10 > bArr.length) {
            throw new ArrayIndexOutOfBoundsException("start < 0 || start > bytes.length");
        }
        if (i11 > bArr.length) {
            throw new ArrayIndexOutOfBoundsException("end > bytes.length");
        }
        if (i10 > i11) {
            throw new IllegalArgumentException("start > end");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        if (z10) {
            m(bArrCopyOfRange);
        }
        return new c(bArrCopyOfRange);
    }

    public static c g(int i10) {
        if (i10 < 0 || i10 > 65535) {
            throw new IllegalArgumentException("Identifiers can only be constructed from integers between 0 and 65535 (inclusive).");
        }
        return new c(new byte[]{(byte) (i10 >> 8), (byte) i10});
    }

    public static c i(long j10, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Identifier length must be > 0.");
        }
        byte[] bArr = new byte[i10];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            bArr[i11] = (byte) (255 & j10);
            j10 >>= 8;
        }
        return new c(bArr);
    }

    public static c j(String str) {
        return k(str, -1);
    }

    public static c k(String str, int i10) {
        if (str == null) {
            throw new NullPointerException("Identifiers cannot be constructed from null pointers but \"stringValue\" is null.");
        }
        if (f2384b.matcher(str).matches()) {
            return l(str.substring(2), i10);
        }
        if (f2387e.matcher(str).matches()) {
            return l(str.replace("-", ""), i10);
        }
        if (!f2386d.matcher(str).matches()) {
            if (f2385c.matcher(str).matches()) {
                return l(str, i10);
            }
            throw new IllegalArgumentException("Unable to parse Identifier.");
        }
        try {
            int iIntValue = Integer.valueOf(str).intValue();
            return (i10 <= 0 || i10 == 2) ? g(iIntValue) : i(iIntValue, i10);
        } catch (Throwable th) {
            throw new IllegalArgumentException("Unable to parse Identifier in decimal format.", th);
        }
    }

    private static c l(String str, int i10) {
        String strSubstring = (str.length() % 2 == 0 ? "" : "0") + str.toUpperCase();
        if (i10 > 0 && i10 < strSubstring.length() / 2) {
            strSubstring = strSubstring.substring(strSubstring.length() - (i10 * 2));
        }
        if (i10 > 0 && i10 > strSubstring.length() / 2) {
            int length = (i10 * 2) - strSubstring.length();
            StringBuilder sb2 = new StringBuilder();
            while (sb2.length() < length) {
                sb2.append("0");
            }
            strSubstring = sb2.toString() + strSubstring;
        }
        int length2 = strSubstring.length() / 2;
        byte[] bArr = new byte[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = (byte) (Integer.parseInt(strSubstring.substring(i12, i12 + 2), 16) & 255);
        }
        return new c(bArr);
    }

    private static void m(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            int length = (bArr.length - i10) - 1;
            byte b10 = bArr[i10];
            bArr[i10] = bArr[length];
            bArr[length] = b10;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        byte[] bArr = this.f2389a;
        int length = bArr.length;
        byte[] bArr2 = cVar.f2389a;
        if (length != bArr2.length) {
            return bArr.length < bArr2.length ? -1 : 1;
        }
        int i10 = 0;
        while (true) {
            byte[] bArr3 = this.f2389a;
            if (i10 >= bArr3.length) {
                return 0;
            }
            byte b10 = bArr3[i10];
            byte b11 = cVar.f2389a[i10];
            if (b10 != b11) {
                return b10 < b11 ? -1 : 1;
            }
            i10++;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return Arrays.equals(this.f2389a, ((c) obj).f2389a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f2389a);
    }

    public byte[] n() {
        return (byte[]) this.f2389a.clone();
    }

    public String o() {
        int length = this.f2389a.length;
        char[] cArr = new char[(length * 2) + 2];
        cArr[0] = '0';
        cArr[1] = 'x';
        int i10 = 2;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i10 + 1;
            char[] cArr2 = f2388f;
            byte b10 = this.f2389a[i11];
            cArr[i10] = cArr2[(b10 & 240) >>> 4];
            i10 += 2;
            cArr[i12] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    public int p() {
        if (this.f2389a.length > 2) {
            throw new UnsupportedOperationException("Only supported for Identifiers with max byte length of 2");
        }
        int i10 = 0;
        int length = 0;
        while (true) {
            byte[] bArr = this.f2389a;
            if (i10 >= bArr.length) {
                return length;
            }
            length |= (bArr[i10] & 255) << (((bArr.length - i10) - 1) * 8);
            i10++;
        }
    }

    public UUID q() {
        byte[] bArr = this.f2389a;
        if (bArr.length != 16) {
            throw new UnsupportedOperationException("Only Identifiers backed by a byte array with length of exactly 16 can be UUIDs.");
        }
        LongBuffer longBufferAsLongBuffer = ByteBuffer.wrap(bArr).asLongBuffer();
        return new UUID(longBufferAsLongBuffer.get(), longBufferAsLongBuffer.get());
    }

    public String toString() {
        byte[] bArr = this.f2389a;
        if (bArr.length == 2) {
            return Integer.toString(p());
        }
        return bArr.length == 16 ? q().toString() : o();
    }
}
