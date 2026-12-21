package com.disney.id.android.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "", "fromStart", "", "toLength", "showEllipses", "truncate", "(Ljava/lang/String;ZIZ)Ljava/lang/String;", "truncateFromStart", "(Ljava/lang/String;IZ)Ljava/lang/String;", "OneID_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nStringExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExtensions.kt\ncom/disney/id/android/extensions/StringExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class StringExtensionsKt {
    public static final String truncate(String str, boolean z, int i, boolean z2) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i < 1 || str.length() <= i) {
            return str;
        }
        if (z2) {
            str2 = "...";
        } else {
            str2 = "";
        }
        if (z) {
            String strSubstring = str.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring + str2;
        }
        String strSubstring2 = str.substring(str.length() - i);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return str2 + strSubstring2;
    }

    public static /* synthetic */ String truncateFromStart$default(String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 6;
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        return truncateFromStart(str, i, z);
    }

    public static final String truncateFromStart(String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return truncate(str, true, i, z);
    }
}
