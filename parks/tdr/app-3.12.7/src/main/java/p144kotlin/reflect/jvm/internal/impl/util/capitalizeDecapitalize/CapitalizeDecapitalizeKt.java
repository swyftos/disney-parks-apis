package p144kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import Ua.s;
import java.util.Iterator;
import java.util.Locale;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: capitalizeDecapitalize.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class CapitalizeDecapitalizeKt {
    public static final String capitalizeAsciiOnly(String str) {
        char cCharAt;
        C4448t.f(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append(Character.toUpperCase(cCharAt));
        sb2.append((CharSequence) str, 1, str.length());
        return sb2.toString();
    }

    public static final String decapitalizeAsciiOnly(String str) {
        char cCharAt;
        C4448t.f(str, "<this>");
        if (str.length() == 0 || 'A' > (cCharAt = str.charAt(0)) || cCharAt >= '[') {
            return str;
        }
        char lowerCase = Character.toLowerCase(cCharAt);
        String strSubstring = str.substring(1);
        C4448t.e(strSubstring, "substring(...)");
        return lowerCase + strSubstring;
    }

    public static final String decapitalizeSmartForCompiler(String str, boolean z10) {
        Integer next;
        C4448t.f(str, "<this>");
        if (str.length() == 0 || !isUpperCaseCharAt(str, 0, z10)) {
            return str;
        }
        if (str.length() == 1 || !isUpperCaseCharAt(str, 1, z10)) {
            if (z10) {
                return decapitalizeAsciiOnly(str);
            }
            if (str.length() <= 0) {
                return str;
            }
            char lowerCase = Character.toLowerCase(str.charAt(0));
            String strSubstring = str.substring(1);
            C4448t.e(strSubstring, "substring(...)");
            return lowerCase + strSubstring;
        }
        Iterator<Integer> it = s.Z(str).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (isUpperCaseCharAt(str, next.intValue(), z10));
        Integer num = next;
        if (num == null) {
            return toLowerCase(str, z10);
        }
        int iIntValue = num.intValue() - 1;
        StringBuilder sb2 = new StringBuilder();
        String strSubstring2 = str.substring(0, iIntValue);
        C4448t.e(strSubstring2, "substring(...)");
        sb2.append(toLowerCase(strSubstring2, z10));
        String strSubstring3 = str.substring(iIntValue);
        C4448t.e(strSubstring3, "substring(...)");
        sb2.append(strSubstring3);
        return sb2.toString();
    }

    private static final boolean isUpperCaseCharAt(String str, int i10, boolean z10) {
        char cCharAt = str.charAt(i10);
        if (z10) {
            return 'A' <= cCharAt && cCharAt < '[';
        }
        return Character.isUpperCase(cCharAt);
    }

    private static final String toLowerCase(String str, boolean z10) {
        if (z10) {
            return toLowerCaseAsciiOnly(str);
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C4448t.e(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final String toLowerCaseAsciiOnly(String str) {
        C4448t.f(str, "<this>");
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        C4448t.e(string, "toString(...)");
        return string;
    }
}
