package androidx.compose.foundation.text.selection;

import androidx.collection.SieveCacheKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import java.util.Comparator;
import kotlin.Metadata;

/* JADX INFO: compiled from: MultiWidgetSelectionDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a3\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a4\u0010\f\u001a\u00020\r*\u00020\u000e2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0010j\b\u0012\u0004\u0012\u00020\t`\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\rH\u0002\u001a\u001f\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u001c\u0010\u001d\u001a\u00020\u0015*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002\u001a\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0015H\u0002\u001a\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"appendSelectableInfo", "", "Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "localPosition", "Landroidx/compose/ui/geometry/Offset;", "previousHandlePosition", "selectableId", "", "appendSelectableInfo-Parwq6A", "(Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;Landroidx/compose/ui/text/TextLayoutResult;JJJ)V", "getPreviousAdjustedOffset", "", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "selectableIdOrderingComparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "currentSelectableId", "currentTextLength", "getXDirection", "Landroidx/compose/foundation/text/selection/Direction;", "position", "bounds", "Landroidx/compose/ui/geometry/Rect;", "getXDirection-3MmeM6k", "(JLandroidx/compose/ui/geometry/Rect;)Landroidx/compose/foundation/text/selection/Direction;", "getYDirection", "getYDirection-3MmeM6k", "getDirectionById", "anchorSelectableId", "isSelected", "", "currentDirection", "otherDirection", "getOffsetForPosition", "getOffsetForPosition-3MmeM6k", "(JLandroidx/compose/ui/text/TextLayoutResult;)I", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MultiWidgetSelectionDelegateKt {
    /* JADX INFO: renamed from: appendSelectableInfo-Parwq6A, reason: not valid java name */
    public static final void m2043appendSelectableInfoParwq6A(SelectionLayoutBuilder r16, TextLayoutResult r17, long r18, long r20, long r22) {
        Rect r4 = new Rect(0.0f, 0.0f, (int) (r17.getSize-YbymL2g() >> 32), (int) (r17.getSize-YbymL2g() & 4294967295L));
        Direction r5 = m2045getXDirection3MmeM6k(r18, r4);
        Direction r6 = m2046getYDirection3MmeM6k(r18, r4);
        Selection.AnchorInfo r7 = null;
        if (r16.isStartHandle() == false) goto L8;
        Selection r8 = r16.getPreviousSelection();
        if (r8 == null) goto L7;
        r7 = r8.getEnd();
    L7:
        Direction r9 = r6;
        Direction r10 = r5;
        Direction r11 = appendSelectableInfo_Parwq6A$otherDirection(r10, r9, r16, r22, r7);
        long r12 = r22;
        Direction r13 = r10;
        Direction r14 = r11;
        Direction r15 = r14;
        Direction r19 = r15;
        Direction r21 = r9;
    L13:
        if (isSelected(SelectionLayoutKt.resolve2dDirection(r10, r9), r19) == true) goto L15;
        return;
    L15:
        int r23 = r17.getLayoutInput().getText().length();
        if (r16.isStartHandle() == false) goto L23;
        int r0 = m2044getOffsetForPosition3MmeM6k(r18, r17);
        Selection r1 = r16.getPreviousSelection();
        if (r1 == null) goto L22;
        Selection.AnchorInfo r2 = r1.getEnd();
        if (r2 == null) goto L22;
        int r3 = getPreviousAdjustedOffset(r2, r16.getSelectableIdOrderingComparator(), r12, r23);
    L30:
        if ((SieveCacheKt.InvalidMapping & r20) != 9205357640488583168L) goto L32;
        int r24 = -1;
    L33:
        Direction r110 = r14;
        int r25 = r3;
        long r26 = r12;
        r16.appendInfo(r26, r0, r13, r21, r25, r15, r110, r24, r17);
        return;
    L32:
        r24 = m2044getOffsetForPosition3MmeM6k(r20, r17);
    L22:
        r3 = r0;
        goto L30
    L23:
        r3 = m2044getOffsetForPosition3MmeM6k(r18, r17);
        Selection r27 = r16.getPreviousSelection();
        if (r27 == null) goto L28;
        Selection.AnchorInfo r28 = r27.getStart();
        if (r28 == null) goto L28;
        r0 = getPreviousAdjustedOffset(r28, r16.getSelectableIdOrderingComparator(), r12, r23);
    L28:
        r0 = r3;
        goto L30
    L8:
        r9 = r6;
        r10 = r5;
        Selection r29 = r16.getPreviousSelection();
        if (r29 == null) goto L11;
        r7 = r29.getStart();
    L11:
        Selection.AnchorInfo r30 = r7;
        r12 = r22;
        r21 = appendSelectableInfo_Parwq6A$otherDirection(r10, r9, r16, r12, r30);
        r15 = r10;
        r14 = r9;
        r13 = r21;
        r19 = r13;
        goto L13
    }

    private static final Direction appendSelectableInfo_Parwq6A$otherDirection(Direction r2, Direction r3, SelectionLayoutBuilder r4, long r5, Selection.AnchorInfo r7) {
        if (r7 == null) goto L8;
        Direction r6 = getDirectionById(r4, r7.getSelectableId(), r5);
        if (r6 == null) goto L8;
        return r6;
    L8:
        return SelectionLayoutKt.resolve2dDirection(r2, r3);
    }

    private static final int getPreviousAdjustedOffset(Selection.AnchorInfo r2, Comparator<Long> r3, long r4, int r6) {
        int r5 = r3.compare(Long.valueOf(r2.getSelectableId()), Long.valueOf(r4));
        if (r5 >= 0) goto L6;
        return 0;
    L6:
        if (r5 <= 0) goto L9;
        return r6;
    L9:
        return r2.getOffset();
    }

    private static final Direction getDirectionById(SelectionLayoutBuilder r0, long r1, long r3) {
        int r2 = r0.getSelectableIdOrderingComparator().compare(Long.valueOf(r1), Long.valueOf(r3));
        if (r2 < 0) goto L5;
        if (r2 <= 0) goto L10;
        return Direction.AFTER;
    L10:
        return Direction.ON;
    L5:
        return Direction.BEFORE;
    }

    private static final boolean isSelected(Direction r1, Direction r2) {
        if (r1 == Direction.ON) goto L8;
        if (r1 != r2) goto L10;
        return false;
    L10:
        return true;
    L8:
        return true;
    }

    /* JADX INFO: renamed from: getXDirection-3MmeM6k, reason: not valid java name */
    private static final Direction m2045getXDirection3MmeM6k(long r1, Rect r3) {
        int r2 = (int) (r1 >> 32);
        if (Float.intBitsToFloat(r2) >= r3.getLeft()) goto L7;
        return Direction.BEFORE;
    L7:
        if (Float.intBitsToFloat(r2) <= r3.getRight()) goto L11;
        return Direction.AFTER;
    L11:
        return Direction.ON;
    }

    /* JADX INFO: renamed from: getYDirection-3MmeM6k, reason: not valid java name */
    private static final Direction m2046getYDirection3MmeM6k(long r2, Rect r4) {
        int r3 = (int) (r2 & 4294967295L);
        if (Float.intBitsToFloat(r3) >= r4.getTop()) goto L7;
        return Direction.BEFORE;
    L7:
        if (Float.intBitsToFloat(r3) <= r4.getBottom()) goto L11;
        return Direction.AFTER;
    L11:
        return Direction.ON;
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    private static final int m2044getOffsetForPosition3MmeM6k(long r3, TextLayoutResult r5) {
        int r0 = (int) (4294967295L & r3);
        if (Float.intBitsToFloat(r0) > 0.0f) goto L7;
        return 0;
    L7:
        if (Float.intBitsToFloat(r0) < r5.getMultiParagraph().getHeight()) goto L11;
        return r5.getLayoutInput().getText().length();
    L11:
        return r5.getOffsetForPosition-k-4lQ0M(r3);
    }
}
