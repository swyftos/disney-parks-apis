package com.disney.id.android.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "", "fromStart", "", "toLength", "showEllipses", "a", "(Ljava/lang/String;ZIZ)Ljava/lang/String;", "b", "(Ljava/lang/String;IZ)Ljava/lang/String;", "OneID_release"}, k = 2, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class b {
    public static final String a(String str, boolean z4, int i5, boolean z5) {
        t.f(str, "<this>");
        if (i5 < 1 || str.length() <= i5) {
            return str;
        }
        String str2 = z5 ? "..." : "";
        if (z4) {
            String strSubstring = str.substring(0, i5);
            t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring + str2;
        }
        String strSubstring2 = str.substring(str.length() - i5);
        t.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
        return str2 + strSubstring2;
    }

    public static final String b(String str, int i5, boolean z4) {
        t.f(str, "<this>");
        return a(str, true, i5, z4);
    }

    public static /* synthetic */ String c(String str, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i5 = 6;
        }
        if ((i6 & 2) != 0) {
            z4 = true;
        }
        return b(str, i5, z4);
    }
}
