package com.go.disney.disneycruise.widget.composables.text;

import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnitKt;
import com.disney.wdpro.support.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TextAvenir.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\u0012R\u001b\u0010\u001c\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/widget/composables/text/TextAvenir;", "", "<init>", "()V", "Landroidx/compose/ui/text/TextStyle;", "baseStyle$delegate", "Lkotlin/Lazy;", "getBaseStyle", "()Landroidx/compose/ui/text/TextStyle;", "baseStyle", "Landroidx/compose/ui/text/font/FontFamily;", "fontFamily$delegate", "getFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "fontFamily", "Lcom/go/disney/disneycruise/widget/composables/text/TextStylesGenerator;", "H$delegate", "getH", "()Lcom/go/disney/disneycruise/widget/composables/text/TextStylesGenerator;", "H", "S$delegate", "getS", "S", "B$delegate", "getB", "B", "C$delegate", "getC", "C", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class TextAvenir {
    public static final TextAvenir INSTANCE = new TextAvenir();

    /* JADX INFO: renamed from: baseStyle$delegate, reason: from kotlin metadata */
    private static final Lazy baseStyle = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextAvenir$$ExternalSyntheticLambda0
        public final Object invoke() {
            return TextAvenir.baseStyle_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: fontFamily$delegate, reason: from kotlin metadata */
    private static final Lazy fontFamily = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextAvenir$$ExternalSyntheticLambda1
        public final Object invoke() {
            return TextAvenir.fontFamily_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: H$delegate, reason: from kotlin metadata */
    private static final Lazy H = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextAvenir$$ExternalSyntheticLambda2
        public final Object invoke() {
            return TextAvenir.H_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: S$delegate, reason: from kotlin metadata */
    private static final Lazy S = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextAvenir$$ExternalSyntheticLambda3
        public final Object invoke() {
            return TextAvenir.S_delegate$lambda$3();
        }
    });

    /* JADX INFO: renamed from: B$delegate, reason: from kotlin metadata */
    private static final Lazy B = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextAvenir$$ExternalSyntheticLambda4
        public final Object invoke() {
            return TextAvenir.B_delegate$lambda$4();
        }
    });

    /* JADX INFO: renamed from: C$delegate, reason: from kotlin metadata */
    private static final Lazy C = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextAvenir$$ExternalSyntheticLambda5
        public final Object invoke() {
            return TextAvenir.C_delegate$lambda$5();
        }
    });
    public static final int $stable = 8;

    private TextAvenir() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyle baseStyle_delegate$lambda$0() {
        return new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(4), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646143, (DefaultConstructorMarker) null);
    }

    public final TextStyle getBaseStyle() {
        return (TextStyle) baseStyle.getValue();
    }

    public final FontFamily getFontFamily() {
        return (FontFamily) fontFamily.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FontFamily fontFamily_delegate$lambda$1() {
        int i = R.font.twdc_font_black_900;
        FontWeight.Companion companion = FontWeight.Companion;
        return FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(i, companion.getBlack(), 0, 0, 12, (Object) null), FontKt.Font-YpTlLL0$default(R.font.twdc_font_heavy, companion.getBold(), 0, 0, 12, (Object) null), FontKt.Font-YpTlLL0$default(R.font.twdc_font_roman, companion.getNormal(), 0, 0, 12, (Object) null), FontKt.Font-YpTlLL0$default(R.font.twdc_font_medium, companion.getMedium(), 0, 0, 12, (Object) null), FontKt.Font-YpTlLL0$default(R.font.twdc_font_light, companion.getLight(), 0, 0, 12, (Object) null)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStylesGenerator H_delegate$lambda$2() {
        return new TextStylesGenerator(TextStyle.copy-p1EtxEg$default(INSTANCE.getBaseStyle(), 0L, TextUnitKt.getSp(24), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStylesGenerator S_delegate$lambda$3() {
        return new TextStylesGenerator(TextStyle.copy-p1EtxEg$default(INSTANCE.getBaseStyle(), 0L, TextUnitKt.getSp(20), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null));
    }

    public final TextStylesGenerator getS() {
        return (TextStylesGenerator) S.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStylesGenerator B_delegate$lambda$4() {
        return new TextStylesGenerator(TextStyle.copy-p1EtxEg$default(INSTANCE.getBaseStyle(), 0L, TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStylesGenerator C_delegate$lambda$5() {
        return new TextStylesGenerator(TextStyle.copy-p1EtxEg$default(INSTANCE.getBaseStyle(), 0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null));
    }

    public final TextStylesGenerator getC() {
        return (TextStylesGenerator) C.getValue();
    }
}
