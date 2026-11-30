package androidx.compose.material;

import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.InlineTextContent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextLinkStyles;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.TextUnit;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÏ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010#\u001aÃ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%\u001aã\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020&2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020)0(2\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0004\b*\u0010+\u001aÙ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020&2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020)0(2\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010,\u001a(\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u00020!2\u0011\u00103\u001a\r\u0012\u0004\u0012\u00020\u000104¢\u0006\u0002\b5H\u0007¢\u0006\u0002\u00106\u001a\u0018\u00107\u001a\u00020&2\u0006\u0010\u0002\u001a\u00020&2\u0006\u00108\u001a\u000209H\u0002\u001a\r\u0010:\u001a\u000209H\u0003¢\u0006\u0002\u0010;\"\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020!0.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006<"}, d2 = {"Text", "", "text", "", "modifier", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "fontSize", "Landroidx/compose/ui/unit/TextUnit;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "letterSpacing", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "lineHeight", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "style", "Landroidx/compose/ui/text/TextStyle;", "Text--4IGK_g", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "Text-fLXpl1I", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/text/AnnotatedString;", "inlineContent", "", "Landroidx/compose/foundation/text/InlineTextContent;", "Text-IbK3jfQ", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "LocalTextStyle", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalTextStyle", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ProvideTextStyle", "value", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "createTextWithLinkStyles", "linkStyles", "Landroidx/compose/ui/text/TextLinkStyles;", "rememberTextLinkStyles", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextLinkStyles;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextKt {
    private static final ProvidableCompositionLocal<TextStyle> LocalTextStyle = null;

    /* JADX INFO: renamed from: $r8$lambda$-o1gdXvFdPMlbcoBaOi1wzn_E3E, reason: not valid java name */
    public static /* synthetic */ Unit m2589$r8$lambda$o1gdXvFdPMlbcoBaOi1wzn_E3E(TextLayoutResult r0) {
        return Text_fLXpl1I$lambda$3$lambda$2(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$0H_nZnZXaLU-V7KDvy5fWoUv6f4, reason: not valid java name */
    public static /* synthetic */ Unit m2590$r8$lambda$0H_nZnZXaLUV7KDvy5fWoUv6f4(String r0, Modifier r1, long r2, long r4, FontStyle r6, FontWeight r7, FontFamily r8, long r9, TextDecoration r11, TextAlign r12, long r13, int r15, boolean r16, int r17, int r18, Function1 r19, TextStyle r20, int r21, int r22, int r23, Composer r24, int r25) {
        return Text__4IGK_g$lambda$1(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25);
    }

    public static /* synthetic */ Unit $r8$lambda$4Z5HiUWzPlyHVNIkQI71SGnwDIU(TextLayoutResult r0) {
        return Text_IbK3jfQ$lambda$6$lambda$5(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$BifWIuBSa2AhRMEwz5l5AEAN5FA(AnnotatedString r0, Modifier r1, long r2, long r4, FontStyle r6, FontWeight r7, FontFamily r8, long r9, TextDecoration r11, TextAlign r12, long r13, int r15, boolean r16, int r17, Map r18, Function1 r19, TextStyle r20, int r21, int r22, int r23, Composer r24, int r25) {
        return Text__4IGK_g$lambda$12(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25);
    }

    public static /* synthetic */ AnnotatedString.Range $r8$lambda$CiihV6_gBsXhEVk4gwscFCwirMo(TextLinkStyles r0, AnnotatedString.Range r1) {
        return createTextWithLinkStyles$lambda$15(r0, r1);
    }

    public static /* synthetic */ TextStyle $r8$lambda$MOzboPPxs8f5z9PrahelMhU4zlg() {
        return LocalTextStyle$lambda$13();
    }

    public static /* synthetic */ Unit $r8$lambda$PSgHuseRe9GlMCVIDjliLEVy00g(String r0, Modifier r1, long r2, long r4, FontStyle r6, FontWeight r7, FontFamily r8, long r9, TextDecoration r11, TextAlign r12, long r13, int r15, boolean r16, int r17, Function1 r18, TextStyle r19, int r20, int r21, int r22, Composer r23, int r24) {
        return Text_fLXpl1I$lambda$4(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    }

    /* JADX INFO: renamed from: $r8$lambda$cif-yg_smq_3Q3M6TyJPwZwcwRY, reason: not valid java name */
    public static /* synthetic */ Unit m2591$r8$lambda$cifyg_smq_3Q3M6TyJPwZwcwRY(TextStyle r0, Function2 r1, int r2, Composer r3, int r4) {
        return ProvideTextStyle$lambda$14(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$eVBT6Pjyh_FcAbckcFRWm2tA8YM(AnnotatedString r0, Modifier r1, long r2, long r4, FontStyle r6, FontWeight r7, FontFamily r8, long r9, TextDecoration r11, TextAlign r12, long r13, int r15, boolean r16, int r17, int r18, Map r19, Function1 r20, TextStyle r21, int r22, int r23, int r24, Composer r25, int r26) {
        return Text_IbK3jfQ$lambda$9(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
    }

    public static /* synthetic */ Unit $r8$lambda$jrK_ssOmgqMx0yroG5oWUe5SkOc(TextLayoutResult r0) {
        return Text__4IGK_g$lambda$11$lambda$10(r0);
    }

    private static final Unit ProvideTextStyle$lambda$14(TextStyle r0, Function2 r1, int r2, Composer r3, int r4) {
        ProvideTextStyle(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Text_IbK3jfQ$lambda$9(AnnotatedString r27, Modifier r28, long r29, long r31, FontStyle r33, FontWeight r34, FontFamily r35, long r36, TextDecoration r38, TextAlign r39, long r40, int r42, boolean r43, int r44, int r45, Map r46, Function1 r47, TextStyle r48, int r49, int r50, int r51, Composer r52, int r53) {
        m2594TextIbK3jfQ(r27, r28, r29, r31, r33, r34, r35, r36, r38, r39, r40, r42, r43, r44, r45, r46, r47, r48, r52, RecomposeScopeImplKt.updateChangedFlags(r49 | 1), RecomposeScopeImplKt.updateChangedFlags(r50), r51);
        return Unit.INSTANCE;
    }

    private static final Unit Text__4IGK_g$lambda$1(String r26, Modifier r27, long r28, long r30, FontStyle r32, FontWeight r33, FontFamily r34, long r35, TextDecoration r37, TextAlign r38, long r39, int r41, boolean r42, int r43, int r44, Function1 r45, TextStyle r46, int r47, int r48, int r49, Composer r50, int r51) {
        m2593Text4IGK_g(r26, r27, r28, r30, r32, r33, r34, r35, r37, r38, r39, r41, r42, r43, r44, r45, r46, r50, RecomposeScopeImplKt.updateChangedFlags(r47 | 1), RecomposeScopeImplKt.updateChangedFlags(r48), r49);
        return Unit.INSTANCE;
    }

    private static final Unit Text__4IGK_g$lambda$12(AnnotatedString r26, Modifier r27, long r28, long r30, FontStyle r32, FontWeight r33, FontFamily r34, long r35, TextDecoration r37, TextAlign r38, long r39, int r41, boolean r42, int r43, Map r44, Function1 r45, TextStyle r46, int r47, int r48, int r49, Composer r50, int r51) {
        m2592Text4IGK_g(r26, r27, r28, r30, r32, r33, r34, r35, r37, r38, r39, r41, r42, r43, r44, r45, r46, r50, RecomposeScopeImplKt.updateChangedFlags(r47 | 1), RecomposeScopeImplKt.updateChangedFlags(r48), r49);
        return Unit.INSTANCE;
    }

    private static final Unit Text_fLXpl1I$lambda$4(String r25, Modifier r26, long r27, long r29, FontStyle r31, FontWeight r32, FontFamily r33, long r34, TextDecoration r36, TextAlign r37, long r38, int r40, boolean r41, int r42, Function1 r43, TextStyle r44, int r45, int r46, int r47, Composer r48, int r49) {
        m2595TextfLXpl1I(r25, r26, r27, r29, r31, r32, r33, r34, r36, r37, r38, r40, r41, r42, r43, r44, r48, RecomposeScopeImplKt.updateChangedFlags(r45 | 1), RecomposeScopeImplKt.updateChangedFlags(r46), r47);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Text--4IGK_g, reason: not valid java name */
    public static final void m2593Text4IGK_g(final String r64, Modifier r65, long r66, long r68, FontStyle r70, FontWeight r71, FontFamily r72, long r73, TextDecoration r75, TextAlign r76, long r77, int r79, boolean r80, int r81, int r82, Function1<? super TextLayoutResult, Unit> r83, TextStyle r84, Composer r85, final int r86, final int r87, final int r88) {
        Composer r3 = r85.startRestartGroup(1028090691);
        ComposerKt.sourceInformation(r3, "C(Text)N(text,modifier,color:c#ui.graphics.Color,fontSize:c#ui.unit.TextUnit,fontStyle:c#ui.text.font.FontStyle,fontWeight,fontFamily,letterSpacing:c#ui.unit.TextUnit,textDecoration,textAlign:c#ui.text.style.TextAlign,lineHeight:c#ui.unit.TextUnit,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,minLines,onTextLayout,style)133@7187L7,134@7241L7,163@8145L30,144@7500L682:Text.kt#jmzs0o");
        if ((r88 & 1) == 0) goto L6;
        int r7 = r86 | 6;
    L13:
        int r8 = r88 & 2;
        if (r8 == 0) goto L17;
        r7 = r7 | 48;
    L24:
        int r12 = r88 & 4;
        if (r12 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        int r16 = r88 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L37;
        r7 = r7 | 3072;
        long r10 = r68;
    L44:
        int r20 = r88 & 16;
        int r21 = 16384;
        if (r20 == 0) goto L48;
        r7 = r7 | 24576;
    L54:
        FontStyle r9 = r70;
    L55:
        int r24 = r88 & 32;
        if (r24 == 0) goto L58;
        r7 = r7 | 196608;
        FontWeight r13 = r71;
    L65:
        int r28 = r88 & 64;
        if (r28 == 0) goto L68;
        r7 = r7 | 1572864;
        FontFamily r14 = r72;
    L75:
        int r15 = r88 & 128;
        if (r15 == 0) goto L79;
        r7 = r7 | 12582912;
    L85:
        int r6 = r88 & 256;
        if (r6 == 0) goto L89;
        r7 = r7 | 100663296;
    L95:
        int r0 = r88 & 512;
        if (r0 == 0) goto L99;
        r7 = r7 | 805306368;
    L106:
        int r1 = r88 & 1024;
        if (r1 == 0) goto L110;
        int r31 = r87 | 6;
    L117:
        int r2 = r88 & 2048;
        if (r2 == 0) goto L121;
        r31 = r31 | 48;
    L128:
        int r4 = r31;
        int r5 = r88 & 4096;
        if (r5 == 0) goto L132;
        r4 = r4 | 384;
    L138:
        boolean r11 = r80;
    L139:
        int r18 = r88 & 8192;
        if (r18 == 0) goto L142;
        int r19 = r4 | 3072;
    L150:
        int r22 = r88 & 16384;
        if (r22 == 0) goto L153;
        int r110 = r19 | 24576;
    L161:
        int r23 = r88 & 32768;
        if (r23 == 0) goto L165;
        r110 = r110 | 196608;
    L172:
        if ((r87 & 1572864) != 0) goto L181;
        if ((r88 & 65536) == 0) goto L176;
    L178:
        int r25 = 524288;
    L179:
        r110 = r110 | r25;
        goto L181
    L176:
        if (r3.changed(r84) == false) goto L178;
        r25 = 1048576;
    L181:
        int r26 = 1;
        if ((r7 & 306783379) == 306783378) goto L184;
    L187:
        boolean r27 = true;
    L189:
        if (r3.shouldExecute(r27, r7 & 1) == false) goto L267;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "114@5974L7");
        if ((r86 & 1) != 0) goto L193;
    L199:
        if (r8 == 0) goto L201;
        Modifier r29 = (Modifier) Modifier.Companion;
    L202:
        if (r12 == 0) goto L204;
        long r210 = Color.Companion.getUnspecified-0d7_KjU();
    L205:
        if (r16 == 0) goto L207;
        r10 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L207:
        Function1<? super TextLayoutResult, Unit> r111 = null;
        if (r20 == 0) goto L210;
        r9 = null;
    L210:
        if (r24 == 0) goto L212;
        r13 = null;
    L212:
        if (r28 == 0) goto L214;
        r14 = null;
    L214:
        if (r15 == 0) goto L216;
        long r112 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L217:
        if (r6 == 0) goto L219;
        TextDecoration r30 = null;
    L220:
        if (r0 == 0) goto L222;
        TextAlign r211 = null;
    L223:
        if (r1 == 0) goto L225;
        long r212 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L226:
        if (r2 == 0) goto L228;
        int r213 = TextOverflow.Companion.getClip-gIe3tQ8();
    L229:
        if (r5 == 0) goto L231;
        r11 = true;
    L231:
        if (r18 == 0) goto L233;
        int r113 = Integer.MAX_VALUE;
    L234:
        if (r22 != 0) goto L237;
        r26 = r82;
    L237:
        if (r23 != 0) goto L241;
        r111 = r83;
    L241:
        if ((r88 & 65536) == 0) goto L243;
        CompositionLocal r32 = LocalTextStyle;
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r33 = r3.consume(r32);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r110 = r110 & (-3670017);
        TextStyle r34 = (TextStyle) r33;
    L244:
        TextDecoration r48 = r30;
        FontStyle r37 = r9;
        long r35 = r10;
        FontWeight r36 = r13;
        FontFamily r39 = r14;
        long r41 = r112;
        int r38 = r110;
        long r53 = r212;
    L245:
        r3.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L248;
        ComposerKt.traceEventStart(1028090691, r7, r38, "androidx.compose.material.Text (Text.kt:115)");
    L248:
        CompositionLocal r40 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r42 = r3.consume(r40);
        ComposerKt.sourceInformationMarkerEnd(r3);
        long r43 = ((Color) r42).unbox-impl();
        CompositionLocal r44 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r45 = r3.consume(r44);
        ComposerKt.sourceInformationMarkerEnd(r3);
        float r46 = ((Number) r45).floatValue();
        if (r210 == 16) goto L252;
        final long r47 = r210;
    L255:
        if (r211 == null) goto L257;
        int r49 = r211.unbox-impl();
    L258:
        TextStyle r50 = TextStyle.merge-dA7vx0o$default(r34, 0, r35, r36, r37, null, r39, null, r41, null, null, null, 0, r48, null, null, r49, 0, r53, null, null, 0, 0, null, null, 16609105, null);
        ComposerKt.sourceInformationMarkerStart(r3, 152767073, "CC(remember):Text.kt#9igjgp");
        boolean r51 = r3.changed(r47);
        ColorProducer r114 = r3.rememberedValue();
        if (r51 == false) goto L261;
    L262:
        r114 = new TextKt$Text$1$1(r47);
        r3.updateRememberedValue(r114);
    L263:
        ComposerKt.sourceInformationMarkerEnd(r3);
        int r52 = r38 << 9;
        boolean r74 = r11;
        Modifier r67 = r29;
        Function1<? super TextLayoutResult, Unit> r69 = r111;
        int r78 = r113;
        int r710 = r26;
        int r610 = r213;
        BasicTextKt.m1493BasicTextRWo7tUw(r64, r67, r50, r69, r610, r74, r78, r710, (ColorProducer) r114, null, r3, (((((r7 & 126) | ((r38 >> 6) & 7168)) | (57344 & r52)) | (458752 & r52)) | (3670016 & r52)) | (r52 & 29360128), 512);
        Composer r54 = r3;
        if (ComposerKt.isTraceInProgress() == false) goto L266;
        ComposerKt.traceEventEnd();
    L266:
        Function1<? super TextLayoutResult, Unit> r55 = r111;
        final int r115 = r113;
        final int r116 = r26;
        final int r117 = r213;
        final long r56 = r210;
        final TextStyle r214 = r34;
        r13 = r36;
        final FontStyle r57 = r37;
        final FontFamily r58 = r39;
        final long r118 = r41;
        final TextDecoration r119 = r48;
        final long r120 = r53;
        final boolean r121 = r11;
        final long r59 = r35;
    L268:
        ScopeUpdateScope r60 = r54.endRestartGroup();
        if (r60 == null) goto L272;
        final Modifier r61 = r29;
        final FontWeight r62 = r13;
        final TextAlign r122 = r211;
        final Function1<? super TextLayoutResult, Unit> r215 = r55;
        r60.updateScope(new TextKt$$ExternalSyntheticLambda8(r64, r61, r56, r59, r57, r62, r58, r118, r119, r122, r120, r117, r121, r115, r116, r215, r214, r86, r87, r88));
        return;
    L272:
        return;
    L261:
        if (r114 != Composer.Companion.getEmpty()) goto L263;
    L257:
        r49 = TextAlign.Companion.getUnspecified-e0LSkKk();
        goto L258
    L252:
        if (r34.getColor-0d7_KjU() == 16) goto L254;
        r47 = r34.getColor-0d7_KjU();
        goto L255
    L254:
        r47 = Color.copy-wmQWz5c$default(r43, r46, 0.0f, 0.0f, 0.0f, 14, null);
        goto L255
    L243:
        r34 = r84;
        goto L244
    L233:
        r113 = r81;
        goto L234
    L228:
        r213 = r79;
        goto L229
    L225:
        r212 = r77;
        goto L226
    L222:
        r211 = r76;
        goto L223
    L219:
        r30 = r75;
        goto L220
    L216:
        r112 = r73;
        goto L217
    L204:
        r210 = r66;
        goto L205
    L201:
        r29 = r65;
        goto L202
    L193:
        if (r3.getDefaultsInvalid() == true) goto L199;
        r3.skipToGroupEnd();
        if ((r88 & 65536) == 0) goto L198;
        r110 = r110 & (-3670017);
    L198:
        r29 = r65;
        r210 = r66;
        r41 = r73;
        r48 = r75;
        r211 = r76;
        r53 = r77;
        r213 = r79;
        r113 = r81;
        r26 = r82;
        r111 = r83;
        r34 = r84;
        r37 = r9;
        r35 = r10;
        r36 = r13;
        r39 = r14;
        r38 = r110;
        goto L245
    L267:
        r54 = r3;
        r54.skipToGroupEnd();
        r29 = r65;
        r56 = r66;
        r119 = r75;
        r211 = r76;
        r117 = r79;
        r115 = r81;
        r116 = r82;
        r55 = r83;
        r214 = r84;
        r121 = r11;
        r57 = r9;
        r59 = r10;
        r58 = r14;
        r118 = r73;
        r120 = r77;
        goto L268
    L184:
        if ((r110 & 599187) != 599186) goto L187;
        r27 = false;
        goto L189
    L165:
        if ((r87 & 196608) != 0) goto L172;
        if (r3.changedInstance(r83) == false) goto L169;
        int r216 = 131072;
    L170:
        r110 = r110 | r216;
        goto L172
    L169:
        r216 = 65536;
        goto L170
    L153:
        r110 = r19;
        if ((r87 & 24576) != 0) goto L161;
        if (r3.changed(r82) == true) goto L159;
        r21 = 8192;
    L159:
        r110 = r110 | r21;
        goto L161
    L142:
        int r217 = r4;
        if ((r87 & 3072) == 0) goto L145;
        r19 = r217;
        goto L150
    L145:
        if (r3.changed(r81) == true) goto L148;
        r17 = 1024;
    L148:
        r19 = r217 | r17;
        goto L150
    L132:
        if ((r87 & 384) != 0) goto L138;
        r11 = r80;
        if (r3.changed(r11) == false) goto L136;
        int r218 = 256;
    L137:
        r4 = r4 | r218;
        goto L139
    L136:
        r218 = 128;
        goto L137
    L121:
        if ((r87 & 48) != 0) goto L128;
        if (r3.changed(r79) == false) goto L125;
        int r219 = 32;
    L126:
        r31 = r31 | r219;
        goto L128
    L125:
        r219 = 16;
        goto L126
    L110:
        if ((r87 & 6) == 0) goto L112;
        r31 = r87;
        goto L117
    L112:
        if (r3.changed(r77) == false) goto L114;
        int r310 = 4;
    L115:
        r31 = r87 | r310;
        goto L117
    L114:
        r310 = 2;
        goto L115
    L99:
        if ((r86 & 805306368) != 0) goto L106;
        if (r3.changed(r76) == false) goto L103;
        int r311 = 536870912;
    L104:
        r7 = r7 | r311;
        goto L106
    L103:
        r311 = 268435456;
        goto L104
    L89:
        if ((r86 & 100663296) != 0) goto L95;
        if (r3.changed(r75) == false) goto L93;
        int r312 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L94:
        r7 = r7 | r312;
        goto L95
    L93:
        r312 = 33554432;
        goto L94
    L79:
        if ((r86 & 12582912) != 0) goto L85;
        if (r3.changed(r73) == false) goto L83;
        int r63 = 8388608;
    L84:
        r7 = r7 | r63;
        goto L85
    L83:
        r63 = 4194304;
        goto L84
    L68:
        r14 = r72;
        if ((r86 & 1572864) != 0) goto L75;
        if (r3.changed(r14) == false) goto L73;
        int r313 = 1048576;
    L74:
        r7 = r7 | r313;
        goto L75
    L73:
        r313 = 524288;
        goto L74
    L58:
        r13 = r71;
        if ((r86 & 196608) != 0) goto L65;
        if (r3.changed(r13) == false) goto L63;
        int r220 = 131072;
    L64:
        r7 = r7 | r220;
        goto L65
    L63:
        r220 = 65536;
        goto L64
    L48:
        if ((r86 & 24576) != 0) goto L54;
        r9 = r70;
        if (r3.changed(r9) == false) goto L52;
        int r221 = 16384;
    L53:
        r7 = r7 | r221;
        goto L55
    L52:
        r221 = 8192;
        goto L53
    L37:
        r10 = r68;
        if ((r86 & 3072) != 0) goto L44;
        if (r3.changed(r10) == false) goto L42;
        int r222 = 2048;
    L43:
        r7 = r7 | r222;
        goto L44
    L42:
        r222 = 1024;
        goto L43
    L28:
        if ((r86 & 384) != 0) goto L34;
        if (r3.changed(r66) == false) goto L32;
        int r123 = 256;
    L33:
        r7 = r7 | r123;
        goto L34
    L32:
        r123 = 128;
        goto L33
    L17:
        if ((r86 & 48) != 0) goto L24;
        if (r3.changed(r65) == false) goto L21;
        int r124 = 32;
    L22:
        r7 = r7 | r124;
        goto L24
    L21:
        r124 = 16;
        goto L22
    L6:
        if ((r86 & 6) == 0) goto L8;
        r7 = r86;
        goto L13
    L8:
        if (r3.changed(r64) == false) goto L10;
        int r89 = 4;
    L11:
        r7 = r89 | r86;
        goto L13
    L10:
        r89 = 2;
        goto L11
    }

    private static final Unit Text_fLXpl1I$lambda$3$lambda$2(TextLayoutResult r0) {
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    /* JADX INFO: renamed from: Text-fLXpl1I, reason: not valid java name */
    public static final /* synthetic */ void m2595TextfLXpl1I(final String r42, Modifier r43, long r44, long r46, FontStyle r48, FontWeight r49, FontFamily r50, long r51, TextDecoration r53, TextAlign r54, long r55, int r57, boolean r58, int r59, Function1 r60, TextStyle r61, Composer r62, final int r63, final int r64, final int r65) {
        Composer r4 = r62.startRestartGroup(-366126944);
        ComposerKt.sourceInformation(r4, "C(Text)N(text,modifier,color:c#ui.graphics.Color,fontSize:c#ui.unit.TextUnit,fontStyle:c#ui.text.font.FontStyle,fontWeight,fontFamily,letterSpacing:c#ui.unit.TextUnit,textDecoration,textAlign:c#ui.text.style.TextAlign,lineHeight:c#ui.unit.TextUnit,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,onTextLayout,style)190@8980L323:Text.kt#jmzs0o");
        if ((r65 & 1) == 0) goto L6;
        int r8 = r63 | 6;
    L13:
        int r9 = r65 & 2;
        if (r9 == 0) goto L17;
        r8 = r8 | 48;
    L24:
        int r13 = r65 & 4;
        if (r13 == 0) goto L27;
        int r6 = r8 | 384;
        long r7 = r44;
    L35:
        int r16 = r65 & 8;
        int r18 = 2048;
        if (r16 == 0) goto L38;
        r6 = r6 | 3072;
        long r11 = r46;
    L45:
        int r21 = r65 & 16;
        int r22 = 16384;
        if (r21 == 0) goto L49;
        r6 = r6 | 24576;
    L55:
        FontStyle r10 = r48;
    L56:
        int r25 = r65 & 32;
        int r26 = 65536;
        if (r25 == 0) goto L59;
        r6 = r6 | 196608;
        FontWeight r14 = r49;
    L66:
        int r29 = r65 & 64;
        if (r29 == 0) goto L69;
        r6 = r6 | 1572864;
        FontFamily r15 = r50;
    L76:
        int r3 = r65 & 128;
        if (r3 == 0) goto L80;
        r6 = r6 | 12582912;
    L86:
        int r32 = r6;
    L87:
        int r0 = r65 & 256;
        if (r0 == 0) goto L91;
        r32 = r32 | 100663296;
    L98:
        int r1 = r65 & 512;
        if (r1 == 0) goto L102;
        r32 = r32 | 805306368;
    L109:
        int r2 = r32;
        int r5 = r65 & 1024;
        if (r5 == 0) goto L113;
        int r17 = r64 | 6;
    L120:
        int r12 = r65 & 2048;
        if (r12 == 0) goto L124;
        r17 = r17 | 48;
    L131:
        int r19 = r17;
        int r20 = r65 & 4096;
        if (r20 == 0) goto L135;
        r19 = r19 | 384;
    L141:
        boolean r23 = r58;
    L142:
        int r24 = r65 & 8192;
        if (r24 == 0) goto L145;
        int r27 = r19 | 3072;
    L153:
        int r28 = r65 & 16384;
        if (r28 == 0) goto L157;
        r27 = r27 | 24576;
    L165:
        if ((r64 & 196608) != 0) goto L173;
        if ((r65 & 32768) == 0) goto L169;
    L171:
        r27 = r27 | r26;
        goto L173
    L169:
        if (r4.changed(r61) == false) goto L171;
        r26 = 131072;
    L173:
        boolean r110 = true;
        if ((r2 & 306783379) == 306783378) goto L176;
    L179:
        boolean r30 = true;
    L181:
        if (r4.shouldExecute(r30, r2 & 1) == false) goto L244;
        r4.startDefaults();
        ComposerKt.sourceInformation(r4, "187@8921L2,188@8963L7");
        if ((r63 & 1) != 0) goto L185;
    L191:
        if (r9 == 0) goto L193;
        Modifier r31 = (Modifier) Modifier.Companion;
    L194:
        if (r13 == 0) goto L196;
        r7 = Color.Companion.getUnspecified-0d7_KjU();
    L196:
        if (r16 == 0) goto L198;
        r11 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L198:
        TextAlign r33 = null;
        if (r21 == 0) goto L201;
        r10 = null;
    L201:
        if (r25 == 0) goto L203;
        r14 = null;
    L203:
        if (r29 == 0) goto L205;
        r15 = null;
    L205:
        if (r3 == 0) goto L207;
        long r210 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L208:
        if (r0 == 0) goto L210;
        TextDecoration r34 = null;
    L211:
        if (r1 != 0) goto L214;
        r33 = r54;
    L214:
        if (r5 == 0) goto L216;
        long r211 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L217:
        if (r12 == 0) goto L219;
        int r111 = TextOverflow.Companion.getClip-gIe3tQ8();
    L220:
        if (r20 != 0) goto L223;
        r110 = r23;
    L223:
        if (r24 == 0) goto L225;
        int r35 = Integer.MAX_VALUE;
    L226:
        if (r28 == 0) goto L231;
        ComposerKt.sourceInformationMarkerStart(r4, 339348610, "CC(remember):Text.kt#9igjgp");
        Object r36 = r4.rememberedValue();
        if (r36 != Composer.Companion.getEmpty()) goto L230;
        r36 = new TextKt$$ExternalSyntheticLambda1();
        r4.updateRememberedValue(r36);
    L230:
        Function1 r37 = (Function1) r36;
        ComposerKt.sourceInformationMarkerEnd(r4);
    L233:
        if ((r65 & 32768) == 0) goto L235;
        CompositionLocal r38 = LocalTextStyle;
        Function1 r45 = r37;
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r39 = r4.consume(r38);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r27 = r27 & (-458753);
        TextAlign r112 = r33;
        Function1 r212 = r45;
        TextStyle r213 = (TextStyle) r39;
    L236:
        int r113 = r111;
        long r310 = r210;
        int r214 = r35;
        long r40 = r7;
        FontFamily r41 = r15;
        TextDecoration r114 = r34;
        long r47 = r11;
        FontWeight r115 = r14;
        FontFamily r116 = r41;
        long r117 = r310;
    L237:
        r4.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L240;
        ComposerKt.traceEventStart(-366126944, r2, r27, "androidx.compose.material.Text (Text.kt:189)");
    L240:
        int r52 = r27 << 3;
        Composer r215 = r4;
        m2593Text4IGK_g(r42, r31, r40, r47, r10, r115, r116, r117, r114, r112, r211, r113, r110, r214, 1, r212, r213, r215, r2 & 2147483646, ((((((r27 & 14) | 24576) | (r27 & 112)) | (r27 & 896)) | (r27 & 7168)) | (458752 & r52)) | (r52 & 3670016), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L243;
        ComposerKt.traceEventEnd();
    L243:
        final Modifier r56 = r31;
        final long r66 = r40;
        final long r67 = r47;
        final FontStyle r68 = r10;
        final FontWeight r69 = r115;
        final FontFamily r70 = r116;
        final long r118 = r117;
        final TextDecoration r119 = r114;
        final TextAlign r120 = r112;
        final long r121 = r211;
        final int r122 = r113;
        final boolean r123 = r110;
        final int r124 = r214;
        final Function1 r125 = r212;
        final TextStyle r216 = r213;
    L245:
        ScopeUpdateScope r71 = r215.endRestartGroup();
        if (r71 == null) goto L249;
        r71.updateScope(new TextKt$$ExternalSyntheticLambda2(r42, r56, r66, r67, r68, r69, r70, r118, r119, r120, r121, r122, r123, r124, r125, r216, r63, r64, r65));
        return;
    L249:
        return;
    L235:
        r112 = r33;
        r212 = r37;
        r213 = r61;
        goto L236
    L231:
        r37 = r60;
        goto L233
    L225:
        r35 = r59;
        goto L226
    L219:
        r111 = r57;
        goto L220
    L216:
        r211 = r55;
        goto L217
    L210:
        r34 = r53;
        goto L211
    L207:
        r210 = r51;
        goto L208
    L193:
        r31 = r43;
        goto L194
    L185:
        if (r4.getDefaultsInvalid() == true) goto L191;
        r4.skipToGroupEnd();
        if ((r65 & 32768) == 0) goto L190;
        r27 = r27 & (-458753);
    L190:
        r31 = r43;
        r112 = r54;
        r211 = r55;
        r113 = r57;
        r214 = r59;
        r212 = r60;
        r213 = r61;
        r110 = r23;
        r40 = r7;
        r47 = r11;
        r115 = r14;
        r116 = r15;
        r117 = r51;
        r114 = r53;
        goto L237
    L244:
        r215 = r4;
        r215.skipToGroupEnd();
        r56 = r43;
        r120 = r54;
        r122 = r57;
        r124 = r59;
        r125 = r60;
        r216 = r61;
        r123 = r23;
        r66 = r7;
        r68 = r10;
        r67 = r11;
        r69 = r14;
        r70 = r15;
        r118 = r51;
        r119 = r53;
        r121 = r55;
        goto L245
    L176:
        if ((74899 & r27) != 74898) goto L179;
        r30 = false;
        goto L181
    L157:
        if ((r64 & 24576) != 0) goto L165;
        if (r4.changedInstance(r60) == true) goto L162;
        r22 = 8192;
    L162:
        r27 = r27 | r22;
        goto L165
    L145:
        int r217 = r19;
        if ((r64 & 3072) == 0) goto L148;
        r27 = r217;
        goto L153
    L148:
        if (r4.changed(r59) == true) goto L151;
        r18 = 1024;
    L151:
        r27 = r217 | r18;
        goto L153
    L135:
        if ((r64 & 384) != 0) goto L141;
        r23 = r58;
        if (r4.changed(r23) == false) goto L139;
        int r218 = 256;
    L140:
        r19 = r19 | r218;
        goto L142
    L139:
        r218 = 128;
        goto L140
    L124:
        if ((r64 & 48) != 0) goto L131;
        if (r4.changed(r57) == false) goto L128;
        int r219 = 32;
    L129:
        r17 = r17 | r219;
        goto L131
    L128:
        r219 = 16;
        goto L129
    L113:
        if ((r64 & 6) == 0) goto L115;
        r17 = r64;
        goto L120
    L115:
        if (r4.changed(r55) == false) goto L117;
        int r126 = 4;
    L118:
        r17 = r64 | r126;
        goto L120
    L117:
        r126 = 2;
        goto L118
    L102:
        if ((r63 & 805306368) != 0) goto L109;
        if (r4.changed(r54) == false) goto L106;
        int r311 = 536870912;
    L107:
        r32 = r32 | r311;
        goto L109
    L106:
        r311 = 268435456;
        goto L107
    L91:
        if ((r63 & 100663296) != 0) goto L98;
        if (r4.changed(r53) == false) goto L95;
        int r312 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r32 = r32 | r312;
        goto L98
    L95:
        r312 = 33554432;
        goto L96
    L80:
        if ((r63 & 12582912) != 0) goto L86;
        int r313 = r6;
        if (r4.changed(r51) == false) goto L84;
        int r314 = 8388608;
    L85:
        r32 = r313 | r314;
        goto L87
    L84:
        r314 = 4194304;
        goto L85
    L69:
        r15 = r50;
        if ((r63 & 1572864) != 0) goto L76;
        if (r4.changed(r15) == false) goto L74;
        int r315 = 1048576;
    L75:
        r6 = r6 | r315;
        goto L76
    L74:
        r315 = 524288;
        goto L75
    L59:
        r14 = r49;
        if ((r63 & 196608) != 0) goto L66;
        if (r4.changed(r14) == false) goto L64;
        int r220 = 131072;
    L65:
        r6 = r6 | r220;
        goto L66
    L64:
        r220 = 65536;
        goto L65
    L49:
        if ((r63 & 24576) != 0) goto L55;
        r10 = r48;
        if (r4.changed(r10) == false) goto L53;
        int r221 = 16384;
    L54:
        r6 = r6 | r221;
        goto L56
    L53:
        r221 = 8192;
        goto L54
    L38:
        r11 = r46;
        if ((r63 & 3072) != 0) goto L45;
        if (r4.changed(r11) == false) goto L43;
        int r222 = 2048;
    L44:
        r6 = r6 | r222;
        goto L45
    L43:
        r222 = 1024;
        goto L44
    L27:
        int r127 = r8;
        r7 = r44;
        if ((r63 & 384) == 0) goto L30;
    L34:
        r6 = r127;
        goto L35
    L30:
        if (r4.changed(r7) == false) goto L32;
        int r128 = 256;
    L33:
        r127 = r127 | r128;
        goto L34
    L32:
        r128 = 128;
        goto L33
    L17:
        if ((r63 & 48) != 0) goto L24;
        if (r4.changed(r43) == false) goto L21;
        int r129 = 32;
    L22:
        r8 = r8 | r129;
        goto L24
    L21:
        r129 = 16;
        goto L22
    L6:
        if ((r63 & 6) == 0) goto L8;
        r8 = r63;
        goto L13
    L8:
        if (r4.changed(r42) == false) goto L10;
        int r72 = 4;
    L11:
        r8 = r72 | r63;
        goto L13
    L10:
        r72 = 2;
        goto L11
    }

    private static final Unit Text_IbK3jfQ$lambda$6$lambda$5(TextLayoutResult r0) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Text-IbK3jfQ, reason: not valid java name */
    public static final void m2594TextIbK3jfQ(final AnnotatedString r66, Modifier r67, long r68, long r70, FontStyle r72, FontWeight r73, FontFamily r74, long r75, TextDecoration r77, TextAlign r78, long r79, int r81, boolean r82, int r83, int r84, Map<String, InlineTextContent> r85, Function1<? super TextLayoutResult, Unit> r86, TextStyle r87, Composer r88, final int r89, final int r90, final int r91) {
        Composer r4 = r88.startRestartGroup(744129681);
        ComposerKt.sourceInformation(r4, "C(Text)N(text,modifier,color:c#ui.graphics.Color,fontSize:c#ui.unit.TextUnit,fontStyle:c#ui.text.font.FontStyle,fontWeight,fontFamily,letterSpacing:c#ui.unit.TextUnit,textDecoration,textAlign:c#ui.text.style.TextAlign,lineHeight:c#ui.unit.TextUnit,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,minLines,inlineContent,onTextLayout,style)306@15065L7,307@15119L7,317@15388L24,319@15458L73,341@16243L30,321@15537L743:Text.kt#jmzs0o");
        if ((r91 & 1) == 0) goto L6;
        int r5 = r89 | 6;
    L13:
        int r8 = r91 & 2;
        if (r8 == 0) goto L17;
        r5 = r5 | 48;
    L23:
        Modifier r11 = r67;
    L24:
        int r12 = r91 & 4;
        if (r12 == 0) goto L27;
        r5 = r5 | 384;
        long r9 = r68;
    L34:
        int r16 = r91 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L37;
        r5 = r5 | 3072;
        long r13 = r70;
    L44:
        int r21 = r91 & 16;
        int r22 = 16384;
        if (r21 == 0) goto L48;
        r5 = r5 | 24576;
    L55:
        int r25 = r91 & 32;
        if (r25 == 0) goto L58;
        r5 = r5 | 196608;
        FontWeight r15 = r73;
    L65:
        int r30 = r91 & 64;
        if (r30 == 0) goto L68;
        r5 = r5 | 1572864;
        FontFamily r7 = r74;
    L75:
        int r0 = r91 & 128;
        if (r0 == 0) goto L79;
        r5 = r5 | 12582912;
    L85:
        int r34 = r5;
    L86:
        int r1 = r91 & 256;
        if (r1 == 0) goto L90;
        r34 = r34 | 100663296;
    L97:
        int r2 = r91 & 512;
        if (r2 == 0) goto L101;
        r34 = r34 | 805306368;
    L108:
        int r3 = r34;
        int r6 = r91 & 1024;
        if (r6 == 0) goto L111;
        int r35 = r6;
        int r19 = r90 | 6;
    L119:
        int r10 = r91 & 2048;
        if (r10 == 0) goto L123;
        r19 = r19 | 48;
    L130:
        int r14 = r19;
        int r18 = r91 & 4096;
        if (r18 == 0) goto L133;
        int r20 = r14 | 384;
    L142:
        int r23 = r91 & 8192;
        if (r23 == 0) goto L145;
        int r24 = r20 | 3072;
    L153:
        int r26 = r91 & 16384;
        if (r26 == 0) goto L157;
        r24 = r24 | 24576;
    L164:
        int r110 = r91 & 32768;
        if (r110 == 0) goto L168;
        r24 = r24 | 196608;
    L174:
        int r27 = r91 & 65536;
        if (r27 == 0) goto L178;
        r24 = r24 | 1572864;
    L185:
        if ((r90 & 12582912) != 0) goto L194;
        if ((r91 & 131072) == 0) goto L189;
    L191:
        int r28 = 4194304;
    L192:
        r24 = r24 | r28;
        goto L194
    L189:
        if (r4.changed(r87) == false) goto L191;
        r28 = 8388608;
    L194:
        boolean r29 = true;
        if ((r3 & 306783379) == 306783378) goto L197;
    L200:
        boolean r31 = true;
    L202:
        if (r4.shouldExecute(r31, r3 & 1) == false) goto L296;
        r4.startDefaults();
        ComposerKt.sourceInformation(r4, "286@13810L2,287@13852L7");
        if ((r89 & 1) != 0) goto L206;
    L212:
        if (r8 == 0) goto L214;
        r11 = (Modifier) Modifier.Companion;
    L214:
        if (r12 == 0) goto L216;
        r9 = Color.Companion.getUnspecified-0d7_KjU();
    L216:
        if (r16 == 0) goto L218;
        r13 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L218:
        TextAlign r32 = null;
        if (r21 == 0) goto L221;
        FontStyle r33 = null;
    L222:
        if (r25 == 0) goto L224;
        r15 = null;
    L224:
        if (r30 == 0) goto L226;
        r7 = null;
    L226:
        if (r0 == 0) goto L228;
        long r210 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L229:
        if (r1 == 0) goto L231;
        TextDecoration r36 = null;
    L232:
        if (r2 != 0) goto L235;
        r32 = r78;
    L235:
        if (r35 == 0) goto L237;
        long r211 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L238:
        if (r10 == 0) goto L240;
        int r111 = TextOverflow.Companion.getClip-gIe3tQ8();
    L241:
        if (r18 == 0) goto L243;
        boolean r112 = true;
    L244:
        if (r23 == 0) goto L246;
        int r113 = Integer.MAX_VALUE;
    L247:
        if (r26 == 0) goto L249;
        int r37 = 1;
    L250:
        if (r110 == 0) goto L252;
        Map<String, InlineTextContent> r114 = MapsKt.emptyMap();
    L253:
        TextAlign r69 = r32;
        if (r27 == 0) goto L259;
        ComposerKt.sourceInformationMarkerStart(r4, 2144074643, "CC(remember):Text.kt#9igjgp");
        Object r38 = r4.rememberedValue();
        if (r38 != Composer.Companion.getEmpty()) goto L258;
        r38 = new TextKt$$ExternalSyntheticLambda4();
        r4.updateRememberedValue(r38);
    L258:
        Function1<? super TextLayoutResult, Unit> r39 = (Function1) r38;
        ComposerKt.sourceInformationMarkerEnd(r4);
    L261:
        if ((r91 & 131072) == 0) goto L263;
        CompositionLocal r40 = LocalTextStyle;
        Function1<? super TextLayoutResult, Unit> r610 = r39;
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r41 = r4.consume(r40);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r24 = r24 & (-29360129);
        FontStyle r310 = r33;
        Function1<? super TextLayoutResult, Unit> r42 = r610;
        TextStyle r311 = (TextStyle) r41;
        FontFamily r43 = r7;
        TextDecoration r50 = r36;
        long r312 = r13;
        FontWeight r313 = r15;
        long r44 = r210;
        long r55 = r211;
        TextAlign r45 = r69;
    L264:
        r4.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L267;
        ComposerKt.traceEventStart(744129681, r3, r24, "androidx.compose.material.Text (Text.kt:288)");
    L267:
        CompositionLocal r46 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r47 = r4.consume(r46);
        ComposerKt.sourceInformationMarkerEnd(r4);
        long r48 = ((Color) r47).unbox-impl();
        CompositionLocal r115 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r116 = r4.consume(r115);
        ComposerKt.sourceInformationMarkerEnd(r4);
        float r117 = ((Number) r116).floatValue();
        if (r9 == 16) goto L271;
        final long r49 = r9;
    L274:
        TextLinkStyles r118 = rememberTextLinkStyles(r4, 0);
        ComposerKt.sourceInformationMarkerStart(r4, 2144127450, "CC(remember):Text.kt#9igjgp");
        if ((r3 & 14) == 4) goto L278;
        r29 = false;
    L278:
        boolean r119 = r29 | r4.changed(r118);
        Object r120 = r4.rememberedValue();
        if (r119 == false) goto L281;
    L282:
        r120 = createTextWithLinkStyles(r66, r118);
        r4.updateRememberedValue(r120);
    L283:
        AnnotatedString r121 = (AnnotatedString) r120;
        ComposerKt.sourceInformationMarkerEnd(r4);
        if (r45 == null) goto L286;
        int r122 = r45.unbox-impl();
    L287:
        TextStyle r123 = TextStyle.merge-dA7vx0o$default(r311, 0, r312, r313, r310, null, r43, null, r44, null, null, null, 0, r50, null, null, r122, 0, r55, null, null, 0, 0, null, null, 16609105, null);
        ComposerKt.sourceInformationMarkerStart(r4, 2144152527, "CC(remember):Text.kt#9igjgp");
        boolean r51 = r4.changed(r49);
        ColorProducer r124 = r4.rememberedValue();
        if (r51 == false) goto L290;
    L291:
        r124 = new TextKt$Text$6$1(r49);
        r4.updateRememberedValue(r124);
    L292:
        ComposerKt.sourceInformationMarkerEnd(r4);
        int r52 = (r3 & 112) | ((r24 >> 9) & 7168);
        int r53 = r24 << 9;
        Modifier r611 = r11;
        int r71 = r111;
        boolean r76 = r112;
        int r710 = r113;
        BasicTextKt.m1491BasicTextCL7eQgs(r121, r611, r123, r42, r71, r76, r710, r37, r114, (ColorProducer) r124, null, r4, ((((r52 | (57344 & r53)) | (458752 & r53)) | (3670016 & r53)) | (29360128 & r53)) | (r53 & 234881024), 0, 1024);
        Composer r54 = r4;
        if (ComposerKt.isTraceInProgress() == false) goto L295;
        ComposerKt.traceEventEnd();
    L295:
        final TextAlign r125 = r45;
        final Function1<? super TextLayoutResult, Unit> r212 = r42;
        final int r126 = r37;
        final long r56 = r9;
        final Modifier r57 = r11;
        final Map<String, InlineTextContent> r213 = r114;
        final TextStyle r214 = r311;
        final long r58 = r312;
        final FontWeight r59 = r313;
        final FontStyle r60 = r310;
        final FontFamily r61 = r43;
        final long r127 = r44;
        final long r128 = r55;
        final int r129 = r113;
        final boolean r130 = r112;
        final int r131 = r111;
        final TextDecoration r132 = r50;
    L297:
        ScopeUpdateScope r62 = r54.endRestartGroup();
        if (r62 == null) goto L301;
        r62.updateScope(new TextKt$$ExternalSyntheticLambda5(r66, r57, r56, r58, r60, r59, r61, r127, r132, r125, r128, r131, r130, r129, r126, r213, r212, r214, r89, r90, r91));
        return;
    L301:
        return;
    L290:
        if (r124 != Composer.Companion.getEmpty()) goto L292;
    L286:
        r122 = TextAlign.Companion.getUnspecified-e0LSkKk();
        goto L287
    L281:
        if (r120 != Composer.Companion.getEmpty()) goto L283;
    L271:
        if (r311.getColor-0d7_KjU() == 16) goto L273;
        r49 = r311.getColor-0d7_KjU();
        goto L274
    L273:
        r49 = Color.copy-wmQWz5c$default(r48, r117, 0.0f, 0.0f, 0.0f, 14, null);
        goto L274
    L263:
        Function1<? super TextLayoutResult, Unit> r612 = r39;
        r45 = r69;
        r310 = r33;
        r42 = r612;
        r311 = r87;
        r43 = r7;
        r50 = r36;
        r312 = r13;
        r313 = r15;
        r44 = r210;
        r55 = r211;
        goto L264
    L259:
        r39 = r86;
        goto L261
    L252:
        r114 = r85;
        goto L253
    L249:
        r37 = r84;
        goto L250
    L246:
        r113 = r83;
        goto L247
    L243:
        r112 = r82;
        goto L244
    L240:
        r111 = r81;
        goto L241
    L237:
        r211 = r79;
        goto L238
    L231:
        r36 = r77;
        goto L232
    L228:
        r210 = r75;
        goto L229
    L221:
        r33 = r72;
        goto L222
    L206:
        if (r4.getDefaultsInvalid() == true) goto L212;
        r4.skipToGroupEnd();
        if ((r91 & 131072) == 0) goto L211;
        r24 = r24 & (-29360129);
    L211:
        r310 = r72;
        r44 = r75;
        r50 = r77;
        r45 = r78;
        r55 = r79;
        r111 = r81;
        r112 = r82;
        r113 = r83;
        r37 = r84;
        r114 = r85;
        r42 = r86;
        r311 = r87;
        r43 = r7;
        r312 = r13;
        r313 = r15;
        goto L264
    L296:
        r54 = r4;
        r54.skipToGroupEnd();
        r132 = r77;
        r131 = r81;
        r130 = r82;
        r129 = r83;
        r126 = r84;
        r213 = r85;
        r212 = r86;
        r214 = r87;
        r56 = r9;
        r57 = r11;
        r58 = r13;
        r59 = r15;
        r127 = r75;
        r125 = r78;
        r128 = r79;
        r61 = r7;
        r60 = r72;
        goto L297
    L197:
        if ((4793491 & r24) != 4793490) goto L200;
        r31 = false;
        goto L202
    L178:
        if ((r90 & 1572864) != 0) goto L185;
        if (r4.changedInstance(r86) == false) goto L182;
        int r215 = 1048576;
    L183:
        r24 = r24 | r215;
        goto L185
    L182:
        r215 = 524288;
        goto L183
    L168:
        if ((r90 & 196608) != 0) goto L174;
        if (r4.changedInstance(r85) == false) goto L172;
        int r216 = 131072;
    L173:
        r24 = r24 | r216;
        goto L174
    L172:
        r216 = 65536;
        goto L173
    L157:
        if ((r90 & 24576) != 0) goto L164;
        if (r4.changed(r84) == true) goto L162;
        r22 = 8192;
    L162:
        r24 = r24 | r22;
        goto L164
    L145:
        int r217 = r20;
        if ((r90 & 3072) == 0) goto L148;
        r24 = r217;
        goto L153
    L148:
        if (r4.changed(r83) == true) goto L151;
        r17 = 1024;
    L151:
        r24 = r217 | r17;
        goto L153
    L133:
        int r133 = r14;
        if ((r90 & 384) != 0) goto L141;
        if (r4.changed(r82) == false) goto L138;
        int r218 = 256;
    L139:
        r133 = r133 | r218;
        goto L141
    L138:
        r218 = 128;
    L141:
        r20 = r133;
        goto L142
    L123:
        if ((r90 & 48) != 0) goto L130;
        if (r4.changed(r81) == false) goto L127;
        int r219 = 32;
    L128:
        r19 = r19 | r219;
        goto L130
    L127:
        r219 = 16;
        goto L128
    L111:
        r35 = r6;
        if ((r90 & 6) == 0) goto L114;
        r19 = r90;
        goto L119
    L114:
        if (r4.changed(r79) == false) goto L116;
        int r134 = 4;
    L117:
        r19 = r90 | r134;
        goto L119
    L116:
        r134 = 2;
        goto L117
    L101:
        if ((r89 & 805306368) != 0) goto L108;
        if (r4.changed(r78) == false) goto L105;
        int r314 = 536870912;
    L106:
        r34 = r34 | r314;
        goto L108
    L105:
        r314 = 268435456;
        goto L106
    L90:
        if ((r89 & 100663296) != 0) goto L97;
        if (r4.changed(r77) == false) goto L94;
        int r315 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L95:
        r34 = r34 | r315;
        goto L97
    L94:
        r315 = 33554432;
        goto L95
    L79:
        if ((r89 & 12582912) != 0) goto L85;
        int r316 = r5;
        if (r4.changed(r75) == false) goto L83;
        int r317 = 8388608;
    L84:
        r34 = r316 | r317;
        goto L86
    L83:
        r317 = 4194304;
        goto L84
    L68:
        r7 = r74;
        if ((r89 & 1572864) != 0) goto L75;
        if (r4.changed(r7) == false) goto L73;
        int r318 = 1048576;
    L74:
        r5 = r5 | r318;
        goto L75
    L73:
        r318 = 524288;
        goto L74
    L58:
        r15 = r73;
        if ((r89 & 196608) != 0) goto L65;
        if (r4.changed(r15) == false) goto L63;
        int r319 = 131072;
    L64:
        r5 = r5 | r319;
        goto L65
    L63:
        r319 = 65536;
        goto L64
    L48:
        if ((r89 & 24576) != 0) goto L55;
        if (r4.changed(r72) == false) goto L52;
        int r220 = 16384;
    L53:
        r5 = r5 | r220;
        goto L55
    L52:
        r220 = 8192;
        goto L53
    L37:
        r13 = r70;
        if ((r89 & 3072) != 0) goto L44;
        if (r4.changed(r13) == false) goto L42;
        int r221 = 2048;
    L43:
        r5 = r5 | r221;
        goto L44
    L42:
        r221 = 1024;
        goto L43
    L27:
        r9 = r68;
        if ((r89 & 384) != 0) goto L34;
        if (r4.changed(r9) == false) goto L32;
        int r135 = 256;
    L33:
        r5 = r5 | r135;
        goto L34
    L32:
        r135 = 128;
        goto L33
    L17:
        if ((r89 & 48) != 0) goto L23;
        r11 = r67;
        if (r4.changed(r11) == false) goto L21;
        int r136 = 32;
    L22:
        r5 = r5 | r136;
        goto L24
    L21:
        r136 = 16;
        goto L22
    L6:
        if ((r89 & 6) == 0) goto L8;
        r5 = r89;
        goto L13
    L8:
        if (r4.changed(r66) == false) goto L10;
        int r63 = 4;
    L11:
        r5 = r63 | r89;
        goto L13
    L10:
        r63 = 2;
        goto L11
    }

    private static final Unit Text__4IGK_g$lambda$11$lambda$10(TextLayoutResult r0) {
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    /* JADX INFO: renamed from: Text--4IGK_g, reason: not valid java name */
    public static final /* synthetic */ void m2592Text4IGK_g(final AnnotatedString r44, Modifier r45, long r46, long r48, FontStyle r50, FontWeight r51, FontFamily r52, long r53, TextDecoration r55, TextAlign r56, long r57, int r59, boolean r60, int r61, Map r62, Function1 r63, TextStyle r64, Composer r65, final int r66, final int r67, final int r68) {
        Composer r4 = r65.startRestartGroup(-422393234);
        ComposerKt.sourceInformation(r4, "C(Text)N(text,modifier,color:c#ui.graphics.Color,fontSize:c#ui.unit.TextUnit,fontStyle:c#ui.text.font.FontStyle,fontWeight,fontFamily,letterSpacing:c#ui.unit.TextUnit,textDecoration,textAlign:c#ui.text.style.TextAlign,lineHeight:c#ui.unit.TextUnit,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,inlineContent,onTextLayout,style)369@17148L346:Text.kt#jmzs0o");
        if ((r68 & 1) == 0) goto L6;
        int r8 = r66 | 6;
    L13:
        int r9 = r68 & 2;
        if (r9 == 0) goto L17;
        r8 = r8 | 48;
    L24:
        int r13 = r68 & 4;
        if (r13 == 0) goto L27;
        int r6 = r8 | 384;
        long r7 = r46;
    L35:
        int r16 = r68 & 8;
        int r18 = 2048;
        if (r16 == 0) goto L38;
        r6 = r6 | 3072;
        long r11 = r48;
    L45:
        int r21 = r68 & 16;
        int r22 = 16384;
        if (r21 == 0) goto L49;
        r6 = r6 | 24576;
    L55:
        FontStyle r10 = r50;
    L56:
        int r25 = r68 & 32;
        int r26 = 131072;
        if (r25 == 0) goto L59;
        r6 = r6 | 196608;
        FontWeight r14 = r51;
    L66:
        int r30 = r68 & 64;
        if (r30 == 0) goto L69;
        r6 = r6 | 1572864;
        FontFamily r15 = r52;
    L76:
        int r3 = r68 & 128;
        if (r3 == 0) goto L80;
        r6 = r6 | 12582912;
    L86:
        int r34 = r6;
    L87:
        int r0 = r68 & 256;
        if (r0 == 0) goto L91;
        r34 = r34 | 100663296;
    L98:
        int r1 = r68 & 512;
        if (r1 == 0) goto L102;
        r34 = r34 | 805306368;
    L109:
        int r2 = r34;
        int r5 = r68 & 1024;
        if (r5 == 0) goto L113;
        int r17 = r67 | 6;
    L120:
        int r12 = r68 & 2048;
        if (r12 == 0) goto L124;
        r17 = r17 | 48;
    L131:
        int r19 = r17;
        int r20 = r68 & 4096;
        if (r20 == 0) goto L135;
        r19 = r19 | 384;
    L141:
        boolean r23 = r60;
    L142:
        int r24 = r68 & 8192;
        if (r24 == 0) goto L145;
        int r27 = r19 | 3072;
    L153:
        int r28 = r68 & 16384;
        if (r28 == 0) goto L157;
        r27 = r27 | 24576;
    L164:
        int r110 = r68 & 32768;
        if (r110 == 0) goto L168;
        r27 = r27 | 196608;
    L175:
        if ((r67 & 1572864) != 0) goto L184;
        if ((r68 & 65536) == 0) goto L179;
    L181:
        int r29 = 524288;
    L182:
        r27 = r27 | r29;
        goto L184
    L179:
        if (r4.changed(r64) == false) goto L181;
        r29 = 1048576;
    L184:
        boolean r210 = true;
        if ((r2 & 306783379) == 306783378) goto L187;
    L190:
        boolean r31 = true;
    L192:
        if (r4.shouldExecute(r31, r2 & 1) == false) goto L259;
        r4.startDefaults();
        ComposerKt.sourceInformation(r4, "366@17089L2,367@17131L7");
        if ((r66 & 1) != 0) goto L196;
    L202:
        if (r9 == 0) goto L204;
        Modifier r32 = (Modifier) Modifier.Companion;
    L205:
        if (r13 == 0) goto L207;
        r7 = Color.Companion.getUnspecified-0d7_KjU();
    L207:
        if (r16 == 0) goto L209;
        r11 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L209:
        TextAlign r33 = null;
        if (r21 == 0) goto L212;
        r10 = null;
    L212:
        if (r25 == 0) goto L214;
        r14 = null;
    L214:
        if (r30 == 0) goto L216;
        r15 = null;
    L216:
        if (r3 == 0) goto L218;
        long r211 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L219:
        if (r0 == 0) goto L221;
        TextDecoration r35 = null;
    L222:
        if (r1 != 0) goto L225;
        r33 = r56;
    L225:
        if (r5 == 0) goto L227;
        long r212 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L228:
        if (r12 == 0) goto L230;
        int r111 = TextOverflow.Companion.getClip-gIe3tQ8();
    L231:
        if (r20 != 0) goto L234;
        r210 = r23;
    L234:
        if (r24 == 0) goto L236;
        int r36 = Integer.MAX_VALUE;
    L237:
        if (r28 == 0) goto L239;
        Map r37 = MapsKt.emptyMap();
    L240:
        Modifier r47 = r32;
        if (r110 == 0) goto L246;
        ComposerKt.sourceInformationMarkerStart(r4, 2102021008, "CC(remember):Text.kt#9igjgp");
        Object r38 = r4.rememberedValue();
        if (r38 != Composer.Companion.getEmpty()) goto L245;
        r38 = new TextKt$$ExternalSyntheticLambda6();
        r4.updateRememberedValue(r38);
    L245:
        Function1 r39 = (Function1) r38;
        ComposerKt.sourceInformationMarkerEnd(r4);
    L248:
        if ((r68 & 65536) == 0) goto L250;
        CompositionLocal r40 = LocalTextStyle;
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r41 = r4.consume(r40);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r27 = r27 & (-3670017);
        TextStyle r213 = (TextStyle) r41;
    L251:
        int r112 = r111;
        long r113 = r212;
        Function1 r214 = r39;
        Map r215 = r37;
        Modifier r42 = r47;
        long r43 = r211;
        int r216 = r36;
        long r49 = r7;
        FontFamily r410 = r15;
        TextDecoration r114 = r35;
        long r54 = r11;
        FontWeight r115 = r14;
        FontFamily r116 = r410;
        long r117 = r43;
    L252:
        r4.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L255;
        ComposerKt.traceEventStart(-422393234, r2, r27, "androidx.compose.material.Text (Text.kt:368)");
    L255:
        int r58 = r27 << 3;
        Composer r217 = r4;
        m2594TextIbK3jfQ(r44, r42, r49, r54, r10, r115, r116, r117, r114, r33, r113, r112, r210, r216, 1, r215, r214, r213, r217, r2 & 2147483646, (((((((r27 & 14) | 24576) | (r27 & 112)) | (r27 & 896)) | (r27 & 7168)) | (458752 & r58)) | (3670016 & r58)) | (r58 & 29360128), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L258;
        ComposerKt.traceEventEnd();
    L258:
        final Modifier r69 = r42;
        final long r70 = r49;
        final long r71 = r54;
        final FontStyle r72 = r10;
        final FontWeight r73 = r115;
        final FontFamily r74 = r116;
        final long r118 = r117;
        final TextDecoration r119 = r114;
        final TextAlign r120 = r33;
        final long r121 = r113;
        final int r122 = r112;
        final boolean r123 = r210;
        final int r124 = r216;
        final Map r125 = r215;
        final Function1 r218 = r214;
        final TextStyle r219 = r213;
    L260:
        ScopeUpdateScope r75 = r217.endRestartGroup();
        if (r75 == null) goto L264;
        r75.updateScope(new TextKt$$ExternalSyntheticLambda7(r44, r69, r70, r71, r72, r73, r74, r118, r119, r120, r121, r122, r123, r124, r125, r218, r219, r66, r67, r68));
        return;
    L264:
        return;
    L250:
        r213 = r64;
        goto L251
    L246:
        r39 = r63;
        goto L248
    L239:
        r37 = r62;
        goto L240
    L236:
        r36 = r61;
        goto L237
    L230:
        r111 = r59;
        goto L231
    L227:
        r212 = r57;
        goto L228
    L221:
        r35 = r55;
        goto L222
    L218:
        r211 = r53;
        goto L219
    L204:
        r32 = r45;
        goto L205
    L196:
        if (r4.getDefaultsInvalid() == true) goto L202;
        r4.skipToGroupEnd();
        if ((r68 & 65536) == 0) goto L201;
        r27 = r27 & (-3670017);
    L201:
        r42 = r45;
        r33 = r56;
        r113 = r57;
        r112 = r59;
        r216 = r61;
        r215 = r62;
        r214 = r63;
        r213 = r64;
        r210 = r23;
        r49 = r7;
        r54 = r11;
        r115 = r14;
        r116 = r15;
        r117 = r53;
        r114 = r55;
        goto L252
    L259:
        r217 = r4;
        r217.skipToGroupEnd();
        r69 = r45;
        r120 = r56;
        r122 = r59;
        r124 = r61;
        r125 = r62;
        r218 = r63;
        r219 = r64;
        r123 = r23;
        r70 = r7;
        r72 = r10;
        r71 = r11;
        r73 = r14;
        r74 = r15;
        r118 = r53;
        r119 = r55;
        r121 = r57;
        goto L260
    L187:
        if ((599187 & r27) != 599186) goto L190;
        r31 = false;
        goto L192
    L168:
        if ((r67 & 196608) != 0) goto L175;
        if (r4.changedInstance(r63) == true) goto L173;
        r26 = 65536;
    L173:
        r27 = r27 | r26;
        goto L175
    L157:
        if ((r67 & 24576) != 0) goto L164;
        if (r4.changedInstance(r62) == true) goto L162;
        r22 = 8192;
    L162:
        r27 = r27 | r22;
        goto L164
    L145:
        int r220 = r19;
        if ((r67 & 3072) == 0) goto L148;
        r27 = r220;
        goto L153
    L148:
        if (r4.changed(r61) == true) goto L151;
        r18 = 1024;
    L151:
        r27 = r220 | r18;
        goto L153
    L135:
        if ((r67 & 384) != 0) goto L141;
        r23 = r60;
        if (r4.changed(r23) == false) goto L139;
        int r221 = 256;
    L140:
        r19 = r19 | r221;
        goto L142
    L139:
        r221 = 128;
        goto L140
    L124:
        if ((r67 & 48) != 0) goto L131;
        if (r4.changed(r59) == false) goto L128;
        int r222 = 32;
    L129:
        r17 = r17 | r222;
        goto L131
    L128:
        r222 = 16;
        goto L129
    L113:
        if ((r67 & 6) == 0) goto L115;
        r17 = r67;
        goto L120
    L115:
        if (r4.changed(r57) == false) goto L117;
        int r126 = 4;
    L118:
        r17 = r67 | r126;
        goto L120
    L117:
        r126 = 2;
        goto L118
    L102:
        if ((r66 & 805306368) != 0) goto L109;
        if (r4.changed(r56) == false) goto L106;
        int r310 = 536870912;
    L107:
        r34 = r34 | r310;
        goto L109
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r66 & 100663296) != 0) goto L98;
        if (r4.changed(r55) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r34 = r34 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        if ((r66 & 12582912) != 0) goto L86;
        int r312 = r6;
        if (r4.changed(r53) == false) goto L84;
        int r313 = 8388608;
    L85:
        r34 = r312 | r313;
        goto L87
    L84:
        r313 = 4194304;
        goto L85
    L69:
        r15 = r52;
        if ((r66 & 1572864) != 0) goto L76;
        if (r4.changed(r15) == false) goto L74;
        int r314 = 1048576;
    L75:
        r6 = r6 | r314;
        goto L76
    L74:
        r314 = 524288;
        goto L75
    L59:
        r14 = r51;
        if ((r66 & 196608) != 0) goto L66;
        if (r4.changed(r14) == false) goto L64;
        int r315 = 131072;
    L65:
        r6 = r6 | r315;
        goto L66
    L64:
        r315 = 65536;
        goto L65
    L49:
        if ((r66 & 24576) != 0) goto L55;
        r10 = r50;
        if (r4.changed(r10) == false) goto L53;
        int r223 = 16384;
    L54:
        r6 = r6 | r223;
        goto L56
    L53:
        r223 = 8192;
        goto L54
    L38:
        r11 = r48;
        if ((r66 & 3072) != 0) goto L45;
        if (r4.changed(r11) == false) goto L43;
        int r224 = 2048;
    L44:
        r6 = r6 | r224;
        goto L45
    L43:
        r224 = 1024;
        goto L44
    L27:
        int r127 = r8;
        r7 = r46;
        if ((r66 & 384) == 0) goto L30;
    L34:
        r6 = r127;
        goto L35
    L30:
        if (r4.changed(r7) == false) goto L32;
        int r128 = 256;
    L33:
        r127 = r127 | r128;
        goto L34
    L32:
        r128 = 128;
        goto L33
    L17:
        if ((r66 & 48) != 0) goto L24;
        if (r4.changed(r45) == false) goto L21;
        int r129 = 32;
    L22:
        r8 = r8 | r129;
        goto L24
    L21:
        r129 = 16;
        goto L22
    L6:
        if ((r66 & 6) == 0) goto L8;
        r8 = r66;
        goto L13
    L8:
        if (r4.changed(r44) == false) goto L10;
        int r76 = 4;
    L11:
        r8 = r76 | r66;
        goto L13
    L10:
        r76 = 2;
        goto L11
    }

    static {
        LocalTextStyle = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new TextKt$$ExternalSyntheticLambda3());
    }

    private static final TextStyle LocalTextStyle$lambda$13() {
        return TypographyKt.getDefaultTextStyle();
    }

    public static final ProvidableCompositionLocal<TextStyle> getLocalTextStyle() {
        return LocalTextStyle;
    }

    public static final void ProvideTextStyle(final TextStyle r5, final Function2<? super Composer, ? super Integer, Unit> r6, Composer r7, final int r8) {
        Composer r9 = r7.startRestartGroup(-13499697);
        ComposerKt.sourceInformation(r9, "C(ProvideTextStyle)N(value,content)410@18449L7,411@18474L80:Text.kt#jmzs0o");
        if ((r8 & 6) == 0) goto L5;
        int r1 = r8;
    L11:
        if ((r8 & 48) != 0) goto L18;
        if (r9.changedInstance(r6) == false) goto L15;
        int r2 = 32;
    L16:
        r1 = r1 | r2;
        goto L18
    L15:
        r2 = 16;
    L18:
        if ((r1 & 19) == 18) goto L20;
        boolean r3 = true;
    L22:
        if (r9.shouldExecute(r3, r1 & 1) == true) goto L24;
        r9.skipToGroupEnd();
    L30:
        ScopeUpdateScope r10 = r9.endRestartGroup();
        if (r10 == null) goto L34;
        r10.updateScope(new TextKt$$ExternalSyntheticLambda9(r5, r6, r8));
        return;
    L34:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(-13499697, r1, -1, "androidx.compose.material.ProvideTextStyle (Text.kt:409)");
    L26:
        CompositionLocal r0 = LocalTextStyle;
        ComposerKt.sourceInformationMarkerStart(r9, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r4 = r9.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r9);
        int r11 = r1 & 112;
        CompositionLocalKt.CompositionLocalProvider(r0.provides(((TextStyle) r4).merge(r5)), r6, r9, r11 | ProvidedValue.$stable);
        if (ComposerKt.isTraceInProgress() == false) goto L30;
        ComposerKt.traceEventEnd();
        goto L30
    L20:
        r3 = false;
        goto L22
    L5:
        if (r9.changed(r5) == false) goto L7;
        int r12 = 4;
    L8:
        r1 = r12 | r8;
        goto L11
    L7:
        r12 = 2;
        goto L8
    }

    private static final AnnotatedString createTextWithLinkStyles(AnnotatedString r1, final TextLinkStyles r2) {
        return r1.mapAnnotations(new TextKt$$ExternalSyntheticLambda0(r2));
    }

    private static final AnnotatedString.Range createTextWithLinkStyles$lambda$15(TextLinkStyles r9, AnnotatedString.Range r10) {
        LinkAnnotation.Url r1 = (AnnotatedString.Annotation) r10.getItem();
        if ((r1 instanceof LinkAnnotation.Url) == false) goto L9;
        LinkAnnotation.Url r3 = r1;
        if (r3.getStyles() != null) goto L9;
        Intrinsics.checkNotNull(r10, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation.Url>");
        return AnnotatedString.Range.copy$default(r10, LinkAnnotation.Url.copy$default(r3, null, r9, null, 5, null), 0, 0, null, 14, null);
    L9:
        if ((r1 instanceof LinkAnnotation.Clickable) == false) goto L14;
        LinkAnnotation.Clickable r2 = (LinkAnnotation.Clickable) r1;
        if (r2.getStyles() != null) goto L14;
        Intrinsics.checkNotNull(r10, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation.Clickable>");
        return AnnotatedString.Range.copy$default(r10, LinkAnnotation.Clickable.copy$default(r2, null, r9, null, 5, null), 0, 0, null, 14, null);
    L14:
        return r10;
    }

    private static final TextLinkStyles rememberTextLinkStyles(Composer r25, int r26) {
        ComposerKt.sourceInformationMarkerStart(r25, 853203714, "C(rememberTextLinkStyles)432@19253L6,433@19279L159:Text.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(853203714, r26, -1, "androidx.compose.material.rememberTextLinkStyles (Text.kt:431)");
    L5:
        long r3 = MaterialTheme.INSTANCE.getColors(r25, 6).m2277getPrimary0d7_KjU();
        ComposerKt.sourceInformationMarkerStart(r25, -409980063, "CC(remember):Text.kt#9igjgp");
        boolean r1 = r25.changed(r3);
        Object r2 = r25.rememberedValue();
        if (r1 == false) goto L8;
    L9:
        TextLinkStyles r4 = new TextLinkStyles(new SpanStyle(r3, 0, null, null, null, null, null, 0, null, null, null, 0, TextDecoration.Companion.getUnderline(), null, null, null, 61438, null), null, null, null, 14, null);
        r25.updateRememberedValue(r4);
        r2 = r4;
    L10:
        TextLinkStyles r5 = (TextLinkStyles) r2;
        ComposerKt.sourceInformationMarkerEnd(r25);
        if (ComposerKt.isTraceInProgress() == false) goto L13;
        ComposerKt.traceEventEnd();
    L13:
        ComposerKt.sourceInformationMarkerEnd(r25);
        return r5;
    L8:
        if (r2 != Composer.Companion.getEmpty()) goto L10;
        goto L9
    }
}
