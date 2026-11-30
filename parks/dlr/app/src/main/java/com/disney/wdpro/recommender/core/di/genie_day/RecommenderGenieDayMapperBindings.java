package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderItineraryResponseToRecommenderGenieDayMapper;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderItineraryToRecommenderItineraryMapper;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderServerToDomainDynamicDataMapper;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderServiceToDomainDynamicDataMapperImpl;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderServiceToDomainGpPurchaseReminderSectionMapper;
import com.disney.wdpro.recommender.services.model.V3Itinerary;
import com.disney.wdpro.recommender.services.model.reminder.RecommenderGeniePlusPurchaseReminderSectionResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH!¢\u0006\u0002\b\nJ!\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\b\u001a\u00020\u000eH!¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0012H!¢\u0006\u0002\b\u0013J!\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00052\u0006\u0010\b\u001a\u00020\u0017H!¢\u0006\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/RecommenderGenieDayMapperBindings;", "", "<init>", "()V", "v3ItineraryResponseToDomainModelMapperBinding", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryResponseToRecommenderGenieDayMapper$GenieDayInput;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "mapper", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryResponseToRecommenderGenieDayMapper;", "v3ItineraryResponseToDomainModelMapperBinding$recommender_lib_release", "v3ItineraryToDomainModelMapperBinding", "Lcom/disney/wdpro/recommender/services/model/V3Itinerary;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryToRecommenderItineraryMapper;", "v3ItineraryToDomainModelMapperBinding$recommender_lib_release", "serviceToDomainDynamicDataMapperBinding", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServerToDomainDynamicDataMapper;", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainDynamicDataMapperImpl;", "serviceToDomainDynamicDataMapperBinding$recommender_lib_release", "serviceToDomainGpPurchaseReminderMapperBinding", "Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection;", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainGpPurchaseReminderSectionMapper;", "serviceToDomainGpPurchaseReminderMapperBinding$recommender_lib_release", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RecommenderGenieDayMapperBindings {
    public static final int $stable = 0;

    @NotNull
    public abstract RecommenderServerToDomainDynamicDataMapper serviceToDomainDynamicDataMapperBinding$recommender_lib_release(@NotNull RecommenderServiceToDomainDynamicDataMapperImpl mapper);

    @NotNull
    public abstract ModelMapper<RecommenderGeniePlusPurchaseReminderSectionResponse, RecommenderGeniePlusPurchaseReminderSection> serviceToDomainGpPurchaseReminderMapperBinding$recommender_lib_release(@NotNull RecommenderServiceToDomainGpPurchaseReminderSectionMapper mapper);

    @NotNull
    public abstract ModelMapper<RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput, RecommenderGenieDay> v3ItineraryResponseToDomainModelMapperBinding$recommender_lib_release(@NotNull RecommenderItineraryResponseToRecommenderGenieDayMapper mapper);

    @NotNull
    public abstract ModelMapper<V3Itinerary, RecommenderItinerary> v3ItineraryToDomainModelMapperBinding$recommender_lib_release(@NotNull RecommenderItineraryToRecommenderItineraryMapper mapper);
}
