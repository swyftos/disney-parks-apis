package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J4\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V2PriorityExperiencesSelectionRequest;", "", RecommenderServiceConstants.PARK_ID, "", "selections", "", "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", RecommenderServiceConstants.ONBOARD_PARTY, "Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "<init>", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;)V", "getParkId", "()Ljava/lang/String;", "getSelections", "()[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "getOnboardParty", "()Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;)Lcom/disney/wdpro/recommender/services/model/V2PriorityExperiencesSelectionRequest;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V2PriorityExperiencesSelectionRequest {

    @Nullable
    private final OnboardPartyRequest onboardParty;

    @NotNull
    private final String parkId;

    @NotNull
    private final SelectedPreferenceOption[] selections;

    public V2PriorityExperiencesSelectionRequest(@NotNull String str, @NotNull SelectedPreferenceOption[] selectedPreferenceOptionArr, @Nullable OnboardPartyRequest onboardPartyRequest) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(selectedPreferenceOptionArr, "selections");
        this.parkId = str;
        this.selections = selectedPreferenceOptionArr;
        this.onboardParty = onboardPartyRequest;
    }

    public static /* synthetic */ V2PriorityExperiencesSelectionRequest copy$default(V2PriorityExperiencesSelectionRequest v2PriorityExperiencesSelectionRequest, String str, SelectedPreferenceOption[] selectedPreferenceOptionArr, OnboardPartyRequest onboardPartyRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v2PriorityExperiencesSelectionRequest.parkId;
        }
        if ((i & 2) != 0) {
            selectedPreferenceOptionArr = v2PriorityExperiencesSelectionRequest.selections;
        }
        if ((i & 4) != 0) {
            onboardPartyRequest = v2PriorityExperiencesSelectionRequest.onboardParty;
        }
        return v2PriorityExperiencesSelectionRequest.copy(str, selectedPreferenceOptionArr, onboardPartyRequest);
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

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OnboardPartyRequest getOnboardParty() {
        return this.onboardParty;
    }

    @NotNull
    public final V2PriorityExperiencesSelectionRequest copy(@NotNull String parkId, @NotNull SelectedPreferenceOption[] selections, @Nullable OnboardPartyRequest onboardParty) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(selections, "selections");
        return new V2PriorityExperiencesSelectionRequest(parkId, selections, onboardParty);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V2PriorityExperiencesSelectionRequest)) {
            return false;
        }
        V2PriorityExperiencesSelectionRequest v2PriorityExperiencesSelectionRequest = (V2PriorityExperiencesSelectionRequest) other;
        return Intrinsics.areEqual(this.parkId, v2PriorityExperiencesSelectionRequest.parkId) && Intrinsics.areEqual(this.selections, v2PriorityExperiencesSelectionRequest.selections) && Intrinsics.areEqual(this.onboardParty, v2PriorityExperiencesSelectionRequest.onboardParty);
    }

    @Nullable
    public final OnboardPartyRequest getOnboardParty() {
        return this.onboardParty;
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
        int iHashCode = ((this.parkId.hashCode() * 31) + Arrays.hashCode(this.selections)) * 31;
        OnboardPartyRequest onboardPartyRequest = this.onboardParty;
        return iHashCode + (onboardPartyRequest == null ? 0 : onboardPartyRequest.hashCode());
    }

    @NotNull
    public String toString() {
        return "V2PriorityExperiencesSelectionRequest(parkId=" + this.parkId + ", selections=" + Arrays.toString(this.selections) + ", onboardParty=" + this.onboardParty + ")";
    }

    public /* synthetic */ V2PriorityExperiencesSelectionRequest(String str, SelectedPreferenceOption[] selectedPreferenceOptionArr, OnboardPartyRequest onboardPartyRequest, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, selectedPreferenceOptionArr, (i & 4) != 0 ? null : onboardPartyRequest);
    }
}
