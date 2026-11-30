package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryRecommendedActivityResponse;", "", "type", "", "onboardingActivityType", "recommendedActivityActions", "Lcom/disney/wdpro/recommender/services/model/ItineraryRecommendedActivityResponse$RecommendedActivityActions;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryRecommendedActivityResponse$RecommendedActivityActions;)V", "getType", "()Ljava/lang/String;", "getOnboardingActivityType", "getRecommendedActivityActions", "()Lcom/disney/wdpro/recommender/services/model/ItineraryRecommendedActivityResponse$RecommendedActivityActions;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RecommendedActivityActions", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ItineraryRecommendedActivityResponse {

    @Nullable
    private final String onboardingActivityType;

    @Nullable
    private final RecommendedActivityActions recommendedActivityActions;

    @NotNull
    private final String type;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryRecommendedActivityResponse$RecommendedActivityActions;", "", "activities", "", "", "<init>", "(Ljava/util/List;)V", "getActivities", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class RecommendedActivityActions {

        @Nullable
        private final List<String> activities;

        public RecommendedActivityActions(@Nullable List<String> list) {
            this.activities = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RecommendedActivityActions copy$default(RecommendedActivityActions recommendedActivityActions, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = recommendedActivityActions.activities;
            }
            return recommendedActivityActions.copy(list);
        }

        @Nullable
        public final List<String> component1() {
            return this.activities;
        }

        @NotNull
        public final RecommendedActivityActions copy(@Nullable List<String> activities) {
            return new RecommendedActivityActions(activities);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecommendedActivityActions) && Intrinsics.areEqual(this.activities, ((RecommendedActivityActions) other).activities);
        }

        @Nullable
        public final List<String> getActivities() {
            return this.activities;
        }

        public int hashCode() {
            List<String> list = this.activities;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommendedActivityActions(activities=" + this.activities + ")";
        }
    }

    public ItineraryRecommendedActivityResponse(@NotNull String str, @Nullable String str2, @Nullable RecommendedActivityActions recommendedActivityActions) {
        Intrinsics.checkNotNullParameter(str, "type");
        this.type = str;
        this.onboardingActivityType = str2;
        this.recommendedActivityActions = recommendedActivityActions;
    }

    public static /* synthetic */ ItineraryRecommendedActivityResponse copy$default(ItineraryRecommendedActivityResponse itineraryRecommendedActivityResponse, String str, String str2, RecommendedActivityActions recommendedActivityActions, int i, Object obj) {
        if ((i & 1) != 0) {
            str = itineraryRecommendedActivityResponse.type;
        }
        if ((i & 2) != 0) {
            str2 = itineraryRecommendedActivityResponse.onboardingActivityType;
        }
        if ((i & 4) != 0) {
            recommendedActivityActions = itineraryRecommendedActivityResponse.recommendedActivityActions;
        }
        return itineraryRecommendedActivityResponse.copy(str, str2, recommendedActivityActions);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOnboardingActivityType() {
        return this.onboardingActivityType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RecommendedActivityActions getRecommendedActivityActions() {
        return this.recommendedActivityActions;
    }

    @NotNull
    public final ItineraryRecommendedActivityResponse copy(@NotNull String type, @Nullable String onboardingActivityType, @Nullable RecommendedActivityActions recommendedActivityActions) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ItineraryRecommendedActivityResponse(type, onboardingActivityType, recommendedActivityActions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryRecommendedActivityResponse)) {
            return false;
        }
        ItineraryRecommendedActivityResponse itineraryRecommendedActivityResponse = (ItineraryRecommendedActivityResponse) other;
        return Intrinsics.areEqual(this.type, itineraryRecommendedActivityResponse.type) && Intrinsics.areEqual(this.onboardingActivityType, itineraryRecommendedActivityResponse.onboardingActivityType) && Intrinsics.areEqual(this.recommendedActivityActions, itineraryRecommendedActivityResponse.recommendedActivityActions);
    }

    @Nullable
    public final String getOnboardingActivityType() {
        return this.onboardingActivityType;
    }

    @Nullable
    public final RecommendedActivityActions getRecommendedActivityActions() {
        return this.recommendedActivityActions;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.onboardingActivityType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        RecommendedActivityActions recommendedActivityActions = this.recommendedActivityActions;
        return iHashCode2 + (recommendedActivityActions != null ? recommendedActivityActions.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItineraryRecommendedActivityResponse(type=" + this.type + ", onboardingActivityType=" + this.onboardingActivityType + ", recommendedActivityActions=" + this.recommendedActivityActions + ")";
    }
}
