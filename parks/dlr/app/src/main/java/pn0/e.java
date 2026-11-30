package pn0;

import android.annotation.TargetApi;
import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.util.Arrays;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class e implements Comparable<e>, Serializable {
    private static final Pattern b = Pattern.compile("^0x[0-9A-Fa-f]*$");
    private static final Pattern c = Pattern.compile("^[0-9A-Fa-f]*$");
    private static final Pattern d = Pattern.compile("^0|[1-9][0-9]*$");
    private static final Pattern e = Pattern.compile("^[0-9A-Fa-f]{8}-?[0-9A-Fa-f]{4}-?[0-9A-Fa-f]{4}-?[0-9A-Fa-f]{4}-?[0-9A-Fa-f]{12}$");
    private static final char[] f = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private final byte[] a;

    protected e(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("Identifiers cannot be constructed from null pointers but \"value\" is null.");
        }
        this.a = bArr;
    }

    @TargetApi(9)
    public static e c(byte[] bArr, int i, int i2, boolean z) {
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
            k(bArrCopyOfRange);
        }
        return new e(bArrCopyOfRange);
    }

    public static e d(int i) {
        if (i < 0 || i > 65535) {
            throw new IllegalArgumentException("Identifiers can only be constructed from integers between 0 and 65535 (inclusive).");
        }
        return new e(new byte[]{(byte) (i >> 8), (byte) i});
    }

    public static e e(long j, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Identifier length must be > 0.");
        }
        byte[] bArr = new byte[i];
        for (int i2 = i - 1; i2 >= 0; i2--) {
            bArr[i2] = (byte) (255 & j);
            j >>= 8;
        }
        return new e(bArr);
    }

    public static e f(UUID uuid) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        return new e(byteBufferAllocate.array());
    }

    public static e h(String str) {
        return i(str, -1);
    }

    public static e i(String str, int i) {
        if (str == null) {
            throw new NullPointerException("Identifiers cannot be constructed from null pointers but \"stringValue\" is null.");
        }
        if (b.matcher(str).matches()) {
            return j(str.substring(2), i);
        }
        if (e.matcher(str).matches()) {
            return j(str.replace("-", ""), i);
        }
        if (!d.matcher(str).matches()) {
            if (c.matcher(str).matches()) {
                return j(str, i);
            }
            throw new IllegalArgumentException("Unable to parse Identifier.");
        }
        try {
            int iIntValue = Integer.valueOf(str).intValue();
            return (i <= 0 || i == 2) ? d(iIntValue) : e(iIntValue, i);
        } catch (Throwable th) {
            throw new IllegalArgumentException("Unable to parse Identifier in decimal format.", th);
        }
    }

    private static e j(String str, int i) {
        String strSubstring = (str.length() % 2 == 0 ? "" : Constants.EMAIL_COMMUNICATION_PREFERENCE) + str.toUpperCase();
        if (i > 0 && i < strSubstring.length() / 2) {
            strSubstring = strSubstring.substring(strSubstring.length() - (i * 2));
        }
        if (i > 0 && i > strSubstring.length() / 2) {
            int length = (i * 2) - strSubstring.length();
            StringBuilder sb = new StringBuilder();
            while (sb.length() < length) {
                sb.append(Constants.EMAIL_COMMUNICATION_PREFERENCE);
            }
            strSubstring = sb.toString() + strSubstring;
        }
        int length2 = strSubstring.length() / 2;
        byte[] bArr = new byte[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (Integer.parseInt(strSubstring.substring(i3, i3 + 2), 16) & 255);
        }
        return new e(bArr);
    }

    private static void k(byte[] bArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            int length = (bArr.length - i) - 1;
            byte b2 = bArr[i];
            bArr[i] = bArr[length];
            bArr[length] = b2;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        byte[] bArr = this.a;
        int length = bArr.length;
        byte[] bArr2 = eVar.a;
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
            byte b3 = eVar.a[i];
            if (b2 != b3) {
                return b2 < b3 ? -1 : 1;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return Arrays.equals(this.a, ((e) obj).a);
        }
        return false;
    }

    public int g() {
        return this.a.length;
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public byte[] l() {
        return (byte[]) this.a.clone();
    }

    @TargetApi(9)
    public byte[] o(boolean z) {
        byte[] bArr = this.a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (!z) {
            k(bArrCopyOf);
        }
        return bArrCopyOf;
    }

    public String p() {
        int length = this.a.length;
        char[] cArr = new char[(length * 2) + 2];
        cArr[0] = '0';
        cArr[1] = Constants.X_CHARACTER;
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

    public int q() {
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

    public UUID r() {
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
            return Integer.toString(q());
        }
        return bArr.length == 16 ? r().toString() : p();
    }
}
