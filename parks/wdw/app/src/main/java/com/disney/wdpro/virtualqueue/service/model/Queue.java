package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bd\b\u0007\u0018\u0000 \u008d\u00012\u00020\u0001:\u0002\u008d\u0001B\u0089\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0012\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030%\u0012\b\b\u0002\u0010&\u001a\u00020\u0012\u0012\b\b\u0002\u0010'\u001a\u00020\u0012\u0012\b\b\u0002\u0010(\u001a\u00020\u0006\u0012\b\b\u0002\u0010)\u001a\u00020*\u0012\b\b\u0002\u0010+\u001a\u00020\u0012\u0012\b\b\u0002\u0010,\u001a\u00020\u0012\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u0003\u0012\b\b\u0002\u0010/\u001a\u00020\u0012\u0012\b\b\u0002\u00100\u001a\u00020\u0012¢\u0006\u0004\b1\u00102R\u001c\u0010\u001a\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010\u0018\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00104\"\u0004\b8\u00106R\u001c\u0010\u0005\u001a\u00020\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010\u0007\u001a\u00020\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010:\"\u0004\b>\u0010<R\u001c\u0010\b\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00104\"\u0004\b@\u00106R\u001c\u0010\t\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u00104\"\u0004\bB\u00106R\u001c\u0010\u0014\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00104\"\u0004\bD\u00106R\u001c\u0010\u0019\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u00104\"\u0004\bF\u00106R\u001c\u0010\u0016\u001a\u00020\u00178FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010\u0004\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u00104\"\u0004\bL\u00106R\u001c\u0010\u0010\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u00104\"\u0004\bN\u00106R\u001c\u0010\u0015\u001a\u00020\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010:\"\u0004\bP\u0010<R\u001c\u0010\u000e\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u00104\"\u0004\bR\u00106R\u001c\u0010\u000f\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u00104\"\u0004\bT\u00106R\u001c\u0010\u0002\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u00104\"\u0004\bV\u00106R\u001c\u0010\u0011\u001a\u00020\u00128FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001c\u0010\u0013\u001a\u00020\u00128FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010X\"\u0004\b\\\u0010ZR\u001c\u0010\n\u001a\u00020\u000b8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001c\u0010\u001b\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u00104\"\u0004\bb\u00106R\u001c\u0010\u001c\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u00104\"\u0004\bd\u00106R\u001c\u0010\f\u001a\u00020\r8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u001c\u0010\u001e\u001a\u00020\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010:\"\u0004\bj\u0010<R\u001c\u0010\u001d\u001a\u00020\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010:\"\u0004\bl\u0010<R\u001c\u0010\u001f\u001a\u00020\u00128FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010X\"\u0004\bm\u0010ZR\u001c\u0010 \u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u00104\"\u0004\bo\u00106R\u001c\u0010!\u001a\u00020\"8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001c\u0010#\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u00104\"\u0004\bu\u00106R\"\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030%8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u001c\u0010&\u001a\u00020\u00128FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010X\"\u0004\b{\u0010ZR\u001c\u0010'\u001a\u00020\u00128FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010X\"\u0004\b}\u0010ZR\u001c\u0010(\u001a\u00020\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010:\"\u0004\b\u007f\u0010<R \u0010)\u001a\u00020*8FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001e\u0010+\u001a\u00020\u00128FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010X\"\u0005\b\u0085\u0001\u0010ZR\u001d\u0010,\u001a\u00020\u00128FX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b,\u0010X\"\u0005\b\u0086\u0001\u0010ZR\u001e\u0010-\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u00104\"\u0005\b\u0088\u0001\u00106R\u001e\u0010.\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u00104\"\u0005\b\u008a\u0001\u00106R\u001d\u0010/\u001a\u00020\u00128FX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b/\u0010X\"\u0005\b\u008b\u0001\u0010ZR\u001d\u00100\u001a\u00020\u00128FX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b0\u0010X\"\u0005\b\u008c\u0001\u0010Z¨\u0006\u008e\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "Ljava/io/Serializable;", VirtualQueueConstants.QUEUE_ID_PARAM, "", "name", "currentArrivingGroupStart", "", "currentArrivingGroupEnd", "currentArrivingGroupStartDisplayName", "currentArrivingGroupEndDisplayName", "state", "Lcom/disney/wdpro/virtualqueue/service/model/QueueState;", "type", "Lcom/disney/wdpro/virtualqueue/service/model/QueueType;", "postedWaitTime", "postedWaitTimeTts", "postedQueueStatus", "showPostedWaitTimeOnHub", "", "showPostedWaitTimeOnConfirmation", "externalDefinitionId", "postedSummonReturnWindowMinutes", "legalDisclaimer", "Lcom/disney/wdpro/virtualqueue/service/model/QueueLegalDisclaimer;", VirtualQueueConstants.CONTENT_ID, "howToEnterMessage", "categoryContentId", "tabContentId", "thumbIcon", "waitTimeMin", "waitTimeMax", "isAcceptingJoins", "nextScheduledOpenTime", "dayPhase", "Lcom/disney/wdpro/virtualqueue/service/model/QueueDayPhase;", "requiredCurrentGeoRegionId", "requiredCurrentGeoRegionIds", "", "showRedeemBarcode", "showGetDirections", "maxPartySize", "guestIdMode", "Lcom/disney/wdpro/virtualqueue/service/model/QueueGuestIdMode;", "showDowntimeAlert", "isAcceptingPartyCreation", "nextScheduledPartyCreationOpenTime", "joinWindowIdHash", "isPlanningPartyPreselectionEnabled", "isEarlyPartyCreationEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/QueueState;Lcom/disney/wdpro/virtualqueue/service/model/QueueType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ILcom/disney/wdpro/virtualqueue/service/model/QueueLegalDisclaimer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/QueueDayPhase;Ljava/lang/String;Ljava/util/List;ZZILcom/disney/wdpro/virtualqueue/service/model/QueueGuestIdMode;ZZLjava/lang/String;Ljava/lang/String;ZZ)V", "getCategoryContentId", "()Ljava/lang/String;", "setCategoryContentId", "(Ljava/lang/String;)V", "getContentId", "setContentId", "getCurrentArrivingGroupStart", "()I", "setCurrentArrivingGroupStart", "(I)V", "getCurrentArrivingGroupEnd", "setCurrentArrivingGroupEnd", "getCurrentArrivingGroupStartDisplayName", "setCurrentArrivingGroupStartDisplayName", "getCurrentArrivingGroupEndDisplayName", "setCurrentArrivingGroupEndDisplayName", "getExternalDefinitionId", "setExternalDefinitionId", "getHowToEnterMessage", "setHowToEnterMessage", "getLegalDisclaimer", "()Lcom/disney/wdpro/virtualqueue/service/model/QueueLegalDisclaimer;", "setLegalDisclaimer", "(Lcom/disney/wdpro/virtualqueue/service/model/QueueLegalDisclaimer;)V", "getName", "setName", "getPostedQueueStatus", "setPostedQueueStatus", "getPostedSummonReturnWindowMinutes", "setPostedSummonReturnWindowMinutes", "getPostedWaitTime", "setPostedWaitTime", "getPostedWaitTimeTts", "setPostedWaitTimeTts", "getQueueId", "setQueueId", "getShowPostedWaitTimeOnHub", "()Z", "setShowPostedWaitTimeOnHub", "(Z)V", "getShowPostedWaitTimeOnConfirmation", "setShowPostedWaitTimeOnConfirmation", "getState", "()Lcom/disney/wdpro/virtualqueue/service/model/QueueState;", "setState", "(Lcom/disney/wdpro/virtualqueue/service/model/QueueState;)V", "getTabContentId", "setTabContentId", "getThumbIcon", "setThumbIcon", "getType", "()Lcom/disney/wdpro/virtualqueue/service/model/QueueType;", "setType", "(Lcom/disney/wdpro/virtualqueue/service/model/QueueType;)V", "getWaitTimeMax", "setWaitTimeMax", "getWaitTimeMin", "setWaitTimeMin", "setAcceptingJoins", "getNextScheduledOpenTime", "setNextScheduledOpenTime", "getDayPhase", "()Lcom/disney/wdpro/virtualqueue/service/model/QueueDayPhase;", "setDayPhase", "(Lcom/disney/wdpro/virtualqueue/service/model/QueueDayPhase;)V", "getRequiredCurrentGeoRegionId", "setRequiredCurrentGeoRegionId", "getRequiredCurrentGeoRegionIds", "()Ljava/util/List;", "setRequiredCurrentGeoRegionIds", "(Ljava/util/List;)V", "getShowRedeemBarcode", "setShowRedeemBarcode", "getShowGetDirections", "setShowGetDirections", "getMaxPartySize", "setMaxPartySize", "getGuestIdMode", "()Lcom/disney/wdpro/virtualqueue/service/model/QueueGuestIdMode;", "setGuestIdMode", "(Lcom/disney/wdpro/virtualqueue/service/model/QueueGuestIdMode;)V", "getShowDowntimeAlert", "setShowDowntimeAlert", "setAcceptingPartyCreation", "getNextScheduledPartyCreationOpenTime", "setNextScheduledPartyCreationOpenTime", "getJoinWindowIdHash", "setJoinWindowIdHash", "setPlanningPartyPreselectionEnabled", "setEarlyPartyCreationEnabled", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Queue implements Serializable {
    public static final int NO_GROUP_NUMBER_PROVIDED = -1;

    @NotNull
    private String categoryContentId;

    @NotNull
    private String contentId;
    private int currentArrivingGroupEnd;

    @NotNull
    private String currentArrivingGroupEndDisplayName;
    private int currentArrivingGroupStart;

    @NotNull
    private String currentArrivingGroupStartDisplayName;

    @NotNull
    private QueueDayPhase dayPhase;

    @NotNull
    private String externalDefinitionId;

    @NotNull
    private QueueGuestIdMode guestIdMode;

    @NotNull
    private String howToEnterMessage;
    private boolean isAcceptingJoins;
    private boolean isAcceptingPartyCreation;
    private boolean isEarlyPartyCreationEnabled;
    private boolean isPlanningPartyPreselectionEnabled;

    @NotNull
    private String joinWindowIdHash;

    @NotNull
    private QueueLegalDisclaimer legalDisclaimer;
    private int maxPartySize;

    @NotNull
    private String name;

    @NotNull
    private String nextScheduledOpenTime;

    @NotNull
    private String nextScheduledPartyCreationOpenTime;

    @NotNull
    private String postedQueueStatus;
    private int postedSummonReturnWindowMinutes;

    @NotNull
    private String postedWaitTime;

    @NotNull
    private String postedWaitTimeTts;

    @NotNull
    private String queueId;

    @NotNull
    private String requiredCurrentGeoRegionId;

    @NotNull
    private List<String> requiredCurrentGeoRegionIds;
    private boolean showDowntimeAlert;
    private boolean showGetDirections;
    private boolean showPostedWaitTimeOnConfirmation;
    private boolean showPostedWaitTimeOnHub;
    private boolean showRedeemBarcode;

    @NotNull
    private QueueState state;

    @NotNull
    private String tabContentId;

    @NotNull
    private String thumbIcon;

    @NotNull
    private QueueType type;
    private int waitTimeMax;
    private int waitTimeMin;
    public static final int $stable = 8;

    public Queue() {
        this(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
    }

    @NotNull
    public final String getCategoryContentId() {
        String str = this.categoryContentId;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getContentId() {
        String str = this.contentId;
        return str == null ? "" : str;
    }

    public final int getCurrentArrivingGroupEnd() {
        return this.currentArrivingGroupEnd;
    }

    @NotNull
    public final String getCurrentArrivingGroupEndDisplayName() {
        String str = this.currentArrivingGroupEndDisplayName;
        return str == null ? "" : str;
    }

    public final int getCurrentArrivingGroupStart() {
        return this.currentArrivingGroupStart;
    }

    @NotNull
    public final String getCurrentArrivingGroupStartDisplayName() {
        String str = this.currentArrivingGroupStartDisplayName;
        return str == null ? "" : str;
    }

    @NotNull
    public final QueueDayPhase getDayPhase() {
        QueueDayPhase queueDayPhase = this.dayPhase;
        return queueDayPhase == null ? QueueDayPhase.PRE_OPEN : queueDayPhase;
    }

    @NotNull
    public final String getExternalDefinitionId() {
        String str = this.externalDefinitionId;
        return str == null ? "" : str;
    }

    @NotNull
    public final QueueGuestIdMode getGuestIdMode() {
        QueueGuestIdMode queueGuestIdMode = this.guestIdMode;
        return queueGuestIdMode == null ? QueueGuestIdMode.IDENTIFIED : queueGuestIdMode;
    }

    @NotNull
    public final String getHowToEnterMessage() {
        String str = this.howToEnterMessage;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getJoinWindowIdHash() {
        String str = this.joinWindowIdHash;
        return str == null ? "" : str;
    }

    @NotNull
    public final QueueLegalDisclaimer getLegalDisclaimer() {
        QueueLegalDisclaimer queueLegalDisclaimer = this.legalDisclaimer;
        return queueLegalDisclaimer == null ? new QueueLegalDisclaimer(false, false, false, null, 15, null) : queueLegalDisclaimer;
    }

    public final int getMaxPartySize() {
        return this.maxPartySize;
    }

    @NotNull
    public final String getName() {
        String str = this.name;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getNextScheduledOpenTime() {
        String str = this.nextScheduledOpenTime;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getNextScheduledPartyCreationOpenTime() {
        String str = this.nextScheduledPartyCreationOpenTime;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getPostedQueueStatus() {
        String str = this.postedQueueStatus;
        return str == null ? "" : str;
    }

    public final int getPostedSummonReturnWindowMinutes() {
        return this.postedSummonReturnWindowMinutes;
    }

    @NotNull
    public final String getPostedWaitTime() {
        String str = this.postedWaitTime;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getPostedWaitTimeTts() {
        String str = this.postedWaitTimeTts;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getQueueId() {
        String str = this.queueId;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getRequiredCurrentGeoRegionId() {
        String str = this.requiredCurrentGeoRegionId;
        return str == null ? "" : str;
    }

    @NotNull
    public final List<String> getRequiredCurrentGeoRegionIds() {
        List<String> list = this.requiredCurrentGeoRegionIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final boolean getShowDowntimeAlert() {
        return this.showDowntimeAlert;
    }

    public final boolean getShowGetDirections() {
        return this.showGetDirections;
    }

    public final boolean getShowPostedWaitTimeOnConfirmation() {
        return this.showPostedWaitTimeOnConfirmation;
    }

    public final boolean getShowPostedWaitTimeOnHub() {
        return this.showPostedWaitTimeOnHub;
    }

    public final boolean getShowRedeemBarcode() {
        return this.showRedeemBarcode;
    }

    @NotNull
    public final QueueState getState() {
        QueueState queueState = this.state;
        return queueState == null ? QueueState.CLOSED : queueState;
    }

    @NotNull
    public final String getTabContentId() {
        String str = this.tabContentId;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getThumbIcon() {
        String str = this.thumbIcon;
        return str == null ? "" : str;
    }

    @NotNull
    public final QueueType getType() {
        QueueType queueType = this.type;
        return queueType == null ? QueueType.BOARDING_GROUP : queueType;
    }

    public final int getWaitTimeMax() {
        return this.waitTimeMax;
    }

    public final int getWaitTimeMin() {
        return this.waitTimeMin;
    }

    /* JADX INFO: renamed from: isAcceptingJoins, reason: from getter */
    public final boolean getIsAcceptingJoins() {
        return this.isAcceptingJoins;
    }

    /* JADX INFO: renamed from: isAcceptingPartyCreation, reason: from getter */
    public final boolean getIsAcceptingPartyCreation() {
        return this.isAcceptingPartyCreation;
    }

    /* JADX INFO: renamed from: isEarlyPartyCreationEnabled, reason: from getter */
    public final boolean getIsEarlyPartyCreationEnabled() {
        return this.isEarlyPartyCreationEnabled;
    }

    /* JADX INFO: renamed from: isPlanningPartyPreselectionEnabled, reason: from getter */
    public final boolean getIsPlanningPartyPreselectionEnabled() {
        return this.isPlanningPartyPreselectionEnabled;
    }

    public final void setAcceptingJoins(boolean z) {
        this.isAcceptingJoins = z;
    }

    public final void setAcceptingPartyCreation(boolean z) {
        this.isAcceptingPartyCreation = z;
    }

    public final void setCategoryContentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.categoryContentId = str;
    }

    public final void setContentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentId = str;
    }

    public final void setCurrentArrivingGroupEnd(int i) {
        this.currentArrivingGroupEnd = i;
    }

    public final void setCurrentArrivingGroupEndDisplayName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentArrivingGroupEndDisplayName = str;
    }

    public final void setCurrentArrivingGroupStart(int i) {
        this.currentArrivingGroupStart = i;
    }

    public final void setCurrentArrivingGroupStartDisplayName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentArrivingGroupStartDisplayName = str;
    }

    public final void setDayPhase(@NotNull QueueDayPhase queueDayPhase) {
        Intrinsics.checkNotNullParameter(queueDayPhase, "<set-?>");
        this.dayPhase = queueDayPhase;
    }

    public final void setEarlyPartyCreationEnabled(boolean z) {
        this.isEarlyPartyCreationEnabled = z;
    }

    public final void setExternalDefinitionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.externalDefinitionId = str;
    }

    public final void setGuestIdMode(@NotNull QueueGuestIdMode queueGuestIdMode) {
        Intrinsics.checkNotNullParameter(queueGuestIdMode, "<set-?>");
        this.guestIdMode = queueGuestIdMode;
    }

    public final void setHowToEnterMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToEnterMessage = str;
    }

    public final void setJoinWindowIdHash(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.joinWindowIdHash = str;
    }

    public final void setLegalDisclaimer(@NotNull QueueLegalDisclaimer queueLegalDisclaimer) {
        Intrinsics.checkNotNullParameter(queueLegalDisclaimer, "<set-?>");
        this.legalDisclaimer = queueLegalDisclaimer;
    }

    public final void setMaxPartySize(int i) {
        this.maxPartySize = i;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setNextScheduledOpenTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextScheduledOpenTime = str;
    }

    public final void setNextScheduledPartyCreationOpenTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextScheduledPartyCreationOpenTime = str;
    }

    public final void setPlanningPartyPreselectionEnabled(boolean z) {
        this.isPlanningPartyPreselectionEnabled = z;
    }

    public final void setPostedQueueStatus(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.postedQueueStatus = str;
    }

    public final void setPostedSummonReturnWindowMinutes(int i) {
        this.postedSummonReturnWindowMinutes = i;
    }

    public final void setPostedWaitTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.postedWaitTime = str;
    }

    public final void setPostedWaitTimeTts(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.postedWaitTimeTts = str;
    }

    public final void setQueueId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.queueId = str;
    }

    public final void setRequiredCurrentGeoRegionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requiredCurrentGeoRegionId = str;
    }

    public final void setRequiredCurrentGeoRegionIds(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.requiredCurrentGeoRegionIds = list;
    }

    public final void setShowDowntimeAlert(boolean z) {
        this.showDowntimeAlert = z;
    }

    public final void setShowGetDirections(boolean z) {
        this.showGetDirections = z;
    }

    public final void setShowPostedWaitTimeOnConfirmation(boolean z) {
        this.showPostedWaitTimeOnConfirmation = z;
    }

    public final void setShowPostedWaitTimeOnHub(boolean z) {
        this.showPostedWaitTimeOnHub = z;
    }

    public final void setShowRedeemBarcode(boolean z) {
        this.showRedeemBarcode = z;
    }

    public final void setState(@NotNull QueueState queueState) {
        Intrinsics.checkNotNullParameter(queueState, "<set-?>");
        this.state = queueState;
    }

    public final void setTabContentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabContentId = str;
    }

    public final void setThumbIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.thumbIcon = str;
    }

    public final void setType(@NotNull QueueType queueType) {
        Intrinsics.checkNotNullParameter(queueType, "<set-?>");
        this.type = queueType;
    }

    public final void setWaitTimeMax(int i) {
        this.waitTimeMax = i;
    }

    public final void setWaitTimeMin(int i) {
        this.waitTimeMin = i;
    }

    public Queue(@NotNull String str, @NotNull String str2, int i, int i2, @NotNull String str3, @NotNull String str4, @NotNull QueueState queueState, @NotNull QueueType queueType, @NotNull String str5, @NotNull String str6, @NotNull String str7, boolean z, boolean z2, @NotNull String str8, int i3, @NotNull QueueLegalDisclaimer queueLegalDisclaimer, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, int i4, int i5, boolean z3, @NotNull String str14, @NotNull QueueDayPhase queueDayPhase, @NotNull String str15, @NotNull List<String> list, boolean z4, boolean z5, int i6, @NotNull QueueGuestIdMode queueGuestIdMode, boolean z6, boolean z7, @NotNull String str16, @NotNull String str17, boolean z8, boolean z9) {
        Intrinsics.checkNotNullParameter(str, VirtualQueueConstants.QUEUE_ID_PARAM);
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "currentArrivingGroupStartDisplayName");
        Intrinsics.checkNotNullParameter(str4, "currentArrivingGroupEndDisplayName");
        Intrinsics.checkNotNullParameter(queueState, "state");
        Intrinsics.checkNotNullParameter(queueType, "type");
        Intrinsics.checkNotNullParameter(str5, "postedWaitTime");
        Intrinsics.checkNotNullParameter(str6, "postedWaitTimeTts");
        Intrinsics.checkNotNullParameter(str7, "postedQueueStatus");
        Intrinsics.checkNotNullParameter(str8, "externalDefinitionId");
        Intrinsics.checkNotNullParameter(queueLegalDisclaimer, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(str9, VirtualQueueConstants.CONTENT_ID);
        Intrinsics.checkNotNullParameter(str10, "howToEnterMessage");
        Intrinsics.checkNotNullParameter(str11, "categoryContentId");
        Intrinsics.checkNotNullParameter(str12, "tabContentId");
        Intrinsics.checkNotNullParameter(str13, "thumbIcon");
        Intrinsics.checkNotNullParameter(str14, "nextScheduledOpenTime");
        Intrinsics.checkNotNullParameter(queueDayPhase, "dayPhase");
        Intrinsics.checkNotNullParameter(str15, "requiredCurrentGeoRegionId");
        Intrinsics.checkNotNullParameter(list, "requiredCurrentGeoRegionIds");
        Intrinsics.checkNotNullParameter(queueGuestIdMode, "guestIdMode");
        Intrinsics.checkNotNullParameter(str16, "nextScheduledPartyCreationOpenTime");
        Intrinsics.checkNotNullParameter(str17, "joinWindowIdHash");
        this.categoryContentId = str11;
        this.contentId = str9;
        this.currentArrivingGroupStart = i;
        this.currentArrivingGroupEnd = i2;
        this.currentArrivingGroupStartDisplayName = str3;
        this.currentArrivingGroupEndDisplayName = str4;
        this.externalDefinitionId = str8;
        this.howToEnterMessage = str10;
        this.legalDisclaimer = queueLegalDisclaimer;
        this.name = str2;
        this.postedQueueStatus = str7;
        this.postedSummonReturnWindowMinutes = i3;
        this.postedWaitTime = str5;
        this.postedWaitTimeTts = str6;
        this.queueId = str;
        this.showPostedWaitTimeOnHub = z;
        this.showPostedWaitTimeOnConfirmation = z2;
        this.state = queueState;
        this.tabContentId = str12;
        this.thumbIcon = str13;
        this.type = queueType;
        this.waitTimeMax = i5;
        this.waitTimeMin = i4;
        this.isAcceptingJoins = z3;
        this.nextScheduledOpenTime = str14;
        this.dayPhase = queueDayPhase;
        this.requiredCurrentGeoRegionId = str15;
        this.requiredCurrentGeoRegionIds = list;
        this.showRedeemBarcode = z4;
        this.showGetDirections = z5;
        this.maxPartySize = i6;
        this.guestIdMode = queueGuestIdMode;
        this.showDowntimeAlert = z6;
        this.isAcceptingPartyCreation = z7;
        this.nextScheduledPartyCreationOpenTime = str16;
        this.joinWindowIdHash = str17;
        this.isPlanningPartyPreselectionEnabled = z8;
        this.isEarlyPartyCreationEnabled = z9;
    }

    public /* synthetic */ Queue(String str, String str2, int i, int i2, String str3, String str4, QueueState queueState, QueueType queueType, String str5, String str6, String str7, boolean z, boolean z2, String str8, int i3, QueueLegalDisclaimer queueLegalDisclaimer, String str9, String str10, String str11, String str12, String str13, int i4, int i5, boolean z3, String str14, QueueDayPhase queueDayPhase, String str15, List list, boolean z4, boolean z5, int i6, QueueGuestIdMode queueGuestIdMode, boolean z6, boolean z7, String str16, String str17, boolean z8, boolean z9, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? -1 : i, (i7 & 8) == 0 ? i2 : -1, (i7 & 16) != 0 ? "" : str3, (i7 & 32) != 0 ? "" : str4, (i7 & 64) != 0 ? QueueState.CLOSED : queueState, (i7 & 128) != 0 ? QueueType.BOARDING_GROUP : queueType, (i7 & 256) != 0 ? "" : str5, (i7 & 512) != 0 ? "" : str6, (i7 & 1024) != 0 ? "" : str7, (i7 & 2048) != 0 ? false : z, (i7 & 4096) != 0 ? false : z2, (i7 & 8192) != 0 ? "" : str8, (i7 & 16384) != 0 ? 0 : i3, (i7 & 32768) != 0 ? new QueueLegalDisclaimer(false, false, false, null, 15, null) : queueLegalDisclaimer, (i7 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? "" : str9, (i7 & 131072) != 0 ? "" : str10, (i7 & 262144) != 0 ? "" : str11, (i7 & 524288) != 0 ? "" : str12, (i7 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? "" : str13, (i7 & 2097152) != 0 ? 0 : i4, (i7 & 4194304) != 0 ? 0 : i5, (i7 & 8388608) != 0 ? false : z3, (i7 & 16777216) != 0 ? "" : str14, (i7 & 33554432) != 0 ? QueueDayPhase.PRE_OPEN : queueDayPhase, (i7 & 67108864) != 0 ? "" : str15, (i7 & 134217728) != 0 ? CollectionsKt.emptyList() : list, (i7 & 268435456) != 0 ? false : z4, (i7 & 536870912) != 0 ? false : z5, (i7 & 1073741824) != 0 ? 0 : i6, (i7 & Integer.MIN_VALUE) != 0 ? QueueGuestIdMode.IDENTIFIED : queueGuestIdMode, (i8 & 1) != 0 ? false : z6, (i8 & 2) != 0 ? false : z7, (i8 & 4) != 0 ? "" : str16, (i8 & 8) == 0 ? str17 : "", (i8 & 16) != 0 ? false : z8, (i8 & 32) != 0 ? false : z9);
    }
}
