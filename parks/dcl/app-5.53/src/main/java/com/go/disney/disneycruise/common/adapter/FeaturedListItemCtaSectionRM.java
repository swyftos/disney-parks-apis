package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeaturedListItemCtaSectionRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "featireListItemCta", "", "<init>", "(Ljava/util/List;)V", "getFeatireListItemCta", "()Ljava/util/List;", "getViewType", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FeaturedListItemCtaSectionRM implements RecyclerViewType {
    private final List<RecyclerViewType> featireListItemCta;

    public int getViewType() {
        return 102;
    }

    public FeaturedListItemCtaSectionRM(List<? extends RecyclerViewType> list) {
        Intrinsics.checkNotNullParameter(list, "featireListItemCta");
        this.featireListItemCta = list;
    }

    public final List<RecyclerViewType> getFeatireListItemCta() {
        return this.featireListItemCta;
    }
}
