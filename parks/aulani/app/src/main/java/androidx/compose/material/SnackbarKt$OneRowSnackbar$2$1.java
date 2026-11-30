package androidx.compose.material;

import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.util.ListUtilsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SnackbarKt$OneRowSnackbar$2$1 implements MeasurePolicy {
    final /* synthetic */ String $actionTag;
    final /* synthetic */ String $textTag;

    public static /* synthetic */ Unit $r8$lambda$Nk5iCGIvZYnqhOCHD8ebyqZRY7E(Placeable r0, int r1, Placeable r2, int r3, int r4, Placeable.PlacementScope r5) {
        return measure_3p2s80s$lambda$3(r0, r1, r2, r3, r4, r5);
    }

    SnackbarKt$OneRowSnackbar$2$1(String r1, String r2) {
        this.$actionTag = r1;
        this.$textTag = r2;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m2494measure3p2s80s(MeasureScope r20, List<? extends Measurable> r21, long r22) {
        String r3 = this.$actionTag;
        List<? extends Measurable> r4 = r21;
        int r5 = r4.size();
        int r6 = 0;
        int r7 = 0;
    L4:
        if (r7 >= r5) goto L32;
        Measurable r9 = r21.get(r7);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r9), r3) == true) goto L7;
        r7 = r7 + 1;
        goto L4
    L7:
        long r11 = r22;
        final Placeable r8 = r9.measure-BRTryo0(r11);
        int r14 = RangesKt.coerceAtLeast((Constraints.getMaxWidth-impl(r11) - r8.getWidth()) - r20.roundToPx-0680j_4(SnackbarKt.access$getTextEndExtraSpacing$p()), Constraints.getMinWidth-impl(r11));
        String r0 = this.$textTag;
        int r10 = r4.size();
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L29;
        Measurable r13 = r21.get(r12);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r13), r0) == true) goto L11;
        r12 = r12 + 1;
        r20 = r20;
        r11 = r22;
        goto L8
    L11:
        final Placeable r15 = r13.measure-BRTryo0(Constraints.copy-Zbe2FdA$default(r11, 0, r14, 0, 0, 9, null));
        int r1 = r15.get(AlignmentLineKt.getFirstBaseline());
        int r2 = r15.get(AlignmentLineKt.getLastBaseline());
        boolean r16 = true;
        if (r1 == Integer.MIN_VALUE) goto L15;
        if (r2 == Integer.MIN_VALUE) goto L15;
        boolean r17 = true;
    L16:
        if (r1 == r2) goto L20;
        if (r17 == false) goto L20;
        r16 = false;
    L20:
        final int r18 = Constraints.getMaxWidth-impl(r22) - r8.getWidth();
        if (r16 == false) goto L25;
        int r19 = Math.max(r20.roundToPx-0680j_4(SnackbarKt.access$getSnackbarMinHeightOneLine$p()), r8.getHeight());
        int r23 = (r19 - r15.getHeight()) / 2;
        int r24 = r8.get(AlignmentLineKt.getFirstBaseline());
        if (r24 == Integer.MIN_VALUE) goto L26;
        r6 = (r1 + r23) - r24;
    L26:
        final int r110 = r23;
        final int r111 = r6;
        return MeasureScope.layout$default(r20, Constraints.getMaxWidth-impl(r22), r19, null, new SnackbarKt$OneRowSnackbar$2$1$$ExternalSyntheticLambda0(r15, r110, r8, r18, r111), 4, null);
    L25:
        r23 = r20.roundToPx-0680j_4(SnackbarKt.access$getHeightToFirstLine$p()) - r1;
        r19 = Math.max(r20.roundToPx-0680j_4(SnackbarKt.access$getSnackbarMinHeightTwoLines$p()), r15.getHeight() + r23);
        r6 = (r19 - r8.getHeight()) / 2;
    L15:
        r17 = false;
        goto L16
    L29:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    L32:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    private static final Unit measure_3p2s80s$lambda$3(Placeable r14, int r15, Placeable r16, int r17, int r18, Placeable.PlacementScope r19) {
        Placeable.PlacementScope.placeRelative$default(r19, r14, 0, r15, 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(r19, r16, r17, r18, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
