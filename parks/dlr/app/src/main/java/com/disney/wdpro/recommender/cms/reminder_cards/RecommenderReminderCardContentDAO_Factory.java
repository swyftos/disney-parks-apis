package com.disney.wdpro.recommender.cms.reminder_cards;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderRawGpPurchaseReminderPeekMenu;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderReminderCardContentDAO_Factory implements e<RecommenderReminderCardContentDAO> {
    private final j<ModelMapper<RecommenderGpPurchaseReminderMappingData, RecommenderReminderCardContent>> contentMapperProvider;
    private final j<w> databaseProvider;
    private final j<String> merlinContentIdProvider;
    private final j<ModelMapper<RecommenderRawGpPurchaseReminderPeekMenu, RecommenderReminderCardContent.PeekMenuContent>> peekMenuMapperProvider;

    private RecommenderReminderCardContentDAO_Factory(j<w> jVar, j<String> jVar2, j<ModelMapper<RecommenderGpPurchaseReminderMappingData, RecommenderReminderCardContent>> jVar3, j<ModelMapper<RecommenderRawGpPurchaseReminderPeekMenu, RecommenderReminderCardContent.PeekMenuContent>> jVar4) {
        this.databaseProvider = jVar;
        this.merlinContentIdProvider = jVar2;
        this.contentMapperProvider = jVar3;
        this.peekMenuMapperProvider = jVar4;
    }

    public static RecommenderReminderCardContentDAO_Factory create(j<w> jVar, j<String> jVar2, j<ModelMapper<RecommenderGpPurchaseReminderMappingData, RecommenderReminderCardContent>> jVar3, j<ModelMapper<RecommenderRawGpPurchaseReminderPeekMenu, RecommenderReminderCardContent.PeekMenuContent>> jVar4) {
        return new RecommenderReminderCardContentDAO_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderReminderCardContentDAO newInstance(w wVar, String str, ModelMapper<RecommenderGpPurchaseReminderMappingData, RecommenderReminderCardContent> modelMapper, ModelMapper<RecommenderRawGpPurchaseReminderPeekMenu, RecommenderReminderCardContent.PeekMenuContent> modelMapper2) {
        return new RecommenderReminderCardContentDAO(wVar, str, modelMapper, modelMapper2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderReminderCardContentDAO m36get() {
        return newInstance((w) this.databaseProvider.get(), (String) this.merlinContentIdProvider.get(), (ModelMapper) this.contentMapperProvider.get(), (ModelMapper) this.peekMenuMapperProvider.get());
    }
}
