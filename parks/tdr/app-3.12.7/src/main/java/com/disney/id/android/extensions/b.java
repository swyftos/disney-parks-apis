package com.disney.id.android.extensions;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "", "fromStart", "", "toLength", "showEllipses", "a", "(Ljava/lang/String;ZIZ)Ljava/lang/String;", "b", "(Ljava/lang/String;IZ)Ljava/lang/String;", "OneID_release"}, k = 2, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class b {
    public static final String a(String str, boolean z10, int i10, boolean z11) {
        C4448t.f(str, "<this>");
        if (i10 < 1 || str.length() <= i10) {
            return str;
        }
        String str2 = z11 ? "..." : "";
        if (z10) {
            String strSubstring = str.substring(0, i10);
            C4448t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring + str2;
        }
        String strSubstring2 = str.substring(str.length() - i10);
        C4448t.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
        return str2 + strSubstring2;
    }

    public static final String b(String str, int i10, boolean z10) {
        C4448t.f(str, "<this>");
        return a(str, true, i10, z10);
    }

    public static /* synthetic */ String c(String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 6;
        }
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        return b(str, i10, z10);
    }
}
