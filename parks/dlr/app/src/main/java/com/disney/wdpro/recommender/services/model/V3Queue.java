package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00108\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010>\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010A\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010D\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010E\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010F\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010G\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#Jþ\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020\t2\b\u0010K\u001a\u0004\u0018\u00010LHÖ\u0003J\t\u0010M\u001a\u00020\u0006HÖ\u0001J\t\u0010N\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 R\u0018\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\b\u0010#R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0018\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b(\u0010 R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b)\u0010 R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b-\u0010#R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0013\u0010#R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b/\u0010#R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0016\u0010#R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\u0017\u0010#\"\u0004\b0\u00101R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\u0018\u0010#\"\u0004\b2\u00101R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b3\u0010#¨\u0006O"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3Queue;", "Lcom/disney/wdpro/recommender/services/model/IQueue;", RecommenderServiceConstants.QUEUE_ID, "", ServicesConstants.NAME, "currentArrivingGroupStart", "", "currentArrivingGroupEnd", "isAcceptingJoins", "", "externalDefinitionId", "nextScheduledOpenTime", "contentId", "waitTime", "physicalWaitTime", "dayPhase", "Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;", "requiredCurrentGeoRegionId", "showRedeemBarcode", "isAcceptingPartyCreation", "nextScheduledPartyCreationOpenTime", "showDowntimeAlert", "isMustDo", "isUnavailable", "isJoined", "hasCapacityRemaining", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getQueueId", "()Ljava/lang/String;", "getName", "getCurrentArrivingGroupStart", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCurrentArrivingGroupEnd", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExternalDefinitionId", "getNextScheduledOpenTime", "getContentId", "getWaitTime", "getPhysicalWaitTime", "getDayPhase", "()Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;", "getRequiredCurrentGeoRegionId", "getShowRedeemBarcode", "getNextScheduledPartyCreationOpenTime", "getShowDowntimeAlert", "setUnavailable", "(Ljava/lang/Boolean;)V", "setJoined", "getHasCapacityRemaining", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/V3Queue;", "equals", "other", "", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3Queue implements IQueue {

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
    private final Boolean hasCapacityRemaining;

    @Nullable
    private final Boolean isAcceptingJoins;

    @Nullable
    private final Boolean isAcceptingPartyCreation;

    @Nullable
    private Boolean isJoined;

    @Nullable
    private final Boolean isMustDo;

    @Nullable
    private Boolean isUnavailable;

    @Nullable
    private final String name;

    @Nullable
    private final String nextScheduledOpenTime;

    @Nullable
    private final String nextScheduledPartyCreationOpenTime;

    @Nullable
    private final Integer physicalWaitTime;

    @Nullable
    private final String queueId;

    @Nullable
    private final String requiredCurrentGeoRegionId;

    @Nullable
    private final Boolean showDowntimeAlert;

    @Nullable
    private final Boolean showRedeemBarcode;

    @Nullable
    private final Integer waitTime;

    public V3Queue() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public static /* synthetic */ V3Queue copy$default(V3Queue v3Queue, String str, String str2, Integer num, Integer num2, Boolean bool, String str3, String str4, String str5, Integer num3, Integer num4, QueueDayPhase queueDayPhase, String str6, Boolean bool2, Boolean bool3, String str7, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, int i, Object obj) {
        Boolean bool9;
        Boolean bool10;
        String str8 = (i & 1) != 0 ? v3Queue.queueId : str;
        String str9 = (i & 2) != 0 ? v3Queue.name : str2;
        Integer num5 = (i & 4) != 0 ? v3Queue.currentArrivingGroupStart : num;
        Integer num6 = (i & 8) != 0 ? v3Queue.currentArrivingGroupEnd : num2;
        Boolean bool11 = (i & 16) != 0 ? v3Queue.isAcceptingJoins : bool;
        String str10 = (i & 32) != 0 ? v3Queue.externalDefinitionId : str3;
        String str11 = (i & 64) != 0 ? v3Queue.nextScheduledOpenTime : str4;
        String str12 = (i & 128) != 0 ? v3Queue.contentId : str5;
        Integer num7 = (i & 256) != 0 ? v3Queue.waitTime : num3;
        Integer num8 = (i & 512) != 0 ? v3Queue.physicalWaitTime : num4;
        QueueDayPhase queueDayPhase2 = (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? v3Queue.dayPhase : queueDayPhase;
        String str13 = (i & 2048) != 0 ? v3Queue.requiredCurrentGeoRegionId : str6;
        Boolean bool12 = (i & 4096) != 0 ? v3Queue.showRedeemBarcode : bool2;
        Boolean bool13 = (i & 8192) != 0 ? v3Queue.isAcceptingPartyCreation : bool3;
        String str14 = str8;
        String str15 = (i & 16384) != 0 ? v3Queue.nextScheduledPartyCreationOpenTime : str7;
        Boolean bool14 = (i & 32768) != 0 ? v3Queue.showDowntimeAlert : bool4;
        Boolean bool15 = (i & 65536) != 0 ? v3Queue.isMustDo : bool5;
        Boolean bool16 = (i & 131072) != 0 ? v3Queue.isUnavailable : bool6;
        Boolean bool17 = (i & 262144) != 0 ? v3Queue.isJoined : bool7;
        if ((i & 524288) != 0) {
            bool10 = bool17;
            bool9 = v3Queue.hasCapacityRemaining;
        } else {
            bool9 = bool8;
            bool10 = bool17;
        }
        return v3Queue.copy(str14, str9, num5, num6, bool11, str10, str11, str12, num7, num8, queueDayPhase2, str13, bool12, bool13, str15, bool14, bool15, bool16, bool10, bool9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getPhysicalWaitTime() {
        return this.physicalWaitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final QueueDayPhase getDayPhase() {
        return this.dayPhase;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRequiredCurrentGeoRegionId() {
        return this.requiredCurrentGeoRegionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getShowRedeemBarcode() {
        return this.showRedeemBarcode;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getIsAcceptingPartyCreation() {
        return this.isAcceptingPartyCreation;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getNextScheduledPartyCreationOpenTime() {
        return this.nextScheduledPartyCreationOpenTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getShowDowntimeAlert() {
        return this.showDowntimeAlert;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getIsMustDo() {
        return this.isMustDo;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getIsUnavailable() {
        return this.isUnavailable;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getIsJoined() {
        return this.isJoined;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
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
    public final String getExternalDefinitionId() {
        return this.externalDefinitionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNextScheduledOpenTime() {
        return this.nextScheduledOpenTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @NotNull
    public final V3Queue copy(@Nullable String queueId, @Nullable String name, @Nullable Integer currentArrivingGroupStart, @Nullable Integer currentArrivingGroupEnd, @Nullable Boolean isAcceptingJoins, @Nullable String externalDefinitionId, @Nullable String nextScheduledOpenTime, @Nullable String contentId, @Nullable Integer waitTime, @Nullable Integer physicalWaitTime, @Nullable QueueDayPhase dayPhase, @Nullable String requiredCurrentGeoRegionId, @Nullable Boolean showRedeemBarcode, @Nullable Boolean isAcceptingPartyCreation, @Nullable String nextScheduledPartyCreationOpenTime, @Nullable Boolean showDowntimeAlert, @Nullable Boolean isMustDo, @Nullable Boolean isUnavailable, @Nullable Boolean isJoined, @Nullable Boolean hasCapacityRemaining) {
        return new V3Queue(queueId, name, currentArrivingGroupStart, currentArrivingGroupEnd, isAcceptingJoins, externalDefinitionId, nextScheduledOpenTime, contentId, waitTime, physicalWaitTime, dayPhase, requiredCurrentGeoRegionId, showRedeemBarcode, isAcceptingPartyCreation, nextScheduledPartyCreationOpenTime, showDowntimeAlert, isMustDo, isUnavailable, isJoined, hasCapacityRemaining);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3Queue)) {
            return false;
        }
        V3Queue v3Queue = (V3Queue) other;
        return Intrinsics.areEqual(this.queueId, v3Queue.queueId) && Intrinsics.areEqual(this.name, v3Queue.name) && Intrinsics.areEqual(this.currentArrivingGroupStart, v3Queue.currentArrivingGroupStart) && Intrinsics.areEqual(this.currentArrivingGroupEnd, v3Queue.currentArrivingGroupEnd) && Intrinsics.areEqual(this.isAcceptingJoins, v3Queue.isAcceptingJoins) && Intrinsics.areEqual(this.externalDefinitionId, v3Queue.externalDefinitionId) && Intrinsics.areEqual(this.nextScheduledOpenTime, v3Queue.nextScheduledOpenTime) && Intrinsics.areEqual(this.contentId, v3Queue.contentId) && Intrinsics.areEqual(this.waitTime, v3Queue.waitTime) && Intrinsics.areEqual(this.physicalWaitTime, v3Queue.physicalWaitTime) && this.dayPhase == v3Queue.dayPhase && Intrinsics.areEqual(this.requiredCurrentGeoRegionId, v3Queue.requiredCurrentGeoRegionId) && Intrinsics.areEqual(this.showRedeemBarcode, v3Queue.showRedeemBarcode) && Intrinsics.areEqual(this.isAcceptingPartyCreation, v3Queue.isAcceptingPartyCreation) && Intrinsics.areEqual(this.nextScheduledPartyCreationOpenTime, v3Queue.nextScheduledPartyCreationOpenTime) && Intrinsics.areEqual(this.showDowntimeAlert, v3Queue.showDowntimeAlert) && Intrinsics.areEqual(this.isMustDo, v3Queue.isMustDo) && Intrinsics.areEqual(this.isUnavailable, v3Queue.isUnavailable) && Intrinsics.areEqual(this.isJoined, v3Queue.isJoined) && Intrinsics.areEqual(this.hasCapacityRemaining, v3Queue.hasCapacityRemaining);
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public String getContentId() {
        return this.contentId;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public Integer getCurrentArrivingGroupEnd() {
        return this.currentArrivingGroupEnd;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public Integer getCurrentArrivingGroupStart() {
        return this.currentArrivingGroupStart;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public QueueDayPhase getDayPhase() {
        return this.dayPhase;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public String getExternalDefinitionId() {
        return this.externalDefinitionId;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public Boolean getHasCapacityRemaining() {
        return this.hasCapacityRemaining;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public String getName() {
        return this.name;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public String getNextScheduledOpenTime() {
        return this.nextScheduledOpenTime;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public String getNextScheduledPartyCreationOpenTime() {
        return this.nextScheduledPartyCreationOpenTime;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public Integer getPhysicalWaitTime() {
        return this.physicalWaitTime;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public String getQueueId() {
        return this.queueId;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public String getRequiredCurrentGeoRegionId() {
        return this.requiredCurrentGeoRegionId;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public Boolean getShowDowntimeAlert() {
        return this.showDowntimeAlert;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public Boolean getShowRedeemBarcode() {
        return this.showRedeemBarcode;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public Integer getWaitTime() {
        return this.waitTime;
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
        String str3 = this.externalDefinitionId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nextScheduledOpenTime;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.contentId;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.waitTime;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.physicalWaitTime;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        QueueDayPhase queueDayPhase = this.dayPhase;
        int iHashCode11 = (iHashCode10 + (queueDayPhase == null ? 0 : queueDayPhase.hashCode())) * 31;
        String str6 = this.requiredCurrentGeoRegionId;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.showRedeemBarcode;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isAcceptingPartyCreation;
        int iHashCode14 = (iHashCode13 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str7 = this.nextScheduledPartyCreationOpenTime;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool4 = this.showDowntimeAlert;
        int iHashCode16 = (iHashCode15 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isMustDo;
        int iHashCode17 = (iHashCode16 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isUnavailable;
        int iHashCode18 = (iHashCode17 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.isJoined;
        int iHashCode19 = (iHashCode18 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.hasCapacityRemaining;
        return iHashCode19 + (bool8 != null ? bool8.hashCode() : 0);
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public Boolean isAcceptingJoins() {
        return this.isAcceptingJoins;
    }

    @Override // com.disney.wdpro.recommender.services.model.IQueue
    @Nullable
    public Boolean isAcceptingPartyCreation() {
        return this.isAcceptingPartyCreation;
    }

    @Nullable
    public final Boolean isJoined() {
        return this.isJoined;
    }

    @Nullable
    public final Boolean isMustDo() {
        return this.isMustDo;
    }

    @Nullable
    public final Boolean isUnavailable() {
        return this.isUnavailable;
    }

    public final void setJoined(@Nullable Boolean bool) {
        this.isJoined = bool;
    }

    public final void setUnavailable(@Nullable Boolean bool) {
        this.isUnavailable = bool;
    }

    @NotNull
    public String toString() {
        return "V3Queue(queueId=" + this.queueId + ", name=" + this.name + ", currentArrivingGroupStart=" + this.currentArrivingGroupStart + ", currentArrivingGroupEnd=" + this.currentArrivingGroupEnd + ", isAcceptingJoins=" + this.isAcceptingJoins + ", externalDefinitionId=" + this.externalDefinitionId + ", nextScheduledOpenTime=" + this.nextScheduledOpenTime + ", contentId=" + this.contentId + ", waitTime=" + this.waitTime + ", physicalWaitTime=" + this.physicalWaitTime + ", dayPhase=" + this.dayPhase + ", requiredCurrentGeoRegionId=" + this.requiredCurrentGeoRegionId + ", showRedeemBarcode=" + this.showRedeemBarcode + ", isAcceptingPartyCreation=" + this.isAcceptingPartyCreation + ", nextScheduledPartyCreationOpenTime=" + this.nextScheduledPartyCreationOpenTime + ", showDowntimeAlert=" + this.showDowntimeAlert + ", isMustDo=" + this.isMustDo + ", isUnavailable=" + this.isUnavailable + ", isJoined=" + this.isJoined + ", hasCapacityRemaining=" + this.hasCapacityRemaining + ")";
    }

    public V3Queue(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num3, @Nullable Integer num4, @Nullable QueueDayPhase queueDayPhase, @Nullable String str6, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable String str7, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8) {
        this.queueId = str;
        this.name = str2;
        this.currentArrivingGroupStart = num;
        this.currentArrivingGroupEnd = num2;
        this.isAcceptingJoins = bool;
        this.externalDefinitionId = str3;
        this.nextScheduledOpenTime = str4;
        this.contentId = str5;
        this.waitTime = num3;
        this.physicalWaitTime = num4;
        this.dayPhase = queueDayPhase;
        this.requiredCurrentGeoRegionId = str6;
        this.showRedeemBarcode = bool2;
        this.isAcceptingPartyCreation = bool3;
        this.nextScheduledPartyCreationOpenTime = str7;
        this.showDowntimeAlert = bool4;
        this.isMustDo = bool5;
        this.isUnavailable = bool6;
        this.isJoined = bool7;
        this.hasCapacityRemaining = bool8;
    }

    public /* synthetic */ V3Queue(String str, String str2, Integer num, Integer num2, Boolean bool, String str3, String str4, String str5, Integer num3, Integer num4, QueueDayPhase queueDayPhase, String str6, Boolean bool2, Boolean bool3, String str7, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : num3, (i & 512) != 0 ? null : num4, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : queueDayPhase, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : bool2, (i & 8192) != 0 ? null : bool3, (i & 16384) != 0 ? null : str7, (i & 32768) != 0 ? null : bool4, (i & 65536) != 0 ? null : bool5, (i & 131072) != 0 ? Boolean.FALSE : bool6, (i & 262144) != 0 ? Boolean.FALSE : bool7, (i & 524288) != 0 ? null : bool8);
    }
}
