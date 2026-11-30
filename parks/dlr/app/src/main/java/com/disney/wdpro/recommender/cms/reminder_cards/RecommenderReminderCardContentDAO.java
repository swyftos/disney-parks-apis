package com.disney.wdpro.recommender.cms.reminder_cards;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.RecommenderCMSFieldNotFoundException;
import com.disney.wdpro.recommender.cms.database.RecommenderReminderCardDocumentDeserializer;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderCardStatus;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGenieDayRawContent;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusReminderContentData;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderHeaderStatus;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderRawGpPurchaseReminderPeekMenu;
import com.disney.wdpro.recommender.cms.di.RecommenderCBChannel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \"2\u00020\u0001:\u0001\"BE\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentDAO;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "", "merlinContentId", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderGpPurchaseReminderMappingData;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "contentMapper", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderRawGpPurchaseReminderPeekMenu;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$PeekMenuContent;", "peekMenuMapper", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusReminderContentData;", "getGpPurchaseReminderData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusReminderContentData;", "getDocumentId", "()Ljava/lang/String;", "timeType", "headerStatus", "", "cardStatusList", "Lkotlin/Result;", "getReminderCardData-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;", "getReminderCardData", "getReminderCardMenuContent-d1pmJ48", "()Ljava/lang/Object;", "getReminderCardMenuContent", "Lcom/disney/wdpro/dash/couchbase/w;", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderReminderCardContentDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderReminderCardContentDAO.kt\ncom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentDAO\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n536#2:68\n521#2,6:69\n136#3,9:75\n216#3:84\n217#3:86\n145#3:87\n1#4:85\n1#4:88\n*S KotlinDebug\n*F\n+ 1 RecommenderReminderCardContentDAO.kt\ncom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentDAO\n*L\n31#1:68\n31#1:69,6\n33#1:75,9\n33#1:84\n33#1:86\n33#1:87\n33#1:85\n*E\n"})
public final class RecommenderReminderCardContentDAO implements RecommenderReminderCardContentRepository {

    @NotNull
    private static final String GENIE_DAY_DOCUMENT = "genie-day";

    @NotNull
    private final ModelMapper<RecommenderGpPurchaseReminderMappingData, RecommenderReminderCardContent> contentMapper;

    @NotNull
    private final w database;

    @NotNull
    private final String merlinContentId;

    @NotNull
    private final ModelMapper<RecommenderRawGpPurchaseReminderPeekMenu, RecommenderReminderCardContent.PeekMenuContent> peekMenuMapper;

    @Inject
    public RecommenderReminderCardContentDAO(@Named("finderDB") @NotNull w wVar, @RecommenderCBChannel @NotNull String str, @NotNull ModelMapper<RecommenderGpPurchaseReminderMappingData, RecommenderReminderCardContent> modelMapper, @NotNull ModelMapper<RecommenderRawGpPurchaseReminderPeekMenu, RecommenderReminderCardContent.PeekMenuContent> modelMapper2) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "merlinContentId");
        Intrinsics.checkNotNullParameter(modelMapper, "contentMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "peekMenuMapper");
        this.database = wVar;
        this.merlinContentId = str;
        this.contentMapper = modelMapper;
        this.peekMenuMapper = modelMapper2;
    }

    private final String getDocumentId() {
        return this.merlinContentId + GENIE_DAY_DOCUMENT;
    }

    private final RecommenderGeniePlusReminderContentData getGpPurchaseReminderData() throws RecommenderCMSException {
        RecommenderGeniePlusReminderContentData geniePlusReminder;
        g document = this.database.getDocument(getDocumentId(), RecommenderGenieDayRawContent.class, new RecommenderReminderCardDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        RecommenderGenieDayRawContent recommenderGenieDayRawContent = (RecommenderGenieDayRawContent) CollectionsKt.firstOrNull(document);
        if (recommenderGenieDayRawContent == null || (geniePlusReminder = recommenderGenieDayRawContent.getGeniePlusReminder()) == null) {
            throw new RecommenderCMSException(getDocumentId(), null, 2, null);
        }
        return geniePlusReminder;
    }

    @Override // com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContentRepository
    @NotNull
    /* JADX INFO: renamed from: getReminderCardData-0E7RQCE, reason: not valid java name */
    public Object mo34getReminderCardData0E7RQCE(@NotNull String timeType, @Nullable String headerStatus, @NotNull List<String> cardStatusList) {
        Map<String, RecommenderCardStatus> map;
        Map<String, RecommenderHeaderStatus> map2;
        Intrinsics.checkNotNullParameter(timeType, "timeType");
        Intrinsics.checkNotNullParameter(cardStatusList, "cardStatusList");
        try {
            Result.Companion companion = Result.Companion;
            RecommenderGeniePlusReminderContentData gpPurchaseReminderData = getGpPurchaseReminderData();
            Map<String, Map<String, RecommenderHeaderStatus>> headerType = gpPurchaseReminderData.getHeaderType();
            RecommenderHeaderStatus recommenderHeaderStatus = (headerType == null || (map2 = headerType.get(timeType)) == null) ? null : map2.get(headerStatus);
            Map<String, Map<String, RecommenderCardStatus>> cardTypes = gpPurchaseReminderData.getCardTypes();
            if (cardTypes != null && (map = cardTypes.get(timeType)) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, RecommenderCardStatus> entry : map.entrySet()) {
                    if (cardStatusList.contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    RecommenderCardStatus recommenderCardStatus = (RecommenderCardStatus) entry2.getValue();
                    Pair pair = recommenderCardStatus == null ? null : TuplesKt.to(entry2.getKey(), recommenderCardStatus);
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                Map map3 = MapsKt.toMap(arrayList);
                if (map3 != null) {
                    return Result.constructor-impl((RecommenderReminderCardContent) this.contentMapper.map(new RecommenderGpPurchaseReminderMappingData(recommenderHeaderStatus, map3)));
                }
            }
            throw new RecommenderCMSFieldNotFoundException(getDocumentId() + ".cardTypes", null, 2, null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @Override // com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContentRepository
    @NotNull
    /* JADX INFO: renamed from: getReminderCardMenuContent-d1pmJ48, reason: not valid java name */
    public Object mo35getReminderCardMenuContentd1pmJ48() {
        try {
            Result.Companion companion = Result.Companion;
            RecommenderRawGpPurchaseReminderPeekMenu peekMenu = getGpPurchaseReminderData().getPeekMenu();
            if (peekMenu != null) {
                return Result.constructor-impl((RecommenderReminderCardContent.PeekMenuContent) this.peekMenuMapper.map(peekMenu));
            }
            throw new IllegalArgumentException("The G+ Sales reminder peek menu content was null");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
