package com.disney.wdpro.self_encode_core.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: EncodingUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0010\u0010!\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010#\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u000e\u0010$\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u0004J\u0014\u0010'\u001a\u0004\u0018\u00010\u001a2\b\u0010&\u001a\u0004\u0018\u00010\u0004H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0011\u0010\u0013\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006¨\u0006("}, d2 = {"Lcom/disney/wdpro/self_encode_core/utils/EncodingUtils;", "", "()V", "ANTICIPATE_FRAME", "", "getANTICIPATE_FRAME", "()[B", "AUTH_ONE_CMD_APDU", "getAUTH_ONE_CMD_APDU", "AUTH_TWO_CMD_APDU", "getAUTH_TWO_CMD_APDU", "FILE_OFFSET", "getFILE_OFFSET", "LAST_BIT", "", "LE_BYTES", "getLE_BYTES", "RAND_A_BYTES_DEFAULT", "getRAND_A_BYTES_DEFAULT", "SELECT_APP_CMD_APDU", "getSELECT_APP_CMD_APDU", "WRITE", "getWRITE", "WRITE_CMD", "getWRITE_CMD", "byteArrayToHexString", "", "bytes", "bytesReverse", "lxBytes", "concatBytes", "b1", "b2", "hexStringToByteArray", LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, "rotateFirstByte", "rotateFirstByteToEnd", "toDecimalString", "ba", "toHexString", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class EncodingUtils {
    public static final int LAST_BIT = 2;
    public static final EncodingUtils INSTANCE = new EncodingUtils();
    private static final byte[] RAND_A_BYTES_DEFAULT = {94, -6, -5, -98, -116, -21, -80, -50, -1, 122, 63, 83, -22, -83, -20, -71};
    private static final byte[] SELECT_APP_CMD_APDU = {-112, 90, 0, 0, 3, -112, 0, -9, 0};
    private static final byte[] AUTH_ONE_CMD_APDU = {-112, -86, 0, 0, 1, 0, 0};
    private static final byte[] AUTH_TWO_CMD_APDU = {-112, -81, 0, 0, 32};
    private static final byte[] LE_BYTES = {0};
    private static final byte[] FILE_OFFSET = {0, 0, 0};
    private static final byte[] WRITE = {61, 0};
    private static final byte[] WRITE_CMD = {-112, 61, 0, 0, 39, 0};
    private static final byte[] ANTICIPATE_FRAME = {-112, -81, 0, 0};

    private EncodingUtils() {
    }

    public final byte[] getRAND_A_BYTES_DEFAULT() {
        return RAND_A_BYTES_DEFAULT;
    }

    public final byte[] getSELECT_APP_CMD_APDU() {
        return SELECT_APP_CMD_APDU;
    }

    public final byte[] getAUTH_ONE_CMD_APDU() {
        return AUTH_ONE_CMD_APDU;
    }

    public final byte[] getAUTH_TWO_CMD_APDU() {
        return AUTH_TWO_CMD_APDU;
    }

    public final byte[] getLE_BYTES() {
        return LE_BYTES;
    }

    public final byte[] getFILE_OFFSET() {
        return FILE_OFFSET;
    }

    public final byte[] getWRITE() {
        return WRITE;
    }

    public final byte[] getWRITE_CMD() {
        return WRITE_CMD;
    }

    public final byte[] getANTICIPATE_FRAME() {
        return ANTICIPATE_FRAME;
    }

    public final String byteArrayToHexString(byte[] bytes) {
        if (bytes != null) {
            char[] charArray = "0123456789ABCDEF".toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
            char[] cArr = new char[bytes.length * 2];
            int length = bytes.length;
            for (int i = 0; i < length; i++) {
                int iAnd = Util.and(bytes[i], ApduCommand.APDU_DATA_MAX_LENGTH);
                int i2 = i * 2;
                cArr[i2] = charArray[iAnd >>> 4];
                cArr[i2 + 1] = charArray[iAnd & 15];
            }
            return new String(cArr);
        }
        return "";
    }

    public final byte[] hexStringToByteArray(String string) throws IllegalArgumentException {
        if (string == null) {
            throw new IllegalArgumentException(NewRelicUtils.NULL_STRING);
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

    public final byte[] rotateFirstByteToEnd(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return rotateFirstByte(bytes);
    }

    public final byte[] concatBytes(byte[] b1, byte[] b2) {
        Intrinsics.checkNotNullParameter(b1, "b1");
        if (b2 == null) {
            return b1;
        }
        byte[] bArr = new byte[b1.length + b2.length];
        System.arraycopy(b1, 0, bArr, 0, b1.length);
        System.arraycopy(b2, 0, bArr, b1.length, b2.length);
        return bArr;
    }

    private final byte[] rotateFirstByte(byte[] bytes) {
        int length = bytes.length;
        byte[] bArr = new byte[length];
        System.arraycopy(bytes, 1, bArr, 0, bytes.length - 1);
        bArr[length - 1] = bytes[0];
        return bArr;
    }

    private final String toHexString(byte[] ba) {
        if (ba == null) {
            return null;
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[ba.length * 2];
        int length = ba.length;
        for (int i = 0; i < length; i++) {
            int iAnd = Util.and(ba[i], ApduCommand.APDU_DATA_MAX_LENGTH);
            int i2 = i * 2;
            cArr2[i2] = cArr[iAnd >>> 4];
            cArr2[i2 + 1] = cArr[iAnd & 15];
        }
        return new String(cArr2);
    }

    public final byte[] bytesReverse(byte[] lxBytes) {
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

    public final String toDecimalString(byte[] ba) {
        Intrinsics.checkNotNullParameter(ba, "ba");
        String hexString = toHexString(ba);
        return String.valueOf(hexString != null ? Long.valueOf(Long.parseLong(hexString, CharsKt.checkRadix(16))) : null);
    }
}
