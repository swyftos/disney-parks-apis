package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGpPurchaseReminderCard;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGpPurchaseReminderHeader;
import com.disney.wdpro.recommender.services.model.reminder.RecommenderGeniePlusPurchaseReminderSectionResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainGpPurchaseReminderSectionMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection;", "<init>", "()V", "map", "input", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderServiceToDomainGpPurchaseReminderSectionMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderServiceToDomainGpPurchaseReminderSectionMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainGpPurchaseReminderSectionMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1#2:36\n1#2:47\n1617#3,9:37\n1869#3:46\n1870#3:48\n1626#3:49\n*S KotlinDebug\n*F\n+ 1 RecommenderServiceToDomainGpPurchaseReminderSectionMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainGpPurchaseReminderSectionMapper\n*L\n26#1:47\n26#1:37,9\n26#1:46\n26#1:48\n26#1:49\n*E\n"})
public final class RecommenderServiceToDomainGpPurchaseReminderSectionMapper implements ModelMapper<RecommenderGeniePlusPurchaseReminderSectionResponse, RecommenderGeniePlusPurchaseReminderSection> {
    public static final int $stable = 0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderGeniePlusPurchaseReminderSectionResponse.ReminderTimeType.values().length];
            try {
                iArr[RecommenderGeniePlusPurchaseReminderSectionResponse.ReminderTimeType.DAY_OF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderGeniePlusPurchaseReminderSectionResponse.ReminderTimeType.PRE_ARRIVAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public RecommenderServiceToDomainGpPurchaseReminderSectionMapper() {
    }

    @NotNull
    public RecommenderGeniePlusPurchaseReminderSection map(@NotNull RecommenderGeniePlusPurchaseReminderSectionResponse input) throws RecommenderUnsupportedServiceValueException {
        RecommenderGeniePlusPurchaseReminderSection.ReminderType reminderType;
        String displayState;
        Intrinsics.checkNotNullParameter(input, "input");
        RecommenderGeniePlusPurchaseReminderSectionResponse.ReminderTimeType timeType = input.getTimeType();
        int i = timeType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[timeType.ordinal()];
        if (i == 1) {
            reminderType = RecommenderGeniePlusPurchaseReminderSection.ReminderType.DAY_OF;
        } else {
            if (i != 2) {
                throw new RecommenderUnsupportedServiceValueException("timeType", String.valueOf(input.getTimeType()));
            }
            reminderType = RecommenderGeniePlusPurchaseReminderSection.ReminderType.PRE_ARRIVAL;
        }
        RecommenderGeniePlusPurchaseReminderSectionResponse.ReminderHeader header = input.getHeader();
        RecommenderGpPurchaseReminderHeader recommenderGpPurchaseReminderHeader = (header == null || (displayState = header.getDisplayState()) == null) ? null : new RecommenderGpPurchaseReminderHeader(displayState);
        List cards = input.getCards();
        if (cards != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = cards.iterator();
            while (it.hasNext()) {
                String displayState2 = ((RecommenderGeniePlusPurchaseReminderSectionResponse.ReminderCard) it.next()).getDisplayState();
                RecommenderGpPurchaseReminderCard recommenderGpPurchaseReminderCard = displayState2 != null ? new RecommenderGpPurchaseReminderCard(displayState2) : null;
                if (recommenderGpPurchaseReminderCard != null) {
                    arrayList.add(recommenderGpPurchaseReminderCard);
                }
            }
            ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
            if (arrayList2 != null) {
                return new RecommenderGeniePlusPurchaseReminderSection(reminderType, recommenderGpPurchaseReminderHeader, arrayList2);
            }
        }
        throw new RecommenderUnsupportedServiceValueException("cards", "null");
    }
}
