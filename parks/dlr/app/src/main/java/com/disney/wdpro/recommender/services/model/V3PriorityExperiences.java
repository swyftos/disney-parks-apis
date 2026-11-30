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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJT\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\rHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiences;", "", RecommenderServiceConstants.PARK_ID, "", "priorityExperiences", "Lcom/disney/wdpro/recommender/services/model/V3Preference;", "interests", "", "Lcom/disney/wdpro/recommender/services/model/V3InterestPreference;", RecommenderServiceConstants.HEIGHT_CONSIDERATIONS_SELECTED, "", RecommenderServiceConstants.SHOW_ACCESSIBILITY_SELECTED, "maxSelectionCount", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/V3Preference;[Lcom/disney/wdpro/recommender/services/model/V3InterestPreference;ZZLjava/lang/Integer;)V", "getParkId", "()Ljava/lang/String;", "getPriorityExperiences", "()Lcom/disney/wdpro/recommender/services/model/V3Preference;", "getInterests", "()[Lcom/disney/wdpro/recommender/services/model/V3InterestPreference;", "[Lcom/disney/wdpro/recommender/services/model/V3InterestPreference;", "getHeightConsiderationsSelected", "()Z", "getShowAccessibilitySelected", "getMaxSelectionCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/V3Preference;[Lcom/disney/wdpro/recommender/services/model/V3InterestPreference;ZZLjava/lang/Integer;)Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiences;", "equals", "other", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3PriorityExperiences {
    private final boolean heightConsiderationsSelected;

    @Nullable
    private final V3InterestPreference[] interests;

    @Nullable
    private final Integer maxSelectionCount;

    @NotNull
    private final String parkId;

    @NotNull
    private final V3Preference priorityExperiences;
    private final boolean showAccessibilitySelected;

    public V3PriorityExperiences(@NotNull String str, @NotNull V3Preference v3Preference, @Nullable V3InterestPreference[] v3InterestPreferenceArr, boolean z, boolean z2, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(v3Preference, "priorityExperiences");
        this.parkId = str;
        this.priorityExperiences = v3Preference;
        this.interests = v3InterestPreferenceArr;
        this.heightConsiderationsSelected = z;
        this.showAccessibilitySelected = z2;
        this.maxSelectionCount = num;
    }

    public static /* synthetic */ V3PriorityExperiences copy$default(V3PriorityExperiences v3PriorityExperiences, String str, V3Preference v3Preference, V3InterestPreference[] v3InterestPreferenceArr, boolean z, boolean z2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3PriorityExperiences.parkId;
        }
        if ((i & 2) != 0) {
            v3Preference = v3PriorityExperiences.priorityExperiences;
        }
        if ((i & 4) != 0) {
            v3InterestPreferenceArr = v3PriorityExperiences.interests;
        }
        if ((i & 8) != 0) {
            z = v3PriorityExperiences.heightConsiderationsSelected;
        }
        if ((i & 16) != 0) {
            z2 = v3PriorityExperiences.showAccessibilitySelected;
        }
        if ((i & 32) != 0) {
            num = v3PriorityExperiences.maxSelectionCount;
        }
        boolean z3 = z2;
        Integer num2 = num;
        return v3PriorityExperiences.copy(str, v3Preference, v3InterestPreferenceArr, z, z3, num2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final V3Preference getPriorityExperiences() {
        return this.priorityExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final V3InterestPreference[] getInterests() {
        return this.interests;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    @NotNull
    public final V3PriorityExperiences copy(@NotNull String parkId, @NotNull V3Preference priorityExperiences, @Nullable V3InterestPreference[] interests, boolean heightConsiderationsSelected, boolean showAccessibilitySelected, @Nullable Integer maxSelectionCount) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(priorityExperiences, "priorityExperiences");
        return new V3PriorityExperiences(parkId, priorityExperiences, interests, heightConsiderationsSelected, showAccessibilitySelected, maxSelectionCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3PriorityExperiences)) {
            return false;
        }
        V3PriorityExperiences v3PriorityExperiences = (V3PriorityExperiences) other;
        return Intrinsics.areEqual(this.parkId, v3PriorityExperiences.parkId) && Intrinsics.areEqual(this.priorityExperiences, v3PriorityExperiences.priorityExperiences) && Intrinsics.areEqual(this.interests, v3PriorityExperiences.interests) && this.heightConsiderationsSelected == v3PriorityExperiences.heightConsiderationsSelected && this.showAccessibilitySelected == v3PriorityExperiences.showAccessibilitySelected && Intrinsics.areEqual(this.maxSelectionCount, v3PriorityExperiences.maxSelectionCount);
    }

    public final boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    @Nullable
    public final V3InterestPreference[] getInterests() {
        return this.interests;
    }

    @Nullable
    public final Integer getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final V3Preference getPriorityExperiences() {
        return this.priorityExperiences;
    }

    public final boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    public int hashCode() {
        int iHashCode = ((this.parkId.hashCode() * 31) + this.priorityExperiences.hashCode()) * 31;
        V3InterestPreference[] v3InterestPreferenceArr = this.interests;
        int iHashCode2 = (((((iHashCode + (v3InterestPreferenceArr == null ? 0 : Arrays.hashCode(v3InterestPreferenceArr))) * 31) + Boolean.hashCode(this.heightConsiderationsSelected)) * 31) + Boolean.hashCode(this.showAccessibilitySelected)) * 31;
        Integer num = this.maxSelectionCount;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V3PriorityExperiences(parkId=" + this.parkId + ", priorityExperiences=" + this.priorityExperiences + ", interests=" + Arrays.toString(this.interests) + ", heightConsiderationsSelected=" + this.heightConsiderationsSelected + ", showAccessibilitySelected=" + this.showAccessibilitySelected + ", maxSelectionCount=" + this.maxSelectionCount + ")";
    }

    public /* synthetic */ V3PriorityExperiences(String str, V3Preference v3Preference, V3InterestPreference[] v3InterestPreferenceArr, boolean z, boolean z2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, v3Preference, v3InterestPreferenceArr, z, z2, (i & 32) != 0 ? null : num);
    }
}
