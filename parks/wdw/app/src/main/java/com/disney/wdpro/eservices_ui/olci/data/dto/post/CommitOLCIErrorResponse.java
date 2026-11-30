package com.disney.wdpro.eservices_ui.olci.data.dto.post;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInTravelPlanError;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/CommitOLCIErrorResponse;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInTravelPlanError;", "settlementMethodStatus", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SettlementMethodStatus;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SettlementMethodStatus;)V", "getSettlementMethodStatus", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SettlementMethodStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CommitOLCIErrorResponse extends RoomCheckInTravelPlanError {
    public static final int $stable = 8;

    @SerializedName("settlementMethodstatus")
    @Nullable
    private final SettlementMethodStatus settlementMethodStatus;

    public CommitOLCIErrorResponse(@Nullable SettlementMethodStatus settlementMethodStatus) {
        super(null, null, null, 7, null);
        this.settlementMethodStatus = settlementMethodStatus;
    }

    public static /* synthetic */ CommitOLCIErrorResponse copy$default(CommitOLCIErrorResponse commitOLCIErrorResponse, SettlementMethodStatus settlementMethodStatus, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            settlementMethodStatus = commitOLCIErrorResponse.getSettlementMethodStatus();
        }
        return commitOLCIErrorResponse.copy(settlementMethodStatus);
    }

    @Nullable
    public final SettlementMethodStatus component1() {
        return getSettlementMethodStatus();
    }

    @NotNull
    public final CommitOLCIErrorResponse copy(@Nullable SettlementMethodStatus settlementMethodStatus) {
        return new CommitOLCIErrorResponse(settlementMethodStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CommitOLCIErrorResponse) && Intrinsics.areEqual(getSettlementMethodStatus(), ((CommitOLCIErrorResponse) other).getSettlementMethodStatus());
    }

    @Nullable
    public SettlementMethodStatus getSettlementMethodStatus() {
        return this.settlementMethodStatus;
    }

    public int hashCode() {
        if (getSettlementMethodStatus() == null) {
            return 0;
        }
        return getSettlementMethodStatus().hashCode();
    }

    @Override // com.disney.wdpro.httpclient.h0
    @NotNull
    public String toString() {
        return "CommitOLCIErrorResponse(settlementMethodStatus=" + getSettlementMethodStatus() + ")";
    }
}
