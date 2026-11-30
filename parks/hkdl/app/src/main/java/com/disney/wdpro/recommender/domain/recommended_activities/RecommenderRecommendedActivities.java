package com.disney.wdpro.recommender.domain.recommended_activities;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.recommended_activities.d, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0010J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/d;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "type", "Ljava/lang/String;", "c", "onboardingActivityType", "a", "Lcom/disney/wdpro/recommender/domain/recommended_activities/d$a;", "recommendedActivityActions", "Lcom/disney/wdpro/recommender/domain/recommended_activities/d$a;", "b", "()Lcom/disney/wdpro/recommender/domain/recommended_activities/d$a;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderRecommendedActivities {
    private final String onboardingActivityType;
    private final String type;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.recommended_activities.d$a */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/d$a;", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class a {
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getOnboardingActivityType() {
        return this.onboardingActivityType;
    }

    public final a b() {
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderRecommendedActivities)) {
            return false;
        }
        RecommenderRecommendedActivities recommenderRecommendedActivities = (RecommenderRecommendedActivities) other;
        return Intrinsics.areEqual(this.type, recommenderRecommendedActivities.type) && Intrinsics.areEqual(this.onboardingActivityType, recommenderRecommendedActivities.onboardingActivityType) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.onboardingActivityType;
        return (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
    }

    public String toString() {
        return "RecommenderRecommendedActivities(type=" + this.type + ", onboardingActivityType=" + this.onboardingActivityType + ", recommendedActivityActions=" + ((Object) null) + ")";
    }
}
