package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u001d\u001a\u00020\u001e*\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0!2\u0006\u0010#\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J(\u0010'\u001a\u00020\u000f*\u00020(2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0!0!2\u0006\u0010*\u001a\u00020\u000fH\u0016J(\u0010+\u001a\u00020\u000f*\u00020(2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0!0!2\u0006\u0010,\u001a\u00020\u000fH\u0016J(\u0010-\u001a\u00020\u000f*\u00020(2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0!0!2\u0006\u0010,\u001a\u00020\u000fH\u0016J(\u0010.\u001a\u00020\u000f*\u00020(2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0!0!2\u0006\u0010*\u001a\u00020\u000fH\u0016JD\u0010/\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020)0!2\u0006\u00100\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J$\u00102\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020)0!2\u0006\u0010*\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000fJD\u00104\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020)0!2\u0006\u00105\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u00106\u001a\u00020\u000f*\u00020)2\u0006\u00107\u001a\u00020\u000fJ\u0012\u00108\u001a\u00020\u000f*\u00020)2\u0006\u00107\u001a\u00020\u000fJ\u0012\u00109\u001a\u00020\u000f*\u00020)2\u0006\u00107\u001a\u00020\u000fJ\t\u0010:\u001a\u00020\u0004HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\u0010\u0010=\u001a\u00020\nHÂ\u0003¢\u0006\u0004\b>\u0010?J\t\u0010@\u001a\u00020\fHÆ\u0003J\u0010\u0010A\u001a\u00020\nHÂ\u0003¢\u0006\u0004\bB\u0010?J\t\u0010C\u001a\u00020\u000fHÂ\u0003J\t\u0010D\u001a\u00020\u000fHÂ\u0003J\t\u0010E\u001a\u00020\u0012HÂ\u0003Jj\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\bG\u0010HJ\u0013\u0010I\u001a\u00020\u00042\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\t\u0010L\u001a\u00020\u000fHÖ\u0001J\t\u0010M\u001a\u00020NHÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Landroidx/compose/foundation/layout/FlowMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "isHorizontal", "", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "crossAxisArrangementSpacing", "maxItemsInMainAxis", "", "maxLines", "overflow", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "<init>", "(ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/CrossAxisAlignment;FIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "()Z", "getHorizontalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "F", "getCrossAxisAlignment", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicWidth", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "minIntrinsicHeight", "width", "maxIntrinsicHeight", "maxIntrinsicWidth", "minIntrinsicMainAxisSize", "crossAxisAvailable", "crossAxisSpacing", "maxIntrinsicMainAxisSize", "arrangementSpacing", "intrinsicCrossAxisSize", "mainAxisAvailable", "maxMainAxisIntrinsicItemSize", "size", "minCrossAxisIntrinsicItemSize", "minMainAxisIntrinsicItemSize", "component1", "component2", "component3", "component4", "component4-D9Ej5fM", "()F", "component5", "component6", "component6-D9Ej5fM", "component7", "component8", "component9", "copy", "copy-QuyCDyQ", "(ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/CrossAxisAlignment;FIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)Landroidx/compose/foundation/layout/FlowMeasurePolicy;", "equals", "other", "", "hashCode", "toString", "", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class FlowMeasurePolicy implements MultiContentMeasurePolicy, FlowLineMeasurePolicy {
    private final CrossAxisAlignment crossAxisAlignment;
    private final float crossAxisArrangementSpacing;
    private final Arrangement.Horizontal horizontalArrangement;
    private final boolean isHorizontal;
    private final float mainAxisSpacing;
    private final int maxItemsInMainAxis;
    private final int maxLines;
    private final FlowLayoutOverflowState overflow;
    private final Arrangement.Vertical verticalArrangement;

    public static /* synthetic */ Unit $r8$lambda$cIdFMbdJfW7jDLbyN01puGq4A9s(Placeable.PlacementScope r0) {
        return measure_3p2s80s$lambda$1(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$j319UZQJzCATxL5aR1IHhpjJ4jY(Placeable.PlacementScope r0) {
        return measure_3p2s80s$lambda$0(r0);
    }

    public /* synthetic */ FlowMeasurePolicy(boolean r1, Arrangement.Horizontal r2, Arrangement.Vertical r3, float r4, CrossAxisAlignment r5, float r6, int r7, int r8, FlowLayoutOverflowState r9, DefaultConstructorMarker r10) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    private final float m942component4D9Ej5fM() {
        return this.mainAxisSpacing;
    }

    /* JADX INFO: renamed from: component6-D9Ej5fM, reason: not valid java name */
    private final float m943component6D9Ej5fM() {
        return this.crossAxisArrangementSpacing;
    }

    private final int component7() {
        return this.maxItemsInMainAxis;
    }

    private final int component8() {
        return this.maxLines;
    }

    private final FlowLayoutOverflowState component9() {
        return this.overflow;
    }

    /* JADX INFO: renamed from: copy-QuyCDyQ$default, reason: not valid java name */
    public static /* synthetic */ FlowMeasurePolicy m944copyQuyCDyQ$default(FlowMeasurePolicy r0, boolean r1, Arrangement.Horizontal r2, Arrangement.Vertical r3, float r4, CrossAxisAlignment r5, float r6, int r7, int r8, FlowLayoutOverflowState r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r1 = r0.isHorizontal;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r2 = r0.horizontalArrangement;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r3 = r0.verticalArrangement;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r4 = r0.mainAxisSpacing;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r5 = r0.crossAxisAlignment;
    L18:
        if ((r10 & 32) == 0) goto L21;
        r6 = r0.crossAxisArrangementSpacing;
    L21:
        if ((r10 & 64) == 0) goto L24;
        r7 = r0.maxItemsInMainAxis;
    L24:
        if ((r10 & 128) == 0) goto L27;
        r8 = r0.maxLines;
    L27:
        if ((r10 & 256) == 0) goto L29;
        r9 = r0.overflow;
    L29:
        int r12 = r8;
        FlowLayoutOverflowState r13 = r9;
        float r14 = r6;
        int r15 = r7;
        float r16 = r4;
        CrossAxisAlignment r17 = r5;
        Arrangement.Vertical r18 = r3;
        boolean r19 = r1;
        return r0.m945copyQuyCDyQ(r19, r2, r18, r16, r17, r14, r15, r12, r13);
    }

    public final boolean component1() {
        return this.isHorizontal;
    }

    public final Arrangement.Horizontal component2() {
        return this.horizontalArrangement;
    }

    public final Arrangement.Vertical component3() {
        return this.verticalArrangement;
    }

    public final CrossAxisAlignment component5() {
        return this.crossAxisAlignment;
    }

    /* JADX INFO: renamed from: copy-QuyCDyQ, reason: not valid java name */
    public final FlowMeasurePolicy m945copyQuyCDyQ(boolean r12, Arrangement.Horizontal r13, Arrangement.Vertical r14, float r15, CrossAxisAlignment r16, float r17, int r18, int r19, FlowLayoutOverflowState r20) {
        return new FlowMeasurePolicy(r12, r13, r14, r15, r16, r17, r18, r19, r20, null);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FlowMeasurePolicy) == true) goto L8;
        return false;
    L8:
        FlowMeasurePolicy r6 = (FlowMeasurePolicy) r5;
        if (this.isHorizontal == r6.isHorizontal) goto L12;
        return false;
    L12:
        if (Intrinsics.areEqual(this.horizontalArrangement, r6.horizontalArrangement) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.areEqual(this.verticalArrangement, r6.verticalArrangement) == true) goto L18;
        return false;
    L18:
        if (Dp.equals-impl0(this.mainAxisSpacing, r6.mainAxisSpacing) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.areEqual(this.crossAxisAlignment, r6.crossAxisAlignment) == true) goto L24;
        return false;
    L24:
        if (Dp.equals-impl0(this.crossAxisArrangementSpacing, r6.crossAxisArrangementSpacing) == true) goto L27;
        return false;
    L27:
        if (this.maxItemsInMainAxis == r6.maxItemsInMainAxis) goto L30;
        return false;
    L30:
        if (this.maxLines == r6.maxLines) goto L33;
        return false;
    L33:
        if (Intrinsics.areEqual(this.overflow, r6.overflow) == true) goto L35;
        return false;
    L35:
        return true;
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.isHorizontal) * 31) + this.horizontalArrangement.hashCode()) * 31) + this.verticalArrangement.hashCode()) * 31) + Dp.hashCode-impl(this.mainAxisSpacing)) * 31) + this.crossAxisAlignment.hashCode()) * 31) + Dp.hashCode-impl(this.crossAxisArrangementSpacing)) * 31) + Integer.hashCode(this.maxItemsInMainAxis)) * 31) + Integer.hashCode(this.maxLines)) * 31) + this.overflow.hashCode();
    }

    public String toString() {
        return "FlowMeasurePolicy(isHorizontal=" + this.isHorizontal + ", horizontalArrangement=" + this.horizontalArrangement + ", verticalArrangement=" + this.verticalArrangement + ", mainAxisSpacing=" + Dp.toString-impl(this.mainAxisSpacing) + ", crossAxisAlignment=" + this.crossAxisAlignment + ", crossAxisArrangementSpacing=" + Dp.toString-impl(this.crossAxisArrangementSpacing) + ", maxItemsInMainAxis=" + this.maxItemsInMainAxis + ", maxLines=" + this.maxLines + ", overflow=" + this.overflow + ')';
    }

    private FlowMeasurePolicy(boolean r1, Arrangement.Horizontal r2, Arrangement.Vertical r3, float r4, CrossAxisAlignment r5, float r6, int r7, int r8, FlowLayoutOverflowState r9) {
        this.isHorizontal = r1;
        this.horizontalArrangement = r2;
        this.verticalArrangement = r3;
        this.mainAxisSpacing = r4;
        this.crossAxisAlignment = r5;
        this.crossAxisArrangementSpacing = r6;
        this.maxItemsInMainAxis = r7;
        this.maxLines = r8;
        this.overflow = r9;
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public boolean isHorizontal() {
        return this.isHorizontal;
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public Arrangement.Horizontal getHorizontalArrangement() {
        return this.horizontalArrangement;
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public Arrangement.Vertical getVerticalArrangement() {
        return this.verticalArrangement;
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public CrossAxisAlignment getCrossAxisAlignment() {
        return this.crossAxisAlignment;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m946measure3p2s80s(MeasureScope r11, List<? extends List<? extends Measurable>> r12, long r13) {
        if (this.maxLines == 0) goto L31;
        if (this.maxItemsInMainAxis == 0) goto L31;
        if (r12.isEmpty() == true) goto L31;
        if (Constraints.getMaxHeight-impl(r13) == 0) goto L11;
    L13:
        List r0 = (List) CollectionsKt.first(r12);
        if (r0.isEmpty() == true) goto L16;
        List r14 = (List) CollectionsKt.getOrNull(r12, 1);
        Measurable r1 = null;
        if (r14 == null) goto L20;
        Measurable r5 = (Measurable) CollectionsKt.firstOrNull(r14);
    L21:
        List r15 = (List) CollectionsKt.getOrNull(r12, 2);
        if (r15 == null) goto L24;
        r1 = (Measurable) CollectionsKt.firstOrNull(r15);
    L24:
        Measurable r6 = r1;
        this.overflow.setItemCount$foundation_layout(r0.size());
        FlowMeasurePolicy r2 = this;
        this.overflow.m929setOverflowMeasurableshBUhpc$foundation_layout(r2, r5, r6, r13);
        Iterator r16 = r0.iterator();
        float r3 = this.mainAxisSpacing;
        float r4 = this.crossAxisArrangementSpacing;
        if (isHorizontal() == false) goto L27;
        LayoutOrientation r17 = LayoutOrientation.Horizontal;
    L29:
        return FlowLayoutKt.m923breakDownItemsdi9J0FM(r11, r2, r16, r3, r4, OrientationIndependentConstraints.m989constructorimpl(r13, r17), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    L27:
        r17 = LayoutOrientation.Vertical;
        goto L29
    L20:
        r5 = null;
        goto L21
    L16:
        return MeasureScope.layout$default(r11, 0, 0, null, new FlowMeasurePolicy$$ExternalSyntheticLambda1(), 4, null);
    L11:
        if (this.overflow.getType$foundation_layout() == FlowLayoutOverflow.OverflowType.Visible) goto L13;
    L31:
        return MeasureScope.layout$default(r11, 0, 0, null, new FlowMeasurePolicy$$ExternalSyntheticLambda0(), 4, null);
    }

    private static final Unit measure_3p2s80s$lambda$0(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }

    private static final Unit measure_3p2s80s$lambda$1(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }

    public int minIntrinsicWidth(IntrinsicMeasureScope r14, List<? extends List<? extends IntrinsicMeasurable>> r15, int r16) {
        FlowLayoutOverflowState r3 = this.overflow;
        List r4 = (List) CollectionsKt.getOrNull(r15, 1);
        IntrinsicMeasurable r5 = null;
        if (r4 == null) goto L5;
        IntrinsicMeasurable r6 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(r4);
    L6:
        List r7 = (List) CollectionsKt.getOrNull(r15, 2);
        if (r7 == null) goto L9;
        r5 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(r7);
    L9:
        r3.m930setOverflowMeasurableshBUhpc$foundation_layout(r6, r5, isHorizontal(), ConstraintsKt.Constraints$default(0, 0, 0, r16, 7, null));
        if (isHorizontal() == false) goto L16;
        List<? extends IntrinsicMeasurable> r2 = (List) CollectionsKt.firstOrNull(r15);
        if (r2 != null) goto L15;
        r2 = CollectionsKt.emptyList();
    L15:
        return minIntrinsicMainAxisSize(r2, r16, r14.roundToPx-0680j_4(this.mainAxisSpacing), r14.roundToPx-0680j_4(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    L16:
        List<? extends IntrinsicMeasurable> r8 = (List) CollectionsKt.firstOrNull(r15);
        if (r8 != null) goto L20;
        r8 = CollectionsKt.emptyList();
    L20:
        return intrinsicCrossAxisSize(r8, r16, r14.roundToPx-0680j_4(this.mainAxisSpacing), r14.roundToPx-0680j_4(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    L5:
        r6 = null;
        goto L6
    }

    public int minIntrinsicHeight(IntrinsicMeasureScope r14, List<? extends List<? extends IntrinsicMeasurable>> r15, int r16) {
        FlowLayoutOverflowState r3 = this.overflow;
        List r4 = (List) CollectionsKt.getOrNull(r15, 1);
        IntrinsicMeasurable r5 = null;
        if (r4 == null) goto L5;
        IntrinsicMeasurable r6 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(r4);
    L6:
        List r7 = (List) CollectionsKt.getOrNull(r15, 2);
        if (r7 == null) goto L9;
        r5 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(r7);
    L9:
        r3.m930setOverflowMeasurableshBUhpc$foundation_layout(r6, r5, isHorizontal(), ConstraintsKt.Constraints$default(0, r16, 0, 0, 13, null));
        if (isHorizontal() == false) goto L16;
        List<? extends IntrinsicMeasurable> r2 = (List) CollectionsKt.firstOrNull(r15);
        if (r2 != null) goto L15;
        r2 = CollectionsKt.emptyList();
    L15:
        return intrinsicCrossAxisSize(r2, r16, r14.roundToPx-0680j_4(this.mainAxisSpacing), r14.roundToPx-0680j_4(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    L16:
        List<? extends IntrinsicMeasurable> r8 = (List) CollectionsKt.firstOrNull(r15);
        if (r8 != null) goto L20;
        r8 = CollectionsKt.emptyList();
    L20:
        return minIntrinsicMainAxisSize(r8, r16, r14.roundToPx-0680j_4(this.mainAxisSpacing), r14.roundToPx-0680j_4(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    L5:
        r6 = null;
        goto L6
    }

    public int maxIntrinsicHeight(IntrinsicMeasureScope r14, List<? extends List<? extends IntrinsicMeasurable>> r15, int r16) {
        FlowLayoutOverflowState r3 = this.overflow;
        List r4 = (List) CollectionsKt.getOrNull(r15, 1);
        IntrinsicMeasurable r5 = null;
        if (r4 == null) goto L5;
        IntrinsicMeasurable r6 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(r4);
    L6:
        List r7 = (List) CollectionsKt.getOrNull(r15, 2);
        if (r7 == null) goto L9;
        r5 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(r7);
    L9:
        r3.m930setOverflowMeasurableshBUhpc$foundation_layout(r6, r5, isHorizontal(), ConstraintsKt.Constraints$default(0, r16, 0, 0, 13, null));
        if (isHorizontal() == false) goto L16;
        List<? extends IntrinsicMeasurable> r2 = (List) CollectionsKt.firstOrNull(r15);
        if (r2 != null) goto L15;
        r2 = CollectionsKt.emptyList();
    L15:
        return intrinsicCrossAxisSize(r2, r16, r14.roundToPx-0680j_4(this.mainAxisSpacing), r14.roundToPx-0680j_4(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    L16:
        List<? extends IntrinsicMeasurable> r8 = (List) CollectionsKt.firstOrNull(r15);
        if (r8 != null) goto L20;
        r8 = CollectionsKt.emptyList();
    L20:
        return maxIntrinsicMainAxisSize(r8, r16, r14.roundToPx-0680j_4(this.mainAxisSpacing));
    L5:
        r6 = null;
        goto L6
    }

    public int maxIntrinsicWidth(IntrinsicMeasureScope r14, List<? extends List<? extends IntrinsicMeasurable>> r15, int r16) {
        FlowLayoutOverflowState r3 = this.overflow;
        List r4 = (List) CollectionsKt.getOrNull(r15, 1);
        IntrinsicMeasurable r5 = null;
        if (r4 == null) goto L5;
        IntrinsicMeasurable r6 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(r4);
    L6:
        List r7 = (List) CollectionsKt.getOrNull(r15, 2);
        if (r7 == null) goto L9;
        r5 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(r7);
    L9:
        r3.m930setOverflowMeasurableshBUhpc$foundation_layout(r6, r5, isHorizontal(), ConstraintsKt.Constraints$default(0, 0, 0, r16, 7, null));
        if (isHorizontal() == false) goto L16;
        List<? extends IntrinsicMeasurable> r2 = (List) CollectionsKt.firstOrNull(r15);
        if (r2 != null) goto L15;
        r2 = CollectionsKt.emptyList();
    L15:
        return maxIntrinsicMainAxisSize(r2, r16, r14.roundToPx-0680j_4(this.mainAxisSpacing));
    L16:
        List<? extends IntrinsicMeasurable> r8 = (List) CollectionsKt.firstOrNull(r15);
        if (r8 != null) goto L20;
        r8 = CollectionsKt.emptyList();
    L20:
        return intrinsicCrossAxisSize(r8, r16, r14.roundToPx-0680j_4(this.mainAxisSpacing), r14.roundToPx-0680j_4(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    L5:
        r6 = null;
        goto L6
    }

    public final int maxIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> r11, int r12, int r13) {
        int r0 = this.maxItemsInMainAxis;
        int r1 = r11.size();
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r3 >= r1) goto L12;
        int r7 = maxMainAxisIntrinsicItemSize(r11.get(r3), r12) + r13;
        int r8 = r3 + 1;
        if ((r8 - r5) != r0) goto L7;
    L10:
        r4 = Math.max(r4, (r6 + r7) - r13);
        r6 = 0;
        r5 = r3;
    L11:
        r3 = r8;
        goto L3
    L7:
        if (r8 == r11.size()) goto L10;
        r6 = r6 + r7;
        goto L11
    L12:
        return r4;
    }

    public final int maxMainAxisIntrinsicItemSize(IntrinsicMeasurable r1, int r2) {
        if (isHorizontal() == false) goto L7;
        return r1.maxIntrinsicWidth(r2);
    L7:
        return r1.maxIntrinsicHeight(r2);
    }

    public final int minCrossAxisIntrinsicItemSize(IntrinsicMeasurable r1, int r2) {
        if (isHorizontal() == false) goto L7;
        return r1.minIntrinsicHeight(r2);
    L7:
        return r1.minIntrinsicWidth(r2);
    }

    public final int minMainAxisIntrinsicItemSize(IntrinsicMeasurable r1, int r2) {
        if (isHorizontal() == false) goto L7;
        return r1.minIntrinsicWidth(r2);
    L7:
        return r1.minIntrinsicHeight(r2);
    }

    public final int minIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> r15, int r16, int r17, int r18, int r19, int r20, FlowLayoutOverflowState r21) {
        int r6 = r19;
        int r7 = r20;
        if (r15.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r1 = r15.size();
        int[] r2 = new int[r1];
        int r4 = r15.size();
        int[] r3 = new int[r4];
        int r8 = r15.size();
        int r10 = 0;
    L6:
        if (r10 >= r8) goto L8;
        IntrinsicMeasurable r11 = r15.get(r10);
        int r12 = minMainAxisIntrinsicItemSize(r11, r16);
        r2[r10] = r12;
        r3[r10] = minCrossAxisIntrinsicItemSize(r11, r12);
        r10 = r10 + 1;
        goto L6
    L8:
        int r14 = Integer.MAX_VALUE;
        if (r7 == Integer.MAX_VALUE) goto L12;
        if (r6 == Integer.MAX_VALUE) goto L12;
        r14 = r6 * r7;
    L12:
        int r13 = 1;
        if (r14 >= r15.size()) goto L20;
        if (r21.getType$foundation_layout() != FlowLayoutOverflow.OverflowType.ExpandIndicator) goto L17;
    L18:
        int r9 = 1;
    L27:
        int r110 = Math.min(r14 - r9, r15.size());
        int r22 = ArraysKt.sum(r2) + ((r15.size() - 1) * r17);
        if (r4 == 0) goto L64;
        int r5 = r3[0];
        int r111 = ArraysKt.getLastIndex(r3);
        if (1 > r111) goto L37;
        int r112 = 1;
    L32:
        int r113 = r3[r112];
        if (r5 >= r113) goto L35;
        r5 = r113;
    L35:
        if (r112 == r111) goto L37;
        r112 = r112 + 1;
    L37:
        if (r1 == 0) goto L62;
        int r23 = r2[0];
        int r24 = ArraysKt.getLastIndex(r2);
        if (1 > r24) goto L45;
    L40:
        int r114 = r2[r13];
        if (r23 >= r114) goto L43;
        r23 = r114;
    L43:
        if (r13 == r24) goto L45;
        r13 = r13 + 1;
    L45:
        int r115 = r23;
        int r116 = r22;
    L46:
        if (r115 > r116) goto L60;
        if (r5 == r16) goto L60;
        int r25 = (r115 + r116) / 2;
        long r117 = FlowLayoutKt.access$intrinsicCrossAxisSize(r15, r2, r3, r25, r17, r18, r6, r7, r21);
        r5 = IntIntPair.m86getFirstimpl(r117);
        int r0 = IntIntPair.m87getSecondimpl(r117);
        if (r5 > r16) goto L56;
        if (r0 < r110) goto L56;
        if (r5 >= r16) goto L55;
        r116 = r25 - 1;
    L59:
        r6 = r19;
        r7 = r20;
        r22 = r25;
        goto L46
    L55:
        return r25;
    L56:
        r115 = r25 + 1;
        if (r115 <= r116) goto L59;
        return r115;
    L60:
        return r22;
    L62:
        throw new NoSuchElementException();
    L64:
        throw new NoSuchElementException();
    L17:
        if (r21.getType$foundation_layout() == FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator) goto L18;
    L20:
        if (r14 >= r15.size()) goto L22;
    L26:
        r9 = 0;
        goto L27
    L22:
        if (r7 < r21.getMinLinesToShowCollapse$foundation_layout()) goto L26;
        if (r21.getType$foundation_layout() != FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator) goto L26;
        goto L26
    }

    public final int intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> r26, int r27, int r28, int r29, int r30, int r31, FlowLayoutOverflowState r32) {
        int r4 = 0;
        if (r26.isEmpty() == false) goto L5;
        long r0 = IntIntPair.m82constructorimpl(0, 0);
    L65:
        return IntIntPair.m86getFirstimpl(r0);
    L5:
        FlowLayoutBuildingBlocks r10 = new FlowLayoutBuildingBlocks(r30, r32, OrientationIndependentConstraints.m987constructorimpl(0, r27, 0, Integer.MAX_VALUE), r31, r28, r29, null);
        IntrinsicMeasurable r5 = (IntrinsicMeasurable) CollectionsKt.getOrNull(r26, 0);
        if (r5 == null) goto L8;
        int r6 = minCrossAxisIntrinsicItemSize(r5, r27);
    L9:
        if (r5 == null) goto L11;
        int r7 = minMainAxisIntrinsicItemSize(r5, r6);
    L12:
        boolean r9 = true;
        if (r26.size() <= 1) goto L15;
        boolean r11 = true;
    L16:
        long r13 = IntIntPair.m82constructorimpl(r27, Integer.MAX_VALUE);
        if (r5 != null) goto L19;
        IntIntPair r15 = null;
    L20:
        int r17 = 0;
        if (r10.m918getWrapInfoOpUlnko(r11, 0, r13, r15, 0, 0, 0, false, false).isLastItemInContainer() == false) goto L30;
        if (r5 != null) goto L25;
        r9 = false;
    L25:
        IntIntPair r1 = r32.m928ellipsisSizeF35zmw$foundation_layout(r9, 0, 0);
        if (r1 == null) goto L28;
        int r2 = IntIntPair.m87getSecondimpl(r1.m90unboximpl());
    L29:
        r0 = IntIntPair.m82constructorimpl(r2, 0);
        goto L65
    L28:
        r2 = 0;
        goto L29
    L30:
        int r8 = r26.size();
        int r14 = r27;
        int r12 = 0;
        int r16 = 0;
        int r21 = 0;
        int r18 = 0;
        int r19 = 0;
    L31:
        if (r12 >= r8) goto L63;
        int r20 = r14 - r7;
        int r110 = r12 + 1;
        int r111 = Math.max(r19, r6);
        IntrinsicMeasurable r22 = (IntrinsicMeasurable) CollectionsKt.getOrNull(r26, r110);
        if (r22 == null) goto L35;
        int r112 = minCrossAxisIntrinsicItemSize(r22, r27);
    L36:
        if (r22 == null) goto L38;
        int r113 = minMainAxisIntrinsicItemSize(r22, r112) + r28;
    L40:
        if ((r12 + 2) >= r26.size()) goto L42;
        boolean r23 = true;
    L43:
        int r114 = r110 - r21;
        int r115 = r18;
        long r116 = IntIntPair.m82constructorimpl(r20, Integer.MAX_VALUE);
        if (r22 != null) goto L46;
        IntIntPair r24 = null;
    L47:
        int r25 = r113;
        int r210 = r112;
        FlowLayoutBuildingBlocks.WrapInfo r117 = r10.m918getWrapInfoOpUlnko(r23, r114, r116, r24, r115, r17, r111, false, false);
        if (r117.isLastItemInLine() == false) goto L61;
        int r118 = r17 + (r111 + r29);
        if (r22 == null) goto L52;
        boolean r119 = true;
    L53:
        FlowLayoutBuildingBlocks.WrapEllipsisInfo r33 = r10.getWrapEllipsisInfo(r117, r119, r115, r118, r20, r114);
        int r120 = r25 - r28;
        r18 = r115 + 1;
        if (r117.isLastItemInContainer() == true) goto L55;
        r17 = r118;
        r7 = r120;
        r21 = r110;
        r19 = 0;
        r14 = r27;
    L62:
        r6 = r210;
        r12 = r110;
        r16 = r12;
        r4 = 0;
        goto L31
    L55:
        if (r33 == null) goto L59;
        long r3 = r33.m919getEllipsisSizeOO21N7I();
        if (r33.getPlaceEllipsisOnLastContentLine() == true) goto L59;
        r118 = r118 + (IntIntPair.m87getSecondimpl(r3) + r29);
    L59:
        r17 = r118;
        r16 = r110;
        goto L63
    L52:
        r119 = false;
        goto L53
    L61:
        r14 = r20;
        r18 = r115;
        r19 = r111;
        r7 = r25;
        goto L62
    L46:
        r24 = IntIntPair.m79boximpl(IntIntPair.m82constructorimpl(r113, r112));
        goto L47
    L42:
        r23 = false;
        goto L43
    L38:
        r113 = r4;
        goto L40
    L35:
        r112 = r4;
    L63:
        r0 = IntIntPair.m82constructorimpl(r17 - r29, r16);
        goto L65
    L19:
        r15 = IntIntPair.m79boximpl(IntIntPair.m82constructorimpl(r7, r6));
        goto L20
    L15:
        r11 = false;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L8:
        r6 = 0;
        goto L9
    }
}
