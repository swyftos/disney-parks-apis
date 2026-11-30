package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FlowLayoutBuildingBlocks.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001:\u0002#$B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ8\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003JW\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks;", "", "maxItemsInMainAxis", "", "overflow", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "constraints", "Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "maxLines", "mainAxisSpacing", "crossAxisSpacing", "<init>", "(ILandroidx/compose/foundation/layout/FlowLayoutOverflowState;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "getWrapEllipsisInfo", "Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "wrapInfo", "Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;", "hasNext", "", "lastContentLineIndex", "totalCrossAxisSize", "leftOverMainAxis", "nextIndexInLine", "getWrapInfo", "nextItemHasNext", "leftOver", "Landroidx/collection/IntIntPair;", "nextSize", "lineIndex", "currentLineCrossAxisSize", "isWrappingRound", "isEllipsisWrap", "getWrapInfo-OpUlnko", "(ZIJLandroidx/collection/IntIntPair;IIIZZ)Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;", "WrapInfo", "WrapEllipsisInfo", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlowLayoutBuildingBlocks {
    public static final int $stable = 8;
    private final long constraints;
    private final int crossAxisSpacing;
    private final int mainAxisSpacing;
    private final int maxItemsInMainAxis;
    private final int maxLines;
    private final FlowLayoutOverflowState overflow;

    /* JADX INFO: compiled from: FlowLayoutBuildingBlocks.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "", "ellipsis", "Landroidx/compose/ui/layout/Measurable;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "ellipsisSize", "Landroidx/collection/IntIntPair;", "placeEllipsisOnLastContentLine", "", "<init>", "(Landroidx/compose/ui/layout/Measurable;Landroidx/compose/ui/layout/Placeable;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getEllipsis", "()Landroidx/compose/ui/layout/Measurable;", "getPlaceable", "()Landroidx/compose/ui/layout/Placeable;", "getEllipsisSize-OO21N7I", "()J", "J", "getPlaceEllipsisOnLastContentLine", "()Z", "setPlaceEllipsisOnLastContentLine", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class WrapEllipsisInfo {
        public static final int $stable = 8;
        private final Measurable ellipsis;
        private final long ellipsisSize;
        private boolean placeEllipsisOnLastContentLine;
        private final Placeable placeable;

        static {
        }

        public /* synthetic */ WrapEllipsisInfo(Measurable r1, Placeable r2, long r3, boolean r5, DefaultConstructorMarker r6) {
            this(r1, r2, r3, r5);
        }

        private WrapEllipsisInfo(Measurable r1, Placeable r2, long r3, boolean r5) {
            this.ellipsis = r1;
            this.placeable = r2;
            this.ellipsisSize = r3;
            this.placeEllipsisOnLastContentLine = r5;
        }

        public /* synthetic */ WrapEllipsisInfo(Measurable r8, Placeable r9, long r10, boolean r12, int r13, DefaultConstructorMarker r14) {
            if ((r13 & 8) == 0) goto L5;
            r12 = true;
        L5:
            this(r8, r9, r10, r12, null);
        }

        public final Measurable getEllipsis() {
            return this.ellipsis;
        }

        public final Placeable getPlaceable() {
            return this.placeable;
        }

        /* JADX INFO: renamed from: getEllipsisSize-OO21N7I, reason: not valid java name */
        public final long m919getEllipsisSizeOO21N7I() {
            return this.ellipsisSize;
        }

        public final boolean getPlaceEllipsisOnLastContentLine() {
            return this.placeEllipsisOnLastContentLine;
        }

        public final void setPlaceEllipsisOnLastContentLine(boolean r1) {
            this.placeEllipsisOnLastContentLine = r1;
        }
    }

    /* JADX INFO: compiled from: FlowLayoutBuildingBlocks.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;", "", "isLastItemInLine", "", "isLastItemInContainer", "<init>", "(ZZ)V", "()Z", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class WrapInfo {
        public static final int $stable = 0;
        private final boolean isLastItemInContainer;
        private final boolean isLastItemInLine;

        static {
        }

        public WrapInfo() {
            boolean r2 = false;
            this(r2, r2, 3, null);
        }

        public WrapInfo(boolean r1, boolean r2) {
            this.isLastItemInLine = r1;
            this.isLastItemInContainer = r2;
        }

        public /* synthetic */ WrapInfo(boolean r2, boolean r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = false;
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = false;
        L8:
            this(r2, r3);
        }

        public final boolean isLastItemInLine() {
            return this.isLastItemInLine;
        }

        public final boolean isLastItemInContainer() {
            return this.isLastItemInContainer;
        }
    }

    static {
    }

    public /* synthetic */ FlowLayoutBuildingBlocks(int r1, FlowLayoutOverflowState r2, long r3, int r5, int r6, int r7, DefaultConstructorMarker r8) {
        this(r1, r2, r3, r5, r6, r7);
    }

    private FlowLayoutBuildingBlocks(int r1, FlowLayoutOverflowState r2, long r3, int r5, int r6, int r7) {
        this.maxItemsInMainAxis = r1;
        this.overflow = r2;
        this.constraints = r3;
        this.maxLines = r5;
        this.mainAxisSpacing = r6;
        this.crossAxisSpacing = r7;
    }

    public final WrapEllipsisInfo getWrapEllipsisInfo(WrapInfo r2, boolean r3, int r4, int r5, int r6, int r7) {
        if (r2.isLastItemInContainer() == true) goto L5;
        return null;
    L5:
        WrapEllipsisInfo r8 = this.overflow.ellipsisInfo$foundation_layout(r3, r4, r5);
        if (r8 != null) goto L8;
        return null;
    L8:
        if (r4 < 0) goto L15;
        if (r7 != 0) goto L11;
    L14:
        boolean r1 = true;
    L16:
        r8.setPlaceEllipsisOnLastContentLine(r1);
        return r8;
    L11:
        if ((r6 - IntIntPair.m86getFirstimpl(r8.m919getEllipsisSizeOO21N7I())) < 0) goto L15;
        if (r7 < this.maxItemsInMainAxis) goto L14;
    L15:
        r1 = false;
        goto L16
    }

    /* JADX INFO: renamed from: getWrapInfo-OpUlnko, reason: not valid java name */
    public final WrapInfo m918getWrapInfoOpUlnko(boolean r13, int r14, long r15, IntIntPair r17, int r18, int r19, int r20, boolean r21, boolean r22) {
        int r7 = r19 + r20;
        if (r17 != null) goto L7;
        return new WrapInfo(true, true);
    L7:
        if (this.overflow.getType$foundation_layout() != FlowLayoutOverflow.OverflowType.Visible) goto L10;
    L16:
        if (r14 != 0) goto L19;
    L28:
        int r8 = r19 + Math.max(r20, IntIntPair.m87getSecondimpl(r17.m90unboximpl()));
        if (r22 == false) goto L31;
        IntIntPair r16 = null;
    L32:
        IntIntPair r5 = r16;
        if (r5 == null) goto L45;
        r5.m90unboximpl();
        if ((r14 + 1) < this.maxItemsInMainAxis) goto L38;
    L39:
        if (r22 == true) goto L41;
        WrapInfo r12 = m918getWrapInfoOpUlnko(false, 0, IntIntPair.m82constructorimpl(Constraints.getMaxWidth-impl(this.constraints), (IntIntPair.m87getSecondimpl(r15) - this.crossAxisSpacing) - Math.max(r20, IntIntPair.m87getSecondimpl(r17.m90unboximpl()))), r5, r18 + 1, r8, 0, true, true);
        return new WrapInfo(r12.isLastItemInContainer(), r12.isLastItemInContainer());
    L41:
        return new WrapInfo(true, true);
    L38:
        if ((((IntIntPair.m86getFirstimpl(r15) - IntIntPair.m86getFirstimpl(r17.m90unboximpl())) - this.mainAxisSpacing) - IntIntPair.m86getFirstimpl(r5.m90unboximpl())) < 0) goto L39;
    L45:
        return new WrapInfo(false, false);
    L31:
        r16 = this.overflow.m928ellipsisSizeF35zmw$foundation_layout(r13, r18, r8);
        goto L32
    L19:
        if (r14 < this.maxItemsInMainAxis) goto L22;
    L23:
        if (r21 == false) goto L27;
        return new WrapInfo(true, true);
    L27:
        return new WrapInfo(true, m918getWrapInfoOpUlnko(r13, 0, IntIntPair.m82constructorimpl(Constraints.getMaxWidth-impl(this.constraints), (IntIntPair.m87getSecondimpl(r15) - this.crossAxisSpacing) - r20), IntIntPair.m79boximpl(IntIntPair.m82constructorimpl(IntIntPair.m86getFirstimpl(r17.m90unboximpl()) - this.mainAxisSpacing, IntIntPair.m87getSecondimpl(r17.m90unboximpl()))), r18 + 1, r7, 0, true, false).isLastItemInContainer());
    L22:
        if ((IntIntPair.m86getFirstimpl(r15) - IntIntPair.m86getFirstimpl(r17.m90unboximpl())) >= 0) goto L28;
    L10:
        if (r18 >= this.maxLines) goto L15;
        if ((IntIntPair.m87getSecondimpl(r15) - IntIntPair.m87getSecondimpl(r17.m90unboximpl())) >= 0) goto L16;
    L15:
        return new WrapInfo(true, true);
    }
}
