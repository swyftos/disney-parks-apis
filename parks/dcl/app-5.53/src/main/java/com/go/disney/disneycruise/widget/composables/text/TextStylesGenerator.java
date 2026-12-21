package com.go.disney.disneycruise.widget.composables.text;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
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
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.widget.composables.DclColorScheme;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextStylesGenerator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\u0014\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001b\u0010\u0017\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u001b\u0010\u001a\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/widget/composables/text/TextStylesGenerator;", "", "Landroidx/compose/ui/text/TextStyle;", "style", "<init>", "(Landroidx/compose/ui/text/TextStyle;)V", "Landroidx/compose/ui/text/TextStyle;", "getStyle", "()Landroidx/compose/ui/text/TextStyle;", "Lcom/go/disney/disneycruise/widget/composables/text/TextStylesGenerator$TextStyleColorer;", "I$delegate", "Lkotlin/Lazy;", "getI", "()Lcom/go/disney/disneycruise/widget/composables/text/TextStylesGenerator$TextStyleColorer;", "I", "II$delegate", "getII", "II", "III$delegate", "getIII", "III", "IV$delegate", "getIV", "IV", "V$delegate", "getV", "V", "TextStyleColorer", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class TextStylesGenerator {

    /* JADX INFO: renamed from: I$delegate, reason: from kotlin metadata */
    private final Lazy I;

    /* JADX INFO: renamed from: II$delegate, reason: from kotlin metadata */
    private final Lazy II;

    /* JADX INFO: renamed from: III$delegate, reason: from kotlin metadata */
    private final Lazy III;

    /* JADX INFO: renamed from: IV$delegate, reason: from kotlin metadata */
    private final Lazy IV;

    /* JADX INFO: renamed from: V$delegate, reason: from kotlin metadata */
    private final Lazy V;
    private final TextStyle style;

    public TextStylesGenerator(TextStyle textStyle) {
        Intrinsics.checkNotNullParameter(textStyle, "style");
        this.style = textStyle;
        this.I = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$$ExternalSyntheticLambda0
            public final Object invoke() {
                return TextStylesGenerator.I_delegate$lambda$0(this.f$0);
            }
        });
        this.II = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$$ExternalSyntheticLambda1
            public final Object invoke() {
                return TextStylesGenerator.II_delegate$lambda$1(this.f$0);
            }
        });
        this.III = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$$ExternalSyntheticLambda2
            public final Object invoke() {
                return TextStylesGenerator.III_delegate$lambda$2(this.f$0);
            }
        });
        this.IV = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$$ExternalSyntheticLambda3
            public final Object invoke() {
                return TextStylesGenerator.IV_delegate$lambda$3(this.f$0);
            }
        });
        this.V = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$$ExternalSyntheticLambda4
            public final Object invoke() {
                return TextStylesGenerator.V_delegate$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyleColorer I_delegate$lambda$0(TextStylesGenerator textStylesGenerator) {
        return new TextStyleColorer(TextStyle.copy-p1EtxEg$default(textStylesGenerator.style, 0L, 0L, FontWeight.Companion.getBlack(), (FontStyle) null, (FontSynthesis) null, TextAvenir.INSTANCE.getFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777179, (Object) null));
    }

    public final TextStyleColorer getII() {
        return (TextStyleColorer) this.II.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyleColorer II_delegate$lambda$1(TextStylesGenerator textStylesGenerator) {
        return new TextStyleColorer(TextStyle.copy-p1EtxEg$default(textStylesGenerator.style, 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, TextAvenir.INSTANCE.getFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777179, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyleColorer III_delegate$lambda$2(TextStylesGenerator textStylesGenerator) {
        return new TextStyleColorer(TextStyle.copy-p1EtxEg$default(textStylesGenerator.style, 0L, 0L, FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, TextAvenir.INSTANCE.getFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777179, (Object) null));
    }

    public final TextStyleColorer getIV() {
        return (TextStyleColorer) this.IV.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyleColorer IV_delegate$lambda$3(TextStylesGenerator textStylesGenerator) {
        return new TextStyleColorer(TextStyle.copy-p1EtxEg$default(textStylesGenerator.style, 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, TextAvenir.INSTANCE.getFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777179, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyleColorer V_delegate$lambda$4(TextStylesGenerator textStylesGenerator) {
        return new TextStyleColorer(TextStyle.copy-p1EtxEg$default(textStylesGenerator.style, 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, TextAvenir.INSTANCE.getFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777179, (Object) null));
    }

    /* JADX INFO: compiled from: TextStylesGenerator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b)\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\bR\u001b\u0010\u000f\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\bR\u001b\u0010\u0012\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\bR\u001b\u0010\u0015\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\bR\u001b\u0010\u0018\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0017\u0010\bR\u001b\u0010\u001b\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\bR\u001b\u0010\u001e\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001d\u0010\bR\u001b\u0010!\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b \u0010\bR\u001b\u0010$\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b#\u0010\bR\u001b\u0010'\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b&\u0010\bR\u001b\u0010*\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\n\u001a\u0004\b)\u0010\b¨\u0006+"}, d2 = {"Lcom/go/disney/disneycruise/widget/composables/text/TextStylesGenerator$TextStyleColorer;", "", "Landroidx/compose/ui/text/TextStyle;", "style", "<init>", "(Landroidx/compose/ui/text/TextStyle;)V", "Landroidx/compose/ui/text/TextStyle;", "getStyle", "()Landroidx/compose/ui/text/TextStyle;", "N$delegate", "Lkotlin/Lazy;", "getN", "N", "B$delegate", "getB", "B", "A$delegate", "getA", "A", "G$delegate", "getG", "G", "S$delegate", "getS", "S", "I$delegate", "getI", "I", "O$delegate", "getO", "O", "GD$delegate", "getGD", "GD", "PR$delegate", "getPR", "PR", "GA$delegate", "getGA", "GA", "W$delegate", "getW", "W", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class TextStyleColorer {

        /* JADX INFO: renamed from: A$delegate, reason: from kotlin metadata */
        private final Lazy A;

        /* JADX INFO: renamed from: B$delegate, reason: from kotlin metadata */
        private final Lazy B;

        /* JADX INFO: renamed from: G$delegate, reason: from kotlin metadata */
        private final Lazy G;

        /* JADX INFO: renamed from: GA$delegate, reason: from kotlin metadata */
        private final Lazy GA;

        /* JADX INFO: renamed from: GD$delegate, reason: from kotlin metadata */
        private final Lazy GD;

        /* JADX INFO: renamed from: I$delegate, reason: from kotlin metadata */
        private final Lazy I;

        /* JADX INFO: renamed from: N$delegate, reason: from kotlin metadata */
        private final Lazy N;

        /* JADX INFO: renamed from: O$delegate, reason: from kotlin metadata */
        private final Lazy O;

        /* JADX INFO: renamed from: PR$delegate, reason: from kotlin metadata */
        private final Lazy PR;

        /* JADX INFO: renamed from: S$delegate, reason: from kotlin metadata */
        private final Lazy S;

        /* JADX INFO: renamed from: W$delegate, reason: from kotlin metadata */
        private final Lazy W;
        private final TextStyle style;

        public TextStyleColorer(TextStyle textStyle) {
            Intrinsics.checkNotNullParameter(textStyle, "style");
            this.style = textStyle;
            this.N = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.N_delegate$lambda$0(this.f$0);
                }
            });
            this.B = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.B_delegate$lambda$1(this.f$0);
                }
            });
            this.A = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda3
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.A_delegate$lambda$2(this.f$0);
                }
            });
            this.G = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda4
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.G_delegate$lambda$3(this.f$0);
                }
            });
            this.S = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda5
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.S_delegate$lambda$4(this.f$0);
                }
            });
            this.I = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda6
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.I_delegate$lambda$5(this.f$0);
                }
            });
            this.O = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda7
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.O_delegate$lambda$6(this.f$0);
                }
            });
            this.GD = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda8
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.GD_delegate$lambda$7(this.f$0);
                }
            });
            this.PR = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda9
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.PR_delegate$lambda$8(this.f$0);
                }
            });
            this.GA = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda10
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.GA_delegate$lambda$9(this.f$0);
                }
            });
            this.W = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.composables.text.TextStylesGenerator$TextStyleColorer$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return TextStylesGenerator.TextStyleColorer.W_delegate$lambda$10(this.f$0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle N_delegate$lambda$0(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1804getSNOWBALL_BLUE_NATIVE0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        public final TextStyle getN() {
            return (TextStyle) this.N.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle B_delegate$lambda$1(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1803getSNOWBALL_BLUE_ACTIVE0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle A_delegate$lambda$2(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1806getSNOWBALL_GRAY_ACTIVE0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle G_delegate$lambda$3(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1807getSNOWBALL_GRAY_DEFAULT0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle S_delegate$lambda$4(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1809getSNOWBALL_GRAY_SELECTED0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle I_delegate$lambda$5(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1808getSNOWBALL_GRAY_INACTIVE0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle O_delegate$lambda$6(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1810getSNOWBALL_ORANGE_ALERT0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle GD_delegate$lambda$7(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1805getSNOWBALL_GOLD_ACTION0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle PR_delegate$lambda$8(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1802getPOLARIS_POLYMER_RED0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle GA_delegate$lambda$9(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, DclColorScheme.INSTANCE.m1801getPOLARIS_GREEN_ACTIVE0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextStyle W_delegate$lambda$10(TextStyleColorer textStyleColorer) {
            return TextStyle.copy-p1EtxEg$default(textStyleColorer.style, Color.Companion.getWhite-0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
        }
    }
}
