package com.go.disney.disneycruise.onboard.folio.ui.model;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioHomeScreenData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioHomeScreenViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/model/FolioHomeScreenSuccessState;", "Lcom/go/disney/disneycruise/onboard/folio/ui/model/FolioHomeScreenViewState;", "folioHomeScreenData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;", "recyclerViewTypes", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;Ljava/util/List;)V", "getFolioHomeScreenData", "()Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;", "setFolioHomeScreenData", "(Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;)V", "getRecyclerViewTypes", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FolioHomeScreenSuccessState extends FolioHomeScreenViewState {
    private FolioHomeScreenData folioHomeScreenData;
    private final List<RecyclerViewType> recyclerViewTypes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FolioHomeScreenSuccessState copy$default(FolioHomeScreenSuccessState folioHomeScreenSuccessState, FolioHomeScreenData folioHomeScreenData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            folioHomeScreenData = folioHomeScreenSuccessState.folioHomeScreenData;
        }
        if ((i & 2) != 0) {
            list = folioHomeScreenSuccessState.recyclerViewTypes;
        }
        return folioHomeScreenSuccessState.copy(folioHomeScreenData, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FolioHomeScreenData getFolioHomeScreenData() {
        return this.folioHomeScreenData;
    }

    public final List<RecyclerViewType> component2() {
        return this.recyclerViewTypes;
    }

    public final FolioHomeScreenSuccessState copy(FolioHomeScreenData folioHomeScreenData, List<? extends RecyclerViewType> recyclerViewTypes) {
        Intrinsics.checkNotNullParameter(folioHomeScreenData, "folioHomeScreenData");
        Intrinsics.checkNotNullParameter(recyclerViewTypes, "recyclerViewTypes");
        return new FolioHomeScreenSuccessState(folioHomeScreenData, recyclerViewTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolioHomeScreenSuccessState)) {
            return false;
        }
        FolioHomeScreenSuccessState folioHomeScreenSuccessState = (FolioHomeScreenSuccessState) other;
        return Intrinsics.areEqual(this.folioHomeScreenData, folioHomeScreenSuccessState.folioHomeScreenData) && Intrinsics.areEqual(this.recyclerViewTypes, folioHomeScreenSuccessState.recyclerViewTypes);
    }

    public int hashCode() {
        return (this.folioHomeScreenData.hashCode() * 31) + this.recyclerViewTypes.hashCode();
    }

    public String toString() {
        return "FolioHomeScreenSuccessState(folioHomeScreenData=" + this.folioHomeScreenData + ", recyclerViewTypes=" + this.recyclerViewTypes + ")";
    }

    public final FolioHomeScreenData getFolioHomeScreenData() {
        return this.folioHomeScreenData;
    }

    public final void setFolioHomeScreenData(FolioHomeScreenData folioHomeScreenData) {
        Intrinsics.checkNotNullParameter(folioHomeScreenData, "<set-?>");
        this.folioHomeScreenData = folioHomeScreenData;
    }

    public final List<RecyclerViewType> getRecyclerViewTypes() {
        return this.recyclerViewTypes;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FolioHomeScreenSuccessState(FolioHomeScreenData folioHomeScreenData, List<? extends RecyclerViewType> list) {
        super(null);
        Intrinsics.checkNotNullParameter(folioHomeScreenData, "folioHomeScreenData");
        Intrinsics.checkNotNullParameter(list, "recyclerViewTypes");
        this.folioHomeScreenData = folioHomeScreenData;
        this.recyclerViewTypes = list;
    }
}
