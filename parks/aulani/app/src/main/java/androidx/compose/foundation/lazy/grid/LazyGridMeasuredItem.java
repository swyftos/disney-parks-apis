package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyGridMeasuredItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u00103\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0017\u0010>\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010@J(\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u0004H\u0016J6\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0004J\u000e\u0010K\u001a\u00020F2\u0006\u00100\u001a\u00020\u0004J\u0016\u0010L\u001a\u00020F2\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\bJ\u0016\u0010O\u001a\u00020F2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\bJ(\u0010W\u001a\u00020\u0014*\u00020\u00142\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040YH\u0082\b¢\u0006\u0004\bZ\u0010[R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\"R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b&\u0010'R\u0014\u0010\u001a\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0014\u0010\u001b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010*\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0014\u0010,\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0014\u0010.\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u001fR\u000e\u00100\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\u000205X\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b6\u0010'R \u00108\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u0014@RX\u0096\u000e¢\u0006\n\n\u0002\u0010$\u001a\u0004\b9\u0010'R\u001e\u0010:\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0004@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u001fR\u001e\u0010<\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0004@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u001fR\u001a\u0010A\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\"\"\u0004\bC\u0010DR\u0018\u0010S\u001a\u00020\u0004*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0018\u0010*\u001a\u00020\u0004*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010V¨\u0006\\"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "index", "", "key", "", "isVertical", "", "crossAxisSize", "mainAxisSpacing", "reverseLayout", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "beforeContentPadding", "afterContentPadding", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "visualOffset", "Landroidx/compose/ui/unit/IntOffset;", "contentType", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "lane", "span", "<init>", "(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/LayoutDirection;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIndex", "()I", "getKey", "()Ljava/lang/Object;", "()Z", "getCrossAxisSize", "J", "getContentType", "getConstraints-msEJaDk", "()J", "getLane", "getSpan", "mainAxisSize", "getMainAxisSize", "mainAxisSizeWithSpacings", "getMainAxisSizeWithSpacings", "placeablesCount", "getPlaceablesCount", "mainAxisLayoutSize", "minMainAxisOffset", "maxMainAxisOffset", "getParentData", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "value", "offset", "getOffset-nOcc-ac", "row", "getRow", "column", "getColumn", "getOffset", "getOffset-Bjo55l4", "(I)J", "nonScrollableItem", "getNonScrollableItem", "setNonScrollableItem", "(Z)V", "position", "", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "updateMainAxisLayoutSize", "applyScrollDelta", "delta", "updateAnimations", "place", "scope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "isLookingAhead", "mainAxis", "getMainAxis--gyyYBs", "(J)I", "(Landroidx/compose/ui/layout/Placeable;)I", "copy", "mainAxisMap", "Lkotlin/Function1;", "copy-4Tuh3kE", "(JLkotlin/jvm/functions/Function1;)J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LazyGridMeasuredItem implements LazyGridItemInfo, LazyLayoutMeasuredItem {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final LazyLayoutItemAnimator<LazyGridMeasuredItem> animator;
    private final int beforeContentPadding;
    private int column;
    private final long constraints;
    private final Object contentType;
    private final int crossAxisSize;
    private final int index;
    private final boolean isVertical;
    private final Object key;
    private final int lane;
    private final LayoutDirection layoutDirection;
    private int mainAxisLayoutSize;
    private final int mainAxisSize;
    private final int mainAxisSizeWithSpacings;
    private int maxMainAxisOffset;
    private int minMainAxisOffset;
    private boolean nonScrollableItem;
    private long offset;
    private final List<Placeable> placeables;
    private final boolean reverseLayout;
    private int row;
    private final long size;
    private final int span;
    private final long visualOffset;

    static {
    }

    public /* synthetic */ LazyGridMeasuredItem(int r1, Object r2, boolean r3, int r4, int r5, boolean r6, LayoutDirection r7, int r8, int r9, List r10, long r11, Object r13, LazyLayoutItemAnimator r14, long r15, int r17, int r18, DefaultConstructorMarker r19) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r17, r18);
    }

    private LazyGridMeasuredItem(int r1, Object r2, boolean r3, int r4, int r5, boolean r6, LayoutDirection r7, int r8, int r9, List<? extends Placeable> r10, long r11, Object r13, LazyLayoutItemAnimator<LazyGridMeasuredItem> r14, long r15, int r17, int r18) {
        this.index = r1;
        this.key = r2;
        this.isVertical = r3;
        this.crossAxisSize = r4;
        this.reverseLayout = r6;
        this.layoutDirection = r7;
        this.beforeContentPadding = r8;
        this.afterContentPadding = r9;
        this.placeables = r10;
        this.visualOffset = r11;
        this.contentType = r13;
        this.animator = r14;
        this.constraints = r15;
        this.lane = r17;
        this.span = r18;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int r12 = r10.size();
        int r16 = 0;
        int r19 = 0;
    L3:
        if (r16 >= r12) goto L9;
        Placeable r20 = r10.get(r16);
        if (isVertical() == false) goto L7;
        int r21 = r20.getHeight();
    L8:
        r19 = Math.max(r19, r21);
        r16 = r16 + 1;
        goto L3
    L7:
        r21 = r20.getWidth();
        goto L8
    L9:
        this.mainAxisSize = r19;
        this.mainAxisSizeWithSpacings = RangesKt.coerceAtLeast(r5 + r19, 0);
        if (isVertical() == false) goto L12;
        long r22 = IntSize.constructor-impl((((long) r19) & 4294967295L) | (((long) this.crossAxisSize) << 32));
    L13:
        this.size = r22;
        this.offset = IntOffset.Companion.getZero-nOcc-ac();
        this.row = -1;
        this.column = -1;
        return;
    L12:
        r22 = IntSize.constructor-impl((((long) this.crossAxisSize) & 4294967295L) | (((long) r19) << 32));
        goto L13
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public boolean isVertical() {
        return this.isVertical;
    }

    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public Object getContentType() {
        return this.contentType;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    public long mo1173getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getLane() {
        return this.lane;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getSpan() {
        return this.span;
    }

    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getPlaceablesCount() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getParentData(int r1) {
        return this.placeables.get(r1).getParentData();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public long mo1208getSizeYbymL2g() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: getOffset-nOcc-ac */
    public long mo1207getOffsetnOccac() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getRow() {
        return this.row;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getColumn() {
        return this.column;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: getOffset-Bjo55l4 */
    public long mo1174getOffsetBjo55l4(int r1) {
        return mo1207getOffsetnOccac();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void setNonScrollableItem(boolean r1) {
        this.nonScrollableItem = r1;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void position(int r8, int r9, int r10, int r11) {
        position(r8, r9, r10, r11, -1, -1);
    }

    public final void position(int r5, int r6, int r7, int r8, int r9, int r10) {
        if (isVertical() == false) goto L5;
        int r0 = r8;
    L6:
        this.mainAxisLayoutSize = r0;
        if (isVertical() == true) goto L11;
        r7 = r8;
    L11:
        if (isVertical() == false) goto L16;
        if (this.layoutDirection != LayoutDirection.Rtl) goto L16;
        r6 = (r7 - r6) - this.crossAxisSize;
    L16:
        if (isVertical() == false) goto L18;
        long r11 = IntOffset.constructor-impl((((long) r6) << 32) | (4294967295L & ((long) r5)));
    L19:
        this.offset = r11;
        this.row = r9;
        this.column = r10;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
        return;
    L18:
        long r12 = ((long) r5) << 32;
        r11 = IntOffset.constructor-impl((((long) r6) & 4294967295L) | r12);
        goto L19
    L5:
        r0 = r7;
        goto L6
    }

    public final void updateMainAxisLayoutSize(int r2) {
        this.mainAxisLayoutSize = r2;
        this.maxMainAxisOffset = r2 + this.afterContentPadding;
    }

    public final void applyScrollDelta(int r11, boolean r12) {
        if (getNonScrollableItem() == true) goto L31;
        long r0 = mo1207getOffsetnOccac();
        if (isVertical() == false) goto L8;
        int r2 = IntOffset.getX-impl(r0);
    L9:
        boolean r3 = isVertical();
        int r1 = IntOffset.getY-impl(r0);
        if (r3 == false) goto L12;
        r1 = r1 + r11;
    L12:
        this.offset = IntOffset.constructor-impl((((long) r2) << 32) | (((long) r1) & 4294967295L));
        if (r12 == false) goto L27;
        int r13 = getPlaceablesCount();
        int r4 = 0;
    L15:
        if (r4 >= r13) goto L32;
        LazyLayoutItemAnimation r5 = this.animator.getAnimation(getKey(), r4);
        if (r5 == null) goto L26;
        long r6 = r5.m1244getRawOffsetnOccac();
        if (isVertical() == false) goto L21;
        int r7 = IntOffset.getX-impl(r6);
    L22:
        boolean r8 = isVertical();
        int r9 = IntOffset.getY-impl(r6);
        if (r8 == false) goto L25;
        r9 = Integer.valueOf(r9 + r11).intValue();
    L25:
        long r10 = ((long) r9) & 4294967295L;
        r5.m1247setRawOffsetgyyYBs(IntOffset.constructor-impl(r10 | (((long) r7) << 32)));
        goto L26
    L21:
        r7 = Integer.valueOf(IntOffset.getX-impl(r6) + r11).intValue();
    L26:
        r4 = r4 + 1;
        goto L15
    L32:
        return;
    L27:
        return;
    L8:
        r2 = IntOffset.getX-impl(r0) + r11;
        goto L9
    }

    public final void place(Placeable.PlacementScope r13, boolean r14) {
        int r2 = 0;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("position() should be called first");
    L8:
        int r1 = getPlaceablesCount();
    L9:
        if (r2 >= r1) goto L55;
        Placeable r4 = this.placeables.get(r2);
        int r3 = this.minMainAxisOffset - getMainAxisSize(r4);
        int r5 = this.maxMainAxisOffset;
        long r6 = mo1207getOffsetnOccac();
        LazyLayoutItemAnimation r7 = this.animator.getAnimation(getKey(), r2);
        if (r7 == null) goto L29;
        if (r14 == false) goto L15;
        r7.m1246setLookaheadOffsetgyyYBs(r6);
    L28:
        GraphicsLayer r8 = r7.getLayer();
    L31:
        if (this.reverseLayout == true) goto L33;
    L41:
        long r9 = IntOffset.plus-qkQi6aY(r6, this.visualOffset);
        if (r14 == true) goto L46;
        if (r7 == null) goto L46;
        r7.m1245setFinalOffsetgyyYBs(r9);
    L46:
        if (isVertical() == false) goto L50;
        if (r8 == null) goto L49;
        Placeable.PlacementScope r10 = r13;
        Placeable.PlacementScope.placeWithLayer-aW-9-wM$default(r10, r4, r9, r8, 0.0f, 4, null);
    L54:
        r2 = r2 + 1;
        r13 = r10;
        goto L9
    L49:
        r10 = r13;
        Placeable.PlacementScope.placeWithLayer-aW-9-wM$default(r10, r4, r9, 0.0f, null, 6, null);
        goto L54
    L50:
        r10 = r13;
        GraphicsLayer r11 = r8;
        if (r11 == null) goto L53;
        Placeable.PlacementScope.placeRelativeWithLayer-aW-9-wM$default(r10, r4, r9, r11, 0.0f, 4, null);
        goto L54
    L53:
        Placeable.PlacementScope.placeRelativeWithLayer-aW-9-wM$default(r10, r4, r9, 0.0f, null, 6, null);
        goto L54
    L33:
        if (isVertical() == false) goto L35;
        int r12 = IntOffset.getX-impl(r6);
    L37:
        if (isVertical() == false) goto L39;
        int r15 = (this.mainAxisLayoutSize - IntOffset.getY-impl(r6)) - getMainAxisSize(r4);
    L40:
        r6 = IntOffset.constructor-impl((((long) r15) & 4294967295L) | (((long) r12) << 32));
        goto L41
    L39:
        r15 = IntOffset.getY-impl(r6);
        goto L40
    L35:
        r12 = (this.mainAxisLayoutSize - IntOffset.getX-impl(r6)) - getMainAxisSize(r4);
        goto L37
    L15:
        if (IntOffset.equals-impl0(r7.m1242getLookaheadOffsetnOccac(), LazyLayoutItemAnimation.Companion.m1248getNotInitializednOccac()) == true) goto L17;
        long r16 = r7.m1242getLookaheadOffsetnOccac();
    L18:
        long r17 = IntOffset.plus-qkQi6aY(r16, r7.m1243getPlacementDeltanOccac());
        if (m1216getMainAxisgyyYBs(r6) > r3) goto L23;
        if (m1216getMainAxisgyyYBs(r17) > r3) goto L23;
    L26:
        r7.cancelPlacementAnimation();
    L27:
        r6 = r17;
    L23:
        if (m1216getMainAxisgyyYBs(r6) < r5) goto L27;
        if (m1216getMainAxisgyyYBs(r17) < r5) goto L27;
    L17:
        r16 = r6;
        goto L18
    L29:
        r8 = null;
        goto L31
    L55:
        return;
    L5:
        r0 = false;
        goto L6
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m1216getMainAxisgyyYBs(long r1) {
        if (isVertical() == false) goto L7;
        return IntOffset.getY-impl(r1);
    L7:
        return IntOffset.getX-impl(r1);
    }

    private final int getMainAxisSize(Placeable r1) {
        if (isVertical() == false) goto L7;
        return r1.getHeight();
    L7:
        return r1.getWidth();
    }

    /* JADX INFO: renamed from: copy-4Tuh3kE, reason: not valid java name */
    private final long m1215copy4Tuh3kE(long r5, Function1<? super Integer, Integer> r7) {
        if (isVertical() == false) goto L5;
        int r0 = IntOffset.getX-impl(r5);
    L7:
        if (isVertical() == false) goto L9;
        int r4 = ((Number) r7.invoke(Integer.valueOf(IntOffset.getY-impl(r5)))).intValue();
    L11:
        return IntOffset.constructor-impl((((long) r0) << 32) | (((long) r4) & 4294967295L));
    L9:
        r4 = IntOffset.getY-impl(r5);
        goto L11
    L5:
        r0 = ((Number) r7.invoke(Integer.valueOf(IntOffset.getX-impl(r5)))).intValue();
        goto L7
    }
}
