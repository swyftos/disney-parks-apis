package androidx.compose.foundation.text.selection;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: SimpleLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SimpleLayoutKt$SimpleLayout$1$1 implements MeasurePolicy {
    public static final SimpleLayoutKt$SimpleLayout$1$1 INSTANCE = null;

    public static /* synthetic */ Unit $r8$lambda$oWKwRLAZB0SbE4stfG1oJroYK0A(List r0, Placeable.PlacementScope r1) {
        return measure_3p2s80s$lambda$2(r0, r1);
    }

    static {
        INSTANCE = new SimpleLayoutKt$SimpleLayout$1$1();
    }

    SimpleLayoutKt$SimpleLayout$1$1() {
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m2120measure3p2s80s(MeasureScope r10, List<? extends Measurable> r11, long r12) {
        ArrayList r9 = new ArrayList(r11.size());
        int r0 = r11.size();
        int r1 = 0;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r1 >= r0) goto L5;
        Placeable r2 = r11.get(r1).measure-BRTryo0(r12);
        r3 = Math.max(r3, r2.getWidth());
        r4 = Math.max(r4, r2.getHeight());
        r9.add(r2);
        r1 = r1 + 1;
        goto L3
    L5:
        final ArrayList r13 = r9;
        return MeasureScope.layout$default(r10, r3, r4, null, new SimpleLayoutKt$SimpleLayout$1$1$$ExternalSyntheticLambda0(r13), 4, null);
    }

    private static final Unit measure_3p2s80s$lambda$2(List r10, Placeable.PlacementScope r11) {
        int r0 = r10.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        Placeable.PlacementScope.place$default(r11, (Placeable) r10.get(r1), 0, 0, 0.0f, 4, null);
        r1 = r1 + 1;
        goto L3
    L6:
        return Unit.INSTANCE;
    }
}
