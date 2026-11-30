package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\b\u001a\u00020\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/BoxMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "alignment", "Landroidx/compose/ui/Alignment;", "propagateMinConstraints", "", "<init>", "(Landroidx/compose/ui/Alignment;Z)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class BoxMeasurePolicy implements MeasurePolicy {
    private final Alignment alignment;
    private final boolean propagateMinConstraints;

    public static /* synthetic */ Unit $r8$lambda$5TcbylImOwYITEMrvocDnFOUar0(Placeable.PlacementScope r0) {
        return measure_3p2s80s$lambda$0(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$hT6UVlCKTUVUNWQ96dR4KGI9wkw(Placeable r0, Measurable r1, MeasureScope r2, int r3, int r4, BoxMeasurePolicy r5, Placeable.PlacementScope r6) {
        return measure_3p2s80s$lambda$1(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$vPHmrKAObf6DVvHHHdJnkZcPQ1A(Placeable[] r0, List r1, MeasureScope r2, Ref.IntRef r3, Ref.IntRef r4, BoxMeasurePolicy r5, Placeable.PlacementScope r6) {
        return measure_3p2s80s$lambda$5(r0, r1, r2, r3, r4, r5, r6);
    }

    private final Alignment component1() {
        return this.alignment;
    }

    private final boolean component2() {
        return this.propagateMinConstraints;
    }

    public static /* synthetic */ BoxMeasurePolicy copy$default(BoxMeasurePolicy r0, Alignment r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.alignment;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.propagateMinConstraints;
    L9:
        return r0.copy(r1, r2);
    }

    public final BoxMeasurePolicy copy(Alignment r1, boolean r2) {
        return new BoxMeasurePolicy(r1, r2);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BoxMeasurePolicy) == true) goto L8;
        return false;
    L8:
        BoxMeasurePolicy r6 = (BoxMeasurePolicy) r5;
        if (Intrinsics.areEqual(this.alignment, r6.alignment) == true) goto L12;
        return false;
    L12:
        if (this.propagateMinConstraints == r6.propagateMinConstraints) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.alignment.hashCode() * 31) + Boolean.hashCode(this.propagateMinConstraints);
    }

    public String toString() {
        return "BoxMeasurePolicy(alignment=" + this.alignment + ", propagateMinConstraints=" + this.propagateMinConstraints + ')';
    }

    public BoxMeasurePolicy(Alignment r1, boolean r2) {
        this.alignment = r1;
        this.propagateMinConstraints = r2;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m884measure3p2s80s(final MeasureScope r16, final List<? extends Measurable> r17, long r18) {
        if (r17.isEmpty() == false) goto L7;
        return MeasureScope.layout$default(r16, Constraints.getMinWidth-impl(r18), Constraints.getMinHeight-impl(r18), null, new BoxMeasurePolicy$$ExternalSyntheticLambda0(), 4, null);
    L7:
        if (this.propagateMinConstraints == false) goto L9;
        long r0 = r18;
    L11:
        if (r17.size() != 1) goto L18;
        final Measurable r2 = r17.get(0);
        if (BoxKt.access$getMatchesParentSize(r2) == true) goto L15;
        Placeable r1 = r2.measure-BRTryo0(r0);
        int r3 = Math.max(Constraints.getMinWidth-impl(r18), r1.getWidth());
        int r4 = Math.max(Constraints.getMinHeight-impl(r18), r1.getHeight());
    L16:
        final int r5 = r3;
        final int r6 = r4;
        final Placeable r7 = r1;
        return MeasureScope.layout$default(r16, r5, r6, null, new BoxMeasurePolicy$$ExternalSyntheticLambda1(r7, r2, r16, r5, r6, this), 4, null);
    L15:
        r3 = Constraints.getMinWidth-impl(r18);
        r4 = Constraints.getMinHeight-impl(r18);
        r1 = r2.measure-BRTryo0(Constraints.Companion.fixed-JhjzzOo(Constraints.getMinWidth-impl(r18), Constraints.getMinHeight-impl(r18)));
        goto L16
    L18:
        final Placeable[] r8 = new Placeable[r17.size()];
        final Ref.IntRef r9 = new Ref.IntRef();
        r9.element = Constraints.getMinWidth-impl(r18);
        int r10 = 0;
        final Ref.IntRef r11 = new Ref.IntRef();
        r11.element = Constraints.getMinHeight-impl(r18);
        List<? extends Measurable> r12 = r17;
        int r13 = r12.size();
        int r14 = 0;
        boolean r15 = false;
    L19:
        if (r14 >= r13) goto L25;
        Measurable r19 = r17.get(r14);
        if (BoxKt.access$getMatchesParentSize(r19) == true) goto L23;
        Placeable r110 = r19.measure-BRTryo0(r0);
        r8[r14] = r110;
        r9.element = Math.max(r9.element, r110.getWidth());
        r11.element = Math.max(r11.element, r110.getHeight());
    L24:
        r14 = r14 + 1;
        goto L19
    L23:
        r15 = true;
        goto L24
    L25:
        if (r15 == false) goto L41;
        if (r9.element == Integer.MAX_VALUE) goto L29;
        int r20 = r9.element;
    L31:
        if (r11.element == Integer.MAX_VALUE) goto L33;
        int r21 = r11.element;
    L34:
        long r22 = ConstraintsKt.Constraints(r20, r9.element, r21, r11.element);
        int r23 = r12.size();
    L35:
        if (r10 >= r23) goto L41;
        Measurable r24 = r17.get(r10);
        if (BoxKt.access$getMatchesParentSize(r24) == false) goto L39;
        r8[r10] = r24.measure-BRTryo0(r22);
    L39:
        r10 = r10 + 1;
        goto L35
    L33:
        r21 = 0;
        goto L34
    L29:
        r20 = 0;
    L41:
        return MeasureScope.layout$default(r16, r9.element, r11.element, null, new BoxMeasurePolicy$$ExternalSyntheticLambda2(r8, r17, r16, r9, r11, this), 4, null);
    L9:
        r0 = Constraints.constructor-impl(r18 & (-8589934589L));
        goto L11
    }

    private static final Unit measure_3p2s80s$lambda$0(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }

    private static final Unit measure_3p2s80s$lambda$1(Placeable r1, Measurable r2, MeasureScope r3, int r4, int r5, BoxMeasurePolicy r6, Placeable.PlacementScope r7) {
        BoxKt.access$placeInBox(r7, r1, r2, r3.getLayoutDirection(), r4, r5, r6.alignment);
        return Unit.INSTANCE;
    }

    private static final Unit measure_3p2s80s$lambda$5(Placeable[] r13, List r14, MeasureScope r15, Ref.IntRef r16, Ref.IntRef r17, BoxMeasurePolicy r18, Placeable.PlacementScope r19) {
        int r0 = r13.length;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L6;
        Placeable r4 = r13[r1];
        Intrinsics.checkNotNull(r4, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
        BoxKt.access$placeInBox(r19, r4, (Measurable) r14.get(r2), r15.getLayoutDirection(), r16.element, r17.element, r18.alignment);
        r1 = r1 + 1;
        r2 = r2 + 1;
        goto L3
    L6:
        return Unit.INSTANCE;
    }
}
