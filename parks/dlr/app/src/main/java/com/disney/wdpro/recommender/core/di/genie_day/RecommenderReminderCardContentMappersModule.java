package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderRawGpPurchaseReminderPeekMenu;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderGpPurchaseReminderMappingData;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderGpPurchaseReminderMenuMapper;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContent;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContentMapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH!¢\u0006\u0002\b\nJ!\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH!¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/RecommenderReminderCardContentMappersModule;", "", "<init>", "()V", "provideReminderCardContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderGpPurchaseReminderMappingData;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "recommenderReminderContentMapper", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentMapper;", "provideReminderCardContentMapper$recommender_lib_release", "bindReminderPeekMenuMapper", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderRawGpPurchaseReminderPeekMenu;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$PeekMenuContent;", "mapper", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderGpPurchaseReminderMenuMapper;", "bindReminderPeekMenuMapper$recommender_lib_release", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RecommenderReminderCardContentMappersModule {
    public static final int $stable = 0;

    @NotNull
    public abstract ModelMapper<RecommenderRawGpPurchaseReminderPeekMenu, RecommenderReminderCardContent.PeekMenuContent> bindReminderPeekMenuMapper$recommender_lib_release(@NotNull RecommenderGpPurchaseReminderMenuMapper mapper);

    @NotNull
    public abstract ModelMapper<RecommenderGpPurchaseReminderMappingData, RecommenderReminderCardContent> provideReminderCardContentMapper$recommender_lib_release(@NotNull RecommenderReminderCardContentMapper recommenderReminderContentMapper);
}
