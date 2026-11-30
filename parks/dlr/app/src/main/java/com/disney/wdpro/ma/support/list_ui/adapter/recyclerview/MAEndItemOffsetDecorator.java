package com.disney.wdpro.ma.support.list_ui.adapter.recyclerview;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/recyclerview/MAEndItemOffsetDecorator;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "offsetSpec", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimenTransformer", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAEndItemOffsetDecorator extends RecyclerView.p {

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimenTransformer;

    @NotNull
    private final MADimensionSpec offsetSpec;

    public MAEndItemOffsetDecorator(@NotNull MADimensionSpec mADimensionSpec, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpec, "offsetSpec");
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimenTransformer");
        this.offsetSpec = mADimensionSpec;
        this.dimenTransformer = mADimensionSpecTransformer;
    }

    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        if (parent.getChildAdapterPosition(view) != state.b() - 1) {
            return;
        }
        LinearLayoutManager layoutManager = parent.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int orientation = layoutManager.getOrientation();
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimenTransformer;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int px = ((MADimensionSpec.MADimensionInPx) mADimensionSpecTransformer.transform(context, this.offsetSpec)).getPx();
        if (px > 0) {
            if (orientation == 0) {
                outRect.right = px;
            } else {
                if (orientation != 1) {
                    return;
                }
                outRect.bottom = px;
            }
        }
    }
}
