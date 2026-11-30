package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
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
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a\u008f\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a\u008f\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a\u008f\u0001\u0010\u001b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u0019¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"Button", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "elevation", "Landroidx/compose/material/ButtonElevation;", "shape", "Landroidx/compose/ui/graphics/Shape;", OutlinedTextFieldKt.BorderId, "Landroidx/compose/foundation/BorderStroke;", "colors", "Landroidx/compose/material/ButtonColors;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/ButtonElevation;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/material/ButtonColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "OutlinedButton", "TextButton", "material", "contentColor", "Landroidx/compose/ui/graphics/Color;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ButtonKt {
    /* JADX INFO: renamed from: $r8$lambda$WSlLYN-XBiX91CY-r6MDN2SMu4w, reason: not valid java name */
    public static /* synthetic */ Unit m2252$r8$lambda$WSlLYNXBiX91CYr6MDN2SMu4w(SemanticsPropertyReceiver r0) {
        return Button$lambda$3$lambda$2(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$k1JWp7AA2sIUNc3IpmChCbNFius(Function0 r0, Modifier r1, boolean r2, MutableInteractionSource r3, ButtonElevation r4, Shape r5, BorderStroke r6, ButtonColors r7, PaddingValues r8, Function3 r9, int r10, int r11, Composer r12, int r13) {
        return Button$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    private static final Unit Button$lambda$4(Function0 r14, Modifier r15, boolean r16, MutableInteractionSource r17, ButtonElevation r18, Shape r19, BorderStroke r20, ButtonColors r21, PaddingValues r22, Function3 r23, int r24, int r25, Composer r26, int r27) {
        Button(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ long access$Button$lambda$1(State r2) {
        return Button$lambda$1(r2);
    }

    /* JADX WARN: Type inference failed for: r6v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    public static final void Button(final Function0<Unit> r30, Modifier r31, boolean r32, MutableInteractionSource r33, ButtonElevation r34, Shape r35, BorderStroke r36, ButtonColors r37, PaddingValues r38, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r39, Composer r40, final int r41, final int r42) {
        Composer r7 = r40.startRestartGroup(-1084573925);
        ComposerKt.sourceInformation(r7, "C(Button)N(onClick,modifier,enabled,interactionSource,elevation,shape,border,colors,contentPadding,content)108@5157L21,111@5257L22,114@5354L24,119@5603L646,109@5183L1066:Button.kt#jmzs0o");
        if ((r42 & 1) == 0) goto L6;
        int r1 = r41 | 6;
    L13:
        int r2 = r42 & 2;
        if (r2 == 0) goto L17;
        r1 = r1 | 48;
    L23:
        Modifier r3 = r31;
    L24:
        int r4 = r42 & 4;
        if (r4 == 0) goto L28;
        r1 = r1 | 384;
    L34:
        boolean r5 = r32;
    L35:
        int r6 = r42 & 8;
        if (r6 == 0) goto L39;
        r1 = r1 | 3072;
    L45:
        MutableInteractionSource r8 = r33;
    L47:
        if ((r41 & 24576) == 0) goto L49;
        ButtonElevation r9 = r34;
    L58:
        if ((196608 & r41) != 0) goto L68;
        if ((r42 & 32) != 0) goto L65;
        if (r7.changed(r35) == false) goto L65;
        int r15 = 131072;
    L66:
        r1 = r1 | r15;
    L65:
        r15 = 65536;
    L68:
        int r16 = r42 & 64;
        if (r16 == 0) goto L72;
        r1 = r1 | 1572864;
    L79:
        if ((r41 & 12582912) != 0) goto L89;
        if ((r42 & 128) != 0) goto L86;
        if (r7.changed(r37) == false) goto L86;
        int r17 = 8388608;
    L87:
        r1 = r1 | r17;
    L86:
        r17 = 4194304;
    L89:
        int r14 = r42 & 256;
        if (r14 == 0) goto L93;
        r1 = r1 | 100663296;
    L101:
        if ((r42 & 512) == 0) goto L104;
        r1 = r1 | 805306368;
    L110:
        int r0 = r1;
        if ((306783379 & r0) == 306783378) goto L113;
        boolean r10 = true;
    L115:
        if (r7.shouldExecute(r10, r0 & 1) == false) goto L185;
        r7.startDefaults();
        ComposerKt.sourceInformation(r7, "99@4736L11,100@4782L6,102@4872L14");
        if ((r41 & 1) != 0) goto L119;
    L132:
        if (r2 == 0) goto L134;
        Modifier r11 = (Modifier) Modifier.Companion;
    L135:
        if (r4 == 0) goto L137;
        boolean r28 = true;
    L138:
        if (r6 == 0) goto L140;
        MutableInteractionSource r29 = null;
    L142:
        if ((r42 & 16) == 0) goto L144;
        int r12 = r0 & (-57345);
        r9 = ButtonDefaults.INSTANCE.m2243elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, r7, 196608, 31);
    L146:
        if ((r42 & 32) == 0) goto L148;
        CornerBasedShape r13 = MaterialTheme.INSTANCE.getShapes(r7, 6).getSmall();
        r12 = r12 & (-458753);
    L149:
        if (r16 == 0) goto L151;
        BorderStroke r18 = null;
    L153:
        if ((r42 & 128) == 0) goto L155;
        boolean r19 = false;
        ButtonColors r20 = ButtonDefaults.INSTANCE.m2242buttonColorsro_MJ88(0, 0, 0, 0, r7, 24576, 15);
        Composer r21 = r7;
        r12 = r12 & (-29360129);
    L156:
        if (r14 == 0) goto L158;
        final PaddingValues r22 = ButtonDefaults.INSTANCE.getContentPadding();
    L159:
        Shape r110 = r13;
        BorderStroke r23 = r18;
        boolean r111 = r28;
        r3 = r11;
        int r24 = r12;
        ?? r25 = r19;
    L160:
        r21.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L164;
        ComposerKt.traceEventStart(-1084573925, r24, -1, "androidx.compose.material.Button (Button.kt:105)");
    L164:
        if (r29 != null) goto L169;
        r21.startReplaceGroup(497772480);
        ComposerKt.sourceInformation(r21, "107@5086L39");
        ComposerKt.sourceInformationMarkerStart(r21, 1401530498, "CC(remember):Button.kt#9igjgp");
        Object r26 = r21.rememberedValue();
        if (r26 != Composer.Companion.getEmpty()) goto L168;
        r26 = InteractionSourceKt.MutableInteractionSource();
        r21.updateRememberedValue(r26);
    L168:
        ComposerKt.sourceInformationMarkerEnd(r21);
        r21.endReplaceGroup();
        MutableInteractionSource r27 = (MutableInteractionSource) r26;
    L170:
        int r43 = r24 >> 6;
        int r112 = (r43 & 14) | ((r24 >> 18) & 112);
        final State<Color> r113 = r20.contentColor(r111, r21, r112);
        ComposerKt.sourceInformationMarkerStart(r21, 1401535953, "CC(remember):Button.kt#9igjgp");
        Object r44 = r21.rememberedValue();
        if (r44 != Composer.Companion.getEmpty()) goto L173;
        r44 = new ButtonKt$$ExternalSyntheticLambda0();
        r21.updateRememberedValue(r44);
    L173:
        ComposerKt.sourceInformationMarkerEnd(r21);
        State<Dp> r45 = null;
        Modifier r46 = SemanticsModifierKt.semantics$default(r3, r25, (Function1) r44, 1, null);
        long r114 = ((Color) r20.backgroundColor(r111, r21, r112).getValue()).unbox-impl();
        long r210 = Color.copy-wmQWz5c$default(Button$lambda$1(r113), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
        if (r9 != null) goto L176;
        r21.startReplaceGroup(498179137);
    L177:
        r21.endReplaceGroup();
        if (r45 == null) goto L180;
        float r47 = ((Dp) r45.getValue()).unbox-impl();
    L181:
        Composer r211 = r21;
        SurfaceKt.m2515SurfaceLPr_se0(r30, r46, r111, r110, r114, r210, r23, r47, r27, ComposableLambdaKt.rememberComposableLambda(-20345758, true, new AnonymousClass2(r113, r22, r39), r21, 54), r211, ((r43 & 7168) | (((r24 & 14) | 805306368) | (r24 & 896))) | (r24 & 3670016), 0);
        Composer r212 = r211;
        if (ComposerKt.isTraceInProgress() == false) goto L184;
        ComposerKt.traceEventEnd();
    L184:
        ButtonElevation r48 = r9;
        final PaddingValues r49 = r22;
        final ButtonElevation r50 = r48;
        final Modifier r51 = r3;
        final ButtonColors r52 = r20;
        final boolean r53 = r111;
        final Shape r54 = r110;
        final BorderStroke r55 = r23;
        final MutableInteractionSource r56 = r29;
    L186:
        ScopeUpdateScope r115 = r212.endRestartGroup();
        if (r115 == null) goto L190;
        r115.updateScope(new ButtonKt$$ExternalSyntheticLambda1(r30, r51, r53, r56, r50, r54, r55, r52, r49, r39, r41, r42));
        return;
    L190:
        return;
    L180:
        r47 = Dp.constructor-impl((float) r25);
        goto L181
    L176:
        r21.startReplaceGroup(1401543616);
        ComposerKt.sourceInformation(r21, "117@5496L37");
        r45 = r9.elevation(r111, r27, r21, r43 & 910);
        goto L177
    L169:
        r21.startReplaceGroup(1401529847);
        r21.endReplaceGroup();
        r27 = r29;
        goto L170
    L158:
        r22 = r38;
        goto L159
    L155:
        r21 = r7;
        r19 = false;
        r20 = r37;
        goto L156
    L151:
        r18 = r36;
        goto L153
    L148:
        r13 = r35;
        goto L149
    L144:
        r12 = r0;
        goto L146
    L140:
        r29 = r8;
        goto L142
    L137:
        r28 = r5;
        goto L138
    L134:
        r11 = r3;
        goto L135
    L119:
        if (r7.getDefaultsInvalid() == true) goto L132;
        r7.skipToGroupEnd();
        if ((r42 & 16) == 0) goto L124;
        r24 = r0 & (-57345);
    L126:
        if ((r42 & 32) == 0) goto L129;
        r24 = r24 & (-458753);
    L129:
        if ((r42 & 128) == 0) goto L131;
        r24 = r24 & (-29360129);
    L131:
        r110 = r35;
        r23 = r36;
        r111 = r5;
        r29 = r8;
        r25 = 0;
        r22 = r38;
        r21 = r7;
        r20 = r37;
        goto L160
    L124:
        r24 = r0;
        goto L126
    L185:
        r212 = r7;
        r212.skipToGroupEnd();
        r54 = r35;
        r55 = r36;
        r51 = r3;
        r53 = r5;
        r56 = r8;
        r50 = r9;
        r52 = r37;
        r49 = r38;
        goto L186
    L113:
        r10 = false;
        goto L115
    L104:
        if ((r41 & 805306368) != 0) goto L110;
        if (r7.changedInstance(r39) == false) goto L108;
        int r57 = 536870912;
    L109:
        r1 = r1 | r57;
        goto L110
    L108:
        r57 = 268435456;
        goto L109
    L93:
        if ((r41 & 100663296) != 0) goto L101;
        if (r7.changed(r38) == false) goto L97;
        int r116 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r1 = r1 | r116;
        goto L101
    L97:
        r116 = 33554432;
        goto L98
    L72:
        if ((r41 & 1572864) != 0) goto L79;
        if (r7.changed(r36) == false) goto L76;
        int r117 = 1048576;
    L77:
        r1 = r1 | r117;
        goto L79
    L76:
        r117 = 524288;
        goto L77
    L49:
        if ((r42 & 16) != 0) goto L53;
        r9 = r34;
        if (r7.changed(r9) == false) goto L54;
        int r118 = 16384;
    L55:
        r1 = r1 | r118;
    L54:
        r118 = 8192;
        goto L55
    L53:
        r9 = r34;
        goto L54
    L39:
        if ((r41 & 3072) != 0) goto L45;
        r8 = r33;
        if (r7.changed(r8) == false) goto L43;
        int r58 = 2048;
    L44:
        r1 = r1 | r58;
        goto L47
    L43:
        r58 = 1024;
        goto L44
    L28:
        if ((r41 & 384) != 0) goto L34;
        r5 = r32;
        if (r7.changed(r5) == false) goto L32;
        int r59 = 256;
    L33:
        r1 = r1 | r59;
        goto L35
    L32:
        r59 = 128;
        goto L33
    L17:
        if ((r41 & 48) != 0) goto L23;
        r3 = r31;
        if (r7.changed(r3) == false) goto L21;
        int r60 = 32;
    L22:
        r1 = r1 | r60;
        goto L24
    L21:
        r60 = 16;
        goto L22
    L6:
        if ((r41 & 6) == 0) goto L8;
        r1 = r41;
        goto L13
    L8:
        if (r7.changedInstance(r30) == false) goto L10;
        int r61 = 4;
    L11:
        r1 = r61 | r41;
        goto L13
    L10:
        r61 = 2;
        goto L11
    }

    private static final Unit Button$lambda$3$lambda$2(SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setRole-kuIjeqM(r1, Role.Companion.getButton-o7Vup1c());
        return Unit.INSTANCE;
    }

    public static final void OutlinedButton(Function0<Unit> r19, Modifier r20, boolean r21, MutableInteractionSource r22, ButtonElevation r23, Shape r24, BorderStroke r25, ButtonColors r26, PaddingValues r27, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r28, Composer r29, int r30, int r31) {
        ComposerKt.sourceInformationMarkerStart(r29, -1445054947, "C(OutlinedButton)N(onClick,modifier,enabled,interactionSource,elevation,shape,border,colors,contentPadding,content)175@8304L6,176@8361L14,177@8419L22,181@8564L315:Button.kt#jmzs0o");
        if ((r31 & 2) == 0) goto L5;
        Modifier r13 = (Modifier) Modifier.Companion;
    L7:
        if ((r31 & 4) == 0) goto L9;
        boolean r14 = true;
    L11:
        if ((r31 & 8) == 0) goto L13;
        MutableInteractionSource r15 = null;
    L15:
        if ((r31 & 16) == 0) goto L17;
        ButtonElevation r16 = null;
    L19:
        if ((r31 & 32) == 0) goto L21;
        Shape r17 = MaterialTheme.INSTANCE.getShapes(r29, 6).getSmall();
    L23:
        if ((r31 & 64) == 0) goto L25;
        BorderStroke r18 = ButtonDefaults.INSTANCE.getOutlinedBorder(r29, 6);
    L27:
        if ((r31 & 128) == 0) goto L29;
        ButtonColors r7 = ButtonDefaults.INSTANCE.m2250outlinedButtonColorsRGew2ao(0, 0, 0, r29, 3072, 7);
    L31:
        if ((r31 & 256) == 0) goto L33;
        PaddingValues r8 = ButtonDefaults.INSTANCE.getContentPadding();
    L35:
        if (ComposerKt.isTraceInProgress() == false) goto L37;
        ComposerKt.traceEventStart(-1445054947, r30, -1, "androidx.compose.material.OutlinedButton (Button.kt:181)");
    L37:
        Button(r19, r13, r14, r15, r16, r17, r18, r7, r8, r28, r29, r30 & 2147483646, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventEnd();
    L40:
        ComposerKt.sourceInformationMarkerEnd(r29);
        return;
    L33:
        r8 = r27;
        goto L35
    L29:
        r7 = r26;
        goto L31
    L25:
        r18 = r25;
        goto L27
    L21:
        r17 = r24;
        goto L23
    L17:
        r16 = r23;
        goto L19
    L13:
        r15 = r22;
        goto L15
    L9:
        r14 = r21;
        goto L11
    L5:
        r13 = r20;
        goto L7
    }

    public static final void TextButton(Function0<Unit> r19, Modifier r20, boolean r21, MutableInteractionSource r22, ButtonElevation r23, Shape r24, BorderStroke r25, ButtonColors r26, PaddingValues r27, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r28, Composer r29, int r30, int r31) {
        ComposerKt.sourceInformationMarkerStart(r29, 724562088, "C(TextButton)N(onClick,modifier,enabled,interactionSource,elevation,shape,border,colors,contentPadding,content)232@10929L6,234@11019L18,238@11170L315:Button.kt#jmzs0o");
        if ((r31 & 2) == 0) goto L5;
        Modifier r13 = (Modifier) Modifier.Companion;
    L7:
        if ((r31 & 4) == 0) goto L9;
        boolean r14 = true;
    L11:
        if ((r31 & 8) == 0) goto L13;
        MutableInteractionSource r15 = null;
    L15:
        if ((r31 & 16) == 0) goto L17;
        ButtonElevation r16 = null;
    L19:
        if ((r31 & 32) == 0) goto L21;
        Shape r17 = MaterialTheme.INSTANCE.getShapes(r29, 6).getSmall();
    L23:
        if ((r31 & 64) == 0) goto L25;
        BorderStroke r18 = null;
    L27:
        if ((r31 & 128) == 0) goto L29;
        ButtonColors r7 = ButtonDefaults.INSTANCE.m2251textButtonColorsRGew2ao(0, 0, 0, r29, 3072, 7);
    L31:
        if ((r31 & 256) == 0) goto L33;
        PaddingValues r8 = ButtonDefaults.INSTANCE.getTextButtonContentPadding();
    L35:
        if (ComposerKt.isTraceInProgress() == false) goto L37;
        ComposerKt.traceEventStart(724562088, r30, -1, "androidx.compose.material.TextButton (Button.kt:238)");
    L37:
        Button(r19, r13, r14, r15, r16, r17, r18, r7, r8, r28, r29, r30 & 2147483646, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventEnd();
    L40:
        ComposerKt.sourceInformationMarkerEnd(r29);
        return;
    L33:
        r8 = r27;
        goto L35
    L29:
        r7 = r26;
        goto L31
    L25:
        r18 = r25;
        goto L27
    L21:
        r17 = r24;
        goto L23
    L17:
        r16 = r23;
        goto L19
    L13:
        r15 = r22;
        goto L15
    L9:
        r14 = r21;
        goto L11
    L5:
        r13 = r20;
        goto L7
    }

    private static final long Button$lambda$1(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }
}
