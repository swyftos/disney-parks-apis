package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001a\u001a\u00020\nH\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JB\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010!R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetPriorityExperiencesResponse;", "", RecommenderServiceConstants.PARK_ID, "", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "priorityExperiences", "Lcom/disney/wdpro/recommender/services/model/Preference;", "maxSelectionCount", "", "<init>", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/Conflict;Lcom/disney/wdpro/recommender/services/model/Preference;Ljava/lang/Integer;)V", "getParkId", "()Ljava/lang/String;", "getConflicts", "()[Lcom/disney/wdpro/recommender/services/model/Conflict;", "[Lcom/disney/wdpro/recommender/services/model/Conflict;", "getPriorityExperiences", "()Lcom/disney/wdpro/recommender/services/model/Preference;", "getMaxSelectionCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "equals", "", "other", "hashCode", "toString", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/Conflict;Lcom/disney/wdpro/recommender/services/model/Preference;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/services/model/GetPriorityExperiencesResponse;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetPriorityExperiencesResponse {

    @NotNull
    private final Conflict[] conflicts;

    @Nullable
    private final Integer maxSelectionCount;

    @Nullable
    private final String parkId;

    @Nullable
    private final Preference priorityExperiences;

    public GetPriorityExperiencesResponse() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ GetPriorityExperiencesResponse copy$default(GetPriorityExperiencesResponse getPriorityExperiencesResponse, String str, Conflict[] conflictArr, Preference preference, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getPriorityExperiencesResponse.parkId;
        }
        if ((i & 2) != 0) {
            conflictArr = getPriorityExperiencesResponse.conflicts;
        }
        if ((i & 4) != 0) {
            preference = getPriorityExperiencesResponse.priorityExperiences;
        }
        if ((i & 8) != 0) {
            num = getPriorityExperiencesResponse.maxSelectionCount;
        }
        return getPriorityExperiencesResponse.copy(str, conflictArr, preference, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Preference getPriorityExperiences() {
        return this.priorityExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    @NotNull
    public final GetPriorityExperiencesResponse copy(@Nullable String parkId, @NotNull Conflict[] conflicts, @Nullable Preference priorityExperiences, @Nullable Integer maxSelectionCount) {
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        return new GetPriorityExperiencesResponse(parkId, conflicts, priorityExperiences, maxSelectionCount);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GetPriorityExperiencesResponse))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GetPriorityExperiencesResponse");
            GetPriorityExperiencesResponse getPriorityExperiencesResponse = (GetPriorityExperiencesResponse) other;
            if (Intrinsics.areEqual(this.parkId, getPriorityExperiencesResponse.parkId) && Arrays.equals(this.conflicts, getPriorityExperiencesResponse.conflicts) && Intrinsics.areEqual(this.priorityExperiences, getPriorityExperiencesResponse.priorityExperiences) && Intrinsics.areEqual(this.maxSelectionCount, getPriorityExperiencesResponse.maxSelectionCount)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    public final Integer getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final Preference getPriorityExperiences() {
        return this.priorityExperiences;
    }

    public int hashCode() {
        return o.b(new Object[]{this.parkId, this.conflicts, this.priorityExperiences, this.maxSelectionCount});
    }

    @NotNull
    public String toString() {
        return "{parkId: " + this.parkId + ", conflicts: " + this.conflicts + ", priorityExperiences: " + this.priorityExperiences + ", maxSelectionCount: " + this.maxSelectionCount + "}";
    }

    public GetPriorityExperiencesResponse(@Nullable String str, @NotNull Conflict[] conflictArr, @Nullable Preference preference, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(conflictArr, "conflicts");
        this.parkId = str;
        this.conflicts = conflictArr;
        this.priorityExperiences = preference;
        this.maxSelectionCount = num;
    }

    public /* synthetic */ GetPriorityExperiencesResponse(String str, Conflict[] conflictArr, Preference preference, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? new Conflict[0] : conflictArr, (i & 4) != 0 ? null : preference, (i & 8) != 0 ? null : num);
    }
}
