package androidx.compose.foundation;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: Image.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ImageKt$Image$1$1 implements MeasurePolicy {
    public static final ImageKt$Image$1$1 INSTANCE = null;

    public static /* synthetic */ Unit $r8$lambda$CYUkPnDiikVPTZSEMpgM5g5Ov1k(Placeable.PlacementScope r0) {
        return measure_3p2s80s$lambda$0(r0);
    }

    static {
        INSTANCE = new ImageKt$Image$1$1();
    }

    ImageKt$Image$1$1() {
    }

    private static final Unit measure_3p2s80s$lambda$0(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m426measure3p2s80s(MeasureScope r8, List<? extends Measurable> r9, long r10) {
        return MeasureScope.layout$default(r8, Constraints.getMinWidth-impl(r10), Constraints.getMinHeight-impl(r10), null, new ImageKt$Image$1$1$$ExternalSyntheticLambda0(), 4, null);
    }
}
