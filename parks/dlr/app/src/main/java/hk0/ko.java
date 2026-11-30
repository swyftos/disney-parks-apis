package hk0;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ko {
    public static final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iIndexOf$default = StringsKt.indexOf$default(str, "0x", 0, false, 6, (Object) null);
        int i = iIndexOf$default + 10;
        if (iIndexOf$default < 0 || i > str.length()) {
            return null;
        }
        String strSubstring = str.substring(iIndexOf$default, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String b(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int iIndexOf$default = StringsKt.indexOf$default(lowerCase, "omx", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return null;
        }
        int iIndexOf$default2 = StringsKt.indexOf$default(lowerCase, "'", 0, false, 6, (Object) null);
        if (iIndexOf$default2 < 0) {
            iIndexOf$default2 = StringsKt.indexOf$default(lowerCase, ",", 0, false, 6, (Object) null);
        }
        if (iIndexOf$default2 < 0) {
            iIndexOf$default2 = lowerCase.length() - 1;
        }
        String strSubstring = lowerCase.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
