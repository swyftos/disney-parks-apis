package androidx.compose.foundation.text;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: AnnotatedStringResolveInlineContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1 implements MeasurePolicy {
    public static final AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1 INSTANCE = null;

    public static /* synthetic */ Unit $r8$lambda$HqaWfdR5xeWAa93_qja2VmUBtbg(List r0, Placeable.PlacementScope r1) {
        return measure_3p2s80s$lambda$2(r0, r1);
    }

    static {
        INSTANCE = new AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1();
    }

    AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1() {
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m1458measure3p2s80s(MeasureScope r8, List<? extends Measurable> r9, long r10) {
        ArrayList r7 = new ArrayList(r9.size());
        int r0 = r9.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r7.add(r9.get(r1).measure-BRTryo0(r10));
        r1 = r1 + 1;
        goto L3
    L5:
        final ArrayList r11 = r7;
        return MeasureScope.layout$default(r8, Constraints.getMaxWidth-impl(r10), Constraints.getMaxHeight-impl(r10), null, new AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1$$ExternalSyntheticLambda0(r11), 4, null);
    }

    private static final Unit measure_3p2s80s$lambda$2(List r10, Placeable.PlacementScope r11) {
        int r0 = r10.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        Placeable.PlacementScope.placeRelative$default(r11, (Placeable) r10.get(r1), 0, 0, 0.0f, 4, null);
        r1 = r1 + 1;
        goto L3
    L6:
        return Unit.INSTANCE;
    }
}
