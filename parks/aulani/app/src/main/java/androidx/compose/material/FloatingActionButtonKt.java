package androidx.compose.material;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001an\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0085\u0001\u0010\u0013\u001a\u00020\u00012\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00102\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\"\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001a\"\u0010\u0010\u001b\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001a\"\u0010\u0010\u001c\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001a\"\u0010\u0010\u001d\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001a¨\u0006\u001e"}, d2 = {"FloatingActionButton", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "elevation", "Landroidx/compose/material/FloatingActionButtonElevation;", "content", "Landroidx/compose/runtime/Composable;", "FloatingActionButton-bogVsAg", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material/FloatingActionButtonElevation;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ExtendedFloatingActionButton", "text", "icon", "ExtendedFloatingActionButton-wqdebIU", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material/FloatingActionButtonElevation;Landroidx/compose/runtime/Composer;II)V", "FabSize", "Landroidx/compose/ui/unit/Dp;", "F", "ExtendedFabSize", "ExtendedFabIconPadding", "ExtendedFabTextPadding", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FloatingActionButtonKt {
    private static final float ExtendedFabIconPadding = 0.0f;
    private static final float ExtendedFabSize = 0.0f;
    private static final float ExtendedFabTextPadding = 0.0f;
    private static final float FabSize = 0.0f;

    public static /* synthetic */ Unit $r8$lambda$6w_MWUkxUXuygdFBAfOhqN8bB7E(Function0 r0, Modifier r1, MutableInteractionSource r2, Shape r3, long r4, long r6, FloatingActionButtonElevation r8, Function2 r9, int r10, int r11, Composer r12, int r13) {
        return FloatingActionButton_bogVsAg$lambda$3(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$CjnQSU9u5_R4TJGZbcEV2dk0EaA(Function2 r0, Function0 r1, Modifier r2, Function2 r3, MutableInteractionSource r4, Shape r5, long r6, long r8, FloatingActionButtonElevation r10, int r11, int r12, Composer r13, int r14) {
        return ExtendedFloatingActionButton_wqdebIU$lambda$4(r0, r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14);
    }

    public static /* synthetic */ Unit $r8$lambda$VbdLRi1lctt9G2qHe84IXXyAxRM(SemanticsPropertyReceiver r0) {
        return FloatingActionButton_bogVsAg$lambda$2$lambda$1(r0);
    }

    private static final Unit ExtendedFloatingActionButton_wqdebIU$lambda$4(Function2 r15, Function0 r16, Modifier r17, Function2 r18, MutableInteractionSource r19, Shape r20, long r21, long r23, FloatingActionButtonElevation r25, int r26, int r27, Composer r28, int r29) {
        m2373ExtendedFloatingActionButtonwqdebIU(r15, r16, r17, r18, r19, r20, r21, r23, r25, r28, RecomposeScopeImplKt.updateChangedFlags(r26 | 1), r27);
        return Unit.INSTANCE;
    }

    private static final Unit FloatingActionButton_bogVsAg$lambda$3(Function0 r14, Modifier r15, MutableInteractionSource r16, Shape r17, long r18, long r20, FloatingActionButtonElevation r22, Function2 r23, int r24, int r25, Composer r26, int r27) {
        m2374FloatingActionButtonbogVsAg(r14, r15, r16, r17, r18, r20, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ float access$getExtendedFabIconPadding$p() {
        return ExtendedFabIconPadding;
    }

    public static final /* synthetic */ float access$getExtendedFabTextPadding$p() {
        return ExtendedFabTextPadding;
    }

    public static final /* synthetic */ float access$getFabSize$p() {
        return FabSize;
    }

    /* JADX INFO: renamed from: FloatingActionButton-bogVsAg, reason: not valid java name */
    public static final void m2374FloatingActionButtonbogVsAg(final Function0<Unit> r28, Modifier r29, MutableInteractionSource r30, Shape r31, long r32, long r34, FloatingActionButtonElevation r36, final Function2<? super Composer, ? super Integer, Unit> r37, Composer r38, final int r39, final int r40) {
        Composer r1 = r38.startRestartGroup(-482679837);
        ComposerKt.sourceInformation(r1, "C(FloatingActionButton)N(onClick,modifier,interactionSource,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation,content)95@4354L22,99@4501L28,101@4590L420,93@4280L730:FloatingActionButton.kt#jmzs0o");
        if ((r40 & 1) == 0) goto L5;
        int r2 = r39 | 6;
        Function0<Unit> r13 = r28;
    L13:
        int r3 = r40 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L24:
        int r5 = r40 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        MutableInteractionSource r6 = r30;
    L36:
        if ((r39 & 3072) == 0) goto L38;
        Shape r7 = r31;
    L47:
        if ((r39 & 24576) == 0) goto L49;
        long r8 = r32;
    L58:
        if ((196608 & r39) == 0) goto L60;
        final long r14 = r34;
    L69:
        if ((r39 & 1572864) != 0) goto L79;
        if ((r40 & 64) == 0) goto L73;
    L75:
        int r17 = 524288;
    L76:
        r2 = r2 | r17;
        goto L79
    L73:
        if (r1.changed(r36) == false) goto L75;
        r17 = 1048576;
    L79:
        if ((r40 & 128) == 0) goto L82;
        r2 = r2 | 12582912;
    L89:
        if ((4793491 & r2) == 4793490) goto L91;
        boolean r0 = true;
    L93:
        if (r1.shouldExecute(r0, r2 & 1) == false) goto L150;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "85@3859L6,86@3947L6,87@3991L32,88@4101L11");
        if ((r39 & 1) != 0) goto L97;
    L112:
        if (r3 == 0) goto L114;
        Modifier r4 = (Modifier) Modifier.Companion;
    L115:
        if (r5 == 0) goto L118;
        r6 = null;
    L118:
        if ((r40 & 8) == 0) goto L120;
        CornerBasedShape r9 = MaterialTheme.INSTANCE.getShapes(r1, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
        r2 = r2 & (-7169);
    L122:
        if ((r40 & 16) == 0) goto L124;
        long r10 = MaterialTheme.INSTANCE.getColors(r1, 6).m2279getSecondary0d7_KjU();
        r2 = r2 & (-57345);
    L126:
        if ((r40 & 32) == 0) goto L129;
        r14 = ColorsKt.m2295contentColorForek8zF_U(r10, r1, (r2 >> 12) & 14);
        r2 = r2 & (-458753);
    L129:
        if ((r40 & 64) == 0) goto L131;
        FloatingActionButtonElevation r11 = FloatingActionButtonDefaults.INSTANCE.m2370elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, r1, 24576, 15);
        Composer r12 = r1;
        r2 = r2 & (-3670017);
    L132:
        Shape r16 = r9;
        long r18 = r10;
        boolean r15 = false;
        int r19 = -482679837;
    L133:
        r12.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L137;
        ComposerKt.traceEventStart(r19, r2, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
    L137:
        if (r6 != null) goto L142;
        r12.startReplaceGroup(36083320);
        ComposerKt.sourceInformation(r12, "92@4236L39");
        ComposerKt.sourceInformationMarkerStart(r12, 1163978, "CC(remember):FloatingActionButton.kt#9igjgp");
        Object r20 = r12.rememberedValue();
        if (r20 != Composer.Companion.getEmpty()) goto L141;
        r20 = InteractionSourceKt.MutableInteractionSource();
        r12.updateRememberedValue(r20);
    L141:
        ComposerKt.sourceInformationMarkerEnd(r12);
        r12.endReplaceGroup();
        MutableInteractionSource r23 = (MutableInteractionSource) r20;
    L143:
        ComposerKt.sourceInformationMarkerStart(r12, 1167737, "CC(remember):FloatingActionButton.kt#9igjgp");
        Object r21 = r12.rememberedValue();
        if (r21 != Composer.Companion.getEmpty()) goto L146;
        r21 = new FloatingActionButtonKt$$ExternalSyntheticLambda0();
        r12.updateRememberedValue(r21);
    L146:
        ComposerKt.sourceInformationMarkerEnd(r12);
        long r110 = r14;
        Composer r25 = r12;
        SurfaceKt.m2515SurfaceLPr_se0(r13, SemanticsModifierKt.semantics$default(r4, r15, (Function1) r21, 1, null), false, r16, r18, r110, null, ((Dp) r11.elevation(r23, r12, (r2 >> 15) & 112).getValue()).unbox-impl(), r23, ComposableLambdaKt.rememberComposableLambda(-1823447062, true, new FloatingActionButtonKt$FloatingActionButton$2(r14, r37), r12, 54), r25, ((((r2 & 14) | 805306368) | (r2 & 7168)) | (57344 & r2)) | (r2 & 458752), 68);
        if (ComposerKt.isTraceInProgress() == false) goto L149;
        ComposerKt.traceEventEnd();
    L149:
        final Modifier r22 = r4;
        final FloatingActionButtonElevation r24 = r11;
        Composer r26 = r12;
        final MutableInteractionSource r27 = r6;
        final Shape r33 = r16;
        final long r35 = r18;
        final long r41 = r110;
    L151:
        ScopeUpdateScope r111 = r26.endRestartGroup();
        if (r111 == null) goto L155;
        r111.updateScope(new FloatingActionButtonKt$$ExternalSyntheticLambda1(r28, r22, r27, r33, r35, r41, r24, r37, r39, r40));
        return;
    L155:
        return;
    L142:
        r12.startReplaceGroup(1163327);
        r12.endReplaceGroup();
        r23 = r6;
        goto L143
    L131:
        r12 = r1;
        r11 = r36;
        goto L132
    L124:
        r10 = r8;
        goto L126
    L120:
        r9 = r7;
        goto L122
    L114:
        r4 = r29;
        goto L115
    L97:
        if (r1.getDefaultsInvalid() == true) goto L112;
        r1.skipToGroupEnd();
        if ((r40 & 8) == 0) goto L103;
        r2 = r2 & (-7169);
    L103:
        if ((r40 & 16) == 0) goto L106;
        r2 = r2 & (-57345);
    L106:
        if ((r40 & 32) == 0) goto L109;
        r2 = r2 & (-458753);
    L109:
        if ((r40 & 64) == 0) goto L111;
        r2 = r2 & (-3670017);
    L111:
        r4 = r29;
        r12 = r1;
        r16 = r7;
        r18 = r8;
        r15 = false;
        r19 = -482679837;
        r11 = r36;
        goto L133
    L150:
        r1.skipToGroupEnd();
        r22 = r29;
        r26 = r1;
        r27 = r6;
        r33 = r7;
        r35 = r8;
        r41 = r14;
        r24 = r36;
        goto L151
    L91:
        r0 = false;
        goto L93
    L82:
        if ((r39 & 12582912) != 0) goto L89;
        if (r1.changedInstance(r37) == false) goto L86;
        int r42 = 8388608;
    L87:
        r2 = r2 | r42;
        goto L89
    L86:
        r42 = 4194304;
        goto L87
    L60:
        if ((r40 & 32) != 0) goto L64;
        r14 = r34;
        if (r1.changed(r14) == false) goto L65;
        int r112 = 131072;
    L66:
        r2 = r2 | r112;
    L65:
        r112 = 65536;
        goto L66
    L64:
        r14 = r34;
        goto L65
    L49:
        if ((r40 & 16) != 0) goto L53;
        r8 = r32;
        if (r1.changed(r8) == false) goto L54;
        int r113 = 16384;
    L55:
        r2 = r2 | r113;
    L54:
        r113 = 8192;
        goto L55
    L53:
        r8 = r32;
        goto L54
    L38:
        if ((r40 & 8) != 0) goto L42;
        r7 = r31;
        if (r1.changed(r7) == false) goto L43;
        int r43 = 2048;
    L44:
        r2 = r2 | r43;
    L43:
        r43 = 1024;
        goto L44
    L42:
        r7 = r31;
        goto L43
    L28:
        if ((r39 & 384) != 0) goto L34;
        r6 = r30;
        if (r1.changed(r6) == false) goto L32;
        int r44 = 256;
    L33:
        r2 = r2 | r44;
        goto L36
    L32:
        r44 = 128;
        goto L33
    L17:
        if ((r39 & 48) != 0) goto L24;
        if (r1.changed(r29) == false) goto L21;
        int r45 = 32;
    L22:
        r2 = r2 | r45;
        goto L24
    L21:
        r45 = 16;
        goto L22
    L5:
        r13 = r28;
        if ((r39 & 6) == 0) goto L8;
        r2 = r39;
        goto L13
    L8:
        if (r1.changedInstance(r13) == false) goto L10;
        int r46 = 4;
    L11:
        r2 = r46 | r39;
        goto L13
    L10:
        r46 = 2;
        goto L11
    }

    private static final Unit FloatingActionButton_bogVsAg$lambda$2$lambda$1(SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setRole-kuIjeqM(r1, Role.Companion.getButton-o7Vup1c());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ExtendedFloatingActionButton-wqdebIU, reason: not valid java name */
    public static final void m2373ExtendedFloatingActionButtonwqdebIU(final Function2<? super Composer, ? super Integer, Unit> r27, final Function0<Unit> r28, Modifier r29, Function2<? super Composer, ? super Integer, Unit> r30, MutableInteractionSource r31, Shape r32, long r33, long r35, FloatingActionButtonElevation r37, Composer r38, final int r39, final int r40) {
        Composer r2 = r38.startRestartGroup(-1506973027);
        ComposerKt.sourceInformation(r2, "C(ExtendedFloatingActionButton)N(text,onClick,modifier,icon,interactionSource,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation)168@7792L442,160@7463L771:FloatingActionButton.kt#jmzs0o");
        if ((r40 & 1) == 0) goto L6;
        int r3 = r39 | 6;
    L14:
        if ((r40 & 2) == 0) goto L16;
        r3 = r3 | 48;
        Function0<Unit> r14 = r28;
    L23:
        int r4 = r40 & 4;
        if (r4 == 0) goto L27;
        r3 = r3 | 384;
    L33:
        Modifier r5 = r29;
    L34:
        int r6 = r40 & 8;
        if (r6 == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        final Function2<? super Composer, ? super Integer, Unit> r7 = r30;
    L45:
        int r8 = r40 & 16;
        if (r8 == 0) goto L49;
        r3 = r3 | 24576;
    L55:
        MutableInteractionSource r9 = r31;
    L57:
        if ((196608 & r39) == 0) goto L59;
        Shape r10 = r32;
    L68:
        if ((1572864 & r39) != 0) goto L78;
        if ((r40 & 64) == 0) goto L72;
    L74:
        int r15 = 524288;
    L75:
        r3 = r3 | r15;
        goto L78
    L72:
        if (r2.changed(r33) == false) goto L74;
        r15 = 1048576;
    L78:
        if ((r39 & 12582912) != 0) goto L88;
        if ((r40 & 128) == 0) goto L82;
    L84:
        int r11 = 4194304;
    L85:
        r3 = r3 | r11;
        goto L88
    L82:
        if (r2.changed(r35) == false) goto L84;
        r11 = 8388608;
    L88:
        if ((100663296 & r39) == 0) goto L90;
        final FloatingActionButtonElevation r12 = r37;
    L99:
        if ((r3 & 38347923) == 38347922) goto L101;
        boolean r0 = true;
    L103:
        if (r2.shouldExecute(r0, r3 & 1) == false) goto L153;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "155@7200L6,156@7288L6,157@7332L32,158@7442L11");
        if ((r39 & 1) != 0) goto L107;
    L123:
        if (r4 == 0) goto L126;
        r5 = (Modifier) Modifier.Companion;
    L126:
        if (r6 == 0) goto L128;
        r7 = null;
    L128:
        if (r8 == 0) goto L131;
        r9 = null;
    L131:
        if ((r40 & 32) == 0) goto L134;
        r3 = r3 & (-458753);
        r10 = MaterialTheme.INSTANCE.getShapes(r2, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
    L134:
        if ((r40 & 64) == 0) goto L136;
        int r1 = r3 & (-3670017);
        long r13 = MaterialTheme.INSTANCE.getColors(r2, 6).m2279getSecondary0d7_KjU();
    L138:
        if ((r40 & 128) == 0) goto L140;
        long r18 = ColorsKt.m2295contentColorForek8zF_U(r13, r2, (r1 >> 18) & 14);
        r1 = r1 & (-29360129);
    L142:
        if ((r40 & 256) == 0) goto L144;
        Composer r16 = r2;
        r1 = r1 & (-234881025);
        FloatingActionButtonElevation r22 = FloatingActionButtonDefaults.INSTANCE.m2370elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, r2, 24576, 15);
    L145:
        long r20 = r18;
        long r19 = r13;
        r3 = r1;
    L122:
        Shape r17 = r10;
        r16.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L149;
        ComposerKt.traceEventStart(-1506973027, r3, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
    L149:
        float r21 = ExtendedFabSize;
        int r23 = r3 >> 6;
        Composer r24 = r16;
        m2374FloatingActionButtonbogVsAg(r14, SizeKt.m1087sizeInqDBjuR0$default(r5, r21, r21, 0.0f, 0.0f, 12, null), r9, r17, r19, r20, r22, ComposableLambdaKt.rememberComposableLambda(-555697957, true, new FloatingActionButtonKt$ExtendedFloatingActionButton$1(r7, r27), r16, 54), r24, (((((12582912 | ((r3 >> 3) & 14)) | (r23 & 896)) | (r23 & 7168)) | (57344 & r23)) | (458752 & r23)) | (r23 & 3670016), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L152;
        ComposerKt.traceEventEnd();
    L152:
        final Modifier r25 = r5;
        Composer r26 = r16;
        final Function2<? super Composer, ? super Integer, Unit> r34 = r7;
        final MutableInteractionSource r36 = r9;
        final Shape r41 = r17;
        final long r42 = r19;
        final long r43 = r20;
        r12 = r22;
    L154:
        ScopeUpdateScope r110 = r26.endRestartGroup();
        if (r110 == null) goto L158;
        r110.updateScope(new FloatingActionButtonKt$$ExternalSyntheticLambda2(r27, r28, r25, r34, r36, r41, r42, r43, r12, r39, r40));
        return;
    L158:
        return;
    L144:
        r16 = r2;
        r22 = r12;
        goto L145
    L140:
        r18 = r35;
        goto L142
    L136:
        r1 = r3;
        r13 = r33;
        goto L138
    L107:
        if (r2.getDefaultsInvalid() == true) goto L123;
        r2.skipToGroupEnd();
        if ((r40 & 32) == 0) goto L113;
        r3 = r3 & (-458753);
    L113:
        if ((r40 & 64) == 0) goto L116;
        r3 = r3 & (-3670017);
    L116:
        if ((r40 & 128) == 0) goto L119;
        r3 = r3 & (-29360129);
    L119:
        if ((r40 & 256) == 0) goto L121;
        r3 = r3 & (-234881025);
    L121:
        r19 = r33;
        r20 = r35;
        r16 = r2;
        r9 = r9;
        r22 = r12;
        goto L122
    L153:
        r2.skipToGroupEnd();
        r25 = r5;
        r26 = r2;
        r34 = r7;
        r36 = r9;
        r41 = r10;
        r42 = r33;
        r43 = r35;
        goto L154
    L101:
        r0 = false;
        goto L103
    L90:
        if ((r40 & 256) != 0) goto L94;
        r12 = r37;
        if (r2.changed(r12) == false) goto L95;
        int r111 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r3 = r3 | r111;
    L95:
        r111 = 33554432;
        goto L96
    L94:
        r12 = r37;
        goto L95
    L59:
        if ((r40 & 32) != 0) goto L63;
        r10 = r32;
        if (r2.changed(r10) == false) goto L64;
        int r112 = 131072;
    L65:
        r3 = r3 | r112;
    L64:
        r112 = 65536;
        goto L65
    L63:
        r10 = r32;
        goto L64
    L49:
        if ((r39 & 24576) != 0) goto L55;
        r9 = r31;
        if (r2.changed(r9) == false) goto L53;
        int r113 = 16384;
    L54:
        r3 = r3 | r113;
        goto L57
    L53:
        r113 = 8192;
        goto L54
    L38:
        if ((r39 & 3072) != 0) goto L44;
        r7 = r30;
        if (r2.changedInstance(r7) == false) goto L42;
        int r44 = 2048;
    L43:
        r3 = r3 | r44;
        goto L45
    L42:
        r44 = 1024;
        goto L43
    L27:
        if ((r39 & 384) != 0) goto L33;
        r5 = r29;
        if (r2.changed(r5) == false) goto L31;
        int r45 = 256;
    L32:
        r3 = r3 | r45;
        goto L34
    L31:
        r45 = 128;
        goto L32
    L16:
        r14 = r28;
        if ((r39 & 48) != 0) goto L23;
        if (r2.changedInstance(r14) == false) goto L21;
        int r46 = 32;
    L22:
        r3 = r3 | r46;
        goto L23
    L21:
        r46 = 16;
        goto L22
    L6:
        if ((r39 & 6) == 0) goto L8;
        r3 = r39;
        goto L14
    L8:
        if (r2.changedInstance(r27) == false) goto L10;
        int r47 = 4;
    L11:
        r3 = r47 | r39;
        goto L14
    L10:
        r47 = 2;
        goto L11
    }

    static {
        FabSize = Dp.constructor-impl(56);
        ExtendedFabSize = Dp.constructor-impl(48);
        ExtendedFabIconPadding = Dp.constructor-impl(12);
        ExtendedFabTextPadding = Dp.constructor-impl(20);
    }
}
