package com.adobe.marketing.mobile.internal.util;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002\u001a\u000e\u0010\u0004\u001a\u00020\u0005*\u0004\u0018\u00010\u0003H\u0000¨\u0006\u0006"}, d2 = {"computeFnv1aHash", "", "input", "", "fnv1a32", "", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class StringExtensionsKt {
    private static final int computeFnv1aHash(String str) {
        if (str == null) {
            return 0;
        }
        int i = StringsKt.trim(str).toString().length() == 0 ? 0 : -2128831035;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        for (byte b : bytes) {
            i = (i ^ (b & 255)) * 16777619;
        }
        return i;
    }

    public static final long fnv1a32(String str) {
        return ((long) UInt.constructor-impl(computeFnv1aHash(str))) & 4294967295L;
    }
}
