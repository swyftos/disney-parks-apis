package com.go.disney.disneycruise.more.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.more.model.HeaderModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MoreScreenModelWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/more/adapter/MoreScreenModelWrapper;", "", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "listRecyclerViewType", "Lcom/go/disney/disneycruise/more/model/HeaderModel;", "headerModelValues", "", "userEmail", "<init>", "(Ljava/util/List;Lcom/go/disney/disneycruise/more/model/HeaderModel;Ljava/lang/String;)V", "Ljava/util/List;", "getListRecyclerViewType", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/more/model/HeaderModel;", "getHeaderModelValues", "()Lcom/go/disney/disneycruise/more/model/HeaderModel;", "Ljava/lang/String;", "getUserEmail", "()Ljava/lang/String;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MoreScreenModelWrapper {
    private final HeaderModel headerModelValues;
    private final List<RecyclerViewType> listRecyclerViewType;
    private final String userEmail;

    public MoreScreenModelWrapper(List<? extends RecyclerViewType> list, HeaderModel headerModel, String str) {
        Intrinsics.checkNotNullParameter(list, "listRecyclerViewType");
        this.listRecyclerViewType = list;
        this.headerModelValues = headerModel;
        this.userEmail = str;
    }

    public final List<RecyclerViewType> getListRecyclerViewType() {
        return this.listRecyclerViewType;
    }

    public final HeaderModel getHeaderModelValues() {
        return this.headerModelValues;
    }
}
