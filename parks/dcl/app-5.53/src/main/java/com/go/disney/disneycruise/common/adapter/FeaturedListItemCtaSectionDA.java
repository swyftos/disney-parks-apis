package com.go.disney.disneycruise.common.adapter;

import androidx.collection.SparseArrayCompat;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeaturedListItemCtaSectionDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionDA;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "()V", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setActionLister", "(Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;)V", "", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaRM;", "listItemCtas", "setItems", "(Ljava/util/List;)V", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA;", "featuredListItemCtaDA", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA;", "getFeaturedListItemCtaDA", "()Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA;", "setFeaturedListItemCtaDA", "(Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FeaturedListItemCtaSectionDA extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    private FeaturedListItemCtaDA featuredListItemCtaDA = new FeaturedListItemCtaDA(null, 1, null);

    public FeaturedListItemCtaSectionDA() {
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat(0, 1, (DefaultConstructorMarker) null);
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters = sparseArrayCompat;
        sparseArrayCompat.put(101, this.featuredListItemCtaDA);
    }

    public final void setActionLister(FeaturedListItemCtaDA.ActionsListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.featuredListItemCtaDA.setActionsListener(listener);
    }

    public final void setItems(List<FeaturedListItemCtaRM> listItemCtas) {
        Intrinsics.checkNotNullParameter(listItemCtas, "listItemCtas");
        List list = ((GenericBaseRecyclerViewAdapter) this).items;
        list.clear();
        list.addAll(listItemCtas);
        notifyDataSetChanged();
    }
}
