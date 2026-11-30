package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0016J\f\u0010\u0014\u001a\u00020\u0012*\u00020\u0013H\u0016J7\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJg\u0010\u001e\u001a\u00020\u001f2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\b\u0010)\u001a\u0004\u0018\u00010&2\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010-J(\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00122\u0006\u00100\u001a\u0002012\u0006\u0010$\u001a\u00020\u0012H\u0016J(\u00102\u001a\u0002032\u0006\u0010'\u001a\u00020\u00122\u0006\u00104\u001a\u00020&2\u0006\u0010%\u001a\u00020&2\u0006\u0010\"\u001a\u00020#H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00065À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "isHorizontal", "", "()Z", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getHorizontalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCrossAxisAlignment", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "mainAxisSize", "", "Landroidx/compose/ui/layout/Placeable;", "crossAxisSize", "createConstraints", "Landroidx/compose/ui/unit/Constraints;", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "isPrioritizing", "createConstraints-xF2OJ5Q", "(IIIIZ)J", "placeHelper", "Landroidx/compose/ui/layout/MeasureResult;", "placeables", "", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "beforeCrossAxisAlignmentLine", "mainAxisPositions", "", "mainAxisLayoutSize", "crossAxisLayoutSize", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "([Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/MeasureScope;I[III[IIII)Landroidx/compose/ui/layout/MeasureResult;", "getCrossAxisPosition", "placeable", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "populateMainAxisPositions", "", "childrenMainAxisSize", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FlowLineMeasurePolicy extends RowColumnMeasurePolicy {
    static /* synthetic */ Unit $r8$lambda$czdbLx6fR144pMN1voEPWOL5J8Y(int[] r0, int r1, int r2, int r3, Placeable[] r4, FlowLineMeasurePolicy r5, int r6, LayoutDirection r7, int r8, int[] r9, Placeable.PlacementScope r10) {
        return placeHelper$lambda$1$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    CrossAxisAlignment getCrossAxisAlignment();

    Arrangement.Horizontal getHorizontalArrangement();

    Arrangement.Vertical getVerticalArrangement();

    boolean isHorizontal();

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default int mainAxisSize(Placeable r1) {
        if (isHorizontal() == false) goto L7;
        return r1.getMeasuredWidth();
    L7:
        return r1.getMeasuredHeight();
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default int crossAxisSize(Placeable r1) {
        if (isHorizontal() == false) goto L7;
        return r1.getMeasuredHeight();
    L7:
        return r1.getMeasuredWidth();
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* JADX INFO: renamed from: createConstraints-xF2OJ5Q */
    default long mo894createConstraintsxF2OJ5Q(int r1, int r2, int r3, int r4, boolean r5) {
        if (isHorizontal() == false) goto L7;
        return RowKt.createRowConstraints(r5, r1, r2, r3, r4);
    L7:
        return ColumnKt.createColumnConstraints(r5, r1, r2, r3, r4);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default MeasureResult placeHelper(final Placeable[] r15, MeasureScope r16, final int r17, final int[] r18, int r19, final int r20, final int[] r21, final int r22, final int r23, final int r24) {
        if (isHorizontal() == false) goto L5;
        int r0 = r19;
        int r1 = r20;
    L7:
        if (isHorizontal() == false) goto L9;
        LayoutDirection r2 = LayoutDirection.Ltr;
    L10:
        final LayoutDirection r11 = r2;
        Function1 r3 = new FlowLineMeasurePolicy$$ExternalSyntheticLambda0(r21, r22, r23, r24, r15, this, r20, r11, r17, r18);
        return MeasureScope.layout$default(r16, r0, r1, null, r3, 4, null);
    L9:
        r2 = r16.getLayoutDirection();
        goto L10
    L5:
        r1 = r19;
        r0 = r20;
        goto L7
    }

    private static Unit placeHelper$lambda$1$lambda$0(int[] r12, int r13, int r14, int r15, Placeable[] r16, FlowLineMeasurePolicy r17, int r18, LayoutDirection r19, int r20, int[] r21, Placeable.PlacementScope r22) {
        if (r12 == null) goto L4;
        int r110 = r12[r13];
    L5:
        int r0 = r14;
    L6:
        if (r0 >= r15) goto L13;
        Placeable r2 = r16[r0];
        Intrinsics.checkNotNull(r2);
        int r3 = r17.getCrossAxisPosition(r2, r18, r19, r20) + r110;
        if (r17.isHorizontal() == false) goto L10;
        Placeable.PlacementScope.place$default(r22, r2, r21[r0 - r14], r3, 0.0f, 4, null);
    L11:
        r0 = r0 + 1;
        goto L6
    L10:
        Placeable.PlacementScope.place$default(r22, r2, r3, r21[r0 - r14], 0.0f, 4, null);
        goto L11
    L13:
        return Unit.INSTANCE;
    L4:
        r110 = 0;
        goto L5
    }

    default int getCrossAxisPosition(Placeable r2, int r3, LayoutDirection r4, int r5) {
        RowColumnParentData r0 = RowColumnImplKt.getRowColumnParentData(r2);
        if (r0 == null) goto L6;
        CrossAxisAlignment r1 = r0.getCrossAxisAlignment();
        if (r1 == null) goto L6;
    L8:
        return r1.align$foundation_layout(r3 - crossAxisSize(r2), r4, r2, r5);
    L6:
        r1 = getCrossAxisAlignment();
        goto L8
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default void populateMainAxisPositions(int r8, int[] r9, int[] r10, MeasureScope r11) {
        if (isHorizontal() == false) goto L6;
        getHorizontalArrangement().arrange((Density) r11, r8, r9, r11.getLayoutDirection(), r10);
        return;
    L6:
        getVerticalArrangement().arrange((Density) r11, r8, r9, r10);
    }
}
