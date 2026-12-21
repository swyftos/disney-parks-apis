package com.go.disney.disneycruise.sdui.view;

import androidx.collection.SparseArrayCompat;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaRM;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenericServiceDrivenAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\fJ\u0016\u0010\u000e\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\u001a\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0016J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$OnInteractionListener;", "Lcom/go/disney/disneycruise/home/bookables/adapter/BookableTileDelegate$OnBookableTileClickListener;", "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$CloseButtonListener;", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ActionsListener;", "<init>", "()V", "registerDelegates", "", "delegatesMap", "Landroidx/collection/SparseArrayCompat;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "setData", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "onChatIconSelected", "onShipTimeClicked", "onBookableTileClicked", "tile", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile;", "position", "", "onCloseButtonClicked", "onListItemCtaClicked", "item", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class GenericServiceDrivenAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> implements HeaderHomeSectionDA.OnInteractionListener, BookableTileDelegate.OnBookableTileClickListener, CommonLottieViewDA.CloseButtonListener, ListItemCtaDA.ActionsListener {
    @Override // com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate.OnBookableTileClickListener
    public void onBookableTileClicked(HomeScreenContent.Bookables.Section.Tile tile, int position) {
    }

    @Override // com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA.OnInteractionListener
    public void onChatIconSelected() {
    }

    @Override // com.go.disney.disneycruise.common.adapter.CommonLottieViewDA.CloseButtonListener
    public void onCloseButtonClicked() {
    }

    @Override // com.go.disney.disneycruise.common.adapter.ListItemCtaDA.ActionsListener
    public void onListItemCtaClicked(ListItemCtaRM item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA.OnInteractionListener
    public void onShipTimeClicked() {
    }

    public final void registerDelegates(SparseArrayCompat<DelegateAdapter<?, ?>> delegatesMap) {
        Intrinsics.checkNotNullParameter(delegatesMap, "delegatesMap");
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.putAll(delegatesMap);
    }

    public final void setData(List<? extends RecyclerViewType> sections) {
        if (sections != null) {
            List list = ((GenericBaseRecyclerViewAdapter) this).items;
            if (list != null) {
                list.clear();
                list.addAll(sections);
            }
            notifyDataSetChanged();
        }
    }
}
