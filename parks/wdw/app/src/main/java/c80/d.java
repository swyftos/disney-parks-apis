package c80;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0007J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0007J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u001eR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010\u001eR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b.\u0010\u001e¨\u0006/"}, d2 = {"Lc80/d;", "", "<init>", "()V", "", "bytes", "m", "([B)[B", "ba", "", "p", "([B)Ljava/lang/String;", "a", "string", "l", "(Ljava/lang/String;)[B", "n", "b1", "b2", "c", "([B[B)[B", "lxBytes", "b", "o", "", "LAST_BIT", "I", "RAND_A_BYTES_DEFAULT", "[B", "h", "()[B", "SELECT_APP_CMD_APDU", "i", "AUTH_ONE_CMD_APDU", "d", "AUTH_TWO_CMD_APDU", "e", "LE_BYTES", "g", "FILE_OFFSET", "f", "WRITE", "j", "WRITE_CMD", "k", "ANTICIPATE_FRAME", "getANTICIPATE_FRAME", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final int LAST_BIT = 2;

    @NotNull
    public static final d INSTANCE = new d();

    @NotNull
    private static final byte[] RAND_A_BYTES_DEFAULT = {94, -6, -5, -98, -116, -21, -80, -50, -1, 122, 63, 83, -22, -83, -20, -71};

    @NotNull
    private static final byte[] SELECT_APP_CMD_APDU = {-112, 90, 0, 0, 3, -112, 0, -9, 0};

    @NotNull
    private static final byte[] AUTH_ONE_CMD_APDU = {-112, -86, 0, 0, 1, 0, 0};

    @NotNull
    private static final byte[] AUTH_TWO_CMD_APDU = {-112, -81, 0, 0, 32};

    @NotNull
    private static final byte[] LE_BYTES = {0};

    @NotNull
    private static final byte[] FILE_OFFSET = {0, 0, 0};

    @NotNull
    private static final byte[] WRITE = {61, 0};

    @NotNull
    private static final byte[] WRITE_CMD = {-112, 61, 0, 0, 39, 0};

    @NotNull
    private static final byte[] ANTICIPATE_FRAME = {-112, -81, 0, 0};

    private d() {
    }

    private final byte[] m(byte[] bytes) {
        int length = bytes.length;
        byte[] bArr = new byte[length];
        System.arraycopy(bytes, 1, bArr, 0, bytes.length - 1);
        bArr[length - 1] = bytes[0];
        return bArr;
    }

    private final String p(byte[] ba) {
        if (ba == null) {
            return null;
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[ba.length * 2];
        int length = ba.length;
        for (int i = 0; i < length; i++) {
            byte b = ba[i];
            int i2 = i * 2;
            cArr2[i2] = cArr[(b & 255) >>> 4];
            cArr2[i2 + 1] = cArr[b & 15];
        }
        return new String(cArr2);
    }

    @NotNull
    public final String a(@Nullable byte[] bytes) {
        if (bytes == null) {
            return "";
        }
        char[] charArray = "0123456789ABCDEF".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        char[] cArr = new char[bytes.length * 2];
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            byte b = bytes[i];
            int i2 = i * 2;
            cArr[i2] = charArray[(b & 255) >>> 4];
            cArr[i2 + 1] = charArray[b & 15];
        }
        return new String(cArr);
    }

    @NotNull
    public final byte[] b(@NotNull byte[] lxBytes) {
        Intrinsics.checkNotNullParameter(lxBytes, "lxBytes");
        byte[] bArr = new byte[lxBytes.length];
        int length = lxBytes.length - 1;
        int i = 0;
        while (-1 < length) {
            bArr[i] = lxBytes[length];
            length--;
            i++;
        }
        return bArr;
    }

    @NotNull
    public final byte[] c(@NotNull byte[] b1, @Nullable byte[] b2) {
        Intrinsics.checkNotNullParameter(b1, "b1");
        if (b2 == null) {
            return b1;
        }
        byte[] bArr = new byte[b1.length + b2.length];
        System.arraycopy(b1, 0, bArr, 0, b1.length);
        System.arraycopy(b2, 0, bArr, b1.length, b2.length);
        return bArr;
    }

    @NotNull
    public final byte[] d() {
        return AUTH_ONE_CMD_APDU;
    }

    @NotNull
    public final byte[] e() {
        return AUTH_TWO_CMD_APDU;
    }

    @NotNull
    public final byte[] f() {
        return FILE_OFFSET;
    }

    @NotNull
    public final byte[] g() {
        return LE_BYTES;
    }

    @NotNull
    public final byte[] h() {
        return RAND_A_BYTES_DEFAULT;
    }

    @NotNull
    public final byte[] i() {
        return SELECT_APP_CMD_APDU;
    }

    @NotNull
    public final byte[] j() {
        return WRITE;
    }

    @NotNull
    public final byte[] k() {
        return WRITE_CMD;
    }

    @NotNull
    public final byte[] l(@Nullable String string) throws IllegalArgumentException {
        if (string == null) {
            throw new IllegalArgumentException("null");
        }
        int length = string.length();
        int i = length % 2;
        if (i + ((((i ^ 2) & ((-i) | i)) >> 31) & 2) != 0) {
            throw new IllegalArgumentException("Invalid string length");
        }
        int i2 = length / 2;
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 2;
            int iDigit = Character.digit(string.charAt(i4), 16);
            int iDigit2 = Character.digit(string.charAt(i4 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                throw new IllegalArgumentException("Invalid character.");
            }
            bArr[i3] = (byte) ((iDigit << 4) + iDigit2);
        }
        return bArr;
    }

    @NotNull
    public final byte[] n(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m(bytes);
    }

    @NotNull
    public final String o(@NotNull byte[] ba) {
        Intrinsics.checkNotNullParameter(ba, "ba");
        String strP = p(ba);
        return String.valueOf(strP != null ? Long.valueOf(Long.parseLong(strP, CharsKt.checkRadix(16))) : null);
    }
}
