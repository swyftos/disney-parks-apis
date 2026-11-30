package com.disney.wdpro.opp.dine.mvvm.wasabi.data.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/MutateOrderStatusRequest;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "targetStatus", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/MutateOrderTargetStatus;", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/MutateOrderTargetStatus;)V", "getTargetStatus", "()Ljava/lang/String;", "getReason", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MutateOrderStatusRequest implements OppSerializable {
    public static final int $stable = 0;

    @SerializedName("reason")
    @Nullable
    private final String reason;

    @SerializedName("targetStatus")
    @NotNull
    private final String targetStatus;

    public MutateOrderStatusRequest(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "targetStatus");
        this.targetStatus = str;
        this.reason = str2;
    }

    public static /* synthetic */ MutateOrderStatusRequest copy$default(MutateOrderStatusRequest mutateOrderStatusRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mutateOrderStatusRequest.targetStatus;
        }
        if ((i & 2) != 0) {
            str2 = mutateOrderStatusRequest.reason;
        }
        return mutateOrderStatusRequest.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTargetStatus() {
        return this.targetStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final MutateOrderStatusRequest copy(@NotNull String targetStatus, @Nullable String reason) {
        Intrinsics.checkNotNullParameter(targetStatus, "targetStatus");
        return new MutateOrderStatusRequest(targetStatus, reason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MutateOrderStatusRequest)) {
            return false;
        }
        MutateOrderStatusRequest mutateOrderStatusRequest = (MutateOrderStatusRequest) other;
        return Intrinsics.areEqual(this.targetStatus, mutateOrderStatusRequest.targetStatus) && Intrinsics.areEqual(this.reason, mutateOrderStatusRequest.reason);
    }

    @Nullable
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final String getTargetStatus() {
        return this.targetStatus;
    }

    public int hashCode() {
        int iHashCode = this.targetStatus.hashCode() * 31;
        String str = this.reason;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "MutateOrderStatusRequest(targetStatus=" + this.targetStatus + ", reason=" + this.reason + ")";
    }

    public /* synthetic */ MutateOrderStatusRequest(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MutateOrderStatusRequest(@NotNull MutateOrderTargetStatus mutateOrderTargetStatus) {
        this(mutateOrderTargetStatus.getApiValue(), null);
        Intrinsics.checkNotNullParameter(mutateOrderTargetStatus, "targetStatus");
    }
}
