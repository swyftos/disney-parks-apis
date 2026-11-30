package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommonPleaseNoteDescriptionAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteDescriptionAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonPleaseNoteDescriptionAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    public CommonPleaseNoteDescriptionAdapter() {
        this.delegateAdapters.put(119, new ListItemWithOrdinalViewDA());
        this.delegateAdapters.put(118, new BlankSpaceDelegate());
        this.delegateAdapters.put(103, new ListItemDividerDA());
    }
}
