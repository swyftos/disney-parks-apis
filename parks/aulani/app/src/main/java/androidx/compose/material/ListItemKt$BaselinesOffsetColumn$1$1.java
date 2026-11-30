package androidx.compose.material;

import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ListItemKt$BaselinesOffsetColumn$1$1 implements MeasurePolicy {
    final /* synthetic */ List<Dp> $offsets;

    public static /* synthetic */ Unit $r8$lambda$gsZgeHc1kLQIKsdcWN1rK6zZnr4(List r0, int[] r1, Placeable.PlacementScope r2) {
        return measure_3p2s80s$lambda$4(r0, r1, r2);
    }

    ListItemKt$BaselinesOffsetColumn$1$1(List<Dp> r1) {
        this.$offsets = r1;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m2385measure3p2s80s(MeasureScope r11, List<? extends Measurable> r12, long r13) {
        long r14 = Constraints.copy-Zbe2FdA$default(r13, 0, 0, 0, Integer.MAX_VALUE, 3, null);
        ArrayList r0 = new ArrayList(r12.size());
        int r1 = r12.size();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r0.add(r12.get(r3).measure-BRTryo0(r14));
        r3 = r3 + 1;
        goto L3
    L5:
        final ArrayList r2 = r0;
        int r15 = 0;
        ArrayList r16 = r2;
        int r17 = r16.size();
        int r4 = 0;
    L6:
        if (r4 >= r17) goto L8;
        r15 = Integer.valueOf(Math.max(r15.intValue(), ((Placeable) r2.get(r4)).getWidth()));
        r4 = r4 + 1;
        goto L6
    L8:
        int r5 = r15.intValue();
        final int[] r18 = new int[r2.size()];
        List<Dp> r10 = this.$offsets;
        int r19 = r16.size();
        int r110 = 0;
        int r6 = 0;
    L9:
        if (r110 >= r19) goto L16;
        Placeable r7 = (Placeable) r2.get(r110);
        if (r110 <= 0) goto L13;
        int r8 = r110 - 1;
        int r9 = ((Placeable) r2.get(r8)).getHeight() - ((Placeable) r2.get(r8)).get(AlignmentLineKt.getLastBaseline());
    L14:
        int r20 = Math.max(0, (r11.roundToPx-0680j_4(r10.get(r110).unbox-impl()) - r7.get(AlignmentLineKt.getFirstBaseline())) - r9);
        r18[r110] = r20 + r6;
        r6 = r6 + (r20 + r7.getHeight());
        r110 = r110 + 1;
        goto L9
    L13:
        r9 = 0;
        goto L14
    L16:
        return MeasureScope.layout$default(r11, r5, r6, null, new ListItemKt$BaselinesOffsetColumn$1$1$$ExternalSyntheticLambda0(r2, r18), 4, null);
    }

    private static final Unit measure_3p2s80s$lambda$4(List r10, int[] r11, Placeable.PlacementScope r12) {
        int r0 = r10.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        Placeable.PlacementScope.placeRelative$default(r12, (Placeable) r10.get(r1), 0, r11[r1], 0.0f, 4, null);
        r1 = r1 + 1;
        goto L3
    L6:
        return Unit.INSTANCE;
    }
}
