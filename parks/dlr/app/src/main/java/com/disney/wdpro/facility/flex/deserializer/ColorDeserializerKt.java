package com.disney.wdpro.facility.flex.deserializer;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"rgbaToARGB", "", "facility-services_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ColorDeserializerKt {
    @NotNull
    public static final String rgbaToARGB(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        if (length == 8) {
            String strSubstring = str.substring(6, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
        }
        if (length == 6 || length == 8) {
            String strSubstring2 = str.substring(0, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb.append(strSubstring2);
        }
        return sb.toString();
    }
}
