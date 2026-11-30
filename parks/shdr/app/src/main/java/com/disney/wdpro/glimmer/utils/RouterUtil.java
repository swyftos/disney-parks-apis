package com.disney.wdpro.glimmer.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class RouterUtil {
    public static final RouterUtil INSTANCE = new RouterUtil();

    private RouterUtil() {
    }

    public final String getPathUrlWithoutBusinessCode(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "businessCode=", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return str;
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, "&", iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            if (iIndexOf$default == 0) {
                return "";
            }
            String strSubstring = str.substring(0, iIndexOf$default - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = str.substring(iIndexOf$default2 + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        if (StringsKt.endsWith$default(strSubstring2, "?", false, 2, (Object) null)) {
            return strSubstring2 + strSubstring3;
        }
        return strSubstring2 + "&" + strSubstring3;
    }
}
