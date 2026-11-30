package com.disney.wdpro.recommender.domain.recommended_activities;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRecommendedActivities;", "", RecommenderThemerConstants.TYPE, "", "onboardingActivityType", "recommendedActivityActions", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRecommendedActivities$RecommendedActivityActions;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRecommendedActivities$RecommendedActivityActions;)V", "getType", "()Ljava/lang/String;", "getOnboardingActivityType", "getRecommendedActivityActions", "()Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRecommendedActivities$RecommendedActivityActions;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RecommendedActivityActions", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderRecommendedActivities {
    public static final int $stable = 8;

    @Nullable
    private final String onboardingActivityType;

    @Nullable
    private final RecommendedActivityActions recommendedActivityActions;

    @NotNull
    private final String type;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRecommendedActivities$RecommendedActivityActions;", "", "activities", "", "", "<init>", "(Ljava/util/List;)V", "getActivities", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecommendedActivityActions {
        public static final int $stable = 8;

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

    public RecommenderRecommendedActivities(@NotNull String str, @Nullable String str2, @Nullable RecommendedActivityActions recommendedActivityActions) {
        Intrinsics.checkNotNullParameter(str, RecommenderThemerConstants.TYPE);
        this.type = str;
        this.onboardingActivityType = str2;
        this.recommendedActivityActions = recommendedActivityActions;
    }

    public static /* synthetic */ RecommenderRecommendedActivities copy$default(RecommenderRecommendedActivities recommenderRecommendedActivities, String str, String str2, RecommendedActivityActions recommendedActivityActions, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderRecommendedActivities.type;
        }
        if ((i & 2) != 0) {
            str2 = recommenderRecommendedActivities.onboardingActivityType;
        }
        if ((i & 4) != 0) {
            recommendedActivityActions = recommenderRecommendedActivities.recommendedActivityActions;
        }
        return recommenderRecommendedActivities.copy(str, str2, recommendedActivityActions);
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
    public final RecommenderRecommendedActivities copy(@NotNull String type, @Nullable String onboardingActivityType, @Nullable RecommendedActivityActions recommendedActivityActions) {
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        return new RecommenderRecommendedActivities(type, onboardingActivityType, recommendedActivityActions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderRecommendedActivities)) {
            return false;
        }
        RecommenderRecommendedActivities recommenderRecommendedActivities = (RecommenderRecommendedActivities) other;
        return Intrinsics.areEqual(this.type, recommenderRecommendedActivities.type) && Intrinsics.areEqual(this.onboardingActivityType, recommenderRecommendedActivities.onboardingActivityType) && Intrinsics.areEqual(this.recommendedActivityActions, recommenderRecommendedActivities.recommendedActivityActions);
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
        return "RecommenderRecommendedActivities(type=" + this.type + ", onboardingActivityType=" + this.onboardingActivityType + ", recommendedActivityActions=" + this.recommendedActivityActions + ")";
    }
}
