package com.disney.cruise.disneycruise.feature.menu.scroll;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DiningMenuDetailsOnScrollListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "onViewHolderDetectedListener", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnScrollListener$OnViewHolderDetectedListener;", "<init>", "(Landroidx/recyclerview/widget/LinearLayoutManager;Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnScrollListener$OnViewHolderDetectedListener;)V", "onScrolled", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "", "dy", "OnViewHolderDetectedListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDiningMenuDetailsOnScrollListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningMenuDetailsOnScrollListener.kt\ncom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnScrollListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final class DiningMenuDetailsOnScrollListener extends RecyclerView.OnScrollListener {
    private final LinearLayoutManager linearLayoutManager;
    private final OnViewHolderDetectedListener onViewHolderDetectedListener;

    /* JADX INFO: compiled from: DiningMenuDetailsOnScrollListener.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnScrollListener$OnViewHolderDetectedListener;", "", "onViewReachedThreshold", "", "itemAdapterPosition", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnViewHolderDetectedListener {
        void onViewReachedThreshold(int itemAdapterPosition);
    }

    public DiningMenuDetailsOnScrollListener(LinearLayoutManager linearLayoutManager, OnViewHolderDetectedListener onViewHolderDetectedListener) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
        Intrinsics.checkNotNullParameter(onViewHolderDetectedListener, "onViewHolderDetectedListener");
        this.linearLayoutManager = linearLayoutManager;
        this.onViewHolderDetectedListener = onViewHolderDetectedListener;
    }

    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        int iFindFirstVisibleItemPosition = this.linearLayoutManager.findFirstVisibleItemPosition();
        int iFindFirstCompletelyVisibleItemPosition = this.linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        if (iFindFirstVisibleItemPosition != 0) {
            View viewFindChildViewUnder = recyclerView.findChildViewUnder(0.0f, recyclerView.getResources().getDimension(R$dimen.snowball_header_height));
            iFindFirstVisibleItemPosition = viewFindChildViewUnder != null ? recyclerView.getChildAdapterPosition(viewFindChildViewUnder) : iFindFirstCompletelyVisibleItemPosition;
        }
        if (iFindFirstVisibleItemPosition >= 0) {
            this.onViewHolderDetectedListener.onViewReachedThreshold(iFindFirstVisibleItemPosition);
        }
    }
}
