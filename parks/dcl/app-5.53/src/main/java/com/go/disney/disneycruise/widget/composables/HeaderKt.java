package com.go.disney.disneycruise.widget.composables;

import android.text.Spanned;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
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
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.core.text.HtmlCompat;
import com.go.disney.disneycruise.R$font;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Header.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a?\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "text", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/text/style/TextAlign;", "textAlign", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "", "HtmlText-0UQ_gYA", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;JILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;II)V", "HtmlText", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Header.kt\ncom/go/disney/disneycruise/widget/composables/HeaderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,139:1\n1247#2,6:140\n1247#2,6:146\n1247#2,6:188\n1247#2,6:194\n1247#2,6:200\n70#3:152\n68#3,8:153\n77#3:209\n70#3:211\n68#3,8:212\n77#3:250\n79#4,6:161\n86#4,3:176\n89#4,2:185\n93#4:208\n79#4,6:220\n86#4,3:235\n89#4,2:244\n93#4:249\n347#5,9:167\n356#5:187\n357#5,2:206\n347#5,9:226\n356#5,3:246\n4206#6,6:179\n4206#6,6:238\n1565#7:210\n*S KotlinDebug\n*F\n+ 1 Header.kt\ncom/go/disney/disneycruise/widget/composables/HeaderKt\n*L\n40#1:140,6\n46#1:146,6\n71#1:188,6\n72#1:194,6\n86#1:200,6\n48#1:152\n48#1:153,8\n48#1:209\n129#1:211\n129#1:212,8\n129#1:250\n48#1:161,6\n48#1:176,3\n48#1:185,2\n48#1:208\n129#1:220,6\n129#1:235,3\n129#1:244,2\n129#1:249\n48#1:167,9\n48#1:187\n48#1:206,2\n129#1:226,9\n129#1:246,3\n48#1:179,6\n129#1:238,6\n113#1:210\n*E\n"})
public final class HeaderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HtmlText_0UQ_gYA$lambda$14(Modifier modifier, String str, long j, int i, TextStyle textStyle, int i2, int i3, Composer composer, int i4) {
        m1832HtmlText0UQ_gYA(modifier, str, j, i, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x0152  */
    /* JADX WARN: Code duplicated, block: B:90:0x015f  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:97:0x01de  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: HtmlText-0UQ_gYA, reason: not valid java name */
    public static final void m1832HtmlText0UQ_gYA(Modifier modifier, final String str, long j, int i, TextStyle textStyle, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        long j2;
        int i5;
        TextStyle textStyle2;
        Modifier modifier3;
        Modifier modifier4;
        int i6;
        TextStyle textStyle3;
        Composer composer2;
        final int i7;
        final Modifier modifier5;
        final long j3;
        final TextStyle textStyle4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(str, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(-274844694);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                j2 = j;
                i4 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    i5 = i;
                    int i10 = composerStartRestartGroup.changed(i5) ? 2048 : 1024;
                    i4 |= i10;
                } else {
                    i5 = i;
                }
                i4 |= i10;
            } else {
                i5 = i;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    textStyle2 = textStyle;
                    int i11 = composerStartRestartGroup.changed(textStyle2) ? 16384 : 8192;
                    i4 |= i11;
                } else {
                    textStyle2 = textStyle;
                }
                i4 |= i11;
            } else {
                textStyle2 = textStyle;
            }
            if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                    }
                    modifier4 = modifier2;
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.Companion;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        j2 = Color.Companion.getDarkGray-0d7_KjU();
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i5 = TextAlign.Companion.getStart-e0LSkKk();
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        modifier4 = modifier3;
                        i6 = i5;
                        textStyle3 = new TextStyle(0L, Dimens.INSTANCE.m1824getICON_FONT_SIZEXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(R$font.peptasia, (FontWeight) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null);
                    } else {
                        modifier4 = modifier3;
                    }
                    long j4 = j2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-274844694, i4, -1, "com.go.disney.disneycruise.widget.composables.HtmlText (Header.kt:111)");
                    }
                    AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
                    Spanned spannedFromHtml = HtmlCompat.fromHtml(str, 63);
                    Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
                    builder.append(spannedFromHtml.toString());
                    Modifier modifier6 = modifier4;
                    composer2 = composerStartRestartGroup;
                    TextKt.Text-IbK3jfQ(builder.toAnnotatedString(), PaddingKt.padding-qDBjuR0$default(modifier4, 0.0f, Dimens.INSTANCE.m1825getICON_TOP_PADDINGD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), j4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(i6), 0L, 0, false, 0, 0, (Map) null, (Function1) null, textStyle3, composer2, (i4 & 896) | ((i4 << 18) & 1879048192), (i4 << 9) & 29360128, 130552);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i7 = i6;
                    modifier5 = modifier6;
                    j3 = j4;
                    textStyle4 = textStyle3;
                }
                i6 = i5;
                textStyle3 = textStyle2;
                long j5 = j2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-274844694, i4, -1, "com.go.disney.disneycruise.widget.composables.HtmlText (Header.kt:111)");
                }
                AnnotatedString.Builder builder2 = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
                Spanned spannedFromHtml2 = HtmlCompat.fromHtml(str, 63);
                Intrinsics.checkNotNullExpressionValue(spannedFromHtml2, "fromHtml(...)");
                builder2.append(spannedFromHtml2.toString());
                Modifier modifier7 = modifier4;
                composer2 = composerStartRestartGroup;
                TextKt.Text-IbK3jfQ(builder2.toAnnotatedString(), PaddingKt.padding-qDBjuR0$default(modifier4, 0.0f, Dimens.INSTANCE.m1825getICON_TOP_PADDINGD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), j5, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(i6), 0L, 0, false, 0, 0, (Map) null, (Function1) null, textStyle3, composer2, (i4 & 896) | ((i4 << 18) & 1879048192), (i4 << 9) & 29360128, 130552);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i7 = i6;
                modifier5 = modifier7;
                j3 = j5;
                textStyle4 = textStyle3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                modifier5 = modifier2;
                j3 = j2;
                i7 = i5;
                textStyle4 = textStyle2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.HeaderKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj, Object obj2) {
                        return HeaderKt.HtmlText_0UQ_gYA$lambda$14(modifier5, str, j3, i7, textStyle4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        j2 = j;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                i5 = i;
                if (composerStartRestartGroup.changed(i5)) {
                }
                i4 |= i10;
            } else {
                i5 = i;
            }
            i4 |= i10;
        } else {
            i5 = i;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                textStyle2 = textStyle;
                if (composerStartRestartGroup.changed(textStyle2)) {
                }
                i4 |= i11;
            } else {
                textStyle2 = textStyle;
            }
            i4 |= i11;
        } else {
            textStyle2 = textStyle;
        }
        if ((i4 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    j2 = Color.Companion.getDarkGray-0d7_KjU();
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    i5 = TextAlign.Companion.getStart-e0LSkKk();
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    modifier4 = modifier3;
                    i6 = i5;
                    textStyle3 = new TextStyle(0L, Dimens.INSTANCE.m1824getICON_FONT_SIZEXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(R$font.peptasia, (FontWeight) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null);
                } else {
                    modifier4 = modifier3;
                    i6 = i5;
                    textStyle3 = textStyle2;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    j2 = Color.Companion.getDarkGray-0d7_KjU();
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    i5 = TextAlign.Companion.getStart-e0LSkKk();
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    modifier4 = modifier3;
                    i6 = i5;
                    textStyle3 = new TextStyle(0L, Dimens.INSTANCE.m1824getICON_FONT_SIZEXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(R$font.peptasia, (FontWeight) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null);
                } else {
                    modifier4 = modifier3;
                    i6 = i5;
                    textStyle3 = textStyle2;
                }
            }
            long j6 = j2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-274844694, i4, -1, "com.go.disney.disneycruise.widget.composables.HtmlText (Header.kt:111)");
            }
            AnnotatedString.Builder builder3 = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
            Spanned spannedFromHtml3 = HtmlCompat.fromHtml(str, 63);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml3, "fromHtml(...)");
            builder3.append(spannedFromHtml3.toString());
            Modifier modifier8 = modifier4;
            composer2 = composerStartRestartGroup;
            TextKt.Text-IbK3jfQ(builder3.toAnnotatedString(), PaddingKt.padding-qDBjuR0$default(modifier4, 0.0f, Dimens.INSTANCE.m1825getICON_TOP_PADDINGD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), j6, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(i6), 0L, 0, false, 0, 0, (Map) null, (Function1) null, textStyle3, composer2, (i4 & 896) | ((i4 << 18) & 1879048192), (i4 << 9) & 29360128, 130552);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i7 = i6;
            modifier5 = modifier8;
            j3 = j6;
            textStyle4 = textStyle3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    j2 = Color.Companion.getDarkGray-0d7_KjU();
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    i5 = TextAlign.Companion.getStart-e0LSkKk();
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    modifier4 = modifier3;
                    i6 = i5;
                    textStyle3 = new TextStyle(0L, Dimens.INSTANCE.m1824getICON_FONT_SIZEXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(R$font.peptasia, (FontWeight) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null);
                } else {
                    modifier4 = modifier3;
                    i6 = i5;
                    textStyle3 = textStyle2;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    j2 = Color.Companion.getDarkGray-0d7_KjU();
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    i5 = TextAlign.Companion.getStart-e0LSkKk();
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    modifier4 = modifier3;
                    i6 = i5;
                    textStyle3 = new TextStyle(0L, Dimens.INSTANCE.m1824getICON_FONT_SIZEXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(R$font.peptasia, (FontWeight) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null);
                } else {
                    modifier4 = modifier3;
                    i6 = i5;
                    textStyle3 = textStyle2;
                }
            }
            long j7 = j2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-274844694, i4, -1, "com.go.disney.disneycruise.widget.composables.HtmlText (Header.kt:111)");
            }
            AnnotatedString.Builder builder4 = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
            Spanned spannedFromHtml4 = HtmlCompat.fromHtml(str, 63);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml4, "fromHtml(...)");
            builder4.append(spannedFromHtml4.toString());
            Modifier modifier9 = modifier4;
            composer2 = composerStartRestartGroup;
            TextKt.Text-IbK3jfQ(builder4.toAnnotatedString(), PaddingKt.padding-qDBjuR0$default(modifier4, 0.0f, Dimens.INSTANCE.m1825getICON_TOP_PADDINGD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), j7, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(i6), 0L, 0, false, 0, 0, (Map) null, (Function1) null, textStyle3, composer2, (i4 & 896) | ((i4 << 18) & 1879048192), (i4 << 9) & 29360128, 130552);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i7 = i6;
            modifier5 = modifier9;
            j3 = j7;
            textStyle4 = textStyle3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.HeaderKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return HeaderKt.HtmlText_0UQ_gYA$lambda$14(modifier5, str, j3, i7, textStyle4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
