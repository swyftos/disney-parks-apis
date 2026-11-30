package androidx.compose.material;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: AndroidMenu.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aa\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001ak\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001ac\u0010\u0017\u001a\u00020\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u001f\"\u0014\u0010 \u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"DropdownMenu", "", "expanded", "", "onDismissRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "offset", "Landroidx/compose/ui/unit/DpOffset;", "properties", "Landroidx/compose/ui/window/PopupProperties;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "DropdownMenu-ILWXrKs", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "scrollState", "Landroidx/compose/foundation/ScrollState;", "DropdownMenu-4kj-_NE", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DropdownMenuItem", "onClick", "enabled", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Landroidx/compose/foundation/layout/RowScope;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DefaultMenuProperties", "getDefaultMenuProperties", "()Landroidx/compose/ui/window/PopupProperties;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AndroidMenu_androidKt {
    private static final PopupProperties DefaultMenuProperties = null;

    /* JADX INFO: renamed from: $r8$lambda$D8sWsitbQjfFKWKv4-V-M0FuFZs, reason: not valid java name */
    public static /* synthetic */ Unit m2170$r8$lambda$D8sWsitbQjfFKWKv4VM0FuFZs(Function0 r0, Modifier r1, boolean r2, PaddingValues r3, MutableInteractionSource r4, Function3 r5, int r6, int r7, Composer r8, int r9) {
        return DropdownMenuItem$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ Unit $r8$lambda$aVv0TxxD0eVs19YskgUk1Wdw_KA(boolean r0, Function0 r1, Modifier r2, long r3, PopupProperties r5, Function3 r6, int r7, int r8, Composer r9, int r10) {
        return DropdownMenu_ILWXrKs$lambda$0(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10);
    }

    /* JADX INFO: renamed from: $r8$lambda$iiOalxh9vID-01Nw6kd5QDvG48Q, reason: not valid java name */
    public static /* synthetic */ Unit m2171$r8$lambda$iiOalxh9vID01Nw6kd5QDvG48Q(MutableState r0, IntRect r1, IntRect r2) {
        return DropdownMenu_4kj__NE$lambda$4$lambda$3(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$lKFlBBnvkYtEs47eIItAYl0R89o(boolean r0, Function0 r1, Modifier r2, long r3, ScrollState r5, PopupProperties r6, Function3 r7, int r8, int r9, Composer r10, int r11) {
        return DropdownMenu_4kj__NE$lambda$5(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10, r11);
    }

    private static final Unit DropdownMenuItem$lambda$6(Function0 r10, Modifier r11, boolean r12, PaddingValues r13, MutableInteractionSource r14, Function3 r15, int r16, int r17, Composer r18, int r19) {
        DropdownMenuItem(r10, r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    private static final Unit DropdownMenu_4kj__NE$lambda$5(boolean r12, Function0 r13, Modifier r14, long r15, ScrollState r17, PopupProperties r18, Function3 r19, int r20, int r21, Composer r22, int r23) {
        m2172DropdownMenu4kj_NE(r12, r13, r14, r15, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit DropdownMenu_ILWXrKs$lambda$0(boolean r11, Function0 r12, Modifier r13, long r14, PopupProperties r16, Function3 r17, int r18, int r19, Composer r20, int r21) {
        m2173DropdownMenuILWXrKs(r11, r12, r13, r14, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced by a DropdownMenu function with a ScrollState parameter", replaceWith = @ReplaceWith(expression = "DropdownMenu(expanded,onDismissRequest, modifier, offset, rememberScrollState(), properties, content)", imports = {"androidx.compose.foundation.rememberScrollState"}))
    /* JADX INFO: renamed from: DropdownMenu-ILWXrKs, reason: not valid java name */
    public static final /* synthetic */ void m2173DropdownMenuILWXrKs(final boolean r25, final Function0 r26, Modifier r27, long r28, PopupProperties r30, final Function3 r31, Composer r32, final int r33, final int r34) {
        Composer r1 = r32.startRestartGroup(-2042390678);
        ComposerKt.sourceInformation(r1, "C(DropdownMenu)N(expanded,onDismissRequest,modifier,offset:c#ui.unit.DpOffset,properties,content)61@2359L21,56@2195L252:AndroidMenu.android.kt#jmzs0o");
        if ((r34 & 1) == 0) goto L5;
        int r2 = r33 | 6;
        boolean r9 = r25;
    L14:
        if ((r34 & 2) == 0) goto L16;
        r2 = r2 | 48;
        Function0 r10 = r26;
    L23:
        int r3 = r34 & 4;
        if (r3 == 0) goto L27;
        r2 = r2 | 384;
    L33:
        Modifier r5 = r27;
    L34:
        int r6 = r34 & 8;
        if (r6 == 0) goto L38;
        r2 = r2 | 3072;
    L44:
        int r7 = r34 & 16;
        if (r7 == 0) goto L48;
        r2 = r2 | 24576;
    L56:
        if ((r34 & 32) == 0) goto L59;
        r2 = r2 | 196608;
    L65:
        Function3 r14 = r31;
    L67:
        if ((74899 & r2) == 74898) goto L69;
        boolean r4 = true;
    L71:
        if (r1.shouldExecute(r4, r2 & 1) == false) goto L88;
        if (r3 == 0) goto L74;
        Modifier r11 = (Modifier) Modifier.Companion;
    L75:
        if (r6 == 0) goto L77;
        float r8 = 0;
        float r12 = Dp.constructor-impl(r8);
        float r13 = Dp.constructor-impl(r8);
        long r15 = Float.floatToRawIntBits(r12);
        long r16 = DpOffset.constructor-impl((((long) Float.floatToRawIntBits(r13)) & 4294967295L) | (r15 << 32));
    L78:
        if (r7 == 0) goto L80;
        PopupProperties r17 = new PopupProperties(true, false, false, false, 14, null);
    L82:
        if (ComposerKt.isTraceInProgress() == false) goto L84;
        ComposerKt.traceEventStart(-2042390678, r2, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:56)");
    L84:
        int r18 = r2 & 8190;
        int r19 = r2 << 3;
        Composer r110 = r1;
        m2172DropdownMenu4kj_NE(r9, r10, r11, r16, ScrollKt.rememberScrollState(0, r1, 0, 1), r17, r14, r110, (r18 | (458752 & r19)) | (r19 & 3670016), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L87;
        ComposerKt.traceEventEnd();
    L87:
        final Modifier r20 = r11;
        final long r21 = r16;
        final PopupProperties r22 = r17;
    L89:
        ScopeUpdateScope r111 = r110.endRestartGroup();
        if (r111 == null) goto L93;
        r111.updateScope(new AndroidMenu_androidKt$$ExternalSyntheticLambda3(r25, r26, r20, r21, r22, r31, r33, r34));
        return;
    L93:
        return;
    L80:
        r17 = r30;
        goto L82
    L77:
        r16 = r28;
        goto L78
    L74:
        r11 = r5;
        goto L75
    L88:
        r110 = r1;
        r110.skipToGroupEnd();
        r22 = r30;
        r20 = r5;
        r21 = r28;
        goto L89
    L69:
        r4 = false;
        goto L71
    L59:
        if ((r33 & 196608) != 0) goto L65;
        r14 = r31;
        if (r1.changedInstance(r14) == false) goto L63;
        int r112 = 131072;
    L64:
        r2 = r2 | r112;
        goto L67
    L63:
        r112 = 65536;
        goto L64
    L48:
        if ((r33 & 24576) != 0) goto L56;
        if (r1.changed(r30) == false) goto L52;
        int r113 = 16384;
    L53:
        r2 = r2 | r113;
        goto L56
    L52:
        r113 = 8192;
        goto L53
    L38:
        if ((r33 & 3072) != 0) goto L44;
        if (r1.changed(r28) == false) goto L42;
        int r23 = 2048;
    L43:
        r2 = r2 | r23;
        goto L44
    L42:
        r23 = 1024;
        goto L43
    L27:
        if ((r33 & 384) != 0) goto L33;
        r5 = r27;
        if (r1.changed(r5) == false) goto L31;
        int r24 = 256;
    L32:
        r2 = r2 | r24;
        goto L34
    L31:
        r24 = 128;
        goto L32
    L16:
        r10 = r26;
        if ((r33 & 48) != 0) goto L23;
        if (r1.changedInstance(r10) == false) goto L21;
        int r29 = 32;
    L22:
        r2 = r2 | r29;
        goto L23
    L21:
        r29 = 16;
        goto L22
    L5:
        r9 = r25;
        if ((r33 & 6) == 0) goto L8;
        r2 = r33;
        goto L14
    L8:
        if (r1.changed(r9) == false) goto L10;
        int r35 = 4;
    L11:
        r2 = r35 | r33;
        goto L14
    L10:
        r35 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: DropdownMenu-4kj-_NE, reason: not valid java name */
    public static final void m2172DropdownMenu4kj_NE(boolean r23, final Function0<Unit> r24, Modifier r25, long r26, ScrollState r28, PopupProperties r29, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r30, Composer r31, final int r32, final int r33) {
        Composer r5 = r31.startRestartGroup(1275450738);
        ComposerKt.sourceInformation(r5, "C(DropdownMenu)N(expanded,onDismissRequest,modifier,offset:c#ui.unit.DpOffset,scrollState,properties,content)76@2730L42:AndroidMenu.android.kt#jmzs0o");
        if ((r33 & 1) == 0) goto L5;
        int r1 = r32 | 6;
        boolean r8 = r23;
    L14:
        if ((r33 & 2) == 0) goto L17;
        r1 = r1 | 48;
    L24:
        int r6 = r33 & 4;
        if (r6 == 0) goto L28;
        r1 = r1 | 384;
    L34:
        Modifier r7 = r25;
    L35:
        int r10 = r33 & 8;
        if (r10 == 0) goto L39;
        r1 = r1 | 3072;
    L45:
        long r11 = r26;
    L47:
        if ((r32 & 24576) == 0) goto L49;
        ScrollState r13 = r28;
    L57:
        int r14 = r33 & 32;
        if (r14 == 0) goto L61;
        r1 = r1 | 196608;
    L67:
        PopupProperties r15 = r29;
    L69:
        if ((r33 & 64) == 0) goto L71;
        r1 = r1 | 1572864;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r4 = r30;
        char r34 = ' ';
    L78:
        int r18 = r1;
        if ((r1 & 599187) == 599186) goto L81;
        boolean r0 = true;
    L83:
        if (r5.shouldExecute(r0, r18 & 1) == false) goto L128;
        r5.startDefaults();
        ComposerKt.sourceInformation(r5, "122@5703L21");
        if ((r32 & 1) != 0) goto L87;
    L94:
        if (r6 == 0) goto L96;
        r7 = (Modifier) Modifier.Companion;
    L96:
        if (r10 == 0) goto L100;
        float r9 = 0;
        float r2 = Dp.constructor-impl(r9);
        float r12 = Dp.constructor-impl(r9);
        long r16 = Float.floatToRawIntBits(r2);
        r11 = DpOffset.constructor-impl((((long) Float.floatToRawIntBits(r12)) & 4294967295L) | (r16 << r34));
    L100:
        if ((r33 & 16) == 0) goto L102;
        int r3 = r18 & (-57345);
        r13 = ScrollKt.rememberScrollState(0, r5, 0, 1);
    L103:
        if (r14 != 0) goto L104;
    L92:
        final Modifier r21 = r7;
        final ScrollState r20 = r13;
        PopupProperties r17 = r15;
    L105:
        r5.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L108;
        ComposerKt.traceEventStart(1275450738, r3, -1, "androidx.compose.material.DropdownMenu (AndroidMenu.android.kt:75)");
    L108:
        ComposerKt.sourceInformationMarkerStart(r5, 1642488892, "CC(remember):AndroidMenu.android.kt#9igjgp");
        Object r19 = r5.rememberedValue();
        if (r19 != Composer.Companion.getEmpty()) goto L111;
        r19 = new MutableTransitionState(false);
        r5.updateRememberedValue(r19);
    L111:
        final MutableTransitionState r22 = (MutableTransitionState) r19;
        ComposerKt.sourceInformationMarkerEnd(r5);
        r22.setTargetState(Boolean.valueOf(r8));
        if (((Boolean) r22.getCurrentState()).booleanValue() == false) goto L114;
    L117:
        r5.startReplaceGroup(-622275818);
        ComposerKt.sourceInformation(r5, "80@2920L51,81@3007L7,83@3109L139,91@3420L283,87@3258L445");
        ComposerKt.sourceInformationMarkerStart(r5, 1642494981, "CC(remember):AndroidMenu.android.kt#9igjgp");
        Object r27 = r5.rememberedValue();
        if (r27 != Composer.Companion.getEmpty()) goto L120;
        r27 = SnapshotStateKt.mutableStateOf$default(TransformOrigin.box-impl(TransformOrigin.Companion.getCenter-SzJe1aQ()), null, 2, null);
        r5.updateRememberedValue(r27);
    L120:
        final MutableState r35 = (MutableState) r27;
        ComposerKt.sourceInformationMarkerEnd(r5);
        CompositionLocal r110 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r111 = r5.consume(r110);
        ComposerKt.sourceInformationMarkerEnd(r5);
        Density r112 = (Density) r111;
        ComposerKt.sourceInformationMarkerStart(r5, 1642501117, "CC(remember):AndroidMenu.android.kt#9igjgp");
        Object r36 = r5.rememberedValue();
        if (r36 != Composer.Companion.getEmpty()) goto L123;
        r36 = new AndroidMenu_androidKt$$ExternalSyntheticLambda1(r35);
        r5.updateRememberedValue(r36);
    L123:
        ComposerKt.sourceInformationMarkerEnd(r5);
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r210 = r4;
        AndroidPopup_androidKt.Popup(new DropdownMenuPositionProvider(r11, r112, (Function2) r36, null), r24, r17, ComposableLambdaKt.rememberComposableLambda(1788768427, true, new AndroidMenu_androidKt$DropdownMenu$2(r22, r35, r20, r21, r210), r5, 54), r5, ((r3 & 112) | 3072) | ((r3 >> 9) & 896), 0);
        r5.endReplaceGroup();
    L125:
        if (ComposerKt.isTraceInProgress() == false) goto L127;
        ComposerKt.traceEventEnd();
    L127:
        final PopupProperties r37 = r17;
        final ScrollState r38 = r20;
        final Modifier r39 = r21;
    L129:
        final long r40 = r11;
        ScopeUpdateScope r113 = r5.endRestartGroup();
        if (r113 == null) goto L133;
        final boolean r41 = r8;
        r113.updateScope(new AndroidMenu_androidKt$$ExternalSyntheticLambda2(r41, r24, r39, r40, r38, r37, r30, r32, r33));
        return;
    L133:
        return;
    L114:
        if (((Boolean) r22.getTargetState()).booleanValue() == true) goto L117;
        r5.startReplaceGroup(-621482032);
        r5.endReplaceGroup();
        goto L125
    L104:
        r17 = DefaultMenuProperties;
        r21 = r7;
        r20 = r13;
        goto L105
    L102:
        r3 = r18;
        goto L103
    L87:
        if (r5.getDefaultsInvalid() == true) goto L94;
        r5.skipToGroupEnd();
        if ((r33 & 16) == 0) goto L93;
        r3 = r18 & (-57345);
        goto L92
    L93:
        r21 = r7;
        r20 = r13;
        r17 = r15;
        r3 = r18;
        goto L105
    L128:
        r5.skipToGroupEnd();
        r39 = r7;
        r38 = r13;
        r37 = r15;
        goto L129
    L81:
        r0 = false;
        goto L83
    L71:
        r4 = r30;
        r34 = ' ';
        if ((r32 & 1572864) != 0) goto L78;
        if (r5.changedInstance(r4) == false) goto L76;
        int r114 = 1048576;
    L77:
        r1 = r1 | r114;
        goto L78
    L76:
        r114 = 524288;
        goto L77
    L61:
        if ((196608 & r32) != 0) goto L67;
        r15 = r29;
        if (r5.changed(r15) == false) goto L65;
        int r115 = 131072;
    L66:
        r1 = r1 | r115;
        goto L69
    L65:
        r115 = 65536;
        goto L66
    L49:
        if ((r33 & 16) != 0) goto L53;
        r13 = r28;
        if (r5.changed(r13) == false) goto L54;
        int r116 = 16384;
    L55:
        r1 = r1 | r116;
    L54:
        r116 = 8192;
        goto L55
    L53:
        r13 = r28;
        goto L54
    L39:
        if ((r32 & 3072) != 0) goto L45;
        r11 = r26;
        if (r5.changed(r11) == false) goto L43;
        int r117 = 2048;
    L44:
        r1 = r1 | r117;
        goto L47
    L43:
        r117 = 1024;
        goto L44
    L28:
        if ((r32 & 384) != 0) goto L34;
        r7 = r25;
        if (r5.changed(r7) == false) goto L32;
        int r118 = 256;
    L33:
        r1 = r1 | r118;
        goto L35
    L32:
        r118 = 128;
        goto L33
    L17:
        if ((r32 & 48) != 0) goto L24;
        if (r5.changedInstance(r24) == false) goto L21;
        int r42 = 32;
    L22:
        r1 = r1 | r42;
        goto L24
    L21:
        r42 = 16;
        goto L22
    L5:
        r8 = r23;
        if ((r32 & 6) == 0) goto L8;
        r1 = r32;
        goto L14
    L8:
        if (r5.changed(r8) == false) goto L10;
        int r43 = 4;
    L11:
        r1 = r43 | r32;
        goto L14
    L10:
        r43 = 2;
        goto L11
    }

    private static final Unit DropdownMenu_4kj__NE$lambda$4$lambda$3(MutableState r0, IntRect r1, IntRect r2) {
        r0.setValue(TransformOrigin.box-impl(MenuKt.calculateTransformOrigin(r1, r2)));
        return Unit.INSTANCE;
    }

    public static final void DropdownMenuItem(final Function0<Unit> r17, Modifier r18, boolean r19, PaddingValues r20, MutableInteractionSource r21, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r22, Composer r23, final int r24, final int r25) {
        Composer r14 = r23.startRestartGroup(670540513);
        ComposerKt.sourceInformation(r14, "C(DropdownMenuItem)N(onClick,modifier,enabled,contentPadding,interactionSource,content)112@3970L160:AndroidMenu.android.kt#jmzs0o");
        if ((r25 & 1) == 0) goto L5;
        int r1 = r24 | 6;
        Function0<Unit> r8 = r17;
    L13:
        int r2 = r25 & 2;
        if (r2 == 0) goto L17;
        r1 = r1 | 48;
    L23:
        Modifier r3 = r18;
    L24:
        int r4 = r25 & 4;
        if (r4 == 0) goto L28;
        r1 = r1 | 384;
    L34:
        boolean r5 = r19;
    L35:
        int r6 = r25 & 8;
        if (r6 == 0) goto L39;
        r1 = r1 | 3072;
    L46:
        int r10 = r25 & 16;
        if (r10 == 0) goto L50;
        r1 = r1 | 24576;
    L58:
        if ((r25 & 32) == 0) goto L60;
        r1 = r1 | 196608;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r13 = r22;
    L68:
        if ((74899 & r1) == 74898) goto L70;
        boolean r12 = true;
    L72:
        if (r14.shouldExecute(r12, r1 & 1) == false) goto L93;
        if (r2 == 0) goto L75;
        Modifier r9 = (Modifier) Modifier.Companion;
    L77:
        if (r4 == 0) goto L79;
        boolean r11 = true;
    L80:
        if (r6 == 0) goto L82;
        PaddingValues r15 = MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
    L83:
        if (r10 == 0) goto L85;
        MutableInteractionSource r16 = null;
    L87:
        if (ComposerKt.isTraceInProgress() == false) goto L89;
        ComposerKt.traceEventStart(670540513, r1, -1, "androidx.compose.material.DropdownMenuItem (AndroidMenu.android.kt:112)");
    L89:
        MenuKt.DropdownMenuItemContent(r8, r9, r11, r15, r16, r13, r14, r1 & 524286, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L92;
        ComposerKt.traceEventEnd();
    L92:
        final Modifier r7 = r9;
        final boolean r26 = r11;
        final PaddingValues r27 = r15;
        final MutableInteractionSource r28 = r16;
    L94:
        ScopeUpdateScope r29 = r14.endRestartGroup();
        if (r29 == null) goto L98;
        r29.updateScope(new AndroidMenu_androidKt$$ExternalSyntheticLambda0(r17, r7, r26, r27, r28, r22, r24, r25));
        return;
    L98:
        return;
    L85:
        r16 = r21;
        goto L87
    L82:
        r15 = r20;
        goto L83
    L79:
        r11 = r5;
        goto L80
    L75:
        r9 = r3;
        goto L77
    L93:
        r14.skipToGroupEnd();
        r27 = r20;
        r7 = r3;
        r26 = r5;
        r28 = r21;
        goto L94
    L70:
        r12 = false;
        goto L72
    L60:
        r13 = r22;
        if ((r24 & 196608) != 0) goto L68;
        if (r14.changedInstance(r13) == false) goto L65;
        int r110 = 131072;
    L66:
        r1 = r1 | r110;
        goto L68
    L65:
        r110 = 65536;
        goto L66
    L50:
        if ((r24 & 24576) != 0) goto L58;
        if (r14.changed(r21) == false) goto L54;
        int r111 = 16384;
    L55:
        r1 = r1 | r111;
        goto L58
    L54:
        r111 = 8192;
        goto L55
    L39:
        if ((r24 & 3072) != 0) goto L46;
        if (r14.changed(r20) == false) goto L43;
        int r112 = 2048;
    L44:
        r1 = r1 | r112;
        goto L46
    L43:
        r112 = 1024;
        goto L44
    L28:
        if ((r24 & 384) != 0) goto L34;
        r5 = r19;
        if (r14.changed(r5) == false) goto L32;
        int r30 = 256;
    L33:
        r1 = r1 | r30;
        goto L35
    L32:
        r30 = 128;
        goto L33
    L17:
        if ((r24 & 48) != 0) goto L23;
        r3 = r18;
        if (r14.changed(r3) == false) goto L21;
        int r31 = 32;
    L22:
        r1 = r1 | r31;
        goto L24
    L21:
        r31 = 16;
        goto L22
    L5:
        r8 = r17;
        if ((r24 & 6) == 0) goto L8;
        r1 = r24;
        goto L13
    L8:
        if (r14.changedInstance(r8) == false) goto L10;
        int r32 = 4;
    L11:
        r1 = r32 | r24;
        goto L13
    L10:
        r32 = 2;
        goto L11
    }

    static {
        DefaultMenuProperties = new PopupProperties(true, false, false, false, 14, null);
    }

    public static final PopupProperties getDefaultMenuProperties() {
        return DefaultMenuProperties;
    }
}
