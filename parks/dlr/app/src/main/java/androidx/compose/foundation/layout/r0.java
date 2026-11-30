package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001:\u0002 \u0016B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017JW\u0010 \u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"¨\u0006)"}, d2 = {"Landroidx/compose/foundation/layout/r0;", "", "", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/c1;", "overflow", "Landroidx/compose/foundation/layout/k2;", "constraints", "maxLines", "mainAxisSpacing", "crossAxisSpacing", "<init>", "(ILandroidx/compose/foundation/layout/c1;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/layout/r0$b;", "wrapInfo", "", "hasNext", "lastContentLineIndex", "totalCrossAxisSize", "leftOverMainAxis", "nextIndexInLine", "Landroidx/compose/foundation/layout/r0$a;", "a", "(Landroidx/compose/foundation/layout/r0$b;ZIIII)Landroidx/compose/foundation/layout/r0$a;", "nextItemHasNext", "Landroidx/collection/o;", "leftOver", "nextSize", "lineIndex", "currentLineCrossAxisSize", "isWrappingRound", "isEllipsisWrap", "b", "(ZIJLandroidx/collection/o;IIIZZ)Landroidx/compose/foundation/layout/r0$b;", "I", "Landroidx/compose/foundation/layout/c1;", "c", "J", "d", "e", "f", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowLayoutBuildingBlocks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutBuildingBlocks.kt\nandroidx/compose/foundation/layout/FlowLayoutBuildingBlocks\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,183:1\n213#2:184\n213#2:185\n*S KotlinDebug\n*F\n+ 1 FlowLayoutBuildingBlocks.kt\nandroidx/compose/foundation/layout/FlowLayoutBuildingBlocks\n*L\n114#1:184\n161#1:185\n*E\n"})
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int maxItemsInMainAxis;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final FlowLayoutOverflowState overflow;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSpacing;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int crossAxisSpacing;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/layout/r0$a;", "", "Lx2/c0;", "ellipsis", "Landroidx/compose/ui/layout/v;", "placeable", "Landroidx/collection/o;", "ellipsisSize", "", "placeEllipsisOnLastContentLine", "<init>", "(Lx2/c0;Landroidx/compose/ui/layout/v;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Lx2/c0;", "()Lx2/c0;", "b", "Landroidx/compose/ui/layout/v;", "d", "()Landroidx/compose/ui/layout/v;", "c", "J", "()J", "Z", "()Z", "e", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final x2.c0 ellipsis;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final androidx.compose.ui.layout.v placeable;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final long ellipsisSize;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean placeEllipsisOnLastContentLine;

        public /* synthetic */ a(x2.c0 c0Var, androidx.compose.ui.layout.v vVar, long j6, boolean z5, DefaultConstructorMarker defaultConstructorMarker) {
            this(c0Var, vVar, j6, z5);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final x2.c0 getEllipsis() {
            return this.ellipsis;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getEllipsisSize() {
            return this.ellipsisSize;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getPlaceEllipsisOnLastContentLine() {
            return this.placeEllipsisOnLastContentLine;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final androidx.compose.ui.layout.v getPlaceable() {
            return this.placeable;
        }

        public final void e(boolean z5) {
            this.placeEllipsisOnLastContentLine = z5;
        }

        private a(x2.c0 c0Var, androidx.compose.ui.layout.v vVar, long j6, boolean z5) {
            this.ellipsis = c0Var;
            this.placeable = vVar;
            this.ellipsisSize = j6;
            this.placeEllipsisOnLastContentLine = z5;
        }

        public /* synthetic */ a(x2.c0 c0Var, androidx.compose.ui.layout.v vVar, long j6, boolean z5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(c0Var, vVar, j6, (i6 & 8) != 0 ? true : z5, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/layout/r0$b;", "", "", "isLastItemInLine", "isLastItemInContainer", "<init>", "(ZZ)V", "a", "Z", "b", "()Z", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean isLastItemInLine;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean isLastItemInContainer;

        public b(boolean z5, boolean z6) {
            this.isLastItemInLine = z5;
            this.isLastItemInContainer = z6;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsLastItemInContainer() {
            return this.isLastItemInContainer;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsLastItemInLine() {
            return this.isLastItemInLine;
        }
    }

    public /* synthetic */ r0(int i6, FlowLayoutOverflowState flowLayoutOverflowState, long j6, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, flowLayoutOverflowState, j6, i7, i8, i9);
    }

    @Nullable
    public final a a(@NotNull b wrapInfo, boolean hasNext, int lastContentLineIndex, int totalCrossAxisSize, int leftOverMainAxis, int nextIndexInLine) {
        a aVarC;
        if (!wrapInfo.getIsLastItemInContainer() || (aVarC = this.overflow.c(hasNext, lastContentLineIndex, totalCrossAxisSize)) == null) {
            return null;
        }
        aVarC.e(lastContentLineIndex >= 0 && (nextIndexInLine == 0 || (leftOverMainAxis - androidx.collection.o.e(aVarC.getEllipsisSize()) >= 0 && nextIndexInLine < this.maxItemsInMainAxis)));
        return aVarC;
    }

    @NotNull
    public final b b(boolean nextItemHasNext, int nextIndexInLine, long leftOver, @Nullable androidx.collection.o nextSize, int lineIndex, int totalCrossAxisSize, int currentLineCrossAxisSize, boolean isWrappingRound, boolean isEllipsisWrap) {
        int i6 = totalCrossAxisSize + currentLineCrossAxisSize;
        if (nextSize == null) {
            return new b(true, true);
        }
        if (this.overflow.getType() != z0.a.Visible && (lineIndex >= this.maxLines || androidx.collection.o.f(leftOver) - androidx.collection.o.f(nextSize.getPackedValue()) < 0)) {
            return new b(true, true);
        }
        if (nextIndexInLine != 0 && (nextIndexInLine >= this.maxItemsInMainAxis || androidx.collection.o.e(leftOver) - androidx.collection.o.e(nextSize.getPackedValue()) < 0)) {
            return isWrappingRound ? new b(true, true) : new b(true, b(nextItemHasNext, 0, androidx.collection.o.b(x3.b.l(this.constraints), (androidx.collection.o.f(leftOver) - this.crossAxisSpacing) - currentLineCrossAxisSize), androidx.collection.o.a(androidx.collection.o.b(androidx.collection.o.e(nextSize.getPackedValue()) - this.mainAxisSpacing, androidx.collection.o.f(nextSize.getPackedValue()))), lineIndex + 1, i6, 0, true, false).getIsLastItemInContainer());
        }
        int iMax = totalCrossAxisSize + Math.max(currentLineCrossAxisSize, androidx.collection.o.f(nextSize.getPackedValue()));
        androidx.collection.o oVarD = isEllipsisWrap ? null : this.overflow.d(nextItemHasNext, lineIndex, iMax);
        if (oVarD != null) {
            oVarD.getPackedValue();
            if (nextIndexInLine + 1 >= this.maxItemsInMainAxis || ((androidx.collection.o.e(leftOver) - androidx.collection.o.e(nextSize.getPackedValue())) - this.mainAxisSpacing) - androidx.collection.o.e(oVarD.getPackedValue()) < 0) {
                if (isEllipsisWrap) {
                    return new b(true, true);
                }
                b bVarB = b(false, 0, androidx.collection.o.b(x3.b.l(this.constraints), (androidx.collection.o.f(leftOver) - this.crossAxisSpacing) - Math.max(currentLineCrossAxisSize, androidx.collection.o.f(nextSize.getPackedValue()))), oVarD, lineIndex + 1, iMax, 0, true, true);
                return new b(bVarB.getIsLastItemInContainer(), bVarB.getIsLastItemInContainer());
            }
        }
        return new b(false, false);
    }

    private r0(int i6, FlowLayoutOverflowState flowLayoutOverflowState, long j6, int i7, int i8, int i9) {
        this.maxItemsInMainAxis = i6;
        this.overflow = flowLayoutOverflowState;
        this.constraints = j6;
        this.maxLines = i7;
        this.mainAxisSpacing = i8;
        this.crossAxisSpacing = i9;
    }
}
