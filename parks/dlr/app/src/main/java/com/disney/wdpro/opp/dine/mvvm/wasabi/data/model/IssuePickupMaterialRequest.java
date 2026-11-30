package com.disney.wdpro.opp.dine.mvvm.wasabi.data.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/IssuePickupMaterialRequest;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "locationId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getLocationId", "()Ljava/lang/String;", "component1", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IssuePickupMaterialRequest implements OppSerializable {
    public static final int $stable = 0;

    @SerializedName("locationId")
    @NotNull
    private final String locationId;

    public IssuePickupMaterialRequest(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "locationId");
        this.locationId = str;
    }

    public static /* synthetic */ IssuePickupMaterialRequest copy$default(IssuePickupMaterialRequest issuePickupMaterialRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = issuePickupMaterialRequest.locationId;
        }
        return issuePickupMaterialRequest.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    public final IssuePickupMaterialRequest copy(@NotNull String locationId) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        return new IssuePickupMaterialRequest(locationId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IssuePickupMaterialRequest) && Intrinsics.areEqual(this.locationId, ((IssuePickupMaterialRequest) other).locationId);
    }

    @NotNull
    public final String getLocationId() {
        return this.locationId;
    }

    public int hashCode() {
        return this.locationId.hashCode();
    }

    @NotNull
    public String toString() {
        return "IssuePickupMaterialRequest(locationId=" + this.locationId + ")";
    }
}
