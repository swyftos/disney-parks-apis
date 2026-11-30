package androidx.compose.material;

import androidx.compose.foundation.ScrollState;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\b\u001a\u00020\tJ*\u0010\u0013\u001a\u00020\t*\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0014"}, d2 = {"Landroidx/compose/material/ScrollableTabData;", "", "scrollState", "Landroidx/compose/foundation/ScrollState;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroidx/compose/foundation/ScrollState;Lkotlinx/coroutines/CoroutineScope;)V", "selectedTab", "", "Ljava/lang/Integer;", "onLaidOut", "", "density", "Landroidx/compose/ui/unit/Density;", "edgeOffset", "tabPositions", "", "Landroidx/compose/material/TabPosition;", "calculateTabOffset", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ScrollableTabData {
    private final CoroutineScope coroutineScope;
    private final ScrollState scrollState;
    private Integer selectedTab;

    public ScrollableTabData(ScrollState r1, CoroutineScope r2) {
        this.scrollState = r1;
        this.coroutineScope = r2;
    }

    public static final /* synthetic */ ScrollState access$getScrollState$p(ScrollableTabData r0) {
        return r0.scrollState;
    }

    public final void onLaidOut(Density r7, int r8, List<TabPosition> r9, int r10) {
        Integer r0 = this.selectedTab;
        if (r0 != null) goto L6;
    L7:
        this.selectedTab = Integer.valueOf(r10);
        TabPosition r11 = (TabPosition) CollectionsKt.getOrNull(r9, r10);
        if (r11 == null) goto L14;
        int r12 = calculateTabOffset(r11, r7, r8, r9);
        if (this.scrollState.getValue() == r12) goto L15;
        BuildersKt.launch$default(this.coroutineScope, null, null, new ScrollableTabData$onLaidOut$1$1(this, r12, null), 3, null);
        return;
    L15:
        return;
    L14:
        return;
    L6:
        if (r0.intValue() != r10) goto L7;
    }

    private final int calculateTabOffset(TabPosition r2, Density r3, int r4, List<TabPosition> r5) {
        int r6 = r3.roundToPx-0680j_4(((TabPosition) CollectionsKt.last(r5)).m2546getRightD9Ej5fM()) + r4;
        int r1 = r6 - this.scrollState.getMaxValue();
        return RangesKt.coerceIn(r3.roundToPx-0680j_4(r2.m2545getLeftD9Ej5fM()) - ((r1 / 2) - (r3.roundToPx-0680j_4(r2.m2547getWidthD9Ej5fM()) / 2)), 0, RangesKt.coerceAtLeast(r6 - r1, 0));
    }
}
