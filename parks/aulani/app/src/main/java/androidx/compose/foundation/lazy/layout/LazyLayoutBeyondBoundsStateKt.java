package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: LazyLayoutBeyondBoundsState.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"calculateLazyLayoutPinnedIndices", "", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "pinnedItemList", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyLayoutBeyondBoundsStateKt {
    public static final List<Integer> calculateLazyLayoutPinnedIndices(LazyLayoutItemProvider r6, LazyLayoutPinnedItemList r7, LazyLayoutBeyondBoundsInfo r8) {
        if (r8.hasIntervals() == false) goto L5;
    L8:
        ArrayList r0 = new ArrayList();
        if (r8.hasIntervals() == false) goto L11;
        IntRange r1 = new IntRange(r8.getStart(), Math.min(r8.getEnd(), r6.getItemCount() - 1));
    L12:
        LazyLayoutPinnedItemList r9 = r7;
        int r10 = r9.size();
        int r2 = 0;
    L13:
        if (r2 >= r10) goto L23;
        LazyLayoutPinnedItemList.PinnedItem r3 = r9.get(r2);
        int r4 = LazyLayoutItemProviderKt.findIndexByKey(r6, r3.getKey(), r3.getIndex());
        int r5 = r1.getFirst();
        if (r4 > r1.getLast()) goto L18;
        if (r5 > r4) goto L18;
    L22:
        r2 = r2 + 1;
    L18:
        if (r4 < 0) goto L22;
        if (r4 >= r6.getItemCount()) goto L22;
        r0.add(Integer.valueOf(r4));
        goto L22
    L23:
        int r11 = r1.getFirst();
        int r12 = r1.getLast();
        if (r11 > r12) goto L28;
    L25:
        r0.add(Integer.valueOf(r11));
        if (r11 == r12) goto L28;
        r11 = r11 + 1;
    L28:
        return r0;
    L11:
        r1 = IntRange.Companion.getEMPTY();
        goto L12
    L5:
        if (r7.isEmpty() == false) goto L8;
        return CollectionsKt.emptyList();
    }
}
