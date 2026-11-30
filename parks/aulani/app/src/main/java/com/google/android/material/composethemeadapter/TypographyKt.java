package com.google.android.material.composethemeadapter;

import androidx.compose.material.Typography;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Typography.kt */
/* JADX INFO: loaded from: aulani-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u008e\u0001\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"emptyTextStyle", "Landroidx/compose/ui/text/TextStyle;", "merge", "Landroidx/compose/material/Typography;", "h1", "h2", "h3", "h4", "h5", "h6", "subtitle1", "subtitle2", "body1", "body2", "button", "caption", "overline", "materialLib_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class TypographyKt {
    private static final TextStyle emptyTextStyle = new TextStyle(0, 0, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (TextAlign) null, (TextDirection) null, 0, (TextIndent) null, 262143, (DefaultConstructorMarker) null);

    public static /* synthetic */ Typography merge$default(Typography typography, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, int i, Object obj) {
        if ((i & 1) != 0) {
            textStyle = emptyTextStyle;
        }
        if ((i & 2) != 0) {
            textStyle2 = emptyTextStyle;
        }
        return merge(typography, textStyle, textStyle2, (i & 4) != 0 ? emptyTextStyle : textStyle3, (i & 8) != 0 ? emptyTextStyle : textStyle4, (i & 16) != 0 ? emptyTextStyle : textStyle5, (i & 32) != 0 ? emptyTextStyle : textStyle6, (i & 64) != 0 ? emptyTextStyle : textStyle7, (i & 128) != 0 ? emptyTextStyle : textStyle8, (i & 256) != 0 ? emptyTextStyle : textStyle9, (i & 512) != 0 ? emptyTextStyle : textStyle10, (i & 1024) != 0 ? emptyTextStyle : textStyle11, (i & 2048) != 0 ? emptyTextStyle : textStyle12, (i & 4096) != 0 ? emptyTextStyle : textStyle13);
    }

    public static final Typography merge(Typography typography, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13) {
        Intrinsics.checkNotNullParameter(typography, "<this>");
        Intrinsics.checkNotNullParameter(textStyle, "h1");
        Intrinsics.checkNotNullParameter(textStyle2, "h2");
        Intrinsics.checkNotNullParameter(textStyle3, "h3");
        Intrinsics.checkNotNullParameter(textStyle4, "h4");
        Intrinsics.checkNotNullParameter(textStyle5, "h5");
        Intrinsics.checkNotNullParameter(textStyle6, "h6");
        Intrinsics.checkNotNullParameter(textStyle7, "subtitle1");
        Intrinsics.checkNotNullParameter(textStyle8, "subtitle2");
        Intrinsics.checkNotNullParameter(textStyle9, "body1");
        Intrinsics.checkNotNullParameter(textStyle10, "body2");
        Intrinsics.checkNotNullParameter(textStyle11, "button");
        Intrinsics.checkNotNullParameter(textStyle12, "caption");
        Intrinsics.checkNotNullParameter(textStyle13, "overline");
        return typography.copy(typography.getH1().merge(textStyle), typography.getH2().merge(textStyle2), typography.getH3().merge(textStyle3), typography.getH4().merge(textStyle4), typography.getH5().merge(textStyle5), typography.getH6().merge(textStyle6), typography.getSubtitle1().merge(textStyle7), typography.getSubtitle2().merge(textStyle8), typography.getBody1().merge(textStyle9), typography.getBody2().merge(textStyle10), typography.getButton().merge(textStyle11), typography.getCaption().merge(textStyle12), typography.getOverline().merge(textStyle13));
    }
}
