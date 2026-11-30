package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesModifier;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "<init>", "(Landroidx/compose/foundation/layout/PaddingValues;)V", "getPaddingValues", "()Landroidx/compose/foundation/layout/PaddingValues;", "setPaddingValues", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class PaddingValuesModifier extends Modifier.Node implements LayoutModifierNode {
    private PaddingValues paddingValues;

    /* JADX INFO: renamed from: $r8$lambda$rKJNZVcfMmeoRQ-eBxewJJR1deQ, reason: not valid java name */
    public static /* synthetic */ Unit m1052$r8$lambda$rKJNZVcfMmeoRQeBxewJJR1deQ(Placeable r0, int r1, int r2, Placeable.PlacementScope r3) {
        return measure_3p2s80s$lambda$1(r0, r1, r2, r3);
    }

    public final PaddingValues getPaddingValues() {
        return this.paddingValues;
    }

    public final void setPaddingValues(PaddingValues r1) {
        this.paddingValues = r1;
    }

    public PaddingValuesModifier(PaddingValues r1) {
        this.paddingValues = r1;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m1053measure3p2s80s(MeasureScope r12, Measurable r13, long r14) {
        float r0 = this.paddingValues.mo957calculateLeftPaddingu2uoSUM(r12.getLayoutDirection());
        float r1 = this.paddingValues.mo959calculateTopPaddingD9Ej5fM();
        float r2 = this.paddingValues.mo958calculateRightPaddingu2uoSUM(r12.getLayoutDirection());
        float r11 = this.paddingValues.mo956calculateBottomPaddingD9Ej5fM();
        boolean r3 = false;
        float r4 = 0;
        if (Dp.compareTo-0680j_4(r0, Dp.constructor-impl(r4)) < 0) goto L5;
        boolean r5 = true;
    L7:
        if (Dp.compareTo-0680j_4(r1, Dp.constructor-impl(r4)) < 0) goto L9;
        boolean r7 = true;
    L10:
        boolean r6 = r5 & r7;
        if (Dp.compareTo-0680j_4(r2, Dp.constructor-impl(r4)) < 0) goto L13;
        boolean r8 = true;
    L14:
        boolean r9 = r6 & r8;
        if (Dp.compareTo-0680j_4(r11, Dp.constructor-impl(r4)) < 0) goto L18;
        r3 = true;
    L18:
        if ((r3 & r9) == true) goto L20;
        InlineClassHelperKt.throwIllegalArgumentException("Padding must be non-negative");
    L20:
        final int r10 = r12.roundToPx-0680j_4(r0);
        int r15 = r12.roundToPx-0680j_4(r2) + r10;
        final int r16 = r12.roundToPx-0680j_4(r1);
        int r17 = r12.roundToPx-0680j_4(r11) + r16;
        final Placeable r18 = r13.measure-BRTryo0(ConstraintsKt.offset-NN6Ew-U(r14, -r15, -r17));
        return MeasureScope.layout$default(r12, ConstraintsKt.constrainWidth-K40F9xA(r14, r18.getWidth() + r15), ConstraintsKt.constrainHeight-K40F9xA(r14, r18.getHeight() + r17), null, new PaddingValuesModifier$$ExternalSyntheticLambda0(r18, r10, r16), 4, null);
    L13:
        r8 = false;
        goto L14
    L9:
        r7 = false;
        goto L10
    L5:
        r5 = false;
        goto L7
    }

    private static final Unit measure_3p2s80s$lambda$1(Placeable r7, int r8, int r9, Placeable.PlacementScope r10) {
        Placeable.PlacementScope.place$default(r10, r7, r8, r9, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
