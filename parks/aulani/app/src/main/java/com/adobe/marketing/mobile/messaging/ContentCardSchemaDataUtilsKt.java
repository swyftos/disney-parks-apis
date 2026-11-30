package com.adobe.marketing.mobile.messaging;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContentCardSchemaDataUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0003"}, d2 = {"toComposeColor", "Landroidx/compose/ui/graphics/Color;", "", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ContentCardSchemaDataUtilsKt {
    public static final Color toComposeColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strRemovePrefix = StringsKt.removePrefix(str, "#");
        try {
            int length = strRemovePrefix.length();
            if (length == 6) {
                String strSubstring = strRemovePrefix.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                int i = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
                String strSubstring2 = strRemovePrefix.substring(2, 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i2 = Integer.parseInt(strSubstring2, CharsKt.checkRadix(16));
                String strSubstring3 = strRemovePrefix.substring(4, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                return Color.box-impl(ColorKt.Color$default(i, i2, Integer.parseInt(strSubstring3, CharsKt.checkRadix(16)), 0, 8, (Object) null));
            }
            if (length != 8) {
                return null;
            }
            String strSubstring4 = strRemovePrefix.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
            int i3 = Integer.parseInt(strSubstring4, CharsKt.checkRadix(16));
            String strSubstring5 = strRemovePrefix.substring(2, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
            int i4 = Integer.parseInt(strSubstring5, CharsKt.checkRadix(16));
            String strSubstring6 = strRemovePrefix.substring(4, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring6, "this as java.lang.String…ing(startIndex, endIndex)");
            int i5 = Integer.parseInt(strSubstring6, CharsKt.checkRadix(16));
            String strSubstring7 = strRemovePrefix.substring(6, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring7, "this as java.lang.String…ing(startIndex, endIndex)");
            return Color.box-impl(ColorKt.Color(i3, i4, i5, Integer.parseInt(strSubstring7, CharsKt.checkRadix(16))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
