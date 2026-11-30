package com.disney.wdpro.httpclient;

import android.util.Base64;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpr_digital_key_plugin.utils.ConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObfuscationUtil.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/httpclient/ObfuscationUtil;", "", "()V", "UBYTE_MAX", "", "key", "", "deobfuscate", "", "str", "obfuscate", "oauth-http-client"}, k = 1, mv = {1, 1, 13})
public final class ObfuscationUtil {
    public static final ObfuscationUtil INSTANCE = new ObfuscationUtil();
    private static final int UBYTE_MAX = 256;
    private static final byte[] key;

    static {
        int[] iArr = {86, 155, 143, 238, 215, 15, 31, 84, 125, 188, 225, 19, 186, 73, 119, 45, 138, 40, 0, 196, 113, ApduCommand.APDU_DATA_MAX_LENGTH, 94, 187, 60, 241, 37, 71, 48, 139, 214, 201, 55, 252, 136, 242, 64, 52, 13, 42, 132, 145, 23, 34, 189, 205, 26, 58, 38, 174, 113, 128, 173, 85, 116, 0, 155, 240, 239, 181, 31, 2, 117, 34, 80, 222, 23, 183, 245, 40, 27, 253, 176, 130, 86, 173, 14, 250, 196, 220, 230, 244, 61, 229, 88, 70, 131, 47, 124, 160, 151, 11, 82, 0, 149, 233, 164, 237, 199, 170, 199, 180, 238, 1, 186, SignalFilter.MAX_RSSI, 13, 35, 140, 120, 16, 197, 216, 57, 101, 119, 207, 145, ApduCommand.APDU_DATA_MAX_LENGTH, 63, 154, 186, 145, 172, 204, 213, 14, 248, 4, 184, 132, 102, 181, 181, 53, 29, 69, 36, 13, 193, 155, 40, 29, 44, 153, 134, 43, 213, 250, 128, 219, 82, 187, 97, 2, 59, 78, 173, 100, 214, 90, 140, 171, 129, 149, 83, 120, 54, 90, 125, 153, 185, 239, 220, 89, 93, 154, 17, 185, 91, 76, 206, 100, 176, 69, 72, 164, 88, 219, 78, 30, 37, 247, 130, 117, 247, 122, 244, 121, ConstantsKt.REQUEST_LOCATION_RESULT_CODE, 101, 201, 154, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_BACKWARD_COMPATIBILITY, 32, 163, 20, 75, 33, 123, 4, 195, 228, 18, 235, 34, 200, 166, 224, 81, 44, 143, ApduCommand.APDU_DATA_MAX_LENGTH, 161, 25, 239, 203, 115, 82, 221, 8, 183, 100, 244, 199, 81, 236, 125, 146, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION, 3, 252, 98, 234, 207, 66, 35, 87, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 64, 254, 253, 69, 6, 5, ConstantsKt.REQUEST_LOCATION_RESULT_CODE};
        ArrayList arrayList = new ArrayList(256);
        for (int i = 0; i < 256; i++) {
            arrayList.add(Byte.valueOf((byte) iArr[i]));
        }
        key = CollectionsKt.toByteArray(arrayList);
    }

    private ObfuscationUtil() {
    }

    public final String obfuscate(String str) {
        Intrinsics.checkParameterIsNotNull(str, "str");
        int i = 0;
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkExpressionValueIsNotNull(charsetDefaultCharset, "Charset.defaultCharset()");
        byte[] bytes = str.getBytes(charsetDefaultCharset);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        ArrayList arrayList = new ArrayList(bytes.length);
        int length = bytes.length;
        byte b = (byte) 0;
        int i2 = 0;
        while (i < length) {
            b = (byte) (((byte) (key[i2 % 256] ^ bytes[i])) ^ b);
            arrayList.add(Byte.valueOf(b));
            i++;
            i2++;
        }
        String strEncodeToString = Base64.encodeToString(CollectionsKt.toByteArray(arrayList), 2);
        Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "Base64.encodeToString(ob…eArray(), Base64.NO_WRAP)");
        return strEncodeToString;
    }

    public final String deobfuscate(String str) {
        Intrinsics.checkParameterIsNotNull(str, "str");
        byte[] bArrDecode = Base64.decode(str, 2);
        int i = 0;
        Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "bytes");
        ArrayList arrayList = new ArrayList(bArrDecode.length);
        int length = bArrDecode.length;
        byte b = (byte) 0;
        int i2 = 0;
        while (i < length) {
            byte b2 = bArrDecode[i];
            arrayList.add(Byte.valueOf((byte) (((byte) (key[i2 % 256] ^ b2)) ^ b)));
            i++;
            b = b2;
            i2++;
        }
        byte[] byteArray = CollectionsKt.toByteArray(arrayList);
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkExpressionValueIsNotNull(charsetDefaultCharset, "Charset.defaultCharset()");
        return new String(byteArray, charsetDefaultCharset);
    }
}
