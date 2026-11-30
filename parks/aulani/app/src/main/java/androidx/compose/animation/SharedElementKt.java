package androidx.compose.animation;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: SharedElement.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\b\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\t"}, d2 = {"targetBounds", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/animation/TargetData;", "getTargetBounds", "(Landroidx/compose/animation/TargetData;)Landroidx/compose/ui/geometry/Rect;", "calculateOffsetFromDirectManipulation", "Landroidx/compose/ui/geometry/Offset;", "animatedBounds", "(Landroidx/compose/animation/TargetData;Landroidx/compose/ui/geometry/Rect;)J", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SharedElementKt {
    public static final Rect getTargetBounds(TargetData r4) {
        return RectKt.Rect-tz77jQw(Offset.plus-MK-Hz9U(r4.m220getInitialMfrOffsetF1C5BW0(), r4.m222getTargetStructuralOffsetF1C5BW0()), r4.m221getSizeNHjbRc());
    }

    public static final long calculateOffsetFromDirectManipulation(TargetData r4, Rect r5) {
        return Offset.plus-MK-Hz9U(Offset.minus-MK-Hz9U(r5.getTopLeft-F1C5BW0(), r4.m220getInitialMfrOffsetF1C5BW0()), r4.m219getCurrentMfrOffsetF1C5BW0());
    }
}
