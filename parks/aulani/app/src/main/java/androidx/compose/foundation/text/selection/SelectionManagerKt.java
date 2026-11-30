package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SelectionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u0007H\u0002\u001a*\u0010\t\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b0\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0001\u001a\u001f\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\f\u0010\u001c\u001a\u00020\u0005*\u00020\u000eH\u0000\u001a\u001b\u0010\u001d\u001a\u00020\u001e*\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0010H\u0000¢\u0006\u0004\b \u0010!\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"merge", "Landroidx/compose/foundation/text/selection/Selection;", "lhs", "rhs", "invertedInfiniteRect", "Landroidx/compose/ui/geometry/Rect;", "firstAndLast", "", "T", "getSelectedRegionRect", "selectableSubSelectionPairs", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/selection/Selectable;", "containerCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "calculateSelectionMagnifierCenterAndroid", "Landroidx/compose/ui/geometry/Offset;", "manager", "Landroidx/compose/foundation/text/selection/SelectionManager;", "magnifierSize", "Landroidx/compose/ui/unit/IntSize;", "calculateSelectionMagnifierCenterAndroid-O0kMr_c", "(Landroidx/compose/foundation/text/selection/SelectionManager;J)J", "getMagnifierCenter", "anchor", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "getMagnifierCenter-JVtK1S4", "(Landroidx/compose/foundation/text/selection/SelectionManager;JLandroidx/compose/foundation/text/selection/Selection$AnchorInfo;)J", "visibleBounds", "containsInclusive", "", "offset", "containsInclusive-Uv8p0NA", "(Landroidx/compose/ui/geometry/Rect;J)Z", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SelectionManagerKt {
    private static final Rect invertedInfiniteRect = null;

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[Handle.values().length];
            r0[Handle.SelectionStart.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[Handle.SelectionEnd.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[Handle.Cursor.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static final /* synthetic */ List access$firstAndLast(List r0) {
        return firstAndLast(r0);
    }

    public static final /* synthetic */ Rect access$getInvertedInfiniteRect$p() {
        return invertedInfiniteRect;
    }

    public static final Selection merge(Selection r0, Selection r1) {
        if (r0 == null) goto L7;
        Selection r2 = r0.merge(r1);
        if (r2 == null) goto L7;
        return r2;
    L7:
        return r1;
    }

    static {
        invertedInfiniteRect = new Rect(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> List<T> firstAndLast(List<? extends T> r2) {
        int r0 = r2.size();
        if (r0 != 0) goto L5;
        return r2;
    L5:
        if (r0 != 1) goto L7;
        return r2;
    L7:
        return CollectionsKt.listOf(new Object[]{CollectionsKt.first(r2), CollectionsKt.last(r2)});
    }

    public static final Rect getSelectedRegionRect(List<? extends Pair<? extends Selectable, Selection>> r18, LayoutCoordinates r19) {
        List<? extends Pair<? extends Selectable, Selection>> r0 = r18;
        if (r0.isEmpty() == true) goto L5;
        Rect r2 = invertedInfiniteRect;
        float r3 = r2.component1();
        float r4 = r2.component2();
        float r5 = r2.component3();
        float r6 = r2.component4();
        int r7 = r0.size();
        char r8 = 0;
        int r9 = 0;
    L7:
        if (r9 >= r7) goto L24;
        Pair<? extends Selectable, Selection> r10 = r0.get(r9);
        Selectable r11 = (Selectable) r10.component1();
        Selection r12 = (Selection) r10.component2();
        int r13 = r12.getStart().getOffset();
        int r14 = r12.getEnd().getOffset();
        if (r13 == r14) goto L22;
        LayoutCoordinates r15 = r11.getLayoutCoordinates();
        if (r15 == null) goto L22;
        int r16 = Math.min(r13, r14);
        int r17 = Math.max(r13, r14) - 1;
        if (r16 != r17) goto L16;
        int[] r20 = new int[1];
        r20[r8] = r16;
    L17:
        Rect r110 = invertedInfiniteRect;
        float r111 = r110.component1();
        float r112 = r110.component2();
        float r113 = r110.component3();
        float r114 = r110.component4();
        int r21 = r20.length;
        int r1 = 0;
    L18:
        if (r1 >= r21) goto L20;
        int r115 = r1;
        Rect r22 = r11.getBoundingBox(r20[r115]);
        r111 = Math.min(r111, r22.getLeft());
        r112 = Math.min(r112, r22.getTop());
        r113 = Math.max(r113, r22.getRight());
        r114 = Math.max(r114, r22.getBottom());
        r1 = r115 + 1;
        goto L18
    L20:
        long r23 = Offset.constructor-impl((Float.floatToRawIntBits(r111) << 32) | (((long) Float.floatToRawIntBits(r112)) & 4294967295L));
        long r116 = Float.floatToRawIntBits(r113);
        long r24 = Offset.constructor-impl((((long) Float.floatToRawIntBits(r114)) & 4294967295L) | (r116 << 32));
        long r25 = r19.localPositionOf-R5De75A(r15, r23);
        long r26 = r19.localPositionOf-R5De75A(r15, r24);
        r3 = Math.min(r3, Float.intBitsToFloat((int) (r25 >> 32)));
        r4 = Math.min(r4, Float.intBitsToFloat((int) (r25 & 4294967295L)));
        r5 = Math.max(r5, Float.intBitsToFloat((int) (r26 >> 32)));
        r6 = Math.max(r6, Float.intBitsToFloat((int) (r26 & 4294967295L)));
        goto L22
    L16:
        int[] r117 = new int[2];
        r117[r8] = r16;
        r117[1] = r17;
        r20 = r117;
    L22:
        r9 = r9 + 1;
        r0 = r18;
        r8 = 0;
        goto L7
    L24:
        return new Rect(r3, r4, r5, r6);
    L5:
        return invertedInfiniteRect;
    }

    /* JADX INFO: renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c, reason: not valid java name */
    public static final long m2105calculateSelectionMagnifierCenterAndroidO0kMr_c(SelectionManager r4, long r5) {
        Selection r0 = r4.getSelection();
        if (r0 == null) goto L5;
        Handle r1 = r4.getDraggingHandle();
        if (r1 != null) goto L9;
        int r2 = -1;
    L10:
        if (r2 == (-1)) goto L26;
        if (r2 == 1) goto L24;
        if (r2 == 2) goto L22;
        if (r2 == 3) goto L20;
        throw new NoWhenBranchMatchedException();
    L20:
        throw new IllegalStateException("SelectionContainer does not support cursor".toString());
    L22:
        return m2107getMagnifierCenterJVtK1S4(r4, r5, r0.getEnd());
    L24:
        return m2107getMagnifierCenterJVtK1S4(r4, r5, r0.getStart());
    L26:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L9:
        r2 = WhenMappings.$EnumSwitchMapping$0[r1.ordinal()];
        goto L10
    L5:
        return Offset.Companion.getUnspecified-F1C5BW0();
    }

    /* JADX INFO: renamed from: getMagnifierCenter-JVtK1S4, reason: not valid java name */
    private static final long m2107getMagnifierCenterJVtK1S4(SelectionManager r8, long r9, Selection.AnchorInfo r11) {
        Selectable r0 = r8.getAnchorSelectable$foundation_release(r11);
        if (r0 == null) goto L5;
        LayoutCoordinates r1 = r8.getContainerLayoutCoordinates();
        if (r1 == null) goto L9;
        LayoutCoordinates r2 = r0.getLayoutCoordinates();
        if (r2 == null) goto L13;
        int r12 = r11.getOffset();
        if (r12 > r0.getLastVisibleOffset()) goto L17;
        Offset r10 = r8.m2094getCurrentDragPosition_m7T9E();
        Intrinsics.checkNotNull(r10);
        float r3 = Float.intBitsToFloat((int) (r2.localPositionOf-R5De75A(r1, r10.unbox-impl()) >> 32));
        long r4 = r0.mo2042getRangeOfLineContainingjx7JFs(r12);
        if (TextRange.getCollapsed-impl(r4) == false) goto L21;
        float r5 = r0.getLineLeft(r12);
    L23:
        if (r5 != (-1.0f)) goto L27;
        return Offset.Companion.getUnspecified-F1C5BW0();
    L27:
        if (IntSize.equals-impl0(r9, IntSize.Companion.getZero-YbymL2g()) == false) goto L29;
    L32:
        float r13 = r0.getCenterYForOffset(r12);
        if (r13 != (-1.0f)) goto L37;
        return Offset.Companion.getUnspecified-F1C5BW0();
    L37:
        return r1.localPositionOf-R5De75A(r2, Offset.constructor-impl((Float.floatToRawIntBits(r5) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(r13)))));
    L29:
        if (Math.abs(r3 - r5) <= (((int) (r9 >> 32)) / 2)) goto L32;
        return Offset.Companion.getUnspecified-F1C5BW0();
    L21:
        float r6 = r0.getLineLeft(TextRange.getStart-impl(r4));
        float r7 = r0.getLineRight(TextRange.getEnd-impl(r4) - 1);
        r5 = RangesKt.coerceIn(r3, Math.min(r6, r7), Math.max(r6, r7));
        goto L23
    L17:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L13:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L9:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L5:
        return Offset.Companion.getUnspecified-F1C5BW0();
    }

    public static final Rect visibleBounds(LayoutCoordinates r5) {
        Rect r0 = LayoutCoordinatesKt.boundsInWindow(r5);
        return RectKt.Rect-0a9Yr6o(r5.windowToLocal-MK-Hz9U(r0.getTopLeft-F1C5BW0()), r5.windowToLocal-MK-Hz9U(r0.getBottomRight-F1C5BW0()));
    }

    /* JADX INFO: renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    public static final boolean m2106containsInclusiveUv8p0NA(Rect r4, long r5) {
        float r0 = r4.getLeft();
        float r1 = r4.getRight();
        float r2 = Float.intBitsToFloat((int) (r5 >> 32));
        if (r0 <= r2) goto L5;
        return false;
    L5:
        if (r2 > r1) goto L14;
        float r3 = r4.getTop();
        float r6 = r4.getBottom();
        float r7 = Float.intBitsToFloat((int) (r5 & 4294967295L));
        if (r3 <= r7) goto L9;
        return false;
    L9:
        if (r7 > r6) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    }
}
