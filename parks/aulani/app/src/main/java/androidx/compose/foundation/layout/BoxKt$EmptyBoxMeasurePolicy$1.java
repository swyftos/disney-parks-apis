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

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class BoxKt$EmptyBoxMeasurePolicy$1 implements MeasurePolicy {
    public static final BoxKt$EmptyBoxMeasurePolicy$1 INSTANCE = null;

    public static /* synthetic */ Unit $r8$lambda$DzEk0os17xcA1vkRdXGmNrOSzNo(Placeable.PlacementScope r0) {
        return measure_3p2s80s$lambda$0(r0);
    }

    static {
        INSTANCE = new BoxKt$EmptyBoxMeasurePolicy$1();
    }

    BoxKt$EmptyBoxMeasurePolicy$1() {
    }

    private static final Unit measure_3p2s80s$lambda$0(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m883measure3p2s80s(MeasureScope r8, List<? extends Measurable> r9, long r10) {
        return MeasureScope.layout$default(r8, Constraints.getMinWidth-impl(r10), Constraints.getMinHeight-impl(r10), null, new BoxKt$EmptyBoxMeasurePolicy$1$$ExternalSyntheticLambda0(), 4, null);
    }
}
