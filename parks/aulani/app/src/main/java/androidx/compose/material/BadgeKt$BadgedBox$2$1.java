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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Badge.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class BadgeKt$BadgedBox$2$1 implements MeasurePolicy {
    public static final BadgeKt$BadgedBox$2$1 INSTANCE = null;

    public static /* synthetic */ Unit $r8$lambda$KLZrOKA6QtESR8ymeZzhBaEDQRw(Placeable r0, MeasureScope r1, Placeable r2, Placeable.PlacementScope r3) {
        return measure_3p2s80s$lambda$2(r0, r1, r2, r3);
    }

    static {
        INSTANCE = new BadgeKt$BadgedBox$2$1();
    }

    BadgeKt$BadgedBox$2$1() {
    }

    private static final Unit measure_3p2s80s$lambda$2(Placeable r8, MeasureScope r9, Placeable r10, Placeable.PlacementScope r11) {
        if (r8.getWidth() <= (r9.roundToPx-0680j_4(BadgeKt.getBadgeRadius()) * 2)) goto L5;
        float r0 = BadgeKt.getBadgeWithContentHorizontalOffset();
    L6:
        Placeable.PlacementScope.placeRelative$default(r11, r10, 0, 0, 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(r11, r8, r10.getWidth() + r9.roundToPx-0680j_4(r0), (-r8.getHeight()) / 2, 0.0f, 4, null);
        return Unit.INSTANCE;
    L5:
        r0 = BadgeKt.getBadgeHorizontalOffset();
        goto L6
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m2207measure3p2s80s(final MeasureScope r18, List<? extends Measurable> r19, long r20) {
        List<? extends Measurable> r2 = r19;
        int r3 = r2.size();
        int r5 = 0;
    L4:
        if (r5 >= r3) goto L17;
        Measurable r7 = r19.get(r5);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r7), "badge") == true) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        final Placeable r4 = r7.measure-BRTryo0(Constraints.copy-Zbe2FdA$default(r20, 0, 0, 0, 0, 11, null));
        int r6 = r2.size();
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L14;
        Measurable r9 = r19.get(r8);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r9), "anchor") == true) goto L11;
        r8 = r8 + 1;
        goto L8
    L11:
        final Placeable r1 = r9.measure-BRTryo0(r20);
        return r18.layout(r1.getWidth(), r1.getHeight(), MapsKt.mapOf(new Pair[]{TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(r1.get(AlignmentLineKt.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(r1.get(AlignmentLineKt.getLastBaseline())))}), new BadgeKt$BadgedBox$2$1$$ExternalSyntheticLambda0(r4, r18, r1));
    L14:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    L17:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }
}
