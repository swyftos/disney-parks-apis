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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010)\u001a\u00020\rHÆ\u0003J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003HÆ\u0003¢\u0006\u0002\u0010!Jp\u0010+\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\rHÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/SetParkAndDateResponse;", "", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "priorityExperiences", "Lcom/disney/wdpro/recommender/services/model/Preference;", RecommenderServiceConstants.HEIGHT_CONSIDERATIONS_SELECTED, "", "heightConsiderations", RecommenderServiceConstants.SHOW_ACCESSIBILITY_SELECTED, "interests", "maximumInterestSelections", "", "timePeriods", "Lcom/disney/wdpro/recommender/services/model/TimePeriod;", "<init>", "([Lcom/disney/wdpro/recommender/services/model/Conflict;Lcom/disney/wdpro/recommender/services/model/Preference;ZLcom/disney/wdpro/recommender/services/model/Preference;Z[Lcom/disney/wdpro/recommender/services/model/Preference;I[Lcom/disney/wdpro/recommender/services/model/TimePeriod;)V", "getConflicts", "()[Lcom/disney/wdpro/recommender/services/model/Conflict;", "[Lcom/disney/wdpro/recommender/services/model/Conflict;", "getPriorityExperiences", "()Lcom/disney/wdpro/recommender/services/model/Preference;", "getHeightConsiderationsSelected", "()Z", "getHeightConsiderations", "getShowAccessibilitySelected", "getInterests", "()[Lcom/disney/wdpro/recommender/services/model/Preference;", "[Lcom/disney/wdpro/recommender/services/model/Preference;", "getMaximumInterestSelections", "()I", "getTimePeriods", "()[Lcom/disney/wdpro/recommender/services/model/TimePeriod;", "[Lcom/disney/wdpro/recommender/services/model/TimePeriod;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "([Lcom/disney/wdpro/recommender/services/model/Conflict;Lcom/disney/wdpro/recommender/services/model/Preference;ZLcom/disney/wdpro/recommender/services/model/Preference;Z[Lcom/disney/wdpro/recommender/services/model/Preference;I[Lcom/disney/wdpro/recommender/services/model/TimePeriod;)Lcom/disney/wdpro/recommender/services/model/SetParkAndDateResponse;", "equals", "other", "hashCode", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SetParkAndDateResponse {

    @NotNull
    private final Conflict[] conflicts;

    @NotNull
    private final Preference heightConsiderations;
    private final boolean heightConsiderationsSelected;

    @NotNull
    private final Preference[] interests;
    private final int maximumInterestSelections;

    @NotNull
    private final Preference priorityExperiences;
    private final boolean showAccessibilitySelected;

    @NotNull
    private final TimePeriod[] timePeriods;

    public SetParkAndDateResponse(@NotNull Conflict[] conflictArr, @NotNull Preference preference, boolean z, @NotNull Preference preference2, boolean z2, @NotNull Preference[] preferenceArr, int i, @NotNull TimePeriod[] timePeriodArr) {
        Intrinsics.checkNotNullParameter(conflictArr, "conflicts");
        Intrinsics.checkNotNullParameter(preference, "priorityExperiences");
        Intrinsics.checkNotNullParameter(preference2, "heightConsiderations");
        Intrinsics.checkNotNullParameter(preferenceArr, "interests");
        Intrinsics.checkNotNullParameter(timePeriodArr, "timePeriods");
        this.conflicts = conflictArr;
        this.priorityExperiences = preference;
        this.heightConsiderationsSelected = z;
        this.heightConsiderations = preference2;
        this.showAccessibilitySelected = z2;
        this.interests = preferenceArr;
        this.maximumInterestSelections = i;
        this.timePeriods = timePeriodArr;
    }

    public static /* synthetic */ SetParkAndDateResponse copy$default(SetParkAndDateResponse setParkAndDateResponse, Conflict[] conflictArr, Preference preference, boolean z, Preference preference2, boolean z2, Preference[] preferenceArr, int i, TimePeriod[] timePeriodArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            conflictArr = setParkAndDateResponse.conflicts;
        }
        if ((i2 & 2) != 0) {
            preference = setParkAndDateResponse.priorityExperiences;
        }
        if ((i2 & 4) != 0) {
            z = setParkAndDateResponse.heightConsiderationsSelected;
        }
        if ((i2 & 8) != 0) {
            preference2 = setParkAndDateResponse.heightConsiderations;
        }
        if ((i2 & 16) != 0) {
            z2 = setParkAndDateResponse.showAccessibilitySelected;
        }
        if ((i2 & 32) != 0) {
            preferenceArr = setParkAndDateResponse.interests;
        }
        if ((i2 & 64) != 0) {
            i = setParkAndDateResponse.maximumInterestSelections;
        }
        if ((i2 & 128) != 0) {
            timePeriodArr = setParkAndDateResponse.timePeriods;
        }
        int i3 = i;
        TimePeriod[] timePeriodArr2 = timePeriodArr;
        boolean z3 = z2;
        Preference[] preferenceArr2 = preferenceArr;
        return setParkAndDateResponse.copy(conflictArr, preference, z, preference2, z3, preferenceArr2, i3, timePeriodArr2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Preference getPriorityExperiences() {
        return this.priorityExperiences;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Preference getHeightConsiderations() {
        return this.heightConsiderations;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Preference[] getInterests() {
        return this.interests;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMaximumInterestSelections() {
        return this.maximumInterestSelections;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TimePeriod[] getTimePeriods() {
        return this.timePeriods;
    }

    @NotNull
    public final SetParkAndDateResponse copy(@NotNull Conflict[] conflicts, @NotNull Preference priorityExperiences, boolean heightConsiderationsSelected, @NotNull Preference heightConsiderations, boolean showAccessibilitySelected, @NotNull Preference[] interests, int maximumInterestSelections, @NotNull TimePeriod[] timePeriods) {
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        Intrinsics.checkNotNullParameter(priorityExperiences, "priorityExperiences");
        Intrinsics.checkNotNullParameter(heightConsiderations, "heightConsiderations");
        Intrinsics.checkNotNullParameter(interests, "interests");
        Intrinsics.checkNotNullParameter(timePeriods, "timePeriods");
        return new SetParkAndDateResponse(conflicts, priorityExperiences, heightConsiderationsSelected, heightConsiderations, showAccessibilitySelected, interests, maximumInterestSelections, timePeriods);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetParkAndDateResponse)) {
            return false;
        }
        SetParkAndDateResponse setParkAndDateResponse = (SetParkAndDateResponse) other;
        return Intrinsics.areEqual(this.conflicts, setParkAndDateResponse.conflicts) && Intrinsics.areEqual(this.priorityExperiences, setParkAndDateResponse.priorityExperiences) && this.heightConsiderationsSelected == setParkAndDateResponse.heightConsiderationsSelected && Intrinsics.areEqual(this.heightConsiderations, setParkAndDateResponse.heightConsiderations) && this.showAccessibilitySelected == setParkAndDateResponse.showAccessibilitySelected && Intrinsics.areEqual(this.interests, setParkAndDateResponse.interests) && this.maximumInterestSelections == setParkAndDateResponse.maximumInterestSelections && Intrinsics.areEqual(this.timePeriods, setParkAndDateResponse.timePeriods);
    }

    @NotNull
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @NotNull
    public final Preference getHeightConsiderations() {
        return this.heightConsiderations;
    }

    public final boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    @NotNull
    public final Preference[] getInterests() {
        return this.interests;
    }

    public final int getMaximumInterestSelections() {
        return this.maximumInterestSelections;
    }

    @NotNull
    public final Preference getPriorityExperiences() {
        return this.priorityExperiences;
    }

    public final boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    @NotNull
    public final TimePeriod[] getTimePeriods() {
        return this.timePeriods;
    }

    public int hashCode() {
        return (((((((((((((Arrays.hashCode(this.conflicts) * 31) + this.priorityExperiences.hashCode()) * 31) + Boolean.hashCode(this.heightConsiderationsSelected)) * 31) + this.heightConsiderations.hashCode()) * 31) + Boolean.hashCode(this.showAccessibilitySelected)) * 31) + Arrays.hashCode(this.interests)) * 31) + Integer.hashCode(this.maximumInterestSelections)) * 31) + Arrays.hashCode(this.timePeriods);
    }

    @NotNull
    public String toString() {
        return "SetParkAndDateResponse(conflicts=" + Arrays.toString(this.conflicts) + ", priorityExperiences=" + this.priorityExperiences + ", heightConsiderationsSelected=" + this.heightConsiderationsSelected + ", heightConsiderations=" + this.heightConsiderations + ", showAccessibilitySelected=" + this.showAccessibilitySelected + ", interests=" + Arrays.toString(this.interests) + ", maximumInterestSelections=" + this.maximumInterestSelections + ", timePeriods=" + Arrays.toString(this.timePeriods) + ")";
    }
}
