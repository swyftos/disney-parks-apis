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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0016\u0010#\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jj\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001b\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiencesSelectionRequest;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.DATE, RecommenderServiceConstants.MUST_DO_SELECTIONS, "", "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", RecommenderServiceConstants.INTEREST_SELECTIONS, "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", RecommenderServiceConstants.HEIGHT_CONSIDERATIONS_SELECTED, "", RecommenderServiceConstants.SHOW_ACCESSIBILITY_SELECTED, RecommenderServiceConstants.ONBOARD_PARTY, "Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "<init>", "(Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;[Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;)V", "getParkId", "()Ljava/lang/String;", "getDate", "getMustDoSelections", "()[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "getInterestSelections", "()[Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "[Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "getHeightConsiderationsSelected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShowAccessibilitySelected", "getOnboardParty", "()Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;[Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;)Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiencesSelectionRequest;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3PriorityExperiencesSelectionRequest {

    @NotNull
    private final String date;

    @Nullable
    private final Boolean heightConsiderationsSelected;

    @Nullable
    private final SelectedInterestOption[] interestSelections;

    @Nullable
    private final SelectedPreferenceOption[] mustDoSelections;

    @Nullable
    private final OnboardPartyRequest onboardParty;

    @NotNull
    private final String parkId;

    @Nullable
    private final Boolean showAccessibilitySelected;

    public V3PriorityExperiencesSelectionRequest(@NotNull String str, @NotNull String str2, @Nullable SelectedPreferenceOption[] selectedPreferenceOptionArr, @Nullable SelectedInterestOption[] selectedInterestOptionArr, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable OnboardPartyRequest onboardPartyRequest) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.DATE);
        this.parkId = str;
        this.date = str2;
        this.mustDoSelections = selectedPreferenceOptionArr;
        this.interestSelections = selectedInterestOptionArr;
        this.heightConsiderationsSelected = bool;
        this.showAccessibilitySelected = bool2;
        this.onboardParty = onboardPartyRequest;
    }

    public static /* synthetic */ V3PriorityExperiencesSelectionRequest copy$default(V3PriorityExperiencesSelectionRequest v3PriorityExperiencesSelectionRequest, String str, String str2, SelectedPreferenceOption[] selectedPreferenceOptionArr, SelectedInterestOption[] selectedInterestOptionArr, Boolean bool, Boolean bool2, OnboardPartyRequest onboardPartyRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3PriorityExperiencesSelectionRequest.parkId;
        }
        if ((i & 2) != 0) {
            str2 = v3PriorityExperiencesSelectionRequest.date;
        }
        if ((i & 4) != 0) {
            selectedPreferenceOptionArr = v3PriorityExperiencesSelectionRequest.mustDoSelections;
        }
        if ((i & 8) != 0) {
            selectedInterestOptionArr = v3PriorityExperiencesSelectionRequest.interestSelections;
        }
        if ((i & 16) != 0) {
            bool = v3PriorityExperiencesSelectionRequest.heightConsiderationsSelected;
        }
        if ((i & 32) != 0) {
            bool2 = v3PriorityExperiencesSelectionRequest.showAccessibilitySelected;
        }
        if ((i & 64) != 0) {
            onboardPartyRequest = v3PriorityExperiencesSelectionRequest.onboardParty;
        }
        Boolean bool3 = bool2;
        OnboardPartyRequest onboardPartyRequest2 = onboardPartyRequest;
        Boolean bool4 = bool;
        SelectedPreferenceOption[] selectedPreferenceOptionArr2 = selectedPreferenceOptionArr;
        return v3PriorityExperiencesSelectionRequest.copy(str, str2, selectedPreferenceOptionArr2, selectedInterestOptionArr, bool4, bool3, onboardPartyRequest2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SelectedPreferenceOption[] getMustDoSelections() {
        return this.mustDoSelections;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SelectedInterestOption[] getInterestSelections() {
        return this.interestSelections;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OnboardPartyRequest getOnboardParty() {
        return this.onboardParty;
    }

    @NotNull
    public final V3PriorityExperiencesSelectionRequest copy(@NotNull String parkId, @NotNull String date, @Nullable SelectedPreferenceOption[] mustDoSelections, @Nullable SelectedInterestOption[] interestSelections, @Nullable Boolean heightConsiderationsSelected, @Nullable Boolean showAccessibilitySelected, @Nullable OnboardPartyRequest onboardParty) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        return new V3PriorityExperiencesSelectionRequest(parkId, date, mustDoSelections, interestSelections, heightConsiderationsSelected, showAccessibilitySelected, onboardParty);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3PriorityExperiencesSelectionRequest)) {
            return false;
        }
        V3PriorityExperiencesSelectionRequest v3PriorityExperiencesSelectionRequest = (V3PriorityExperiencesSelectionRequest) other;
        return Intrinsics.areEqual(this.parkId, v3PriorityExperiencesSelectionRequest.parkId) && Intrinsics.areEqual(this.date, v3PriorityExperiencesSelectionRequest.date) && Intrinsics.areEqual(this.mustDoSelections, v3PriorityExperiencesSelectionRequest.mustDoSelections) && Intrinsics.areEqual(this.interestSelections, v3PriorityExperiencesSelectionRequest.interestSelections) && Intrinsics.areEqual(this.heightConsiderationsSelected, v3PriorityExperiencesSelectionRequest.heightConsiderationsSelected) && Intrinsics.areEqual(this.showAccessibilitySelected, v3PriorityExperiencesSelectionRequest.showAccessibilitySelected) && Intrinsics.areEqual(this.onboardParty, v3PriorityExperiencesSelectionRequest.onboardParty);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @Nullable
    public final Boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    @Nullable
    public final SelectedInterestOption[] getInterestSelections() {
        return this.interestSelections;
    }

    @Nullable
    public final SelectedPreferenceOption[] getMustDoSelections() {
        return this.mustDoSelections;
    }

    @Nullable
    public final OnboardPartyRequest getOnboardParty() {
        return this.onboardParty;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final Boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    public int hashCode() {
        int iHashCode = ((this.parkId.hashCode() * 31) + this.date.hashCode()) * 31;
        SelectedPreferenceOption[] selectedPreferenceOptionArr = this.mustDoSelections;
        int iHashCode2 = (iHashCode + (selectedPreferenceOptionArr == null ? 0 : Arrays.hashCode(selectedPreferenceOptionArr))) * 31;
        SelectedInterestOption[] selectedInterestOptionArr = this.interestSelections;
        int iHashCode3 = (iHashCode2 + (selectedInterestOptionArr == null ? 0 : Arrays.hashCode(selectedInterestOptionArr))) * 31;
        Boolean bool = this.heightConsiderationsSelected;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.showAccessibilitySelected;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        OnboardPartyRequest onboardPartyRequest = this.onboardParty;
        return iHashCode5 + (onboardPartyRequest != null ? onboardPartyRequest.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V3PriorityExperiencesSelectionRequest(parkId=" + this.parkId + ", date=" + this.date + ", mustDoSelections=" + Arrays.toString(this.mustDoSelections) + ", interestSelections=" + Arrays.toString(this.interestSelections) + ", heightConsiderationsSelected=" + this.heightConsiderationsSelected + ", showAccessibilitySelected=" + this.showAccessibilitySelected + ", onboardParty=" + this.onboardParty + ")";
    }

    public /* synthetic */ V3PriorityExperiencesSelectionRequest(String str, String str2, SelectedPreferenceOption[] selectedPreferenceOptionArr, SelectedInterestOption[] selectedInterestOptionArr, Boolean bool, Boolean bool2, OnboardPartyRequest onboardPartyRequest, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : selectedPreferenceOptionArr, (i & 8) != 0 ? null : selectedInterestOptionArr, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : onboardPartyRequest);
    }
}
