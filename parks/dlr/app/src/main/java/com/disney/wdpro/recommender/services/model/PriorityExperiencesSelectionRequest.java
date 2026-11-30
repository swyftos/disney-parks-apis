package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ(\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PriorityExperiencesSelectionRequest;", "", RecommenderServiceConstants.PARK_ID, "", "selections", "", "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "<init>", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;)V", "getParkId", "()Ljava/lang/String;", "getSelections", "()[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "component1", "component2", "copy", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;)Lcom/disney/wdpro/recommender/services/model/PriorityExperiencesSelectionRequest;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PriorityExperiencesSelectionRequest {

    @NotNull
    private final String parkId;

    @NotNull
    private final SelectedPreferenceOption[] selections;

    public PriorityExperiencesSelectionRequest(@NotNull String str, @NotNull SelectedPreferenceOption[] selectedPreferenceOptionArr) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(selectedPreferenceOptionArr, "selections");
        this.parkId = str;
        this.selections = selectedPreferenceOptionArr;
    }

    public static /* synthetic */ PriorityExperiencesSelectionRequest copy$default(PriorityExperiencesSelectionRequest priorityExperiencesSelectionRequest, String str, SelectedPreferenceOption[] selectedPreferenceOptionArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = priorityExperiencesSelectionRequest.parkId;
        }
        if ((i & 2) != 0) {
            selectedPreferenceOptionArr = priorityExperiencesSelectionRequest.selections;
        }
        return priorityExperiencesSelectionRequest.copy(str, selectedPreferenceOptionArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SelectedPreferenceOption[] getSelections() {
        return this.selections;
    }

    @NotNull
    public final PriorityExperiencesSelectionRequest copy(@NotNull String parkId, @NotNull SelectedPreferenceOption[] selections) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(selections, "selections");
        return new PriorityExperiencesSelectionRequest(parkId, selections);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityExperiencesSelectionRequest)) {
            return false;
        }
        PriorityExperiencesSelectionRequest priorityExperiencesSelectionRequest = (PriorityExperiencesSelectionRequest) other;
        return Intrinsics.areEqual(this.parkId, priorityExperiencesSelectionRequest.parkId) && Intrinsics.areEqual(this.selections, priorityExperiencesSelectionRequest.selections);
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final SelectedPreferenceOption[] getSelections() {
        return this.selections;
    }

    public int hashCode() {
        return (this.parkId.hashCode() * 31) + Arrays.hashCode(this.selections);
    }

    @NotNull
    public String toString() {
        return "PriorityExperiencesSelectionRequest(parkId=" + this.parkId + ", selections=" + Arrays.toString(this.selections) + ")";
    }
}
