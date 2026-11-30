package com.disney.wdpro.recommender.cms.recommended_activities;

import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommendedActivitiesData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentMapper$InputRecommendedActivities;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "<init>", "()V", "map", "input", "InputRecommendedActivities", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderRAContentMapper implements ModelMapper<InputRecommendedActivities, RecommenderRAActivityContent> {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentMapper$InputRecommendedActivities;", "", "recommendedActivitiesData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommendedActivitiesData$RecommendedActivityData;", "raBullets", "", "", "recommendedActivityType", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommendedActivitiesData$RecommendedActivityData;Ljava/util/Map;Ljava/lang/String;)V", "getRecommendedActivitiesData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommendedActivitiesData$RecommendedActivityData;", "getRaBullets", "()Ljava/util/Map;", "getRecommendedActivityType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InputRecommendedActivities {

        @NotNull
        private final Map<String, String> raBullets;

        @NotNull
        private final RecommendedActivitiesData.RecommendedActivityData recommendedActivitiesData;

        @NotNull
        private final String recommendedActivityType;

        public InputRecommendedActivities(@NotNull RecommendedActivitiesData.RecommendedActivityData recommendedActivityData, @NotNull Map<String, String> map, @NotNull String str) {
            Intrinsics.checkNotNullParameter(recommendedActivityData, "recommendedActivitiesData");
            Intrinsics.checkNotNullParameter(map, "raBullets");
            Intrinsics.checkNotNullParameter(str, "recommendedActivityType");
            this.recommendedActivitiesData = recommendedActivityData;
            this.raBullets = map;
            this.recommendedActivityType = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InputRecommendedActivities copy$default(InputRecommendedActivities inputRecommendedActivities, RecommendedActivitiesData.RecommendedActivityData recommendedActivityData, Map map, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                recommendedActivityData = inputRecommendedActivities.recommendedActivitiesData;
            }
            if ((i & 2) != 0) {
                map = inputRecommendedActivities.raBullets;
            }
            if ((i & 4) != 0) {
                str = inputRecommendedActivities.recommendedActivityType;
            }
            return inputRecommendedActivities.copy(recommendedActivityData, map, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecommendedActivitiesData.RecommendedActivityData getRecommendedActivitiesData() {
            return this.recommendedActivitiesData;
        }

        @NotNull
        public final Map<String, String> component2() {
            return this.raBullets;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRecommendedActivityType() {
            return this.recommendedActivityType;
        }

        @NotNull
        public final InputRecommendedActivities copy(@NotNull RecommendedActivitiesData.RecommendedActivityData recommendedActivitiesData, @NotNull Map<String, String> raBullets, @NotNull String recommendedActivityType) {
            Intrinsics.checkNotNullParameter(recommendedActivitiesData, "recommendedActivitiesData");
            Intrinsics.checkNotNullParameter(raBullets, "raBullets");
            Intrinsics.checkNotNullParameter(recommendedActivityType, "recommendedActivityType");
            return new InputRecommendedActivities(recommendedActivitiesData, raBullets, recommendedActivityType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InputRecommendedActivities)) {
                return false;
            }
            InputRecommendedActivities inputRecommendedActivities = (InputRecommendedActivities) other;
            return Intrinsics.areEqual(this.recommendedActivitiesData, inputRecommendedActivities.recommendedActivitiesData) && Intrinsics.areEqual(this.raBullets, inputRecommendedActivities.raBullets) && Intrinsics.areEqual(this.recommendedActivityType, inputRecommendedActivities.recommendedActivityType);
        }

        @NotNull
        public final Map<String, String> getRaBullets() {
            return this.raBullets;
        }

        @NotNull
        public final RecommendedActivitiesData.RecommendedActivityData getRecommendedActivitiesData() {
            return this.recommendedActivitiesData;
        }

        @NotNull
        public final String getRecommendedActivityType() {
            return this.recommendedActivityType;
        }

        public int hashCode() {
            return (((this.recommendedActivitiesData.hashCode() * 31) + this.raBullets.hashCode()) * 31) + this.recommendedActivityType.hashCode();
        }

        @NotNull
        public String toString() {
            return "InputRecommendedActivities(recommendedActivitiesData=" + this.recommendedActivitiesData + ", raBullets=" + this.raBullets + ", recommendedActivityType=" + this.recommendedActivityType + ")";
        }
    }

    @Inject
    public RecommenderRAContentMapper() {
    }

    @NotNull
    public RecommenderRAActivityContent map(@NotNull InputRecommendedActivities input) {
        Intrinsics.checkNotNullParameter(input, "input");
        RecommendedActivitiesData.RecommendedActivityData recommendedActivitiesData = input.getRecommendedActivitiesData();
        String ctaTitle = recommendedActivitiesData.getCtaTitle();
        String str = ctaTitle == null ? "" : ctaTitle;
        String deepLink = recommendedActivitiesData.getDeepLink();
        String str2 = deepLink == null ? "" : deepLink;
        String description = recommendedActivitiesData.getDescription();
        String str3 = description == null ? "" : description;
        String title = recommendedActivitiesData.getTitle();
        String str4 = title == null ? "" : title;
        String headerText = recommendedActivitiesData.getHeaderText();
        String str5 = headerText == null ? "" : headerText;
        String dashboardImageUrl = recommendedActivitiesData.getDashboardImageUrl();
        String str6 = dashboardImageUrl == null ? "" : dashboardImageUrl;
        String headerIcon = recommendedActivitiesData.getHeaderIcon();
        return new RecommenderRAActivityContent(str, str2, str3, str4, str5, String.valueOf(headerIcon != null ? StringExtensionsKt.fromHtml(headerIcon) : null), recommendedActivitiesData.getImage(), input.getRaBullets(), str6, input.getRecommendedActivityType());
    }
}
