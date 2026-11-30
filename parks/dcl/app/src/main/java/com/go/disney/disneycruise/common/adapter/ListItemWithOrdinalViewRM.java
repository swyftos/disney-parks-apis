package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.common.model.ListItemWithOrdinalViewState;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListItemWithOrdinalViewRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ListItemWithOrdinalViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/ListItemWithOrdinalViewState;", "listItemWithOrdinalViewState", "<init>", "(Lcom/go/disney/disneycruise/common/model/ListItemWithOrdinalViewState;)V", "", "getViewType", "()I", "Lcom/go/disney/disneycruise/common/model/ListItemWithOrdinalViewState;", "getListItemWithOrdinalViewState", "()Lcom/go/disney/disneycruise/common/model/ListItemWithOrdinalViewState;", "setListItemWithOrdinalViewState", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListItemWithOrdinalViewRM implements RecyclerViewType, Serializable {
    private ListItemWithOrdinalViewState listItemWithOrdinalViewState;

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return 119;
    }

    public ListItemWithOrdinalViewRM(ListItemWithOrdinalViewState listItemWithOrdinalViewState) {
        Intrinsics.checkNotNullParameter(listItemWithOrdinalViewState, "listItemWithOrdinalViewState");
        this.listItemWithOrdinalViewState = listItemWithOrdinalViewState;
    }

    public final ListItemWithOrdinalViewState getListItemWithOrdinalViewState() {
        return this.listItemWithOrdinalViewState;
    }
}
