package androidx.compose.foundation.lazy.layout;

import androidx.collection.IntList;
import androidx.compose.ui.unit.IntOffset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LazyLayoutStickyItems.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0082\b\u001ax\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\t*\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u000e0\u001bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0007\u001a\u00020\b*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Debug", "", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "mainAxisOffset", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "getMainAxisOffset", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "applyStickyItems", "", "T", "Landroidx/compose/foundation/lazy/layout/StickyItemsPlacement;", "firstVisibleItemIndex", "lastVisibleItemIndex", "positionedItems", "", "stickyItems", "Landroidx/collection/IntList;", "beforeContentPadding", "afterContentPadding", "layoutWidth", "layoutHeight", "getAndMeasure", "Lkotlin/Function1;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyLayoutStickyItemsKt {
    private static final boolean Debug = false;

    public static final /* synthetic */ int access$getMainAxisOffset(LazyLayoutMeasuredItem r0) {
        return getMainAxisOffset(r0);
    }

    private static final void debugLog(Function0<String> r0) {
    }

    private static final int getMainAxisOffset(LazyLayoutMeasuredItem r2) {
        long r0 = r2.mo1174getOffsetBjo55l4(0);
        if (r2.isVertical() == false) goto L7;
        return IntOffset.getY-impl(r0);
    L7:
        return IntOffset.getX-impl(r0);
    }

    public static final <T extends LazyLayoutMeasuredItem> List<T> applyStickyItems(StickyItemsPlacement r16, int r17, int r18, List<T> r19, IntList r20, int r21, int r22, int r23, int r24, Function1<? super Integer, ? extends T> r25) {
        StickyItemsPlacement r0 = r16;
        if (r0 == null) goto L34;
        List<T> r2 = r19;
        if (r2.isEmpty() == true) goto L34;
        if (r20._size == 0) goto L34;
        IntList r3 = r0.getStickingIndices(r17, r18, r20);
        ArrayList r10 = new ArrayList();
        ArrayList r4 = new ArrayList(r19.size());
        int r5 = r2.size();
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L14;
        T r7 = r19.get(r6);
        if (r20.contains(r7.getIndex()) == false) goto L13;
        r4.add(r7);
    L13:
        r6 = r6 + 1;
        goto L9
    L14:
        ArrayList r1 = r4;
        int[] r12 = r3.content;
        int r13 = r3._size;
        int r14 = 0;
    L15:
        if (r14 >= r13) goto L32;
        int r8 = r12[r14];
        Iterator<T> r9 = r19.iterator();
        int r11 = 0;
    L18:
        if (r9.hasNext() == false) goto L23;
        if (r9.next().getIndex() == r8) goto L24;
        r11 = r11 + 1;
    L24:
        if (r11 != (-1)) goto L26;
        T r15 = (LazyLayoutMeasuredItem) r25.invoke(Integer.valueOf(r8));
    L27:
        int r26 = r15.getMainAxisSizeWithSpacings();
        if (r11 != (-1)) goto L30;
        int r27 = Integer.MIN_VALUE;
    L31:
        LazyLayoutMeasuredItem r110 = r15;
        int r28 = r0.calculateStickingItemOffset(r1, r8, r26, r27, r21, r22, r23, r24);
        r110.setNonScrollableItem(true);
        r110.position(r28, 0, r23, r24);
        r10.add(r110);
        r14 = r14 + 1;
        r0 = r16;
        goto L15
    L30:
        r27 = getMainAxisOffset(r15);
        goto L31
    L26:
        r15 = r19.remove(r11);
        goto L27
    L23:
        r11 = -1;
        goto L24
    L32:
        return r10;
    L34:
        return CollectionsKt.emptyList();
    }
}
