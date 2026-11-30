package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J,\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3ValidatePartyResponse;", "", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "parkPriorityExperiences", "Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiences;", "<init>", "([Lcom/disney/wdpro/recommender/services/model/Conflict;Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiences;)V", "getConflicts", "()[Lcom/disney/wdpro/recommender/services/model/Conflict;", "[Lcom/disney/wdpro/recommender/services/model/Conflict;", "getParkPriorityExperiences", "()Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiences;", "component1", "component2", "copy", "([Lcom/disney/wdpro/recommender/services/model/Conflict;Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiences;)Lcom/disney/wdpro/recommender/services/model/V3ValidatePartyResponse;", "equals", "", "other", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3ValidatePartyResponse {

    @Nullable
    private final Conflict[] conflicts;

    @Nullable
    private final V3PriorityExperiences parkPriorityExperiences;

    /* JADX WARN: Multi-variable type inference failed */
    public V3ValidatePartyResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ V3ValidatePartyResponse copy$default(V3ValidatePartyResponse v3ValidatePartyResponse, Conflict[] conflictArr, V3PriorityExperiences v3PriorityExperiences, int i, Object obj) {
        if ((i & 1) != 0) {
            conflictArr = v3ValidatePartyResponse.conflicts;
        }
        if ((i & 2) != 0) {
            v3PriorityExperiences = v3ValidatePartyResponse.parkPriorityExperiences;
        }
        return v3ValidatePartyResponse.copy(conflictArr, v3PriorityExperiences);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final V3PriorityExperiences getParkPriorityExperiences() {
        return this.parkPriorityExperiences;
    }

    @NotNull
    public final V3ValidatePartyResponse copy(@Nullable Conflict[] conflicts, @Nullable V3PriorityExperiences parkPriorityExperiences) {
        return new V3ValidatePartyResponse(conflicts, parkPriorityExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3ValidatePartyResponse)) {
            return false;
        }
        V3ValidatePartyResponse v3ValidatePartyResponse = (V3ValidatePartyResponse) other;
        return Intrinsics.areEqual(this.conflicts, v3ValidatePartyResponse.conflicts) && Intrinsics.areEqual(this.parkPriorityExperiences, v3ValidatePartyResponse.parkPriorityExperiences);
    }

    @Nullable
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    public final V3PriorityExperiences getParkPriorityExperiences() {
        return this.parkPriorityExperiences;
    }

    public int hashCode() {
        Conflict[] conflictArr = this.conflicts;
        int iHashCode = (conflictArr == null ? 0 : Arrays.hashCode(conflictArr)) * 31;
        V3PriorityExperiences v3PriorityExperiences = this.parkPriorityExperiences;
        return iHashCode + (v3PriorityExperiences != null ? v3PriorityExperiences.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V3ValidatePartyResponse(conflicts=" + Arrays.toString(this.conflicts) + ", parkPriorityExperiences=" + this.parkPriorityExperiences + ")";
    }

    public V3ValidatePartyResponse(@Nullable Conflict[] conflictArr, @Nullable V3PriorityExperiences v3PriorityExperiences) {
        this.conflicts = conflictArr;
        this.parkPriorityExperiences = v3PriorityExperiences;
    }

    public /* synthetic */ V3ValidatePartyResponse(Conflict[] conflictArr, V3PriorityExperiences v3PriorityExperiences, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : conflictArr, (i & 2) != 0 ? null : v3PriorityExperiences);
    }
}
