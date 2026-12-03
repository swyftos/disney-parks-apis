package Gb;

import android.annotation.TargetApi;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.util.Arrays;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Identifier.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class c implements Comparable<c>, Serializable {
    private static final Pattern b = Pattern.compile("^0x[0-9A-Fa-f]*$");
    private static final Pattern c = Pattern.compile("^[0-9A-Fa-f]*$");
    private static final Pattern d = Pattern.compile("^0|[1-9][0-9]*$");
    private static final Pattern e = Pattern.compile("^[0-9A-Fa-f]{8}-?[0-9A-Fa-f]{4}-?[0-9A-Fa-f]{4}-?[0-9A-Fa-f]{4}-?[0-9A-Fa-f]{12}$");
    private static final char[] f = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private final byte[] a;

    protected c(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("Identifiers cannot be constructed from null pointers but \"value\" is null.");
        }
        this.a = bArr;
    }

    @TargetApi(9)
    public static c b(byte[] bArr, int i, int i2, boolean z) {
        if (bArr == null) {
            throw new NullPointerException("Identifiers cannot be constructed from null pointers but \"bytes\" is null.");
        }
        if (i < 0 || i > bArr.length) {
            throw new ArrayIndexOutOfBoundsException("start < 0 || start > bytes.length");
        }
        if (i2 > bArr.length) {
            throw new ArrayIndexOutOfBoundsException("end > bytes.length");
        }
        if (i > i2) {
            throw new IllegalArgumentException("start > end");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        if (z) {
            m(bArrCopyOfRange);
        }
        return new c(bArrCopyOfRange);
    }

    public static c g(int i) {
        if (i < 0 || i > 65535) {
            throw new IllegalArgumentException("Identifiers can only be constructed from integers between 0 and 65535 (inclusive).");
        }
        return new c(new byte[]{(byte) (i >> 8), (byte) i});
    }

    public static c i(long j, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Identifier length must be > 0.");
        }
        byte[] bArr = new byte[i];
        for (int i2 = i - 1; i2 >= 0; i2--) {
            bArr[i2] = (byte) (255 & j);
            j >>= 8;
        }
        return new c(bArr);
    }

    public static c j(String str) {
        return k(str, -1);
    }

    public static c k(String str, int i) {
        if (str == null) {
            throw new NullPointerException("Identifiers cannot be constructed from null pointers but \"stringValue\" is null.");
        }
        if (b.matcher(str).matches()) {
            return l(str.substring(2), i);
        }
        if (e.matcher(str).matches()) {
            return l(str.replace("-", ""), i);
        }
        if (!d.matcher(str).matches()) {
            if (c.matcher(str).matches()) {
                return l(str, i);
            }
            throw new IllegalArgumentException("Unable to parse Identifier.");
        }
        try {
            int iIntValue = Integer.valueOf(str).intValue();
            return (i <= 0 || i == 2) ? g(iIntValue) : i(iIntValue, i);
        } catch (Throwable th) {
            throw new IllegalArgumentException("Unable to parse Identifier in decimal format.", th);
        }
    }

    private static c l(String str, int i) {
        String strSubstring = (str.length() % 2 == 0 ? "" : "0") + str.toUpperCase();
        if (i > 0 && i < strSubstring.length() / 2) {
            strSubstring = strSubstring.substring(strSubstring.length() - (i * 2));
        }
        if (i > 0 && i > strSubstring.length() / 2) {
            int length = (i * 2) - strSubstring.length();
            StringBuilder sb2 = new StringBuilder();
            while (sb2.length() < length) {
                sb2.append("0");
            }
            strSubstring = sb2.toString() + strSubstring;
        }
        int length2 = strSubstring.length() / 2;
        byte[] bArr = new byte[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (Integer.parseInt(strSubstring.substring(i3, i3 + 2), 16) & 255);
        }
        return new c(bArr);
    }

    private static void m(byte[] bArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            int length = (bArr.length - i) - 1;
            byte b2 = bArr[i];
            bArr[i] = bArr[length];
            bArr[length] = b2;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        byte[] bArr = this.a;
        int length = bArr.length;
        byte[] bArr2 = cVar.a;
        if (length != bArr2.length) {
            return bArr.length < bArr2.length ? -1 : 1;
        }
        int i = 0;
        while (true) {
            byte[] bArr3 = this.a;
            if (i >= bArr3.length) {
                return 0;
            }
            byte b2 = bArr3[i];
            byte b3 = cVar.a[i];
            if (b2 != b3) {
                return b2 < b3 ? -1 : 1;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return Arrays.equals(this.a, ((c) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public byte[] n() {
        return (byte[]) this.a.clone();
    }

    public String o() {
        int length = this.a.length;
        char[] cArr = new char[(length * 2) + 2];
        cArr[0] = '0';
        cArr[1] = 'x';
        int i = 2;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f;
            byte b2 = this.a[i2];
            cArr[i] = cArr2[(b2 & 240) >>> 4];
            i += 2;
            cArr[i3] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public int p() {
        if (this.a.length > 2) {
            throw new UnsupportedOperationException("Only supported for Identifiers with max byte length of 2");
        }
        int i = 0;
        int length = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return length;
            }
            length |= (bArr[i] & 255) << (((bArr.length - i) - 1) * 8);
            i++;
        }
    }

    public UUID q() {
        byte[] bArr = this.a;
        if (bArr.length != 16) {
            throw new UnsupportedOperationException("Only Identifiers backed by a byte array with length of exactly 16 can be UUIDs.");
        }
        LongBuffer longBufferAsLongBuffer = ByteBuffer.wrap(bArr).asLongBuffer();
        return new UUID(longBufferAsLongBuffer.get(), longBufferAsLongBuffer.get());
    }

    public String toString() {
        byte[] bArr = this.a;
        if (bArr.length == 2) {
            return Integer.toString(p());
        }
        return bArr.length == 16 ? q().toString() : o();
    }
}
