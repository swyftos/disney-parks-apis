package com.disney.wdpro.recommender.cms.recommended_activities;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.RecommenderRADocumentDeserializer;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommendedActivitiesData;
import com.disney.wdpro.recommender.cms.di.RecommenderCBChannel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B1\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\u000e\u001a\u00020\u00042\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentDAO;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "", "merlinContentId", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentMapper$InputRecommendedActivities;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "contentMapper", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getDocumentId", "()Ljava/lang/String;", "recommendedActivityType", "", "activities", "Lkotlin/Result;", "getRecommendedActivityData-gIAlu-s", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;", "getRecommendedActivityData", "Lcom/disney/wdpro/dash/couchbase/w;", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderRAContentDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderRAContentDAO.kt\ncom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentDAO\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,38:1\n536#2:39\n521#2,6:40\n*S KotlinDebug\n*F\n+ 1 RecommenderRAContentDAO.kt\ncom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentDAO\n*L\n25#1:39\n25#1:40,6\n*E\n"})
public final class RecommenderRAContentDAO implements RecommenderRAContentRepository {

    @NotNull
    private static final String RECOMMENDED_ACTIVITIES_DOCUMENT = "recommended-activities";

    @NotNull
    private final ModelMapper<RecommenderRAContentMapper.InputRecommendedActivities, RecommenderRAActivityContent> contentMapper;

    @NotNull
    private final w database;

    @NotNull
    private final String merlinContentId;

    @Inject
    public RecommenderRAContentDAO(@Named("finderDB") @NotNull w wVar, @RecommenderCBChannel @NotNull String str, @NotNull ModelMapper<RecommenderRAContentMapper.InputRecommendedActivities, RecommenderRAActivityContent> modelMapper) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "merlinContentId");
        Intrinsics.checkNotNullParameter(modelMapper, "contentMapper");
        this.database = wVar;
        this.merlinContentId = str;
        this.contentMapper = modelMapper;
    }

    private final String getDocumentId() {
        return this.merlinContentId + RECOMMENDED_ACTIVITIES_DOCUMENT;
    }

    @Override // com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAContentRepository
    @NotNull
    /* JADX INFO: renamed from: getRecommendedActivityData-gIAlu-s, reason: not valid java name */
    public Object mo30getRecommendedActivityDatagIAlus(@NotNull String recommendedActivityType, @Nullable List<String> activities) {
        Map<String, RecommendedActivitiesData.RecommendedActivityData> recommendedActivities;
        RecommendedActivitiesData.RecommendedActivityData recommendedActivityData;
        Intrinsics.checkNotNullParameter(recommendedActivityType, "recommendedActivityType");
        try {
            Result.Companion companion = Result.Companion;
            g document = this.database.getDocument(getDocumentId(), RecommendedActivitiesData.class, new RecommenderRADocumentDeserializer());
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            RecommendedActivitiesData recommendedActivitiesData = (RecommendedActivitiesData) CollectionsKt.firstOrNull(document);
            if (recommendedActivitiesData != null && (recommendedActivities = recommendedActivitiesData.getRecommendedActivities()) != null && (recommendedActivityData = recommendedActivities.get(recommendedActivityType)) != null) {
                Map<String, String> raBullets = recommendedActivitiesData.getRaBullets();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : raBullets.entrySet()) {
                    if ((activities == null ? CollectionsKt.emptyList() : activities).contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                RecommenderRAActivityContent recommenderRAActivityContent = (RecommenderRAActivityContent) this.contentMapper.map(new RecommenderRAContentMapper.InputRecommendedActivities(recommendedActivityData, linkedHashMap, recommendedActivityType));
                if (recommenderRAActivityContent != null) {
                    return Result.constructor-impl(recommenderRAActivityContent);
                }
            }
            throw new RecommenderCMSException(getDocumentId(), null, 2, null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
