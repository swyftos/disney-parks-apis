package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Badge.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u001aS\u0010\u0000\u001a\u00020\u00012\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\n\u001aO\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"\u0016\u0010\u0012\u001a\u00020\u0013X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015\"\u0016\u0010\u0017\u001a\u00020\u0013X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015\"\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001b\"\u0016\u0010\u001c\u001a\u00020\u0013X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001d\u0010\u0015\"\u0016\u0010\u001e\u001a\u00020\u0013X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001f\u0010\u0015\"\u0016\u0010 \u001a\u00020\u0013X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b!\u0010\u0015¨\u0006\""}, d2 = {"BadgedBox", "", "badge", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Badge", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "Landroidx/compose/foundation/layout/RowScope;", "Badge-eopBjH0", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BadgeRadius", "Landroidx/compose/ui/unit/Dp;", "getBadgeRadius", "()F", "F", "BadgeWithContentRadius", "getBadgeWithContentRadius", "BadgeContentFontSize", "Landroidx/compose/ui/unit/TextUnit;", "J", "BadgeWithContentHorizontalPadding", "getBadgeWithContentHorizontalPadding", "BadgeWithContentHorizontalOffset", "getBadgeWithContentHorizontalOffset", "BadgeHorizontalOffset", "getBadgeHorizontalOffset", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BadgeKt {
    private static final long BadgeContentFontSize = 0;
    private static final float BadgeHorizontalOffset = 0.0f;
    private static final float BadgeRadius = 0.0f;
    private static final float BadgeWithContentHorizontalOffset = 0.0f;
    private static final float BadgeWithContentHorizontalPadding = 0.0f;
    private static final float BadgeWithContentRadius = 0.0f;

    /* JADX INFO: renamed from: $r8$lambda$bH7-FgEkplfhtoAf8ABdVXfTiHM, reason: not valid java name */
    public static /* synthetic */ Unit m2205$r8$lambda$bH7FgEkplfhtoAf8ABdVXfTiHM(Modifier r0, long r1, long r3, Function3 r5, int r6, int r7, Composer r8, int r9) {
        return Badge_eopBjH0$lambda$4(r0, r1, r3, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ Unit $r8$lambda$cCqitIbx5MRVjDHhd65yQ9oZNw4(Function3 r0, Modifier r1, Function3 r2, int r3, int r4, Composer r5, int r6) {
        return BadgedBox$lambda$2(r0, r1, r2, r3, r4, r5, r6);
    }

    private static final Unit Badge_eopBjH0$lambda$4(Modifier r10, long r11, long r13, Function3 r15, int r16, int r17, Composer r18, int r19) {
        m2206BadgeeopBjH0(r10, r11, r13, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    private static final Unit BadgedBox$lambda$2(Function3 r6, Modifier r7, Function3 r8, int r9, int r10, Composer r11, int r12) {
        BadgedBox(r6, r7, r8, r11, RecomposeScopeImplKt.updateChangedFlags(r9 | 1), r10);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ long access$getBadgeContentFontSize$p() {
        return BadgeContentFontSize;
    }

    public static final void BadgedBox(final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> r17, Modifier r18, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> r19, Composer r20, final int r21, final int r22) {
        Composer r2 = r20.startRestartGroup(898422008);
        ComposerKt.sourceInformation(r2, "C(BadgedBox)N(badge,modifier,content)72@2860L1679,62@2549L1990:Badge.kt#jmzs0o");
        if ((r22 & 1) == 0) goto L6;
        int r5 = r21 | 6;
    L13:
        int r6 = r22 & 2;
        if (r6 == 0) goto L17;
        r5 = r5 | 48;
    L23:
        Modifier r7 = r18;
    L25:
        if ((r22 & 4) == 0) goto L28;
        r5 = r5 | 384;
    L35:
        if ((r5 & 147) == 146) goto L37;
        boolean r8 = true;
    L39:
        if (r2.shouldExecute(r8, r5 & 1) == false) goto L88;
        if (r6 == 0) goto L42;
        Modifier r9 = (Modifier) Modifier.Companion;
    L44:
        if (ComposerKt.isTraceInProgress() == false) goto L46;
        ComposerKt.traceEventStart(898422008, r5, -1, "androidx.compose.material.BadgedBox (Badge.kt:61)");
    L46:
        ComposerKt.sourceInformationMarkerStart(r2, 95139943, "CC(remember):Badge.kt#9igjgp");
        BadgeKt$BadgedBox$2$1 r0 = r2.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L49;
        r0 = BadgeKt$BadgedBox$2$1.INSTANCE;
        r2.updateRememberedValue(r0);
    L49:
        MeasurePolicy r1 = (MeasurePolicy) r0;
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerStart(r2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r10 = ComposablesKt.getCurrentCompositeKeyHash(r2, 0);
        CompositionLocalMap r11 = r2.getCurrentCompositionLocalMap();
        Modifier r12 = ComposedModifierKt.materializeModifier(r2, r9);
        Function0 r13 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r2.getApplier() instanceof Applier) == true) goto L52;
        ComposablesKt.invalidApplier();
    L52:
        r2.startReusableNode();
        if (r2.getInserting() == false) goto L55;
        r2.createNode(r13);
    L56:
        Composer r14 = Updater.constructor-impl(r2);
        Updater.set-impl(r14, r1, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r14, r11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r14.getInserting() == false) goto L59;
    L60:
        r14.updateRememberedValue(Integer.valueOf(r10));
        r14.apply(Integer.valueOf(r10), r3);
    L61:
        Updater.set-impl(r14, r12, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r2, 434732938, "C64@2579L162,69@2754L59:Badge.kt#jmzs0o");
        Modifier r4 = LayoutIdKt.layoutId(Modifier.Companion, "anchor");
        Alignment r15 = Alignment.Companion.getCenter();
        int r16 = ((r5 << 3) & 7168) | 54;
        ComposerKt.sourceInformationMarkerStart(r2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r23 = BoxKt.maybeCachedBoxMeasurePolicy(r15, false);
        ComposerKt.sourceInformationMarkerStart(r2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r110 = ComposablesKt.getCurrentCompositeKeyHash(r2, 0);
        CompositionLocalMap r24 = r2.getCurrentCompositionLocalMap();
        Modifier r25 = ComposedModifierKt.materializeModifier(r2, r4);
        Function0 r111 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r2.getApplier() instanceof Applier) == true) goto L64;
        ComposablesKt.invalidApplier();
    L64:
        r2.startReusableNode();
        if (r2.getInserting() == false) goto L67;
        r2.createNode(r111);
    L68:
        Composer r112 = Updater.constructor-impl(r2);
        Updater.set-impl(r112, r23, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r112, r24, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r26 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r112.getInserting() == false) goto L71;
    L72:
        r112.updateRememberedValue(Integer.valueOf(r110));
        r112.apply(Integer.valueOf(r110), r26);
    L73:
        Updater.set-impl(r112, r25, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        r19.invoke(BoxScopeInstance.INSTANCE, r2, Integer.valueOf(((r16 >> 6) & 112) | 6));
        ComposerKt.sourceInformationMarkerEnd(r2);
        r2.endNode();
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        Modifier r27 = LayoutIdKt.layoutId(Modifier.Companion, "badge");
        int r28 = ((r5 << 9) & 7168) | 6;
        ComposerKt.sourceInformationMarkerStart(r2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r29 = ComposablesKt.getCurrentCompositeKeyHash(r2, 0);
        CompositionLocalMap r114 = r2.getCurrentCompositionLocalMap();
        Modifier r30 = ComposedModifierKt.materializeModifier(r2, r27);
        Function0 r115 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r2.getApplier() instanceof Applier) == true) goto L76;
        ComposablesKt.invalidApplier();
    L76:
        r2.startReusableNode();
        if (r2.getInserting() == false) goto L79;
        r2.createNode(r115);
    L80:
        Composer r116 = Updater.constructor-impl(r2);
        Updater.set-impl(r116, r113, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r116, r114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r116.getInserting() == false) goto L83;
    L84:
        r116.updateRememberedValue(Integer.valueOf(r29));
        r116.apply(Integer.valueOf(r29), r117);
    L85:
        Updater.set-impl(r116, r30, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        r17.invoke(BoxScopeInstance.INSTANCE, r2, Integer.valueOf(((r28 >> 6) & 112) | 6));
        ComposerKt.sourceInformationMarkerEnd(r2);
        r2.endNode();
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        r2.endNode();
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        if (ComposerKt.isTraceInProgress() == false) goto L89;
        ComposerKt.traceEventEnd();
    L89:
        ScopeUpdateScope r31 = r2.endRestartGroup();
        if (r31 == null) goto L93;
        final Modifier r32 = r9;
        r31.updateScope(new BadgeKt$$ExternalSyntheticLambda0(r17, r32, r19, r21, r22));
        return;
    L93:
        return;
    L83:
        if (Intrinsics.areEqual(r116.rememberedValue(), Integer.valueOf(r29)) == true) goto L85;
    L79:
        r2.useNode();
        goto L80
    L71:
        if (Intrinsics.areEqual(r112.rememberedValue(), Integer.valueOf(r110)) == true) goto L73;
    L67:
        r2.useNode();
        goto L68
    L59:
        if (Intrinsics.areEqual(r14.rememberedValue(), Integer.valueOf(r10)) == true) goto L61;
    L55:
        r2.useNode();
        goto L56
    L42:
        r9 = r7;
        goto L44
    L88:
        r2.skipToGroupEnd();
        r9 = r7;
        goto L89
    L37:
        r8 = false;
        goto L39
    L28:
        if ((r21 & 384) != 0) goto L35;
        if (r2.changedInstance(r19) == false) goto L32;
        int r33 = 256;
    L33:
        r5 = r5 | r33;
        goto L35
    L32:
        r33 = 128;
        goto L33
    L17:
        if ((r21 & 48) != 0) goto L23;
        r7 = r18;
        if (r2.changed(r7) == false) goto L21;
        int r34 = 32;
    L22:
        r5 = r5 | r34;
        goto L25
    L21:
        r34 = 16;
        goto L22
    L6:
        if ((r21 & 6) == 0) goto L8;
        r5 = r21;
        goto L13
    L8:
        if (r2.changedInstance(r17) == false) goto L10;
        int r35 = 4;
    L11:
        r5 = r35 | r21;
        goto L13
    L10:
        r35 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: Badge-eopBjH0, reason: not valid java name */
    public static final void m2206BadgeeopBjH0(Modifier r16, long r17, long r19, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r21, Composer r22, final int r23, final int r24) {
        Composer r1 = r22.startRestartGroup(-1356170301);
        ComposerKt.sourceInformation(r1, "C(Badge)N(modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,content)134@5510L722:Badge.kt#jmzs0o");
        int r2 = r24 & 1;
        if (r2 == 0) goto L6;
        int r5 = r23 | 6;
        Modifier r4 = r16;
    L14:
        if ((r23 & 48) != 0) goto L22;
        long r8 = r17;
        if ((r24 & 2) == 0) goto L18;
    L20:
        int r6 = 16;
    L21:
        r5 = r5 | r6;
    L24:
        if ((r23 & 384) != 0) goto L32;
        long r10 = r19;
        if ((r24 & 4) == 0) goto L28;
    L30:
        int r7 = 128;
    L31:
        r5 = r5 | r7;
    L33:
        int r9 = r24 & 8;
        if (r9 == 0) goto L37;
        r5 = r5 | 3072;
    L43:
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r12 = r21;
    L45:
        if ((r5 & 1171) == 1170) goto L47;
        boolean r13 = true;
    L49:
        if (r1.shouldExecute(r13, r5 & 1) == false) goto L98;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "126@5221L6,127@5261L32");
        if ((r23 & 1) != 0) goto L53;
    L62:
        if (r2 == 0) goto L64;
        Modifier r3 = (Modifier) Modifier.Companion;
    L66:
        if ((r24 & 2) == 0) goto L69;
        r8 = MaterialTheme.INSTANCE.getColors(r1, 6).m2271getError0d7_KjU();
        r5 = r5 & (-113);
    L69:
        if ((r24 & 4) == 0) goto L71;
        r10 = ColorsKt.m2295contentColorForek8zF_U(r8, r1, (r5 >> 3) & 14);
        r5 = r5 & (-897);
    L71:
        if (r9 == 0) goto L73;
        r12 = null;
    L73:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L76;
        ComposerKt.traceEventStart(-1356170301, r5, -1, "androidx.compose.material.Badge (Badge.kt:129)");
    L76:
        if (r12 == null) goto L78;
        float r0 = BadgeWithContentRadius;
    L79:
        RoundedCornerShape r11 = RoundedCornerShapeKt.m1452RoundedCornerShape0680j_4(r0);
        float r14 = r0 * 2;
        RoundedCornerShape r15 = r11;
        Modifier r18 = PaddingKt.m1026paddingVpY3zN4$default(ClipKt.clip(BackgroundKt.m348backgroundbw27NRU(SizeKt.m1067defaultMinSizeVpY3zN4(r3, Dp.constructor-impl(r14), Dp.constructor-impl(r14)), r8, r15), r15), BadgeWithContentHorizontalPadding, 0.0f, 2, null);
        Alignment.Vertical r20 = Alignment.Companion.getCenterVertically();
        Arrangement.HorizontalOrVertical r25 = Arrangement.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
        MeasurePolicy r26 = RowKt.rowMeasurePolicy(r25, r20, r1, 54);
        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r27 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
        CompositionLocalMap r28 = r1.getCurrentCompositionLocalMap();
        Modifier r29 = ComposedModifierKt.materializeModifier(r1, r18);
        Function0 r110 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L82;
        ComposablesKt.invalidApplier();
    L82:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L85;
        r1.createNode(r110);
    L86:
        Composer r30 = Updater.constructor-impl(r1);
        Updater.set-impl(r30, r26, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r30, r28, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r31 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r30.getInserting() == false) goto L89;
    L90:
        r30.updateRememberedValue(Integer.valueOf(r27));
        r30.apply(Integer.valueOf(r27), r31);
    L91:
        Updater.set-impl(r30, r29, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, -407735110, "C101@5232L9:Row.kt#2w3rfo");
        final RowScopeInstance r32 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, 749620787, "C:Badge.kt#jmzs0o");
        if (r12 == null) goto L94;
        r1.startReplaceGroup(749640967);
        ComposerKt.sourceInformation(r1, "145@6030L186,145@5964L252");
        CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.box-impl(r10)), ComposableLambdaKt.rememberComposableLambda(1185347010, true, new BadgeKt$Badge$1$1(r12, r32), r1, 54), r1, ProvidedValue.$stable | 48);
        r1.endReplaceGroup();
    L95:
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L99;
        ComposerKt.traceEventEnd();
    L99:
        final long r33 = r10;
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r34 = r12;
        ScopeUpdateScope r111 = r1.endRestartGroup();
        if (r111 == null) goto L103;
        final Modifier r35 = r3;
        final long r36 = r8;
        r111.updateScope(new BadgeKt$$ExternalSyntheticLambda1(r35, r36, r33, r34, r23, r24));
        return;
    L103:
        return;
    L94:
        r1.startReplaceGroup(749906203);
        r1.endReplaceGroup();
        goto L95
    L89:
        if (Intrinsics.areEqual(r30.rememberedValue(), Integer.valueOf(r27)) == true) goto L91;
    L85:
        r1.useNode();
        goto L86
    L78:
        r0 = BadgeRadius;
        goto L79
    L64:
        r3 = r4;
        goto L66
    L53:
        if (r1.getDefaultsInvalid() == true) goto L62;
        r1.skipToGroupEnd();
        if ((r24 & 2) == 0) goto L59;
        r5 = r5 & (-113);
    L59:
        if ((r24 & 4) == 0) goto L61;
        r5 = r5 & (-897);
    L61:
        r3 = r4;
        goto L73
    L98:
        r1.skipToGroupEnd();
        r3 = r4;
        goto L99
    L47:
        r13 = false;
        goto L49
    L37:
        if ((r23 & 3072) != 0) goto L43;
        r12 = r21;
        if (r1.changedInstance(r12) == false) goto L41;
        int r112 = 2048;
    L42:
        r5 = r5 | r112;
        goto L45
    L41:
        r112 = 1024;
        goto L42
    L28:
        if (r1.changed(r10) == false) goto L30;
        r7 = 256;
        goto L31
    L32:
        r10 = r19;
        goto L33
    L18:
        if (r1.changed(r8) == false) goto L20;
        r6 = 32;
        goto L21
    L22:
        r8 = r17;
        goto L24
    L6:
        if ((r23 & 6) != 0) goto L12;
        r4 = r16;
        if (r1.changed(r4) == false) goto L10;
        int r37 = 4;
    L11:
        r5 = r37 | r23;
        goto L14
    L10:
        r37 = 2;
        goto L11
    L12:
        r4 = r16;
        r5 = r23;
        goto L14
    }

    public static final float getBadgeRadius() {
        return BadgeRadius;
    }

    public static final float getBadgeWithContentRadius() {
        return BadgeWithContentRadius;
    }

    public static final float getBadgeWithContentHorizontalPadding() {
        return BadgeWithContentHorizontalPadding;
    }

    public static final float getBadgeWithContentHorizontalOffset() {
        return BadgeWithContentHorizontalOffset;
    }

    public static final float getBadgeHorizontalOffset() {
        return BadgeHorizontalOffset;
    }

    static {
        float r0 = 4;
        BadgeRadius = Dp.constructor-impl(r0);
        BadgeWithContentRadius = Dp.constructor-impl(8);
        BadgeContentFontSize = TextUnitKt.getSp(10);
        BadgeWithContentHorizontalPadding = Dp.constructor-impl(r0);
        BadgeWithContentHorizontalOffset = Dp.constructor-impl(-Dp.constructor-impl(6));
        BadgeHorizontalOffset = Dp.constructor-impl(-Dp.constructor-impl(r0));
    }
}
