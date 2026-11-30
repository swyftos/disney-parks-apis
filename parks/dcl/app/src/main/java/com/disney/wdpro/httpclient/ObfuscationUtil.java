package com.disney.wdpro.httpclient;

import android.util.Base64;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.bcpg.SecretKeyPacket;

/* JADX INFO: compiled from: ObfuscationUtil.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/httpclient/ObfuscationUtil;", "", "<init>", "()V", "", "str", "obfuscate", "(Ljava/lang/String;)Ljava/lang/String;", "deobfuscate", "", "key", "[B", "oauth-http-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObfuscationUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObfuscationUtil.kt\ncom/disney/wdpro/httpclient/ObfuscationUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,50:1\n11435#2:51\n11549#2,4:52\n11435#2:56\n11549#2,4:57\n11365#2:61\n11700#2,3:62\n*S KotlinDebug\n*F\n+ 1 ObfuscationUtil.kt\ncom/disney/wdpro/httpclient/ObfuscationUtil\n*L\n30#1:51\n30#1:52,4\n42#1:56\n42#1:57,4\n26#1:61\n26#1:62,3\n*E\n"})
public final class ObfuscationUtil {
    public static final ObfuscationUtil INSTANCE = new ObfuscationUtil();
    private static final byte[] key;

    private ObfuscationUtil() {
    }

    static {
        int[] iArr = {86, 155, 143, 238, 215, 15, 31, 84, 125, 188, 225, 19, 186, 73, 119, 45, 138, 40, 0, 196, 113, 255, 94, 187, 60, 241, 37, 71, 48, 139, 214, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED, 55, 252, 136, 242, 64, 52, 13, 42, 132, 145, 23, 34, 189, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 26, 58, 38, 174, 113, 128, 173, 85, 116, 0, 155, 240, 239, 181, 31, 2, 117, 34, 80, 222, 23, 183, 245, 40, 27, 253, 176, Constants.DEFAULT_CARD_HEIGHT, 86, 173, 14, 250, 196, 220, 230, 244, 61, 229, 88, 70, 131, 47, 124, 160, 151, 11, 82, 0, 149, 233, 164, 237, 199, 170, 199, 180, 238, 1, 186, 127, 13, 35, 140, 120, 16, 197, 216, 57, 101, 119, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, 145, 255, 63, 154, 186, 145, 172, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, 213, 14, 248, 4, 184, 132, 102, 181, 181, 53, 29, 69, 36, 13, 193, 155, 40, 29, 44, 153, 134, 43, 213, 250, 128, 219, 82, 187, 97, 2, 59, 78, 173, 100, 214, 90, 140, 171, 129, 149, 83, 120, 54, 90, 125, 153, 185, 239, 220, 89, 93, 154, 17, 185, 91, 76, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, 100, 176, 69, 72, 164, 88, 219, 78, 30, 37, 247, Constants.DEFAULT_CARD_HEIGHT, 117, 247, 122, 244, 121, 150, 101, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED, 154, 108, 32, 163, 20, 75, 33, 123, 4, 195, 228, 18, 235, 34, 200, 166, 224, 81, 44, 143, 255, 161, 25, 239, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED, 115, 82, 221, 8, 183, 100, 244, 199, 81, 236, 125, 146, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION, 3, 252, 98, WebConstants.WEB_REQUEST, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, 66, 35, 87, 211, 64, SecretKeyPacket.USAGE_SHA1, 253, 69, 6, 5, 150};
        ArrayList arrayList = new ArrayList(256);
        for (int i = 0; i < 256; i++) {
            arrayList.add(Byte.valueOf((byte) iArr[i]));
        }
        key = CollectionsKt.toByteArray(arrayList);
    }

    public final String obfuscate(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset()");
        byte[] bytes = str.getBytes(charsetDefaultCharset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        ArrayList arrayList = new ArrayList(bytes.length);
        int length = bytes.length;
        int i = 0;
        int i2 = 0;
        byte b = 0;
        while (i < length) {
            b = (byte) (((byte) (key[i2 % 256] ^ bytes[i])) ^ b);
            arrayList.add(Byte.valueOf(b));
            i++;
            i2++;
        }
        String strEncodeToString = Base64.encodeToString(CollectionsKt.toByteArray(arrayList), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(obfuscate…eArray(), Base64.NO_WRAP)");
        return strEncodeToString;
    }

    public final String deobfuscate(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        byte[] bytes = Base64.decode(str, 2);
        Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
        ArrayList arrayList = new ArrayList(bytes.length);
        int length = bytes.length;
        int i = 0;
        int i2 = 0;
        byte b = 0;
        while (i < length) {
            byte b2 = bytes[i];
            arrayList.add(Byte.valueOf((byte) (((byte) (key[i2 % 256] ^ b2)) ^ b)));
            i++;
            b = b2;
            i2++;
        }
        byte[] byteArray = CollectionsKt.toByteArray(arrayList);
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset()");
        return new String(byteArray, charsetDefaultCharset);
    }
}
