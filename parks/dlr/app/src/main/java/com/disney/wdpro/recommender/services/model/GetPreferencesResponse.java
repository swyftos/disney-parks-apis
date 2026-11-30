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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015JB\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010!R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetPreferencesResponse;", "", "interests", "", "Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;", "heightConsiderations", RecommenderServiceConstants.SHOW_ACCESSIBILITY_SELECTED, "", "maximumInterestSelections", "", "<init>", "([Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getInterests", "()[Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;", "[Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;", "getHeightConsiderations", "()Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;", "getShowAccessibilitySelected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMaximumInterestSelections", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "equals", "other", "hashCode", "toString", "", "component1", "component2", "component3", "component4", "copy", "([Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/services/model/GetPreferencesResponse;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetPreferencesResponse {

    @Nullable
    private final PreferenceCategory heightConsiderations;

    @NotNull
    private final PreferenceCategory[] interests;

    @Nullable
    private final Integer maximumInterestSelections;

    @Nullable
    private final Boolean showAccessibilitySelected;

    public GetPreferencesResponse(@NotNull PreferenceCategory[] preferenceCategoryArr, @Nullable PreferenceCategory preferenceCategory, @Nullable Boolean bool, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(preferenceCategoryArr, "interests");
        this.interests = preferenceCategoryArr;
        this.heightConsiderations = preferenceCategory;
        this.showAccessibilitySelected = bool;
        this.maximumInterestSelections = num;
    }

    public static /* synthetic */ GetPreferencesResponse copy$default(GetPreferencesResponse getPreferencesResponse, PreferenceCategory[] preferenceCategoryArr, PreferenceCategory preferenceCategory, Boolean bool, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            preferenceCategoryArr = getPreferencesResponse.interests;
        }
        if ((i & 2) != 0) {
            preferenceCategory = getPreferencesResponse.heightConsiderations;
        }
        if ((i & 4) != 0) {
            bool = getPreferencesResponse.showAccessibilitySelected;
        }
        if ((i & 8) != 0) {
            num = getPreferencesResponse.maximumInterestSelections;
        }
        return getPreferencesResponse.copy(preferenceCategoryArr, preferenceCategory, bool, num);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PreferenceCategory[] getInterests() {
        return this.interests;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PreferenceCategory getHeightConsiderations() {
        return this.heightConsiderations;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMaximumInterestSelections() {
        return this.maximumInterestSelections;
    }

    @NotNull
    public final GetPreferencesResponse copy(@NotNull PreferenceCategory[] interests, @Nullable PreferenceCategory heightConsiderations, @Nullable Boolean showAccessibilitySelected, @Nullable Integer maximumInterestSelections) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        return new GetPreferencesResponse(interests, heightConsiderations, showAccessibilitySelected, maximumInterestSelections);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GetPreferencesResponse))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GetPreferencesResponse");
            GetPreferencesResponse getPreferencesResponse = (GetPreferencesResponse) other;
            if (Arrays.equals(this.interests, getPreferencesResponse.interests) && Intrinsics.areEqual(this.heightConsiderations, getPreferencesResponse.heightConsiderations) && Intrinsics.areEqual(this.showAccessibilitySelected, getPreferencesResponse.showAccessibilitySelected) && Intrinsics.areEqual(this.maximumInterestSelections, getPreferencesResponse.maximumInterestSelections)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final PreferenceCategory getHeightConsiderations() {
        return this.heightConsiderations;
    }

    @NotNull
    public final PreferenceCategory[] getInterests() {
        return this.interests;
    }

    @Nullable
    public final Integer getMaximumInterestSelections() {
        return this.maximumInterestSelections;
    }

    @Nullable
    public final Boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    public int hashCode() {
        return o.b(new Object[]{this.interests, this.heightConsiderations, this.showAccessibilitySelected, this.maximumInterestSelections});
    }

    @NotNull
    public String toString() {
        return "{interests: " + this.interests + ", heightConsiderations: " + this.heightConsiderations + ", showAccessibilitySelected: " + this.showAccessibilitySelected + ", maximumInterestSelections: " + this.maximumInterestSelections + "}";
    }

    public /* synthetic */ GetPreferencesResponse(PreferenceCategory[] preferenceCategoryArr, PreferenceCategory preferenceCategory, Boolean bool, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(preferenceCategoryArr, (i & 2) != 0 ? null : preferenceCategory, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : num);
    }
}
