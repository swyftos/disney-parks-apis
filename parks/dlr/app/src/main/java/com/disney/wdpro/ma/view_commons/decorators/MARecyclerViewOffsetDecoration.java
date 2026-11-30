package com.disney.wdpro.ma.view_commons.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MAOffsetMeasuringStrategy;", "measuringStrategy", "<init>", "(Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MAOffsetMeasuringStrategy;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MAOffsetMeasuringStrategy;", "MAOffsetMeasuringStrategy", "MADefaultOffsetMeasuringStrategy", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MARecyclerViewOffsetDecoration extends RecyclerView.p {

    @NotNull
    private final MAOffsetMeasuringStrategy measuringStrategy;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MAOffsetMeasuringStrategy;", "", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "updateRect", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MAOffsetMeasuringStrategy {
        void updateRect(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state);
    }

    public MARecyclerViewOffsetDecoration(@NotNull MAOffsetMeasuringStrategy mAOffsetMeasuringStrategy) {
        Intrinsics.checkNotNullParameter(mAOffsetMeasuringStrategy, "measuringStrategy");
        this.measuringStrategy = mAOffsetMeasuringStrategy;
    }

    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        this.measuringStrategy.updateRect(outRect, view, parent, state);
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001!B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\n2\b\b\u0001\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0013\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy;", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MAOffsetMeasuringStrategy;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "margins", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride;", "listPositionMarginOverride", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride;)V", "", "viewPosition", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "getViewMargins", "(ILcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride;Landroidx/recyclerview/widget/RecyclerView;)Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "Landroid/graphics/Rect;", "rect", "", "updateRect", "(Lcom/disney/wdpro/ma/support/core/common/ViewMargins;Landroid/graphics/Rect;)V", "dimenRes", "getDimensionPixels", "(I)I", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride;", "ListPositionMarginOverride", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MADefaultOffsetMeasuringStrategy implements MAOffsetMeasuringStrategy {

        @NotNull
        private final Context context;

        @Nullable
        private final ListPositionMarginOverride listPositionMarginOverride;

        @NotNull
        private final ViewMargins margins;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride;", "", "<init>", "()V", "FrontOfList", "EndOfList", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride$EndOfList;", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride$FrontOfList;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class ListPositionMarginOverride {

            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride$EndOfList;", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class EndOfList extends ListPositionMarginOverride {

                @NotNull
                private final ViewMargins viewMargins;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public EndOfList(@NotNull ViewMargins viewMargins) {
                    super(null);
                    Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
                    this.viewMargins = viewMargins;
                }

                public static /* synthetic */ EndOfList copy$default(EndOfList endOfList, ViewMargins viewMargins, int i, Object obj) {
                    if ((i & 1) != 0) {
                        viewMargins = endOfList.viewMargins;
                    }
                    return endOfList.copy(viewMargins);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final ViewMargins getViewMargins() {
                    return this.viewMargins;
                }

                @NotNull
                public final EndOfList copy(@NotNull ViewMargins viewMargins) {
                    Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
                    return new EndOfList(viewMargins);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof EndOfList) && Intrinsics.areEqual(this.viewMargins, ((EndOfList) other).viewMargins);
                }

                @NotNull
                public final ViewMargins getViewMargins() {
                    return this.viewMargins;
                }

                public int hashCode() {
                    return this.viewMargins.hashCode();
                }

                @NotNull
                public String toString() {
                    return "EndOfList(viewMargins=" + this.viewMargins + ")";
                }
            }

            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride$FrontOfList;", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration$MADefaultOffsetMeasuringStrategy$ListPositionMarginOverride;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class FrontOfList extends ListPositionMarginOverride {

                @NotNull
                private final ViewMargins viewMargins;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public FrontOfList(@NotNull ViewMargins viewMargins) {
                    super(null);
                    Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
                    this.viewMargins = viewMargins;
                }

                public static /* synthetic */ FrontOfList copy$default(FrontOfList frontOfList, ViewMargins viewMargins, int i, Object obj) {
                    if ((i & 1) != 0) {
                        viewMargins = frontOfList.viewMargins;
                    }
                    return frontOfList.copy(viewMargins);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final ViewMargins getViewMargins() {
                    return this.viewMargins;
                }

                @NotNull
                public final FrontOfList copy(@NotNull ViewMargins viewMargins) {
                    Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
                    return new FrontOfList(viewMargins);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof FrontOfList) && Intrinsics.areEqual(this.viewMargins, ((FrontOfList) other).viewMargins);
                }

                @NotNull
                public final ViewMargins getViewMargins() {
                    return this.viewMargins;
                }

                public int hashCode() {
                    return this.viewMargins.hashCode();
                }

                @NotNull
                public String toString() {
                    return "FrontOfList(viewMargins=" + this.viewMargins + ")";
                }
            }

            public /* synthetic */ ListPositionMarginOverride(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private ListPositionMarginOverride() {
            }
        }

        public MADefaultOffsetMeasuringStrategy(@NotNull Context context, @NotNull ViewMargins viewMargins, @Nullable ListPositionMarginOverride listPositionMarginOverride) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(viewMargins, "margins");
            this.context = context;
            this.margins = viewMargins;
            this.listPositionMarginOverride = listPositionMarginOverride;
        }

        private final int getDimensionPixels(int dimenRes) {
            if (dimenRes != 0) {
                return this.context.getResources().getDimensionPixelSize(dimenRes);
            }
            return 0;
        }

        private final ViewMargins getViewMargins(int viewPosition, ListPositionMarginOverride listPositionMarginOverride, RecyclerView parent) {
            if (listPositionMarginOverride instanceof ListPositionMarginOverride.FrontOfList) {
                return viewPosition == 0 ? ((ListPositionMarginOverride.FrontOfList) listPositionMarginOverride).getViewMargins() : this.margins;
            }
            if (!(listPositionMarginOverride instanceof ListPositionMarginOverride.EndOfList)) {
                return this.margins;
            }
            RecyclerView.h adapter = parent.getAdapter();
            return (adapter == null || viewPosition != adapter.getItemCount() + (-1)) ? this.margins : ((ListPositionMarginOverride.EndOfList) listPositionMarginOverride).getViewMargins();
        }

        @Override // com.disney.wdpro.ma.view_commons.decorators.MARecyclerViewOffsetDecoration.MAOffsetMeasuringStrategy
        public void updateRect(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            updateRect(getViewMargins(parent.getChildAdapterPosition(view), this.listPositionMarginOverride, parent), outRect);
        }

        private final void updateRect(ViewMargins margins, Rect rect) {
            int dimensionPixels = getDimensionPixels(margins.getTopMargin());
            int dimensionPixels2 = getDimensionPixels(margins.getLeftMargin());
            int dimensionPixels3 = getDimensionPixels(margins.getRightMargin());
            int dimensionPixels4 = getDimensionPixels(margins.getBottomMargin());
            rect.top = dimensionPixels;
            rect.left = dimensionPixels2;
            rect.right = dimensionPixels3;
            rect.bottom = dimensionPixels4;
        }

        public /* synthetic */ MADefaultOffsetMeasuringStrategy(Context context, ViewMargins viewMargins, ListPositionMarginOverride listPositionMarginOverride, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, viewMargins, (i & 4) != 0 ? null : listPositionMarginOverride);
        }
    }
}
