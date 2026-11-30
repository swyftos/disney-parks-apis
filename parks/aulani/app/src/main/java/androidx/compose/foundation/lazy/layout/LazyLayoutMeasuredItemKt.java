package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.unit.IntOffset;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyLayoutMeasuredItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001aD\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0000\"\u0018\u0010\t\u001a\u00020\u0005*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00030\rj\b\u0012\u0004\u0012\u00020\u0003`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"updatedVisibleItems", "", "T", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "firstVisibleIndex", "", "lastVisibleIndex", "positionedItems", "stickingItems", "mainAxisOffset", "getMainAxisOffset", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "LazyLayoutMeasuredItemIndexComparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyLayoutMeasuredItemKt {
    private static final Comparator<LazyLayoutMeasuredItem> LazyLayoutMeasuredItemIndexComparator = null;

    /* JADX INFO: renamed from: $r8$lambda$pFf4caKHsz1Kq6sShD-TB5Q6TBo, reason: not valid java name */
    public static /* synthetic */ int m1274$r8$lambda$pFf4caKHsz1Kq6sShDTB5Q6TBo(LazyLayoutMeasuredItem r0, LazyLayoutMeasuredItem r1) {
        return LazyLayoutMeasuredItemIndexComparator$lambda$2(r0, r1);
    }

    public static final <T extends LazyLayoutMeasuredItem> List<T> updatedVisibleItems(int r4, int r5, List<? extends T> r6, List<? extends T> r7) {
        if (r6.isEmpty() == true) goto L5;
        List<T> r8 = CollectionsKt.toMutableList(r7);
        int r0 = r6.size();
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L13;
        T r2 = r6.get(r1);
        int r3 = r2.getIndex();
        if (r4 > r3) goto L12;
        if (r3 > r5) goto L12;
        r8.add(r2);
    L12:
        r1 = r1 + 1;
        goto L7
    L13:
        CollectionsKt.sortWith(r8, LazyLayoutMeasuredItemIndexComparator);
        return r8;
    L5:
        return CollectionsKt.emptyList();
    }

    private static final int getMainAxisOffset(LazyLayoutMeasuredItem r2) {
        long r0 = r2.mo1174getOffsetBjo55l4(0);
        if (r2.isVertical() == false) goto L7;
        return IntOffset.getY-impl(r0);
    L7:
        return IntOffset.getX-impl(r0);
    }

    static {
        LazyLayoutMeasuredItemIndexComparator = new LazyLayoutMeasuredItemKt$$ExternalSyntheticLambda0();
    }

    private static final int LazyLayoutMeasuredItemIndexComparator$lambda$2(LazyLayoutMeasuredItem r0, LazyLayoutMeasuredItem r1) {
        return Intrinsics.compare(r0.getIndex(), r1.getIndex());
    }
}
