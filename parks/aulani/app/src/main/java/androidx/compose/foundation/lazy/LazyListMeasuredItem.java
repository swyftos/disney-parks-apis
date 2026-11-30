package androidx.compose.foundation.lazy;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyListMeasuredItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0091\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010@\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J(\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H\u0016J\u001e\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004J\u000e\u0010G\u001a\u00020B2\u0006\u00109\u001a\u00020\u0004J\u0017\u0010*\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010IJ\u0016\u0010J\u001a\u00020B2\u0006\u0010K\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\tJ\u0016\u0010M\u001a\u00020B2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\tJ(\u0010W\u001a\u00020\u0015*\u00020\u00152\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040YH\u0082\b¢\u0006\u0004\bZ\u0010[R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010!R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\u00020\u001cX\u0096\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b&\u0010'R\u001e\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0004@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0014\u0010+\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0014\u0010-\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0014\u0010/\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0014\u00101\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0011\u00103\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u001a\u00105\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010!\"\u0004\b7\u00108R\u000e\u00109\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010 R\u0018\u0010Q\u001a\u00020\u0004*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0018\u0010T\u001a\u00020\u0004*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006\\"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "index", "", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "isVertical", "", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "reverseLayout", "beforeContentPadding", "afterContentPadding", "spacing", "visualOffset", "Landroidx/compose/ui/unit/IntOffset;", "key", "", "contentType", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "<init>", "(ILjava/util/List;ZLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIndex", "()I", "()Z", "J", "getKey", "()Ljava/lang/Object;", "getContentType", "getConstraints-msEJaDk", "()J", "value", "offset", "getOffset", "size", "getSize", "lane", "getLane", "span", "getSpan", "mainAxisSizeWithSpacings", "getMainAxisSizeWithSpacings", "crossAxisSize", "getCrossAxisSize", "nonScrollableItem", "getNonScrollableItem", "setNonScrollableItem", "(Z)V", "mainAxisLayoutSize", "minMainAxisOffset", "maxMainAxisOffset", "placeableOffsets", "", "placeablesCount", "getPlaceablesCount", "getParentData", "position", "", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "updateMainAxisLayoutSize", "getOffset-Bjo55l4", "(I)J", "applyScrollDelta", "delta", "updateAnimations", "place", "scope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "isLookingAhead", "mainAxis", "getMainAxis--gyyYBs", "(J)I", "mainAxisSize", "getMainAxisSize", "(Landroidx/compose/ui/layout/Placeable;)I", "copy", "mainAxisMap", "Lkotlin/Function1;", "copy-4Tuh3kE", "(JLkotlin/jvm/functions/Function1;)J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LazyListMeasuredItem implements LazyListItemInfo, LazyLayoutMeasuredItem {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final LazyLayoutItemAnimator<LazyListMeasuredItem> animator;
    private final int beforeContentPadding;
    private final long constraints;
    private final Object contentType;
    private final int crossAxisSize;
    private final Alignment.Horizontal horizontalAlignment;
    private final int index;
    private final boolean isVertical;
    private final Object key;
    private final int lane;
    private final LayoutDirection layoutDirection;
    private int mainAxisLayoutSize;
    private final int mainAxisSizeWithSpacings;
    private int maxMainAxisOffset;
    private int minMainAxisOffset;
    private boolean nonScrollableItem;
    private int offset;
    private final int[] placeableOffsets;
    private final List<Placeable> placeables;
    private final boolean reverseLayout;
    private final int size;
    private final int spacing;
    private final int span;
    private final Alignment.Vertical verticalAlignment;
    private final long visualOffset;

    static {
    }

    public /* synthetic */ LazyListMeasuredItem(int r1, List r2, boolean r3, Alignment.Horizontal r4, Alignment.Vertical r5, LayoutDirection r6, boolean r7, int r8, int r9, int r10, long r11, Object r13, Object r14, LazyLayoutItemAnimator r15, long r16, DefaultConstructorMarker r18) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16);
    }

    private LazyListMeasuredItem(int r2, List<? extends Placeable> r3, boolean r4, Alignment.Horizontal r5, Alignment.Vertical r6, LayoutDirection r7, boolean r8, int r9, int r10, int r11, long r12, Object r14, Object r15, LazyLayoutItemAnimator<LazyListMeasuredItem> r16, long r17) {
        this.index = r2;
        this.placeables = r3;
        this.isVertical = r4;
        this.horizontalAlignment = r5;
        this.verticalAlignment = r6;
        this.layoutDirection = r7;
        this.reverseLayout = r8;
        this.beforeContentPadding = r9;
        this.afterContentPadding = r10;
        this.spacing = r11;
        this.visualOffset = r12;
        this.key = r14;
        this.contentType = r15;
        this.animator = r16;
        this.constraints = r17;
        this.span = 1;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int r13 = r3.size();
        int r18 = 0;
        int r19 = 0;
        int r20 = 0;
    L3:
        if (r18 >= r13) goto L13;
        Placeable r21 = r3.get(r18);
        if (isVertical() == false) goto L7;
        int r0 = r21.getHeight();
    L8:
        r19 = r19 + r0;
        if (isVertical() == true) goto L11;
        int r22 = r21.getHeight();
    L12:
        r20 = Math.max(r20, r22);
        r18 = r18 + 1;
        goto L3
    L11:
        r22 = r21.getWidth();
        goto L12
    L7:
        r0 = r21.getWidth();
        goto L8
    L13:
        this.size = r19;
        this.mainAxisSizeWithSpacings = RangesKt.coerceAtLeast(getSize() + this.spacing, 0);
        this.crossAxisSize = r20;
        this.placeableOffsets = new int[this.placeables.size() * 2];
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public boolean isVertical() {
        return this.isVertical;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    public Object getContentType() {
        return this.contentType;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
    public long mo1173getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    public int getOffset() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    public int getSize() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getLane() {
        return this.lane;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getSpan() {
        return this.span;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    public final int getCrossAxisSize() {
        return this.crossAxisSize;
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
    public int getPlaceablesCount() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getParentData(int r1) {
        return this.placeables.get(r1).getParentData();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void position(int r1, int r2, int r3, int r4) {
        position(r1, r3, r4);
    }

    public final void position(int r10, int r11, int r12) {
        this.offset = r10;
        if (isVertical() == false) goto L5;
        int r0 = r12;
    L6:
        this.mainAxisLayoutSize = r0;
        List<Placeable> r1 = this.placeables;
        int r2 = r1.size();
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L21;
        Placeable r4 = r1.get(r3);
        int r5 = r3 * 2;
        if (isVertical() == false) goto L15;
        int[] r6 = this.placeableOffsets;
        Alignment.Horizontal r7 = this.horizontalAlignment;
        if (r7 == null) goto L13;
        r6[r5] = r7.align(r4.getWidth(), r11, this.layoutDirection);
        this.placeableOffsets[r5 + 1] = r10;
        int r8 = r4.getHeight();
    L18:
        r10 = r10 + r8;
        r3 = r3 + 1;
        goto L7
    L13:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null horizontalAlignment when isVertical == true");
        throw new KotlinNothingValueException();
    L15:
        int[] r9 = this.placeableOffsets;
        r9[r5] = r10;
        int r13 = r5 + 1;
        Alignment.Vertical r14 = this.verticalAlignment;
        if (r14 == null) goto L19;
        r9[r13] = r14.align(r4.getHeight(), r12);
        r8 = r4.getWidth();
        goto L18
    L19:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null verticalAlignment when isVertical == false");
        throw new KotlinNothingValueException();
    L21:
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
        return;
    L5:
        r0 = r11;
        goto L6
    }

    public final void updateMainAxisLayoutSize(int r2) {
        this.mainAxisLayoutSize = r2;
        this.maxMainAxisOffset = r2 + this.afterContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: getOffset-Bjo55l4, reason: not valid java name */
    public long mo1174getOffsetBjo55l4(int r6) {
        if (r6 == 0) goto L5;
    L12:
        int[] r5 = this.placeableOffsets;
        int r7 = r6 * 2;
        int r3 = r5[r7];
        long r8 = ((long) r5[r7 + 1]) & 4294967295L;
        return IntOffset.constructor-impl(r8 | (((long) r3) << 32));
    L5:
        if (getPlaceablesCount() != 0) goto L12;
        boolean r9 = isVertical();
        int r10 = getOffset();
        if (r9 == false) goto L11;
        long r11 = ((long) r10) & 4294967295L;
        return IntOffset.constructor-impl(r11 | (((long) 0) << 32));
    L11:
        return IntOffset.constructor-impl((((long) r10) << 32) | (4294967295L & ((long) 0)));
    }

    public final void applyScrollDelta(int r10, boolean r11) {
        if (getNonScrollableItem() == true) goto L34;
        this.offset = getOffset() + r10;
        int r0 = this.placeableOffsets.length;
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L15;
        int r3 = r2 & 1;
        if (isVertical() == false) goto L11;
        if (r3 == 0) goto L11;
    L13:
        int[] r4 = this.placeableOffsets;
        r4[r2] = r4[r2] + r10;
    L14:
        r2 = r2 + 1;
    L11:
        if (isVertical() == true) goto L14;
        if (r3 != 0) goto L14;
    L15:
        if (r11 == false) goto L26;
        int r12 = getPlaceablesCount();
    L17:
        if (r1 >= r12) goto L35;
        LazyLayoutItemAnimation r5 = this.animator.getAnimation(getKey(), r1);
        if (r5 == null) goto L25;
        long r6 = r5.m1244getRawOffsetnOccac();
        if (isVertical() == false) goto L23;
        int r7 = IntOffset.getX-impl(r6);
        int r8 = Integer.valueOf(IntOffset.getY-impl(r6) + r10).intValue();
    L24:
        r5.m1247setRawOffsetgyyYBs(IntOffset.constructor-impl((((long) r7) << 32) | (4294967295L & ((long) r8))));
        goto L25
    L23:
        r7 = Integer.valueOf(IntOffset.getX-impl(r6) + r10).intValue();
        r8 = IntOffset.getY-impl(r6);
    L25:
        r1 = r1 + 1;
        goto L17
    L35:
        return;
    L26:
        return;
    }

    public final void place(Placeable.PlacementScope r14, boolean r15) {
        int r2 = 0;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("position() should be called first");
    L8:
        int r1 = getPlaceablesCount();
    L9:
        if (r2 >= r1) goto L50;
        Placeable r4 = this.placeables.get(r2);
        int r3 = this.minMainAxisOffset - getMainAxisSize(r4);
        int r5 = this.maxMainAxisOffset;
        long r6 = mo1174getOffsetBjo55l4(r2);
        LazyLayoutItemAnimation r7 = this.animator.getAnimation(getKey(), r2);
        if (r7 == null) goto L28;
        if (r15 == false) goto L15;
        r7.m1246setLookaheadOffsetgyyYBs(r6);
    L27:
        GraphicsLayer r8 = r7.getLayer();
    L30:
        if (this.reverseLayout == true) goto L32;
    L36:
        long r9 = IntOffset.plus-qkQi6aY(r6, this.visualOffset);
        if (r15 == true) goto L41;
        if (r7 == null) goto L41;
        r7.m1245setFinalOffsetgyyYBs(r9);
    L41:
        if (isVertical() == false) goto L45;
        if (r8 == null) goto L44;
        Placeable.PlacementScope r10 = r14;
        Placeable.PlacementScope.placeWithLayer-aW-9-wM$default(r10, r4, r9, r8, 0.0f, 4, null);
    L49:
        r2 = r2 + 1;
        r14 = r10;
        goto L9
    L44:
        r10 = r14;
        Placeable.PlacementScope.placeWithLayer-aW-9-wM$default(r10, r4, r9, 0.0f, null, 6, null);
        goto L49
    L45:
        r10 = r14;
        GraphicsLayer r11 = r8;
        if (r11 == null) goto L48;
        Placeable.PlacementScope.placeRelativeWithLayer-aW-9-wM$default(r10, r4, r9, r11, 0.0f, 4, null);
        goto L49
    L48:
        Placeable.PlacementScope.placeRelativeWithLayer-aW-9-wM$default(r10, r4, r9, 0.0f, null, 6, null);
        goto L49
    L32:
        if (isVertical() == false) goto L34;
        int r12 = IntOffset.getX-impl(r6);
        long r13 = (((long) ((this.mainAxisLayoutSize - IntOffset.getY-impl(r6)) - getMainAxisSize(r4))) & 4294967295L) | (((long) r12) << 32);
    L35:
        r6 = IntOffset.constructor-impl(r13);
        goto L36
    L34:
        r13 = (((long) ((this.mainAxisLayoutSize - IntOffset.getX-impl(r6)) - getMainAxisSize(r4))) << 32) | (4294967295L & ((long) IntOffset.getY-impl(r6)));
        goto L35
    L15:
        if (IntOffset.equals-impl0(r7.m1242getLookaheadOffsetnOccac(), LazyLayoutItemAnimation.Companion.m1248getNotInitializednOccac()) == true) goto L17;
        r6 = r7.m1242getLookaheadOffsetnOccac();
    L17:
        long r16 = IntOffset.plus-qkQi6aY(r6, r7.m1243getPlacementDeltanOccac());
        if (m1172getMainAxisgyyYBs(r6) > r3) goto L22;
        if (m1172getMainAxisgyyYBs(r16) > r3) goto L22;
    L25:
        r7.cancelPlacementAnimation();
    L26:
        r6 = r16;
    L22:
        if (m1172getMainAxisgyyYBs(r6) < r5) goto L26;
        if (m1172getMainAxisgyyYBs(r16) < r5) goto L26;
    L28:
        r8 = null;
        goto L30
    L50:
        return;
    L5:
        r0 = false;
        goto L6
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m1172getMainAxisgyyYBs(long r1) {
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
    private final long m1171copy4Tuh3kE(long r4, Function1<? super Integer, Integer> r6) {
        if (isVertical() == false) goto L7;
        int r3 = IntOffset.getX-impl(r4);
        int r5 = ((Number) r6.invoke(Integer.valueOf(IntOffset.getY-impl(r4)))).intValue();
    L5:
        long r7 = ((long) r3) << 32;
        return IntOffset.constructor-impl((((long) r5) & 4294967295L) | r7);
    L7:
        r3 = ((Number) r6.invoke(Integer.valueOf(IntOffset.getX-impl(r4)))).intValue();
        r5 = IntOffset.getY-impl(r4);
        goto L5
    }
}
