package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: Spacer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/layout/SpacerMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "<init>", "()V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class SpacerMeasurePolicy implements MeasurePolicy {
    public static final SpacerMeasurePolicy INSTANCE = null;

    /* JADX INFO: renamed from: $r8$lambda$vgtnZRmajP27n1d-ejg2xRTWTEA, reason: not valid java name */
    public static /* synthetic */ Unit m1102$r8$lambda$vgtnZRmajP27n1dejg2xRTWTEA(Placeable.PlacementScope r0) {
        return measure_3p2s80s$lambda$1$lambda$0(r0);
    }

    static {
        INSTANCE = new SpacerMeasurePolicy();
    }

    private SpacerMeasurePolicy() {
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m1103measure3p2s80s(MeasureScope r8, List<? extends Measurable> r9, long r10) {
        int r11 = 0;
        if (Constraints.getHasFixedWidth-impl(r10) == false) goto L5;
        int r1 = Constraints.getMaxWidth-impl(r10);
    L7:
        if (Constraints.getHasFixedHeight-impl(r10) == false) goto L10;
        r11 = Constraints.getMaxHeight-impl(r10);
    L10:
        return MeasureScope.layout$default(r8, r1, r11, null, new SpacerMeasurePolicy$$ExternalSyntheticLambda0(), 4, null);
    L5:
        r1 = 0;
        goto L7
    }

    private static final Unit measure_3p2s80s$lambda$1$lambda$0(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }
}
