package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0017¢\u0006\u0002\u0010\u0011R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0012"}, d2 = {"Landroidx/compose/material/DefaultButtonElevation;", "Landroidx/compose/material/ButtonElevation;", "defaultElevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "elevation", "Landroidx/compose/runtime/State;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class DefaultButtonElevation implements ButtonElevation {
    private final float defaultElevation;
    private final float disabledElevation;
    private final float focusedElevation;
    private final float hoveredElevation;
    private final float pressedElevation;

    public /* synthetic */ DefaultButtonElevation(float r1, float r2, float r3, float r4, float r5, DefaultConstructorMarker r6) {
        this(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ float access$getFocusedElevation$p(DefaultButtonElevation r0) {
        return r0.focusedElevation;
    }

    public static final /* synthetic */ float access$getHoveredElevation$p(DefaultButtonElevation r0) {
        return r0.hoveredElevation;
    }

    public static final /* synthetic */ float access$getPressedElevation$p(DefaultButtonElevation r0) {
        return r0.pressedElevation;
    }

    private DefaultButtonElevation(float r1, float r2, float r3, float r4, float r5) {
        this.defaultElevation = r1;
        this.pressedElevation = r2;
        this.disabledElevation = r3;
        this.hoveredElevation = r4;
        this.focusedElevation = r5;
    }

    @Override // androidx.compose.material.ButtonElevation
    public State<Dp> elevation(boolean r19, InteractionSource r20, Composer r21, int r22) {
        r21.startReplaceGroup(-1588756907);
        ComposerKt.sourceInformation(r21, "C(elevation)N(enabled,interactionSource)501@20948L46,502@21037L1077,502@21003L1111,544@22611L51,546@22695L864,546@22672L887:Button.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1588756907, r22, -1, "androidx.compose.material.DefaultButtonElevation.elevation (Button.kt:500)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r21, -2081993181, "CC(remember):Button.kt#9igjgp");
        Object r2 = r21.rememberedValue();
        if (r2 != Composer.Companion.getEmpty()) goto L8;
        r2 = SnapshotStateKt.mutableStateListOf();
        r21.updateRememberedValue(r2);
    L8:
        List r3 = (SnapshotStateList) r2;
        ComposerKt.sourceInformationMarkerEnd(r21);
        ComposerKt.sourceInformationMarkerStart(r21, -2081989302, "CC(remember):Button.kt#9igjgp");
        boolean r9 = true;
        if (((r22 & 112) ^ 48) <= 32) goto L13;
        if (r21.changed(r20) == false) goto L13;
    L14:
        boolean r6 = true;
    L16:
        DefaultButtonElevation$elevation$1$1 r8 = r21.rememberedValue();
        if (r6 == false) goto L19;
    L20:
        r8 = new DefaultButtonElevation$elevation$1$1(r20, r3, null);
        r21.updateRememberedValue(r8);
    L21:
        ComposerKt.sourceInformationMarkerEnd(r21);
        EffectsKt.LaunchedEffect(r20, (Function2) r8, r21, (r22 >> 3) & 14);
        Interaction r0 = (Interaction) CollectionsKt.lastOrNull(r3);
        if (r19 == true) goto L25;
        float r4 = this.disabledElevation;
    L34:
        ComposerKt.sourceInformationMarkerStart(r21, -2081939960, "CC(remember):Button.kt#9igjgp");
        Object r7 = r21.rememberedValue();
        if (r7 != Composer.Companion.getEmpty()) goto L37;
        Animatable r11 = new Animatable(Dp.box-impl(r4), VectorConvertersKt.getVectorConverter(Dp.Companion), null, null, 12, null);
        r21.updateRememberedValue(r11);
        r7 = r11;
    L37:
        Animatable r10 = (Animatable) r7;
        ComposerKt.sourceInformationMarkerEnd(r21);
        Dp r12 = Dp.box-impl(r4);
        ComposerKt.sourceInformationMarkerStart(r21, -2081936459, "CC(remember):Button.kt#9igjgp");
        boolean r5 = r21.changedInstance(r10) | r21.changed(r4);
        if (((r22 & 14) ^ 6) <= 4) goto L42;
        if (r21.changed(r19) == false) goto L42;
    L43:
        boolean r13 = true;
    L45:
        boolean r14 = r5 | r13;
        if (((r22 & 896) ^ 384) <= 256) goto L50;
        if (r21.changed(this) == false) goto L50;
    L53:
        boolean r1 = (r14 | r9) | r21.changedInstance(r0);
        DefaultButtonElevation$elevation$2$1 r15 = r21.rememberedValue();
        if (r1 == false) goto L56;
    L59:
        Animatable r16 = r10;
        r15 = new DefaultButtonElevation$elevation$2$1(r16, r4, r19, this, r0, null);
        r21.updateRememberedValue(r15);
    L60:
        ComposerKt.sourceInformationMarkerEnd(r21);
        EffectsKt.LaunchedEffect(r12, (Function2) r15, r21, 0);
        State<Dp> r17 = r16.asState();
        if (ComposerKt.isTraceInProgress() == false) goto L63;
        ComposerKt.traceEventEnd();
    L63:
        r21.endReplaceGroup();
        return r17;
    L56:
        if (r15 == Composer.Companion.getEmpty()) goto L59;
        r16 = r10;
    L50:
        if ((r22 & 384) == 256) goto L53;
        r9 = false;
    L42:
        if ((r22 & 6) == 4) goto L43;
        r13 = false;
        goto L45
    L25:
        if ((r0 instanceof PressInteraction.Press) == false) goto L28;
        r4 = this.pressedElevation;
        goto L34
    L28:
        if ((r0 instanceof HoverInteraction.Enter) == false) goto L31;
        r4 = this.hoveredElevation;
        goto L34
    L31:
        if ((r0 instanceof FocusInteraction.Focus) == false) goto L33;
        r4 = this.focusedElevation;
        goto L34
    L33:
        r4 = this.defaultElevation;
        goto L34
    L19:
        if (r8 != Composer.Companion.getEmpty()) goto L21;
    L13:
        if ((r22 & 48) == 32) goto L14;
        r6 = false;
        goto L16
    }
}
