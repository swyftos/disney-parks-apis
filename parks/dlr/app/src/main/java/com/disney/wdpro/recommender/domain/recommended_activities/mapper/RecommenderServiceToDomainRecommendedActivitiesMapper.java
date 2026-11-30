package com.disney.wdpro.recommender.domain.recommended_activities.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRecommendedActivities;
import com.disney.wdpro.recommender.services.model.ItineraryRecommendedActivityResponse;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/mapper/RecommenderServiceToDomainRecommendedActivitiesMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryRecommendedActivityResponse;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRecommendedActivities;", "<init>", "()V", "map", "input", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderServiceToDomainRecommendedActivitiesMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderServiceToDomainRecommendedActivitiesMapper.kt\ncom/disney/wdpro/recommender/domain/recommended_activities/mapper/RecommenderServiceToDomainRecommendedActivitiesMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,25:1\n1563#2:26\n1634#2,3:27\n*S KotlinDebug\n*F\n+ 1 RecommenderServiceToDomainRecommendedActivitiesMapper.kt\ncom/disney/wdpro/recommender/domain/recommended_activities/mapper/RecommenderServiceToDomainRecommendedActivitiesMapper\n*L\n14#1:26\n14#1:27,3\n*E\n"})
public final class RecommenderServiceToDomainRecommendedActivitiesMapper implements ModelMapper<List<? extends ItineraryRecommendedActivityResponse>, List<? extends RecommenderRecommendedActivities>> {
    public static final int $stable = 0;

    @Inject
    public RecommenderServiceToDomainRecommendedActivitiesMapper() {
    }

    @NotNull
    public List<RecommenderRecommendedActivities> map(@NotNull List<ItineraryRecommendedActivityResponse> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        List<ItineraryRecommendedActivityResponse> list = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ItineraryRecommendedActivityResponse itineraryRecommendedActivityResponse : list) {
            ItineraryRecommendedActivityResponse.RecommendedActivityActions recommendedActivityActions = itineraryRecommendedActivityResponse.getRecommendedActivityActions();
            arrayList.add(new RecommenderRecommendedActivities(itineraryRecommendedActivityResponse.getType(), itineraryRecommendedActivityResponse.getOnboardingActivityType(), new RecommenderRecommendedActivities.RecommendedActivityActions(recommendedActivityActions != null ? recommendedActivityActions.getActivities() : null)));
        }
        return arrayList;
    }
}
