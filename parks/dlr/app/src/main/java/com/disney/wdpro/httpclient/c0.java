package com.disney.wdpro.httpclient;

import android.util.Base64;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.dine.util.DineViewUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00040\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/httpclient/c0;", "", "<init>", "()V", "", "str", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/String;)Ljava/lang/String;", "a", "", "c", "(Ljava/lang/String;)[B", "bytes", "d", "([B)Ljava/lang/String;", "", "UBYTE_MAX", "I", "key", "[B", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObfuscationUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObfuscationUtil.kt\ncom/disney/wdpro/httpclient/ObfuscationUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,71:1\n11661#2:72\n11775#2,4:73\n11661#2:77\n11775#2,4:78\n11591#2:82\n11926#2,3:83\n*S KotlinDebug\n*F\n+ 1 ObfuscationUtil.kt\ncom/disney/wdpro/httpclient/ObfuscationUtil\n*L\n55#1:72\n55#1:73,4\n63#1:77\n63#1:78,4\n32#1:82\n32#1:83,3\n*E\n"})
public final class c0 {

    @NotNull
    public static final c0 INSTANCE = new c0();
    private static final int UBYTE_MAX = 256;

    @NotNull
    private static final byte[] key;

    static {
        int[] iArr = {86, 155, 143, 238, 215, 15, 31, 84, 125, 188, 225, 19, 186, 73, 119, 45, 138, 40, 0, 196, DineAdapterConstants.BOLD_TEXT_VIEW_TYPE, 255, 94, 187, 60, 241, 37, 71, 48, 139, 214, 201, 55, 252, 136, 242, 64, 52, 13, 42, 132, 145, 23, 34, 189, 205, 26, 58, 38, 174, DineAdapterConstants.BOLD_TEXT_VIEW_TYPE, Uuid.SIZE_BITS, 173, 85, 116, 0, 155, 240, 239, 181, 31, 2, 117, 34, 80, 222, 23, 183, 245, 40, 27, 253, 176, 130, 86, 173, 14, DineViewUtils.QUICK_RETURN_CTA_ANIMATION_DURATION, 196, 220, 230, 244, 61, 229, 88, 70, 131, 47, 124, 160, 151, 11, 82, 0, 149, 233, 164, 237, 199, 170, 199, 180, 238, 1, 186, 127, 13, 35, 140, 120, 16, 197, 216, 57, 101, 119, 207, 145, 255, 63, 154, 186, 145, 172, 204, 213, 14, 248, 4, 184, 132, 102, 181, 181, 53, 29, 69, 36, 13, 193, 155, 40, 29, 44, 153, 134, 43, 213, DineViewUtils.QUICK_RETURN_CTA_ANIMATION_DURATION, Uuid.SIZE_BITS, 219, 82, 187, 97, 2, 59, 78, 173, 100, 214, 90, 140, 171, 129, 149, 83, 120, 54, 90, 125, 153, 185, 239, 220, 89, 93, 154, 17, 185, 91, 76, 206, 100, 176, 69, 72, 164, 88, 219, 78, 30, 37, 247, 130, 117, 247, 122, 244, 121, 150, 101, 201, 154, 108, 32, 163, 20, 75, 33, 123, 4, 195, 228, 18, 235, 34, 200, 166, 224, 81, 44, 143, 255, 161, 25, 239, 203, 115, 82, 221, 8, 183, 100, 244, 199, 81, 236, 125, 146, 209, 3, 252, 98, 234, 207, 66, 35, 87, 211, 64, 254, 253, 69, 6, 5, 150};
        ArrayList arrayList = new ArrayList(UBYTE_MAX);
        for (int i = 0; i < UBYTE_MAX; i++) {
            arrayList.add(Byte.valueOf((byte) iArr[i]));
        }
        key = CollectionsKt.toByteArray(arrayList);
    }

    private c0() {
    }

    @NotNull
    public final String a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        byte[] bArrDecode = Base64.decode(str, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return d(bArrDecode);
    }

    public final String b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return Base64.encodeToString(c(str), 2);
    }

    @NotNull
    public final byte[] c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
        byte[] bytes = str.getBytes(charsetDefaultCharset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        ArrayList arrayList = new ArrayList(bytes.length);
        int length = bytes.length;
        int i = 0;
        int i2 = 0;
        byte b = 0;
        while (i < length) {
            b = (byte) (((byte) (key[i2 % UBYTE_MAX] ^ bytes[i])) ^ b);
            arrayList.add(Byte.valueOf(b));
            i++;
            i2++;
        }
        return CollectionsKt.toByteArray(arrayList);
    }

    @NotNull
    public final String d(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ArrayList arrayList = new ArrayList(bytes.length);
        int length = bytes.length;
        int i = 0;
        int i2 = 0;
        byte b = 0;
        while (i < length) {
            byte b2 = bytes[i];
            arrayList.add(Byte.valueOf((byte) (((byte) (key[i2 % UBYTE_MAX] ^ b2)) ^ b)));
            i++;
            b = b2;
            i2++;
        }
        byte[] byteArray = CollectionsKt.toByteArray(arrayList);
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
        return new String(byteArray, charsetDefaultCharset);
    }
}
