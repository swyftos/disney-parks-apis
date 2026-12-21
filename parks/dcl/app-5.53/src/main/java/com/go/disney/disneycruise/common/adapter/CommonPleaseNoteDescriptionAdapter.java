package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommonPleaseNoteDescriptionAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteDescriptionAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonPleaseNoteDescriptionAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    public CommonPleaseNoteDescriptionAdapter() {
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(119, new ListItemWithOrdinalViewDA());
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(118, new BlankSpaceDelegate());
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(103, new ListItemDividerDA());
    }
}
