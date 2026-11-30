package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/layout/FillNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "direction", "Landroidx/compose/foundation/layout/Direction;", "fraction", "", "<init>", "(Landroidx/compose/foundation/layout/Direction;F)V", "getDirection", "()Landroidx/compose/foundation/layout/Direction;", "setDirection", "(Landroidx/compose/foundation/layout/Direction;)V", "getFraction", "()F", "setFraction", "(F)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class FillNode extends Modifier.Node implements LayoutModifierNode {
    private Direction direction;
    private float fraction;

    /* JADX INFO: renamed from: $r8$lambda$f-ln7Z4lUh6zx8SIanNdrANizCg, reason: not valid java name */
    public static /* synthetic */ Unit m913$r8$lambda$fln7Z4lUh6zx8SIanNdrANizCg(Placeable r0, Placeable.PlacementScope r1) {
        return measure_3p2s80s$lambda$0(r0, r1);
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final float getFraction() {
        return this.fraction;
    }

    public final void setDirection(Direction r1) {
        this.direction = r1;
    }

    public final void setFraction(float r1) {
        this.fraction = r1;
    }

    public FillNode(Direction r1, float r2) {
        this.direction = r1;
        this.fraction = r2;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m914measure3p2s80s(MeasureScope r9, Measurable r10, long r11) {
        if (Constraints.getHasBoundedWidth-impl(r11) == true) goto L5;
    L13:
        int r2 = Constraints.getMinWidth-impl(r11);
        int r0 = Constraints.getMaxWidth-impl(r11);
    L15:
        if (Constraints.getHasBoundedHeight-impl(r11) == true) goto L17;
    L25:
        int r8 = Constraints.getMinHeight-impl(r11);
        int r12 = Constraints.getMaxHeight-impl(r11);
        int r13 = r8;
        int r14 = r12;
    L26:
        final Placeable r15 = r10.measure-BRTryo0(ConstraintsKt.Constraints(r2, r0, r13, r14));
        return MeasureScope.layout$default(r9, r15.getWidth(), r15.getHeight(), null, new FillNode$$ExternalSyntheticLambda0(r15), 4, null);
    L17:
        if (this.direction == Direction.Horizontal) goto L25;
        int r16 = Math.round(Constraints.getMaxHeight-impl(r11) * this.fraction);
        int r1 = Constraints.getMinHeight-impl(r11);
        r13 = Constraints.getMaxHeight-impl(r11);
        if (r16 >= r1) goto L21;
        r16 = r1;
    L21:
        if (r16 > r13) goto L24;
        r13 = r16;
    L24:
        r14 = r13;
        goto L26
    L5:
        if (this.direction == Direction.Vertical) goto L13;
        int r3 = Math.round(Constraints.getMaxWidth-impl(r11) * this.fraction);
        int r4 = Constraints.getMinWidth-impl(r11);
        r2 = Constraints.getMaxWidth-impl(r11);
        if (r3 >= r4) goto L9;
        r3 = r4;
    L9:
        if (r3 > r2) goto L12;
        r2 = r3;
    L12:
        r0 = r2;
        goto L15
    }

    private static final Unit measure_3p2s80s$lambda$0(Placeable r7, Placeable.PlacementScope r8) {
        Placeable.PlacementScope.placeRelative$default(r8, r7, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
