package com.disney.wdpro.ma.support.list_ui.adapter.model;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import kotlin.Metadata;

/* JADX INFO: compiled from: MADiffUtilAdapterItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0000H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0000H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "compareContentTo", "", "other", "isTheSameAs", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MADiffUtilAdapterItem extends RecyclerViewType {
    boolean compareContentTo(MADiffUtilAdapterItem other);

    boolean isTheSameAs(MADiffUtilAdapterItem other);
}
