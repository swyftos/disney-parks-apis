package com.disney.wdpro.shdr_binding_lib.util;

import android.text.TextUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u001c\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/util/EditTextUtils;", "", "<init>", "()V", "addSpaceByInputNumber", "", "inputString", "formattingPattern", "matchPattern", "", "spaceCount", "", "getDigitalNumberCount", "getDigitalNumberIndex", "numberCount", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditTextUtils {
    public static final EditTextUtils INSTANCE = new EditTextUtils();

    private EditTextUtils() {
    }

    public final String addSpaceByInputNumber(String inputString, String formattingPattern) {
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        Intrinsics.checkNotNullParameter(formattingPattern, "formattingPattern");
        if (TextUtils.isEmpty(inputString)) {
            return "";
        }
        String strReplace$default = StringsKt.replace$default(inputString, " ", "", false, 4, (Object) null);
        if (TextUtils.isEmpty(strReplace$default) || TextUtils.isEmpty(formattingPattern)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = strReplace$default.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strReplace$default.charAt(i2);
            char cCharAt2 = formattingPattern.charAt(i2 + i);
            if (cCharAt2 == ' ') {
                sb.append(' ');
                sb.append(cCharAt);
                i++;
            } else if (cCharAt2 == '#') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final int getDigitalNumberCount(String inputString) {
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        if (inputString.length() == 0) {
            return 0;
        }
        int length = inputString.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (inputString.charAt(i2) != ' ') {
                i++;
            }
        }
        return i;
    }

    public final int getDigitalNumberIndex(String inputString, int numberCount) {
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        if (inputString.length() == 0) {
            return 0;
        }
        int length = inputString.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (inputString.charAt(i2) != ' ' && numberCount == (i = i + 1)) {
                return i2;
            }
        }
        return 0;
    }

    public final String matchPattern(String inputString, List<String> formattingPattern) {
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        Intrinsics.checkNotNullParameter(formattingPattern, "formattingPattern");
        String str = "";
        if (formattingPattern.isEmpty()) {
            return "";
        }
        String strReplace$default = StringsKt.replace$default(inputString, " ", "", false, 4, (Object) null);
        if (TextUtils.isEmpty(strReplace$default)) {
            return "";
        }
        for (String str2 : formattingPattern) {
            if (strReplace$default.length() <= StringsKt.replace$default(str2, " ", "", false, 4, (Object) null).length()) {
                return str2;
            }
            str = (String) CollectionsKt.last((List) formattingPattern);
        }
        return str;
    }

    public final int spaceCount(String inputString) {
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        int length = inputString.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (inputString.charAt(i2) == ' ') {
                i++;
            }
        }
        return i;
    }
}
