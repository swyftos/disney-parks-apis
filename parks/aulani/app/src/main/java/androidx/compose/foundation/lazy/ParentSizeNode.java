package androidx.compose.foundation.lazy;

import androidx.compose.runtime.State;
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
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyItemScopeImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/lazy/ParentSizeNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "fraction", "", "widthState", "Landroidx/compose/runtime/State;", "", "heightState", "<init>", "(FLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;)V", "getFraction", "()F", "setFraction", "(F)V", "getWidthState", "()Landroidx/compose/runtime/State;", "setWidthState", "(Landroidx/compose/runtime/State;)V", "getHeightState", "setHeightState", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ParentSizeNode extends Modifier.Node implements LayoutModifierNode {
    private float fraction;
    private State<Integer> heightState;
    private State<Integer> widthState;

    public static /* synthetic */ Unit $r8$lambda$ZsTAkX7rH_PEHfUEZfkPbpAmCnY(Placeable r0, Placeable.PlacementScope r1) {
        return measure_3p2s80s$lambda$2(r0, r1);
    }

    public /* synthetic */ ParentSizeNode(float r2, State r3, State r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        this(r2, r3, r4);
    }

    public final float getFraction() {
        return this.fraction;
    }

    public final void setFraction(float r1) {
        this.fraction = r1;
    }

    public final State<Integer> getWidthState() {
        return this.widthState;
    }

    public final void setWidthState(State<Integer> r1) {
        this.widthState = r1;
    }

    public final State<Integer> getHeightState() {
        return this.heightState;
    }

    public final void setHeightState(State<Integer> r1) {
        this.heightState = r1;
    }

    public ParentSizeNode(float r1, State<Integer> r2, State<Integer> r3) {
        this.fraction = r1;
        this.widthState = r2;
        this.heightState = r3;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m1186measure3p2s80s(MeasureScope r8, Measurable r9, long r10) {
        State<Integer> r0 = this.widthState;
        if (r0 != null) goto L5;
    L7:
        int r1 = Integer.MAX_VALUE;
    L8:
        State<Integer> r2 = this.heightState;
        if (r2 != null) goto L11;
    L13:
        int r7 = Integer.MAX_VALUE;
    L14:
        if (r1 == Integer.MAX_VALUE) goto L16;
        int r3 = r1;
    L17:
        if (r7 == Integer.MAX_VALUE) goto L19;
        int r4 = r7;
    L20:
        if (r1 != Integer.MAX_VALUE) goto L23;
        r1 = Constraints.getMaxWidth-impl(r10);
    L23:
        if (r7 != Integer.MAX_VALUE) goto L26;
        r7 = Constraints.getMaxHeight-impl(r10);
    L26:
        final Placeable r11 = r9.measure-BRTryo0(ConstraintsKt.Constraints(r3, r1, r4, r7));
        return MeasureScope.layout$default(r8, r11.getWidth(), r11.getHeight(), null, new ParentSizeNode$$ExternalSyntheticLambda0(r11), 4, null);
    L19:
        r4 = Constraints.getMinHeight-impl(r10);
        goto L20
    L16:
        r3 = Constraints.getMinWidth-impl(r10);
        goto L17
    L11:
        if (((Number) r2.getValue()).intValue() == Integer.MAX_VALUE) goto L13;
        r7 = Math.round(((Number) r2.getValue()).floatValue() * this.fraction);
        goto L14
    L5:
        if (((Number) r0.getValue()).intValue() == Integer.MAX_VALUE) goto L7;
        r1 = Math.round(((Number) r0.getValue()).floatValue() * this.fraction);
        goto L8
    }

    private static final Unit measure_3p2s80s$lambda$2(Placeable r7, Placeable.PlacementScope r8) {
        Placeable.PlacementScope.place$default(r8, r7, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
