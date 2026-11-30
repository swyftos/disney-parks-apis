package androidx.compose.material;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt;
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
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntRect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&JU\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/material/ExposedDropdownMenuBoxScope;", "", "<init>", "()V", "exposedDropdownSize", "Landroidx/compose/ui/Modifier;", "matchTextFieldWidth", "", "ExposedDropdownMenu", "", "expanded", "onDismissRequest", "Lkotlin/Function0;", "modifier", "scrollState", "Landroidx/compose/foundation/ScrollState;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ExposedDropdownMenuBoxScope {
    public static final int $stable = 0;

    public static /* synthetic */ Unit $r8$lambda$1CFUVrM8FjE_DXUXalR1lz7aH1k(ExposedDropdownMenuBoxScope r0, boolean r1, Function0 r2, Modifier r3, ScrollState r4, Function3 r5, int r6, int r7, Composer r8, int r9) {
        return ExposedDropdownMenu$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$u5wGeULSGmQW89HT2eQ3-HMCpKQ, reason: not valid java name */
    public static /* synthetic */ Unit m2349$r8$lambda$u5wGeULSGmQW89HT2eQ3HMCpKQ(MutableState r0, IntRect r1, IntRect r2) {
        return ExposedDropdownMenu$lambda$3$lambda$2(r0, r1, r2);
    }

    static {
    }

    private static final Unit ExposedDropdownMenu$lambda$4(ExposedDropdownMenuBoxScope r10, boolean r11, Function0 r12, Modifier r13, ScrollState r14, Function3 r15, int r16, int r17, Composer r18, int r19) {
        r10.ExposedDropdownMenu(r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    public abstract Modifier exposedDropdownSize(Modifier r1, boolean r2);

    public ExposedDropdownMenuBoxScope() {
    }

    public static /* synthetic */ Modifier exposedDropdownSize$default(ExposedDropdownMenuBoxScope r0, Modifier r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 1) == 0) goto L7;
        r2 = true;
    L7:
        return r0.exposedDropdownSize(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposedDropdownSize");
    }

    public final void ExposedDropdownMenu(boolean r24, final Function0<Unit> r25, Modifier r26, ScrollState r27, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r28, Composer r29, final int r30, final int r31) {
        Composer r4 = r29.startRestartGroup(-1576205770);
        ComposerKt.sourceInformation(r4, "C(ExposedDropdownMenu)N(expanded,onDismissRequest,modifier,scrollState,content)196@8241L42:ExposedDropdownMenu.kt#jmzs0o");
        if ((r31 & 1) == 0) goto L5;
        int r1 = r30 | 6;
        boolean r8 = r24;
    L14:
        if ((r31 & 2) == 0) goto L17;
        r1 = r1 | 48;
    L23:
        Function0<Unit> r3 = r25;
    L24:
        int r5 = r31 & 4;
        if (r5 == 0) goto L28;
        r1 = r1 | 384;
    L34:
        Modifier r6 = r26;
    L36:
        if ((r30 & 3072) == 0) goto L38;
        ScrollState r9 = r27;
    L47:
        if ((r31 & 16) == 0) goto L50;
        r1 = r1 | 24576;
    L56:
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r10 = r28;
    L58:
        if ((r31 & 32) == 0) goto L60;
        r1 = r1 | 196608;
        final ExposedDropdownMenuBoxScope r15 = this;
    L68:
        if ((74899 & r1) == 74898) goto L70;
        boolean r11 = true;
    L72:
        if (r4.shouldExecute(r11, r1 & 1) == false) goto L113;
        r4.startDefaults();
        ComposerKt.sourceInformation(r4, "184@7740L21");
        if ((r30 & 1) != 0) goto L76;
    L82:
        if (r5 == 0) goto L84;
        Modifier r7 = (Modifier) Modifier.Companion;
    L86:
        if ((r31 & 8) == 0) goto L88;
        r1 = r1 & (-7169);
        final Modifier r16 = r7;
        final ScrollState r14 = ScrollKt.rememberScrollState(0, r4, 0, 1);
    L90:
        r4.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventStart(-1576205770, r1, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:186)");
    L93:
        ComposerKt.sourceInformationMarkerStart(r4, 1389732352, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        Object r0 = r4.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L96;
        r0 = new MutableTransitionState(false);
        r4.updateRememberedValue(r0);
    L96:
        final MutableTransitionState r12 = (MutableTransitionState) r0;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r12.setTargetState(Boolean.valueOf(r8));
        if (((Boolean) r12.getCurrentState()).booleanValue() == false) goto L99;
    L102:
        r4.startReplaceGroup(132216667);
        ComposerKt.sourceInformation(r4, "200@8443L51,201@8534L7,203@8651L147,210@8968L337,207@8812L493");
        ComposerKt.sourceInformationMarkerStart(r4, 1389738825, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        Object r2 = r4.rememberedValue();
        if (r2 != Composer.Companion.getEmpty()) goto L105;
        r2 = SnapshotStateKt.mutableStateOf$default(TransformOrigin.box-impl(TransformOrigin.Companion.getCenter-SzJe1aQ()), null, 2, null);
        r4.updateRememberedValue(r2);
    L105:
        final MutableState r13 = (MutableState) r2;
        ComposerKt.sourceInformationMarkerEnd(r4);
        CompositionLocal r17 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r18 = r4.consume(r17);
        ComposerKt.sourceInformationMarkerEnd(r4);
        Density r20 = (Density) r18;
        long r19 = DpOffset.Companion.getZero-RKDOV3M();
        ComposerKt.sourceInformationMarkerStart(r4, 1389745577, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        Object r21 = r4.rememberedValue();
        if (r21 != Composer.Companion.getEmpty()) goto L108;
        r21 = new ExposedDropdownMenuBoxScope$$ExternalSyntheticLambda0(r13);
        r4.updateRememberedValue(r21);
    L108:
        ComposerKt.sourceInformationMarkerEnd(r4);
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r110 = r10;
        int r22 = ((r1 >> 3) & 14) | 384;
        Function0<Unit> r23 = r3;
        ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(r23, new DropdownMenuPositionProvider(r19, r20, (Function2) r21, null), ComposableLambdaKt.rememberComposableLambda(1604457564, true, new AnonymousClass1(r12, r13, r14, r15, r16, r110), r4, 54), r4, r22, 0);
        r4.endReplaceGroup();
    L110:
        if (ComposerKt.isTraceInProgress() == false) goto L112;
        ComposerKt.traceEventEnd();
    L112:
        final ScrollState r32 = r14;
    L114:
        ScopeUpdateScope r33 = r4.endRestartGroup();
        if (r33 == null) goto L118;
        final boolean r34 = r8;
        final Modifier r35 = r16;
        r33.updateScope(new ExposedDropdownMenuBoxScope$$ExternalSyntheticLambda1(this, r34, r25, r35, r32, r28, r30, r31));
        return;
    L118:
        return;
    L99:
        if (((Boolean) r12.getTargetState()).booleanValue() == true) goto L102;
        r4.startReplaceGroup(133094060);
        r4.endReplaceGroup();
        goto L110
    L88:
        r16 = r7;
    L89:
        r14 = r9;
        goto L90
    L84:
        r7 = r6;
        goto L86
    L76:
        if (r4.getDefaultsInvalid() == true) goto L82;
        r4.skipToGroupEnd();
        if ((r31 & 8) == 0) goto L81;
        r1 = r1 & (-7169);
    L81:
        r16 = r6;
        goto L89
    L113:
        r4.skipToGroupEnd();
        r16 = r6;
        r32 = r9;
        goto L114
    L70:
        r11 = false;
        goto L72
    L60:
        r15 = this;
        if ((r30 & 196608) != 0) goto L68;
        if (r4.changed(r15) == false) goto L65;
        int r111 = 131072;
    L66:
        r1 = r1 | r111;
        goto L68
    L65:
        r111 = 65536;
        goto L66
    L50:
        if ((r30 & 24576) != 0) goto L56;
        r10 = r28;
        if (r4.changedInstance(r10) == false) goto L54;
        int r112 = 16384;
    L55:
        r1 = r1 | r112;
        goto L58
    L54:
        r112 = 8192;
        goto L55
    L38:
        if ((r31 & 8) != 0) goto L42;
        r9 = r27;
        if (r4.changed(r9) == false) goto L43;
        int r113 = 2048;
    L44:
        r1 = r1 | r113;
    L43:
        r113 = 1024;
        goto L44
    L42:
        r9 = r27;
        goto L43
    L28:
        if ((r30 & 384) != 0) goto L34;
        r6 = r26;
        if (r4.changed(r6) == false) goto L32;
        int r36 = 256;
    L33:
        r1 = r1 | r36;
        goto L36
    L32:
        r36 = 128;
        goto L33
    L17:
        if ((r30 & 48) != 0) goto L23;
        r3 = r25;
        if (r4.changedInstance(r3) == false) goto L21;
        int r37 = 32;
    L22:
        r1 = r1 | r37;
        goto L24
    L21:
        r37 = 16;
        goto L22
    L5:
        r8 = r24;
        if ((r30 & 6) == 0) goto L8;
        r1 = r30;
        goto L14
    L8:
        if (r4.changed(r8) == false) goto L10;
        int r38 = 4;
    L11:
        r1 = r38 | r30;
        goto L14
    L10:
        r38 = 2;
        goto L11
    }

    private static final Unit ExposedDropdownMenu$lambda$3$lambda$2(MutableState r0, IntRect r1, IntRect r2) {
        r0.setValue(TransformOrigin.box-impl(MenuKt.calculateTransformOrigin(r1, r2)));
        return Unit.INSTANCE;
    }
}
