package com.disney.wdpro.recommender.ui.scroll;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.core.utils.ViewHolderExtensionKt;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/ui/scroll/MenuOnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;", "onViewHolderDetectedListener", "<init>", "(Landroidx/recyclerview/widget/LinearLayoutManager;Lcom/disney/wdpro/recommender/ui/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;", "", "threshold", "F", "OnViewHolderDetectedListener", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MenuOnScrollListener extends RecyclerView.v {
    public static final int $stable = 8;

    @NotNull
    private final LinearLayoutManager linearLayoutManager;

    @NotNull
    private final OnViewHolderDetectedListener onViewHolderDetectedListener;
    private float threshold;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;", "", "onViewReachedThreshold", "", "itemAdapterPosition", "", "lastVisibleItem", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface OnViewHolderDetectedListener {

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        static /* synthetic */ void onViewReachedThreshold$default(OnViewHolderDetectedListener onViewHolderDetectedListener, int i, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onViewReachedThreshold");
            }
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            onViewHolderDetectedListener.onViewReachedThreshold(i, i2);
        }

        void onViewReachedThreshold(int itemAdapterPosition, int lastVisibleItem);
    }

    public MenuOnScrollListener(@NotNull LinearLayoutManager linearLayoutManager, @NotNull OnViewHolderDetectedListener onViewHolderDetectedListener) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
        Intrinsics.checkNotNullParameter(onViewHolderDetectedListener, "onViewHolderDetectedListener");
        this.linearLayoutManager = linearLayoutManager;
        this.onViewHolderDetectedListener = onViewHolderDetectedListener;
        this.threshold = -1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[LOOP:0: B:7:0x002a->B:17:0x0043, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0046 A[EDGE_INSN: B:21:0x0046->B:18:0x0046 BREAK  A[LOOP:0: B:7:0x002a->B:17:0x0043], SYNTHETIC] */
    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        int height = this.linearLayoutManager.getHeight();
        if (this.threshold <= 0.0f) {
            this.threshold = height / 2.5f;
        }
        int iFindFirstVisibleItemPosition = this.linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.linearLayoutManager.findLastVisibleItemPosition();
        int i = -1;
        if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
            while (true) {
                RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                if (g0VarFindViewHolderForAdapterPosition == null) {
                    if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                        break;
                        break;
                    }
                    iFindFirstVisibleItemPosition++;
                } else if (ViewHolderExtensionKt.getViewY(g0VarFindViewHolderForAdapterPosition) < this.threshold) {
                    i = iFindFirstVisibleItemPosition == 1 ? 0 : iFindFirstVisibleItemPosition;
                    if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                        break;
                    } else {
                        iFindFirstVisibleItemPosition++;
                    }
                } else {
                    break;
                }
            }
        }
        if (i >= 0) {
            this.onViewHolderDetectedListener.onViewReachedThreshold(i, this.linearLayoutManager.findLastVisibleItemPosition());
        }
    }
}
