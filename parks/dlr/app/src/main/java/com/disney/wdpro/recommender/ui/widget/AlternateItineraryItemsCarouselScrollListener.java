package com.disney.wdpro.recommender.ui.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R,\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarouselScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/z;", "snapHelper", "Lkotlin/Function3;", "", "Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarouselScrollListener$Companion$ScrollSwipeDirection;", "", "callback", "<init>", "(Landroidx/recyclerview/widget/z;Lkotlin/jvm/functions/Function3;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "newState", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "currentPosition", "previousPosition", "swipeDirection", "summarySelectionScroll", "(IILcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarouselScrollListener$Companion$ScrollSwipeDirection;)V", "Landroidx/recyclerview/widget/z;", "Lkotlin/jvm/functions/Function3;", "lastPosition", "I", "prevPosition", "lastScrollState", "getCurrentPosition", "()I", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class AlternateItineraryItemsCarouselScrollListener extends RecyclerView.v {

    @NotNull
    private final Function3<Integer, Integer, Companion.ScrollSwipeDirection, Unit> callback;
    private int lastPosition;
    private int lastScrollState;
    private int prevPosition;

    @NotNull
    private final z snapHelper;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public AlternateItineraryItemsCarouselScrollListener(@NotNull z zVar, @NotNull Function3<? super Integer, ? super Integer, ? super Companion.ScrollSwipeDirection, Unit> function3) {
        Intrinsics.checkNotNullParameter(zVar, "snapHelper");
        Intrinsics.checkNotNullParameter(function3, "callback");
        this.snapHelper = zVar;
        this.callback = function3;
    }

    /* JADX INFO: renamed from: getCurrentPosition, reason: from getter */
    public final int getLastPosition() {
        return this.lastPosition;
    }

    public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, newState);
        if (this.lastScrollState == 2 && newState == 0) {
            this.callback.invoke(Integer.valueOf(getLastPosition()), Integer.valueOf(this.prevPosition), getLastPosition() > this.prevPosition ? Companion.ScrollSwipeDirection.SWIPE_LEFT : Companion.ScrollSwipeDirection.SWIPE_RIGHT);
        }
        this.lastScrollState = newState;
    }

    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            View viewFindSnapView = this.snapHelper.findSnapView(layoutManager);
            Intrinsics.checkNotNull(viewFindSnapView);
            int position = layoutManager.getPosition(viewFindSnapView);
            int i = this.lastPosition;
            if (position != i) {
                this.prevPosition = i;
                this.lastPosition = position;
            }
        }
    }

    public final void summarySelectionScroll(int currentPosition, int previousPosition, @NotNull Companion.ScrollSwipeDirection swipeDirection) {
        Intrinsics.checkNotNullParameter(swipeDirection, "swipeDirection");
        this.prevPosition = previousPosition;
        this.lastPosition = currentPosition;
        this.callback.invoke(Integer.valueOf(currentPosition), Integer.valueOf(previousPosition), swipeDirection);
    }
}
