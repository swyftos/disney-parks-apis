package com.segment.analytics.kotlin.core.utilities;

import com.google.common.primitives.UnsignedBytes;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\f\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "str", "encodeToBase64", "(Ljava/lang/String;)Ljava/lang/String;", "", "bytes", "([B)Ljava/lang/String;", "", "", "base64Val", "(I)C", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "Base64Utils")
@SourceDebugExtension({"SMAP\nBase64Utils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Base64Utils.kt\ncom/segment/analytics/kotlin/core/utilities/Base64Utils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
public final class Base64Utils {
    @NotNull
    public static final String encodeToBase64(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return encodeToBase64(bytes);
    }

    @NotNull
    public static final String encodeToBase64(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        StringBuilder sb = new StringBuilder();
        byte[] bArr2 = new byte[3];
        int i = 0;
        while (i < bArr.length) {
            int length = bArr.length - i;
            if (length >= 3) {
                length = 3;
            }
            int i2 = 0;
            while (i2 < length) {
                bArr2[i2] = bArr[i];
                i2++;
                i++;
            }
            if (length <= 2) {
                int i3 = 2;
                while (true) {
                    bArr2[i3] = 0;
                    if (i3 == length) {
                        break;
                    }
                    i3--;
                }
            }
            int i4 = (bArr2[2] & UnsignedBytes.MAX_VALUE) | ((bArr2[0] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr2[1] & UnsignedBytes.MAX_VALUE) << 8);
            int i5 = ((3 - length) * 8) / 6;
            if (i5 <= 3) {
                int i6 = 3;
                while (true) {
                    sb.append(base64Val((i4 >> (i6 * 6)) & 63));
                    if (i6 == i5) {
                        break;
                    }
                    i6--;
                }
            }
            for (int i7 = 0; i7 < i5; i7++) {
                sb.append("=");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private static final char base64Val(int i) {
        return "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(i);
    }
}
