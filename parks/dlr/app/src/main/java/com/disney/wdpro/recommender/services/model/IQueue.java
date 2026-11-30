package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0005R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0005R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001cX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0005R\u0014\u0010!\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010R\u0014\u0010#\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0010R\u0014\u0010$\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0005R\u0014\u0010&\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0010R\u0014\u0010(\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0010¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/IQueue;", "", RecommenderServiceConstants.QUEUE_ID, "", "getQueueId", "()Ljava/lang/String;", ServicesConstants.NAME, "getName", "currentArrivingGroupStart", "", "getCurrentArrivingGroupStart", "()Ljava/lang/Integer;", "currentArrivingGroupEnd", "getCurrentArrivingGroupEnd", "isAcceptingJoins", "", "()Ljava/lang/Boolean;", "externalDefinitionId", "getExternalDefinitionId", "nextScheduledOpenTime", "getNextScheduledOpenTime", "contentId", "getContentId", "waitTime", "getWaitTime", "physicalWaitTime", "getPhysicalWaitTime", "dayPhase", "Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;", "getDayPhase", "()Lcom/disney/wdpro/recommender/services/model/QueueDayPhase;", "requiredCurrentGeoRegionId", "getRequiredCurrentGeoRegionId", "showRedeemBarcode", "getShowRedeemBarcode", "isAcceptingPartyCreation", "nextScheduledPartyCreationOpenTime", "getNextScheduledPartyCreationOpenTime", "showDowntimeAlert", "getShowDowntimeAlert", "hasCapacityRemaining", "getHasCapacityRemaining", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface IQueue {
    @Nullable
    String getContentId();

    @Nullable
    Integer getCurrentArrivingGroupEnd();

    @Nullable
    Integer getCurrentArrivingGroupStart();

    @Nullable
    QueueDayPhase getDayPhase();

    @Nullable
    String getExternalDefinitionId();

    @Nullable
    Boolean getHasCapacityRemaining();

    @Nullable
    String getName();

    @Nullable
    String getNextScheduledOpenTime();

    @Nullable
    String getNextScheduledPartyCreationOpenTime();

    @Nullable
    Integer getPhysicalWaitTime();

    @Nullable
    String getQueueId();

    @Nullable
    String getRequiredCurrentGeoRegionId();

    @Nullable
    Boolean getShowDowntimeAlert();

    @Nullable
    Boolean getShowRedeemBarcode();

    @Nullable
    Integer getWaitTime();

    @Nullable
    Boolean isAcceptingJoins();

    @Nullable
    Boolean isAcceptingPartyCreation();
}
