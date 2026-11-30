package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u001a\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u001c\u0010#\u001a\u00020$*\u00020%2\u0006\u0010\u001d\u001a\u00020&2\u0006\u0010'\u001a\u00020$H\u0016J\u001c\u0010(\u001a\u00020$*\u00020%2\u0006\u0010\u001d\u001a\u00020&2\u0006\u0010)\u001a\u00020$H\u0016J\u001c\u0010*\u001a\u00020$*\u00020%2\u0006\u0010\u001d\u001a\u00020&2\u0006\u0010'\u001a\u00020$H\u0016J\u001c\u0010+\u001a\u00020$*\u00020%2\u0006\u0010\u001d\u001a\u00020&2\u0006\u0010)\u001a\u00020$H\u0016J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u00060"}, d2 = {"Landroidx/compose/foundation/layout/RecalculateWindowInsetsModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "<init>", "()V", "insets", "Landroidx/compose/foundation/layout/ValueInsets;", "getInsets", "()Landroidx/compose/foundation/layout/ValueInsets;", "oldPosition", "Landroidx/compose/ui/unit/IntOffset;", "getOldPosition-nOcc-ac", "()J", "setOldPosition--gyyYBs", "(J)V", "J", "providedValues", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "getProvidedValues", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "shouldAutoInvalidate", "", "getShouldAutoInvalidate", "()Z", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "minIntrinsicWidth", "height", "maxIntrinsicHeight", "maxIntrinsicWidth", "onGloballyPositioned", "", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class RecalculateWindowInsetsModifierNode extends Modifier.Node implements ModifierLocalModifierNode, LayoutModifierNode, GlobalPositionAwareModifierNode {
    private final ValueInsets insets;
    private long oldPosition;
    private final ModifierLocalMap providedValues;

    /* JADX INFO: renamed from: $r8$lambda$fT3_NSW_36I5LuSYUVc-a31j0rk, reason: not valid java name */
    public static /* synthetic */ Unit m1055$r8$lambda$fT3_NSW_36I5LuSYUVca31j0rk(RecalculateWindowInsetsModifierNode r0, Measurable r1, int r2, int r3, Placeable.PlacementScope r4) {
        return measure_3p2s80s$lambda$2(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$yux7agl1vn4wu9CF9hob7Ex5Yvw(Placeable r0, Placeable.PlacementScope r1) {
        return measure_3p2s80s$lambda$0(r0, r1);
    }

    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public RecalculateWindowInsetsModifierNode() {
        ValueInsets r0 = new ValueInsets(new InsetsValues(0, 0, 0, 0), "reset");
        this.insets = r0;
        this.oldPosition = IntOffset.Companion.getZero-nOcc-ac();
        this.providedValues = ModifierLocalModifierNodeKt.modifierLocalMapOf(TuplesKt.to(WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets(), r0));
    }

    public final ValueInsets getInsets() {
        return this.insets;
    }

    /* JADX INFO: renamed from: getOldPosition-nOcc-ac, reason: not valid java name */
    public final long m1056getOldPositionnOccac() {
        return this.oldPosition;
    }

    /* JADX INFO: renamed from: setOldPosition--gyyYBs, reason: not valid java name */
    public final void m1058setOldPositiongyyYBs(long r1) {
        this.oldPosition = r1;
    }

    public ModifierLocalMap getProvidedValues() {
        return this.providedValues;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m1057measure3p2s80s(MeasureScope r9, final Measurable r10, long r11) {
        if (Constraints.getHasFixedWidth-impl(r11) == true) goto L5;
    L9:
        provide((ModifierLocal) WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets(), getCurrent((ModifierLocal) WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets()));
        final Placeable r8 = r10.measure-BRTryo0(r11);
        return MeasureScope.layout$default(r9, r8.getWidth(), r8.getHeight(), null, new RecalculateWindowInsetsModifierNode$$ExternalSyntheticLambda0(r8), 4, null);
    L5:
        if (Constraints.getHasFixedHeight-impl(r11) == false) goto L9;
        final int r2 = Constraints.getMaxWidth-impl(r11);
        final int r3 = Constraints.getMaxHeight-impl(r11);
        return MeasureScope.layout$default(r9, r2, r3, null, new RecalculateWindowInsetsModifierNode$$ExternalSyntheticLambda1(this, r10, r2, r3), 4, null);
    }

    private static final Unit measure_3p2s80s$lambda$0(Placeable r7, Placeable.PlacementScope r8) {
        Placeable.PlacementScope.place$default(r8, r7, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private static final Unit measure_3p2s80s$lambda$2(RecalculateWindowInsetsModifierNode r13, Measurable r14, int r15, int r16, Placeable.PlacementScope r17) {
        LayoutCoordinates r0 = r17.getCoordinates();
        if (r0 == null) goto L5;
        r13.oldPosition = IntOffsetKt.round-k-4lQ0M(LayoutCoordinatesKt.positionInRoot(r0));
    L5:
        if (r0 != null) goto L7;
        ValueInsets r1 = (WindowInsets) r13.getCurrent((ModifierLocal) WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets());
    L17:
        r13.provide((ModifierLocal) WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets(), r1);
        Placeable.PlacementScope.place$default(r17, r14.measure-BRTryo0(Constraints.Companion.fixed-JhjzzOo(r15, r16)), 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    L7:
        long r2 = LayoutCoordinatesKt.positionInRoot(r0);
        long r3 = r0.getSize-YbymL2g();
        long r9 = Float.floatToRawIntBits((int) (r3 >> 32));
        long r4 = r0.localToRoot-MK-Hz9U(Offset.constructor-impl((((long) Float.floatToRawIntBits((int) (r3 & 4294967295L))) & 4294967295L) | (r9 << 32)));
        long r10 = LayoutCoordinatesKt.findRootCoordinates(r0).getSize-YbymL2g();
        int r5 = Math.round(Float.intBitsToFloat((int) (r2 >> 32)));
        int r6 = Math.round(Float.intBitsToFloat((int) (r2 & 4294967295L)));
        int r7 = ((int) (r10 >> 32)) - Math.round(Float.intBitsToFloat((int) (r4 >> 32)));
        int r8 = ((int) (r10 & 4294967295L)) - Math.round(Float.intBitsToFloat((int) (r4 & 4294967295L)));
        InsetsValues r11 = r13.insets.getValue$foundation_layout();
        if (r11.getLeft() == r5) goto L10;
    L15:
        r13.insets.setValue$foundation_layout(new InsetsValues(r5, r6, r7, r8));
    L16:
        r1 = r13.insets;
        goto L17
    L10:
        if (r11.getTop() != r6) goto L15;
        if (r11.getRight() != r7) goto L15;
        if (r11.getBottom() == r8) goto L16;
        goto L15
    }

    public int minIntrinsicHeight(IntrinsicMeasureScope r1, IntrinsicMeasurable r2, int r3) {
        return r2.minIntrinsicHeight(r3);
    }

    public int minIntrinsicWidth(IntrinsicMeasureScope r1, IntrinsicMeasurable r2, int r3) {
        return r2.minIntrinsicWidth(r3);
    }

    public int maxIntrinsicHeight(IntrinsicMeasureScope r1, IntrinsicMeasurable r2, int r3) {
        return r2.maxIntrinsicHeight(r3);
    }

    public int maxIntrinsicWidth(IntrinsicMeasureScope r1, IntrinsicMeasurable r2, int r3) {
        return r2.maxIntrinsicWidth(r3);
    }

    public void onGloballyPositioned(LayoutCoordinates r5) {
        long r0 = IntOffsetKt.round-k-4lQ0M(LayoutCoordinatesKt.positionInRoot(r5));
        boolean r6 = IntOffset.equals-impl0(this.oldPosition, r0);
        this.oldPosition = r0;
        if (r6 == true) goto L6;
        LayoutModifierNodeKt.invalidatePlacement(this);
        return;
    }
}
