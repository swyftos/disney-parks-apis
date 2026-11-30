package com.go.disney.disneycruise.onboard.folio.ui.model;

import com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioOverviewTransactionState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/model/TransactionsAvailable;", "Lcom/go/disney/disneycruise/onboard/folio/ui/model/FolioOverviewTransactionState;", "folioOverviewData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;)V", "getFolioOverviewData", "()Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;", "setFolioOverviewData", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransactionsAvailable extends FolioOverviewTransactionState {
    private FolioOverviewData folioOverviewData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionsAvailable(FolioOverviewData folioOverviewData) {
        super(null);
        Intrinsics.checkNotNullParameter(folioOverviewData, "folioOverviewData");
        this.folioOverviewData = folioOverviewData;
    }

    public final FolioOverviewData getFolioOverviewData() {
        return this.folioOverviewData;
    }

    public final void setFolioOverviewData(FolioOverviewData folioOverviewData) {
        Intrinsics.checkNotNullParameter(folioOverviewData, "<set-?>");
        this.folioOverviewData = folioOverviewData;
    }
}
