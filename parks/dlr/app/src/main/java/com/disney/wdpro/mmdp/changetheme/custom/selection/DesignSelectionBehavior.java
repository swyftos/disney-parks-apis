package com.disney.wdpro.mmdp.changetheme.custom.selection;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.changetheme.adapter.HorizontalThemeCategoryAdapter;
import com.disney.wdpro.mmdp.changetheme.adapter.ThemeCategoryListDelegate;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignSelectionBehavior;", "", "<init>", "()V", "Landroid/view/View;", "categoryContainerView", "Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter;", "getDesignAdapter", "(Landroid/view/View;)Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "getDesignRecyclerView", "(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionData;", "newSelection", "categoryRecyclerView", "Landroidx/recyclerview/widget/RecyclerView$q;", "categoryLayoutManager", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "categoryAdapter", "", "onDesignSelected", "(Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionData;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$q;Lcom/disney/wdpro/commons/adapter/e;)V", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DesignSelectionBehavior {
    private static final int SCROLL_DURATION = 300;

    @Inject
    public DesignSelectionBehavior() {
    }

    private final HorizontalThemeCategoryAdapter getDesignAdapter(View categoryContainerView) {
        RecyclerView.h adapter = getDesignRecyclerView(categoryContainerView).getAdapter();
        if (adapter instanceof HorizontalThemeCategoryAdapter) {
            return (HorizontalThemeCategoryAdapter) adapter;
        }
        return null;
    }

    private final RecyclerView getDesignRecyclerView(View categoryContainerView) {
        RecyclerView recyclerViewFindViewById = categoryContainerView.findViewById(R.id.horizontalDesignList);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        return recyclerViewFindViewById;
    }

    public final void onDesignSelected(@NotNull ThemeCategoryListDelegate.SelectionData newSelection, @Nullable RecyclerView categoryRecyclerView, @Nullable RecyclerView.q categoryLayoutManager, @Nullable e<g> categoryAdapter) {
        View viewFindViewWithBaseAdapter;
        RecyclerView.q layoutManager;
        Intrinsics.checkNotNullParameter(newSelection, "newSelection");
        if (categoryLayoutManager == null || (viewFindViewWithBaseAdapter = SelectionBehaviorsKt.findViewWithBaseAdapter(categoryLayoutManager, categoryAdapter, newSelection.getCategoryModel())) == null) {
            return;
        }
        Integer numValueOf = categoryAdapter != null ? Integer.valueOf(categoryAdapter.getViewTypePosition(newSelection.getCategoryModel())) : null;
        RecyclerView designRecyclerView = getDesignRecyclerView(viewFindViewWithBaseAdapter);
        HorizontalThemeCategoryAdapter designAdapter = getDesignAdapter(viewFindViewWithBaseAdapter);
        if (designAdapter == null || (layoutManager = designRecyclerView.getLayoutManager()) == null) {
            return;
        }
        int itemPosition = designAdapter.getItemPosition(newSelection.getSelectedTheme());
        if (!categoryLayoutManager.isViewPartiallyVisible(viewFindViewWithBaseAdapter, true, false) && numValueOf != null && categoryRecyclerView != null) {
            categoryRecyclerView.smoothScrollToPosition(numValueOf.intValue());
        }
        Context context = designRecyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CenterSmoothScroller centerSmoothScroller = new CenterSmoothScroller(context, SCROLL_DURATION);
        centerSmoothScroller.setTargetPosition(itemPosition);
        layoutManager.startSmoothScroll(centerSmoothScroller);
    }
}
