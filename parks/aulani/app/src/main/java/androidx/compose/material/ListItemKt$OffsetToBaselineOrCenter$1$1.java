package androidx.compose.material;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ListItemKt$OffsetToBaselineOrCenter$1$1 implements MeasurePolicy {
    final /* synthetic */ float $offset;

    public static /* synthetic */ Unit $r8$lambda$kzc7xSFzGsMrCxJdIUS8U7c_ycw(Placeable r0, int r1, Placeable.PlacementScope r2) {
        return measure_3p2s80s$lambda$0(r0, r1, r2);
    }

    ListItemKt$OffsetToBaselineOrCenter$1$1(float r1) {
        this.$offset = r1;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m2386measure3p2s80s(MeasureScope r11, List<? extends Measurable> r12, long r13) {
        final Placeable r14 = r12.get(0).measure-BRTryo0(Constraints.copy-Zbe2FdA$default(r13, 0, 0, 0, 0, 11, null));
        int r15 = r14.get(AlignmentLineKt.getFirstBaseline());
        if (r15 == Integer.MIN_VALUE) goto L5;
        final int r10 = r11.roundToPx-0680j_4(this.$offset) - r15;
        int r16 = Math.max(Constraints.getMinHeight-impl(r13), r14.getHeight() + r10);
    L6:
        int r1 = r14.getWidth();
        return MeasureScope.layout$default(r11, r1, r16, null, new ListItemKt$OffsetToBaselineOrCenter$1$1$$ExternalSyntheticLambda0(r14, r10), 4, null);
    L5:
        r16 = Math.max(Constraints.getMinHeight-impl(r13), r14.getHeight());
        r10 = IntOffset.getY-impl(Alignment.Companion.getCenter().align-KFBX0sM(IntSize.Companion.getZero-YbymL2g(), IntSize.constructor-impl((((long) 0) << 32) | (((long) (r16 - r14.getHeight())) & 4294967295L)), r11.getLayoutDirection()));
        goto L6
    }

    private static final Unit measure_3p2s80s$lambda$0(Placeable r7, int r8, Placeable.PlacementScope r9) {
        Placeable.PlacementScope.placeRelative$default(r9, r7, 0, r8, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
