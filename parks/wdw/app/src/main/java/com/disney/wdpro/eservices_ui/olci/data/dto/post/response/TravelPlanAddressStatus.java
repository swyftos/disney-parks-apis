package com.disney.wdpro.eservices_ui.olci.data.dto.post.response;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/TravelPlanAddressStatus;", "", "travelPlanSegmentId", "", SelfEncodeViewModel.ENCODE_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTravelPlanSegmentId", "()Ljava/lang/String;", "getStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TravelPlanAddressStatus {
    public static final int $stable = 0;

    @Nullable
    private final String status;

    @Nullable
    private final String travelPlanSegmentId;

    public TravelPlanAddressStatus(@Nullable String str, @Nullable String str2) {
        this.travelPlanSegmentId = str;
        this.status = str2;
    }

    public static /* synthetic */ TravelPlanAddressStatus copy$default(TravelPlanAddressStatus travelPlanAddressStatus, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = travelPlanAddressStatus.travelPlanSegmentId;
        }
        if ((i & 2) != 0) {
            str2 = travelPlanAddressStatus.status;
        }
        return travelPlanAddressStatus.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTravelPlanSegmentId() {
        return this.travelPlanSegmentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final TravelPlanAddressStatus copy(@Nullable String travelPlanSegmentId, @Nullable String status) {
        return new TravelPlanAddressStatus(travelPlanSegmentId, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelPlanAddressStatus)) {
            return false;
        }
        TravelPlanAddressStatus travelPlanAddressStatus = (TravelPlanAddressStatus) other;
        return Intrinsics.areEqual(this.travelPlanSegmentId, travelPlanAddressStatus.travelPlanSegmentId) && Intrinsics.areEqual(this.status, travelPlanAddressStatus.status);
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getTravelPlanSegmentId() {
        return this.travelPlanSegmentId;
    }

    public int hashCode() {
        String str = this.travelPlanSegmentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravelPlanAddressStatus(travelPlanSegmentId=" + this.travelPlanSegmentId + ", status=" + this.status + ")";
    }
}
