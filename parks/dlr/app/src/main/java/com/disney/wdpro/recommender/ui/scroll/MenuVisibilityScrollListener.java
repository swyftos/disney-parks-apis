package com.disney.wdpro.recommender.ui.scroll;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/ui/scroll/MenuVisibilityScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuVisibilityThresholdCalculator;", "thresholdCalculator", "Lcom/disney/wdpro/recommender/ui/scroll/MenuVisibilityChangeListener;", "visibilityChangeListener", "<init>", "(Lcom/disney/wdpro/recommender/ui/scroll/MenuVisibilityThresholdCalculator;Lcom/disney/wdpro/recommender/ui/scroll/MenuVisibilityChangeListener;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Lcom/disney/wdpro/recommender/ui/scroll/MenuVisibilityThresholdCalculator;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuVisibilityChangeListener;", "", "isShown", "Z", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MenuVisibilityScrollListener extends RecyclerView.v {
    public static final int $stable = 8;
    private boolean isShown;

    @NotNull
    private final MenuVisibilityThresholdCalculator thresholdCalculator;

    @NotNull
    private final MenuVisibilityChangeListener visibilityChangeListener;

    public MenuVisibilityScrollListener(@NotNull MenuVisibilityThresholdCalculator menuVisibilityThresholdCalculator, @NotNull MenuVisibilityChangeListener menuVisibilityChangeListener) {
        Intrinsics.checkNotNullParameter(menuVisibilityThresholdCalculator, "thresholdCalculator");
        Intrinsics.checkNotNullParameter(menuVisibilityChangeListener, "visibilityChangeListener");
        this.thresholdCalculator = menuVisibilityThresholdCalculator;
        this.visibilityChangeListener = menuVisibilityChangeListener;
    }

    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iCalculateVisibilityThreshold = this.thresholdCalculator.calculateVisibilityThreshold();
        if (iCalculateVisibilityThreshold == -1 || iFindFirstVisibleItemPosition == -1) {
            return;
        }
        if (!this.isShown && iFindFirstVisibleItemPosition >= iCalculateVisibilityThreshold) {
            this.visibilityChangeListener.showMenu();
            this.isShown = true;
        }
        if (!this.isShown || iFindFirstVisibleItemPosition >= iCalculateVisibilityThreshold) {
            return;
        }
        this.visibilityChangeListener.hideMenu();
        this.isShown = false;
    }
}
