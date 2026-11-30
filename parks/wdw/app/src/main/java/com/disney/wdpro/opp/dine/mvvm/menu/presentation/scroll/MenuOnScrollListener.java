package com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.util.ViewHolderExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;", "onViewHolderDetectedListener", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "threshold", "<init>", "(Landroidx/recyclerview/widget/LinearLayoutManager;Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;F)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dx", "dy", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;", "F", "OnViewHolderDetectedListener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuOnScrollListener extends RecyclerView.v {
    public static final int $stable = 8;

    @NotNull
    private final LinearLayoutManager linearLayoutManager;

    @NotNull
    private final OnViewHolderDetectedListener onViewHolderDetectedListener;
    private final float threshold;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onViewReachedThreshold", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemAdapterPosition", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnViewHolderDetectedListener {
        void onViewReachedThreshold(int itemAdapterPosition);
    }

    public MenuOnScrollListener(@NotNull LinearLayoutManager linearLayoutManager, @NotNull OnViewHolderDetectedListener onViewHolderDetectedListener, float f) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
        Intrinsics.checkNotNullParameter(onViewHolderDetectedListener, "onViewHolderDetectedListener");
        this.linearLayoutManager = linearLayoutManager;
        this.onViewHolderDetectedListener = onViewHolderDetectedListener;
        this.threshold = f;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b A[LOOP:0: B:4:0x0017->B:11:0x002b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:16:0x002e A[EDGE_INSN: B:16:0x002e->B:12:0x002e BREAK  A[LOOP:0: B:4:0x0017->B:11:0x002b], SYNTHETIC] */
    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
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
                } else {
                    if (ViewHolderExtensionKt.getViewY(g0VarFindViewHolderForAdapterPosition) >= this.threshold) {
                        break;
                    }
                    i = iFindFirstVisibleItemPosition;
                    if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                        break;
                    } else {
                        iFindFirstVisibleItemPosition++;
                    }
                }
            }
        }
        if (i >= 0) {
            this.onViewHolderDetectedListener.onViewReachedThreshold(i);
        }
    }
}
