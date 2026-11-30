package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\f\u0010\rJ#\u0010\u001a\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006#"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "direction", "Landroidx/compose/foundation/layout/Direction;", "unbounded", "", "alignmentCallback", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/IntOffset;", "<init>", "(Landroidx/compose/foundation/layout/Direction;ZLkotlin/jvm/functions/Function2;)V", "getDirection", "()Landroidx/compose/foundation/layout/Direction;", "setDirection", "(Landroidx/compose/foundation/layout/Direction;)V", "getUnbounded", "()Z", "setUnbounded", "(Z)V", "getAlignmentCallback", "()Lkotlin/jvm/functions/Function2;", "setAlignmentCallback", "(Lkotlin/jvm/functions/Function2;)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class WrapContentNode extends Modifier.Node implements LayoutModifierNode {
    private Function2<? super IntSize, ? super LayoutDirection, IntOffset> alignmentCallback;
    private Direction direction;
    private boolean unbounded;

    public static /* synthetic */ Unit $r8$lambda$FTLYszfu3H438hjKwQ04r1b4PgU(WrapContentNode r0, int r1, Placeable r2, int r3, MeasureScope r4, Placeable.PlacementScope r5) {
        return measure_3p2s80s$lambda$0(r0, r1, r2, r3, r4, r5);
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final void setDirection(Direction r1) {
        this.direction = r1;
    }

    public final boolean getUnbounded() {
        return this.unbounded;
    }

    public final void setUnbounded(boolean r1) {
        this.unbounded = r1;
    }

    public final Function2<IntSize, LayoutDirection, IntOffset> getAlignmentCallback() {
        return this.alignmentCallback;
    }

    public final void setAlignmentCallback(Function2<? super IntSize, ? super LayoutDirection, IntOffset> r1) {
        this.alignmentCallback = r1;
    }

    public WrapContentNode(Direction r1, boolean r2, Function2<? super IntSize, ? super LayoutDirection, IntOffset> r3) {
        this.direction = r1;
        this.unbounded = r2;
        this.alignmentCallback = r3;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m1155measure3p2s80s(final MeasureScope r13, Measurable r14, long r15) {
        int r3 = 0;
        if (this.direction == Direction.Vertical) goto L5;
        int r0 = 0;
    L7:
        if (this.direction != Direction.Horizontal) goto L10;
        r3 = Constraints.getMinHeight-impl(r15);
    L10:
        int r5 = Integer.MAX_VALUE;
        if (this.direction != Direction.Vertical) goto L13;
    L15:
        int r2 = Constraints.getMaxWidth-impl(r15);
    L17:
        if (this.direction != Direction.Horizontal) goto L19;
    L21:
        r5 = Constraints.getMaxHeight-impl(r15);
    L22:
        final Placeable r4 = r14.measure-BRTryo0(ConstraintsKt.Constraints(r0, r2, r3, r5));
        final int r6 = RangesKt.coerceIn(r4.getWidth(), Constraints.getMinWidth-impl(r15), Constraints.getMaxWidth-impl(r15));
        final int r7 = RangesKt.coerceIn(r4.getHeight(), Constraints.getMinHeight-impl(r15), Constraints.getMaxHeight-impl(r15));
        return MeasureScope.layout$default(r13, r6, r7, null, new WrapContentNode$$ExternalSyntheticLambda0(this, r6, r4, r7, r13), 4, null);
    L19:
        if (this.unbounded == false) goto L21;
    L13:
        if (this.unbounded == false) goto L15;
        r2 = Integer.MAX_VALUE;
        goto L17
    L5:
        r0 = Constraints.getMinWidth-impl(r15);
        goto L7
    }

    private static final Unit measure_3p2s80s$lambda$0(WrapContentNode r7, int r8, Placeable r9, int r10, MeasureScope r11, Placeable.PlacementScope r12) {
        Function2<? super IntSize, ? super LayoutDirection, IntOffset> r13 = r7.alignmentCallback;
        int r14 = r8 - r9.getWidth();
        int r15 = r10 - r9.getHeight();
        Placeable.PlacementScope.place-70tqf50$default(r12, r9, ((IntOffset) r13.invoke(IntSize.box-impl(IntSize.constructor-impl((((long) r14) << 32) | (((long) r15) & 4294967295L))), r11.getLayoutDirection())).unbox-impl(), 0.0f, 2, null);
        return Unit.INSTANCE;
    }
}
