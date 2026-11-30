package com.disney.wdpro.recommender.services.model.virtualqueue;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.QueueDayPhase;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\bK\b\u0086\b\u0018\u00002\u00020\u0001B×\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b%\u0010&J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010M\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010O\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010V\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010W\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010X\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010Y\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010Z\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010[\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010\\\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0010\u0010]\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010b\u001a\u0004\u0018\u00010!HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.JÞ\u0002\u0010f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010gJ\u0013\u0010h\u001a\u00020\t2\b\u0010i\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010j\u001a\u00020\u0006HÖ\u0001J\t\u0010k\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010,\u001a\u0004\b-\u0010+R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b\b\u0010.R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010(R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b9\u0010.R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b:\u0010.R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b;\u0010.R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b<\u0010.R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b=\u0010.R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010,\u001a\u0004\b>\u0010+R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010,\u001a\u0004\bA\u0010+R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010(R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010(R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010(R\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010,\u001a\u0004\bE\u0010+R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010(R\u0015\u0010#\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b#\u0010.R\u0015\u0010$\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\bI\u0010.¨\u0006l"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/virtualqueue/V3VirtualQueue;", "", RecommenderServiceConstants.QUEUE_ID, "", ServicesConstants.NAME, "currentArrivingGroupStart", "", "currentArrivingGroupEnd", "isAcceptingJoins", "", "type", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueType;", "guestIdMode", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueGuestIdMode;", "externalDefinitionId", "nextScheduledOpenTime", "contentId", "waitTimeMin", "waitTimeMax", "showQueueWaitTime", "showPositionWaitTime", "showQueueNowBoarding", "showPositionNowBoarding", "showRedeemBarcode", "physicalWaitTime", "legalDisclaimer", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueLegalDisclaimer;", "postedSummonReturnWindowMinutes", "howToEnterMessage", "tabContentId", "categoryContentId", "maxPartySize", "dayPhase", "Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;", "requiredCurrentGeoRegionId", "isMustDo", "hasCapacityRemaining", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueType;Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueGuestIdMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueLegalDisclaimer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getQueueId", "()Ljava/lang/String;", "getName", "getCurrentArrivingGroupStart", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCurrentArrivingGroupEnd", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getType", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueType;", "getGuestIdMode", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueGuestIdMode;", "getExternalDefinitionId", "getNextScheduledOpenTime", "getContentId", "getWaitTimeMin", "getWaitTimeMax", "getShowQueueWaitTime", "getShowPositionWaitTime", "getShowQueueNowBoarding", "getShowPositionNowBoarding", "getShowRedeemBarcode", "getPhysicalWaitTime", "getLegalDisclaimer", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueLegalDisclaimer;", "getPostedSummonReturnWindowMinutes", "getHowToEnterMessage", "getTabContentId", "getCategoryContentId", "getMaxPartySize", "getDayPhase", "()Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;", "getRequiredCurrentGeoRegionId", "getHasCapacityRemaining", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueType;Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueGuestIdMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueLegalDisclaimer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/virtualqueue/V3VirtualQueue;", "equals", "other", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3VirtualQueue {

    @Nullable
    private final String categoryContentId;

    @Nullable
    private final String contentId;

    @Nullable
    private final Integer currentArrivingGroupEnd;

    @Nullable
    private final Integer currentArrivingGroupStart;

    @Nullable
    private final QueueDayPhase dayPhase;

    @Nullable
    private final String externalDefinitionId;

    @Nullable
    private final QueueGuestIdMode guestIdMode;

    @Nullable
    private final Boolean hasCapacityRemaining;

    @Nullable
    private final String howToEnterMessage;

    @Nullable
    private final Boolean isAcceptingJoins;

    @Nullable
    private final Boolean isMustDo;

    @Nullable
    private final QueueLegalDisclaimer legalDisclaimer;

    @Nullable
    private final Integer maxPartySize;

    @Nullable
    private final String name;

    @Nullable
    private final String nextScheduledOpenTime;

    @Nullable
    private final Integer physicalWaitTime;

    @Nullable
    private final Integer postedSummonReturnWindowMinutes;

    @Nullable
    private final String queueId;

    @Nullable
    private final String requiredCurrentGeoRegionId;

    @Nullable
    private final Boolean showPositionNowBoarding;

    @Nullable
    private final Boolean showPositionWaitTime;

    @Nullable
    private final Boolean showQueueNowBoarding;

    @Nullable
    private final Boolean showQueueWaitTime;

    @Nullable
    private final Boolean showRedeemBarcode;

    @Nullable
    private final String tabContentId;

    @Nullable
    private final QueueType type;

    @Nullable
    private final String waitTimeMax;

    @Nullable
    private final String waitTimeMin;

    public V3VirtualQueue() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435455, null);
    }

    public static /* synthetic */ V3VirtualQueue copy$default(V3VirtualQueue v3VirtualQueue, String str, String str2, Integer num, Integer num2, Boolean bool, QueueType queueType, QueueGuestIdMode queueGuestIdMode, String str3, String str4, String str5, String str6, String str7, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Integer num3, QueueLegalDisclaimer queueLegalDisclaimer, Integer num4, String str8, String str9, String str10, Integer num5, QueueDayPhase queueDayPhase, String str11, Boolean bool7, Boolean bool8, int i, Object obj) {
        Boolean bool9;
        Boolean bool10;
        String str12 = (i & 1) != 0 ? v3VirtualQueue.queueId : str;
        String str13 = (i & 2) != 0 ? v3VirtualQueue.name : str2;
        Integer num6 = (i & 4) != 0 ? v3VirtualQueue.currentArrivingGroupStart : num;
        Integer num7 = (i & 8) != 0 ? v3VirtualQueue.currentArrivingGroupEnd : num2;
        Boolean bool11 = (i & 16) != 0 ? v3VirtualQueue.isAcceptingJoins : bool;
        QueueType queueType2 = (i & 32) != 0 ? v3VirtualQueue.type : queueType;
        QueueGuestIdMode queueGuestIdMode2 = (i & 64) != 0 ? v3VirtualQueue.guestIdMode : queueGuestIdMode;
        String str14 = (i & 128) != 0 ? v3VirtualQueue.externalDefinitionId : str3;
        String str15 = (i & 256) != 0 ? v3VirtualQueue.nextScheduledOpenTime : str4;
        String str16 = (i & 512) != 0 ? v3VirtualQueue.contentId : str5;
        String str17 = (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? v3VirtualQueue.waitTimeMin : str6;
        String str18 = (i & 2048) != 0 ? v3VirtualQueue.waitTimeMax : str7;
        Boolean bool12 = (i & 4096) != 0 ? v3VirtualQueue.showQueueWaitTime : bool2;
        Boolean bool13 = (i & 8192) != 0 ? v3VirtualQueue.showPositionWaitTime : bool3;
        String str19 = str12;
        Boolean bool14 = (i & 16384) != 0 ? v3VirtualQueue.showQueueNowBoarding : bool4;
        Boolean bool15 = (i & 32768) != 0 ? v3VirtualQueue.showPositionNowBoarding : bool5;
        Boolean bool16 = (i & 65536) != 0 ? v3VirtualQueue.showRedeemBarcode : bool6;
        Integer num8 = (i & 131072) != 0 ? v3VirtualQueue.physicalWaitTime : num3;
        QueueLegalDisclaimer queueLegalDisclaimer2 = (i & 262144) != 0 ? v3VirtualQueue.legalDisclaimer : queueLegalDisclaimer;
        Integer num9 = (i & 524288) != 0 ? v3VirtualQueue.postedSummonReturnWindowMinutes : num4;
        String str20 = (i & 1048576) != 0 ? v3VirtualQueue.howToEnterMessage : str8;
        String str21 = (i & 2097152) != 0 ? v3VirtualQueue.tabContentId : str9;
        String str22 = (i & 4194304) != 0 ? v3VirtualQueue.categoryContentId : str10;
        Integer num10 = (i & 8388608) != 0 ? v3VirtualQueue.maxPartySize : num5;
        QueueDayPhase queueDayPhase2 = (i & 16777216) != 0 ? v3VirtualQueue.dayPhase : queueDayPhase;
        String str23 = (i & 33554432) != 0 ? v3VirtualQueue.requiredCurrentGeoRegionId : str11;
        Boolean bool17 = (i & 67108864) != 0 ? v3VirtualQueue.isMustDo : bool7;
        if ((i & 134217728) != 0) {
            bool10 = bool17;
            bool9 = v3VirtualQueue.hasCapacityRemaining;
        } else {
            bool9 = bool8;
            bool10 = bool17;
        }
        return v3VirtualQueue.copy(str19, str13, num6, num7, bool11, queueType2, queueGuestIdMode2, str14, str15, str16, str17, str18, bool12, bool13, bool14, bool15, bool16, num8, queueLegalDisclaimer2, num9, str20, str21, str22, num10, queueDayPhase2, str23, bool10, bool9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getWaitTimeMin() {
        return this.waitTimeMin;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getWaitTimeMax() {
        return this.waitTimeMax;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getShowQueueWaitTime() {
        return this.showQueueWaitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getShowPositionWaitTime() {
        return this.showPositionWaitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getShowQueueNowBoarding() {
        return this.showQueueNowBoarding;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getShowPositionNowBoarding() {
        return this.showPositionNowBoarding;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getShowRedeemBarcode() {
        return this.showRedeemBarcode;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getPhysicalWaitTime() {
        return this.physicalWaitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final QueueLegalDisclaimer getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getPostedSummonReturnWindowMinutes() {
        return this.postedSummonReturnWindowMinutes;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getHowToEnterMessage() {
        return this.howToEnterMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getTabContentId() {
        return this.tabContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getCategoryContentId() {
        return this.categoryContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Integer getMaxPartySize() {
        return this.maxPartySize;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final QueueDayPhase getDayPhase() {
        return this.dayPhase;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getRequiredCurrentGeoRegionId() {
        return this.requiredCurrentGeoRegionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getIsMustDo() {
        return this.isMustDo;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Boolean getHasCapacityRemaining() {
        return this.hasCapacityRemaining;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCurrentArrivingGroupStart() {
        return this.currentArrivingGroupStart;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getCurrentArrivingGroupEnd() {
        return this.currentArrivingGroupEnd;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsAcceptingJoins() {
        return this.isAcceptingJoins;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final QueueType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final QueueGuestIdMode getGuestIdMode() {
        return this.guestIdMode;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExternalDefinitionId() {
        return this.externalDefinitionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNextScheduledOpenTime() {
        return this.nextScheduledOpenTime;
    }

    @NotNull
    public final V3VirtualQueue copy(@Nullable String queueId, @Nullable String name, @Nullable Integer currentArrivingGroupStart, @Nullable Integer currentArrivingGroupEnd, @Nullable Boolean isAcceptingJoins, @Nullable QueueType type, @Nullable QueueGuestIdMode guestIdMode, @Nullable String externalDefinitionId, @Nullable String nextScheduledOpenTime, @Nullable String contentId, @Nullable String waitTimeMin, @Nullable String waitTimeMax, @Nullable Boolean showQueueWaitTime, @Nullable Boolean showPositionWaitTime, @Nullable Boolean showQueueNowBoarding, @Nullable Boolean showPositionNowBoarding, @Nullable Boolean showRedeemBarcode, @Nullable Integer physicalWaitTime, @Nullable QueueLegalDisclaimer legalDisclaimer, @Nullable Integer postedSummonReturnWindowMinutes, @Nullable String howToEnterMessage, @Nullable String tabContentId, @Nullable String categoryContentId, @Nullable Integer maxPartySize, @Nullable QueueDayPhase dayPhase, @Nullable String requiredCurrentGeoRegionId, @Nullable Boolean isMustDo, @Nullable Boolean hasCapacityRemaining) {
        return new V3VirtualQueue(queueId, name, currentArrivingGroupStart, currentArrivingGroupEnd, isAcceptingJoins, type, guestIdMode, externalDefinitionId, nextScheduledOpenTime, contentId, waitTimeMin, waitTimeMax, showQueueWaitTime, showPositionWaitTime, showQueueNowBoarding, showPositionNowBoarding, showRedeemBarcode, physicalWaitTime, legalDisclaimer, postedSummonReturnWindowMinutes, howToEnterMessage, tabContentId, categoryContentId, maxPartySize, dayPhase, requiredCurrentGeoRegionId, isMustDo, hasCapacityRemaining);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3VirtualQueue)) {
            return false;
        }
        V3VirtualQueue v3VirtualQueue = (V3VirtualQueue) other;
        return Intrinsics.areEqual(this.queueId, v3VirtualQueue.queueId) && Intrinsics.areEqual(this.name, v3VirtualQueue.name) && Intrinsics.areEqual(this.currentArrivingGroupStart, v3VirtualQueue.currentArrivingGroupStart) && Intrinsics.areEqual(this.currentArrivingGroupEnd, v3VirtualQueue.currentArrivingGroupEnd) && Intrinsics.areEqual(this.isAcceptingJoins, v3VirtualQueue.isAcceptingJoins) && this.type == v3VirtualQueue.type && this.guestIdMode == v3VirtualQueue.guestIdMode && Intrinsics.areEqual(this.externalDefinitionId, v3VirtualQueue.externalDefinitionId) && Intrinsics.areEqual(this.nextScheduledOpenTime, v3VirtualQueue.nextScheduledOpenTime) && Intrinsics.areEqual(this.contentId, v3VirtualQueue.contentId) && Intrinsics.areEqual(this.waitTimeMin, v3VirtualQueue.waitTimeMin) && Intrinsics.areEqual(this.waitTimeMax, v3VirtualQueue.waitTimeMax) && Intrinsics.areEqual(this.showQueueWaitTime, v3VirtualQueue.showQueueWaitTime) && Intrinsics.areEqual(this.showPositionWaitTime, v3VirtualQueue.showPositionWaitTime) && Intrinsics.areEqual(this.showQueueNowBoarding, v3VirtualQueue.showQueueNowBoarding) && Intrinsics.areEqual(this.showPositionNowBoarding, v3VirtualQueue.showPositionNowBoarding) && Intrinsics.areEqual(this.showRedeemBarcode, v3VirtualQueue.showRedeemBarcode) && Intrinsics.areEqual(this.physicalWaitTime, v3VirtualQueue.physicalWaitTime) && Intrinsics.areEqual(this.legalDisclaimer, v3VirtualQueue.legalDisclaimer) && Intrinsics.areEqual(this.postedSummonReturnWindowMinutes, v3VirtualQueue.postedSummonReturnWindowMinutes) && Intrinsics.areEqual(this.howToEnterMessage, v3VirtualQueue.howToEnterMessage) && Intrinsics.areEqual(this.tabContentId, v3VirtualQueue.tabContentId) && Intrinsics.areEqual(this.categoryContentId, v3VirtualQueue.categoryContentId) && Intrinsics.areEqual(this.maxPartySize, v3VirtualQueue.maxPartySize) && this.dayPhase == v3VirtualQueue.dayPhase && Intrinsics.areEqual(this.requiredCurrentGeoRegionId, v3VirtualQueue.requiredCurrentGeoRegionId) && Intrinsics.areEqual(this.isMustDo, v3VirtualQueue.isMustDo) && Intrinsics.areEqual(this.hasCapacityRemaining, v3VirtualQueue.hasCapacityRemaining);
    }

    @Nullable
    public final String getCategoryContentId() {
        return this.categoryContentId;
    }

    @Nullable
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    public final Integer getCurrentArrivingGroupEnd() {
        return this.currentArrivingGroupEnd;
    }

    @Nullable
    public final Integer getCurrentArrivingGroupStart() {
        return this.currentArrivingGroupStart;
    }

    @Nullable
    public final QueueDayPhase getDayPhase() {
        return this.dayPhase;
    }

    @Nullable
    public final String getExternalDefinitionId() {
        return this.externalDefinitionId;
    }

    @Nullable
    public final QueueGuestIdMode getGuestIdMode() {
        return this.guestIdMode;
    }

    @Nullable
    public final Boolean getHasCapacityRemaining() {
        return this.hasCapacityRemaining;
    }

    @Nullable
    public final String getHowToEnterMessage() {
        return this.howToEnterMessage;
    }

    @Nullable
    public final QueueLegalDisclaimer getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @Nullable
    public final Integer getMaxPartySize() {
        return this.maxPartySize;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getNextScheduledOpenTime() {
        return this.nextScheduledOpenTime;
    }

    @Nullable
    public final Integer getPhysicalWaitTime() {
        return this.physicalWaitTime;
    }

    @Nullable
    public final Integer getPostedSummonReturnWindowMinutes() {
        return this.postedSummonReturnWindowMinutes;
    }

    @Nullable
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    public final String getRequiredCurrentGeoRegionId() {
        return this.requiredCurrentGeoRegionId;
    }

    @Nullable
    public final Boolean getShowPositionNowBoarding() {
        return this.showPositionNowBoarding;
    }

    @Nullable
    public final Boolean getShowPositionWaitTime() {
        return this.showPositionWaitTime;
    }

    @Nullable
    public final Boolean getShowQueueNowBoarding() {
        return this.showQueueNowBoarding;
    }

    @Nullable
    public final Boolean getShowQueueWaitTime() {
        return this.showQueueWaitTime;
    }

    @Nullable
    public final Boolean getShowRedeemBarcode() {
        return this.showRedeemBarcode;
    }

    @Nullable
    public final String getTabContentId() {
        return this.tabContentId;
    }

    @Nullable
    public final QueueType getType() {
        return this.type;
    }

    @Nullable
    public final String getWaitTimeMax() {
        return this.waitTimeMax;
    }

    @Nullable
    public final String getWaitTimeMin() {
        return this.waitTimeMin;
    }

    public int hashCode() {
        String str = this.queueId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.currentArrivingGroupStart;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.currentArrivingGroupEnd;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.isAcceptingJoins;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        QueueType queueType = this.type;
        int iHashCode6 = (iHashCode5 + (queueType == null ? 0 : queueType.hashCode())) * 31;
        QueueGuestIdMode queueGuestIdMode = this.guestIdMode;
        int iHashCode7 = (iHashCode6 + (queueGuestIdMode == null ? 0 : queueGuestIdMode.hashCode())) * 31;
        String str3 = this.externalDefinitionId;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nextScheduledOpenTime;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.contentId;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.waitTimeMin;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.waitTimeMax;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool2 = this.showQueueWaitTime;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.showPositionWaitTime;
        int iHashCode14 = (iHashCode13 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.showQueueNowBoarding;
        int iHashCode15 = (iHashCode14 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.showPositionNowBoarding;
        int iHashCode16 = (iHashCode15 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.showRedeemBarcode;
        int iHashCode17 = (iHashCode16 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Integer num3 = this.physicalWaitTime;
        int iHashCode18 = (iHashCode17 + (num3 == null ? 0 : num3.hashCode())) * 31;
        QueueLegalDisclaimer queueLegalDisclaimer = this.legalDisclaimer;
        int iHashCode19 = (iHashCode18 + (queueLegalDisclaimer == null ? 0 : queueLegalDisclaimer.hashCode())) * 31;
        Integer num4 = this.postedSummonReturnWindowMinutes;
        int iHashCode20 = (iHashCode19 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str8 = this.howToEnterMessage;
        int iHashCode21 = (iHashCode20 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.tabContentId;
        int iHashCode22 = (iHashCode21 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.categoryContentId;
        int iHashCode23 = (iHashCode22 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num5 = this.maxPartySize;
        int iHashCode24 = (iHashCode23 + (num5 == null ? 0 : num5.hashCode())) * 31;
        QueueDayPhase queueDayPhase = this.dayPhase;
        int iHashCode25 = (iHashCode24 + (queueDayPhase == null ? 0 : queueDayPhase.hashCode())) * 31;
        String str11 = this.requiredCurrentGeoRegionId;
        int iHashCode26 = (iHashCode25 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool7 = this.isMustDo;
        int iHashCode27 = (iHashCode26 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.hasCapacityRemaining;
        return iHashCode27 + (bool8 != null ? bool8.hashCode() : 0);
    }

    @Nullable
    public final Boolean isAcceptingJoins() {
        return this.isAcceptingJoins;
    }

    @Nullable
    public final Boolean isMustDo() {
        return this.isMustDo;
    }

    @NotNull
    public String toString() {
        return "V3VirtualQueue(queueId=" + this.queueId + ", name=" + this.name + ", currentArrivingGroupStart=" + this.currentArrivingGroupStart + ", currentArrivingGroupEnd=" + this.currentArrivingGroupEnd + ", isAcceptingJoins=" + this.isAcceptingJoins + ", type=" + this.type + ", guestIdMode=" + this.guestIdMode + ", externalDefinitionId=" + this.externalDefinitionId + ", nextScheduledOpenTime=" + this.nextScheduledOpenTime + ", contentId=" + this.contentId + ", waitTimeMin=" + this.waitTimeMin + ", waitTimeMax=" + this.waitTimeMax + ", showQueueWaitTime=" + this.showQueueWaitTime + ", showPositionWaitTime=" + this.showPositionWaitTime + ", showQueueNowBoarding=" + this.showQueueNowBoarding + ", showPositionNowBoarding=" + this.showPositionNowBoarding + ", showRedeemBarcode=" + this.showRedeemBarcode + ", physicalWaitTime=" + this.physicalWaitTime + ", legalDisclaimer=" + this.legalDisclaimer + ", postedSummonReturnWindowMinutes=" + this.postedSummonReturnWindowMinutes + ", howToEnterMessage=" + this.howToEnterMessage + ", tabContentId=" + this.tabContentId + ", categoryContentId=" + this.categoryContentId + ", maxPartySize=" + this.maxPartySize + ", dayPhase=" + this.dayPhase + ", requiredCurrentGeoRegionId=" + this.requiredCurrentGeoRegionId + ", isMustDo=" + this.isMustDo + ", hasCapacityRemaining=" + this.hasCapacityRemaining + ")";
    }

    public V3VirtualQueue(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable QueueType queueType, @Nullable QueueGuestIdMode queueGuestIdMode, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Integer num3, @Nullable QueueLegalDisclaimer queueLegalDisclaimer, @Nullable Integer num4, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable Integer num5, @Nullable QueueDayPhase queueDayPhase, @Nullable String str11, @Nullable Boolean bool7, @Nullable Boolean bool8) {
        this.queueId = str;
        this.name = str2;
        this.currentArrivingGroupStart = num;
        this.currentArrivingGroupEnd = num2;
        this.isAcceptingJoins = bool;
        this.type = queueType;
        this.guestIdMode = queueGuestIdMode;
        this.externalDefinitionId = str3;
        this.nextScheduledOpenTime = str4;
        this.contentId = str5;
        this.waitTimeMin = str6;
        this.waitTimeMax = str7;
        this.showQueueWaitTime = bool2;
        this.showPositionWaitTime = bool3;
        this.showQueueNowBoarding = bool4;
        this.showPositionNowBoarding = bool5;
        this.showRedeemBarcode = bool6;
        this.physicalWaitTime = num3;
        this.legalDisclaimer = queueLegalDisclaimer;
        this.postedSummonReturnWindowMinutes = num4;
        this.howToEnterMessage = str8;
        this.tabContentId = str9;
        this.categoryContentId = str10;
        this.maxPartySize = num5;
        this.dayPhase = queueDayPhase;
        this.requiredCurrentGeoRegionId = str11;
        this.isMustDo = bool7;
        this.hasCapacityRemaining = bool8;
    }

    public /* synthetic */ V3VirtualQueue(String str, String str2, Integer num, Integer num2, Boolean bool, QueueType queueType, QueueGuestIdMode queueGuestIdMode, String str3, String str4, String str5, String str6, String str7, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Integer num3, QueueLegalDisclaimer queueLegalDisclaimer, Integer num4, String str8, String str9, String str10, Integer num5, QueueDayPhase queueDayPhase, String str11, Boolean bool7, Boolean bool8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : queueType, (i & 64) != 0 ? null : queueGuestIdMode, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : str6, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? null : bool2, (i & 8192) != 0 ? null : bool3, (i & 16384) != 0 ? null : bool4, (i & 32768) != 0 ? null : bool5, (i & 65536) != 0 ? null : bool6, (i & 131072) != 0 ? null : num3, (i & 262144) != 0 ? null : queueLegalDisclaimer, (i & 524288) != 0 ? null : num4, (i & 1048576) != 0 ? null : str8, (i & 2097152) != 0 ? null : str9, (i & 4194304) != 0 ? null : str10, (i & 8388608) != 0 ? null : num5, (i & 16777216) != 0 ? null : queueDayPhase, (i & 33554432) != 0 ? null : str11, (i & 67108864) != 0 ? null : bool7, (i & 134217728) != 0 ? null : bool8);
    }
}
