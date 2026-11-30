package com.disney.wdpro.recommender.cms.reminder_cards;

import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderCardStatus;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderHeaderStatus;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderGpPurchaseReminderMappingData;", "", "headerState", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderHeaderStatus;", "cardMap", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderCardStatus;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderHeaderStatus;Ljava/util/Map;)V", "getHeaderState", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderHeaderStatus;", "getCardMap", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderGpPurchaseReminderMappingData {

    @NotNull
    private final Map<String, RecommenderCardStatus> cardMap;

    @Nullable
    private final RecommenderHeaderStatus headerState;

    public RecommenderGpPurchaseReminderMappingData(@Nullable RecommenderHeaderStatus recommenderHeaderStatus, @NotNull Map<String, RecommenderCardStatus> map) {
        Intrinsics.checkNotNullParameter(map, "cardMap");
        this.headerState = recommenderHeaderStatus;
        this.cardMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderGpPurchaseReminderMappingData copy$default(RecommenderGpPurchaseReminderMappingData recommenderGpPurchaseReminderMappingData, RecommenderHeaderStatus recommenderHeaderStatus, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            recommenderHeaderStatus = recommenderGpPurchaseReminderMappingData.headerState;
        }
        if ((i & 2) != 0) {
            map = recommenderGpPurchaseReminderMappingData.cardMap;
        }
        return recommenderGpPurchaseReminderMappingData.copy(recommenderHeaderStatus, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RecommenderHeaderStatus getHeaderState() {
        return this.headerState;
    }

    @NotNull
    public final Map<String, RecommenderCardStatus> component2() {
        return this.cardMap;
    }

    @NotNull
    public final RecommenderGpPurchaseReminderMappingData copy(@Nullable RecommenderHeaderStatus headerState, @NotNull Map<String, RecommenderCardStatus> cardMap) {
        Intrinsics.checkNotNullParameter(cardMap, "cardMap");
        return new RecommenderGpPurchaseReminderMappingData(headerState, cardMap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGpPurchaseReminderMappingData)) {
            return false;
        }
        RecommenderGpPurchaseReminderMappingData recommenderGpPurchaseReminderMappingData = (RecommenderGpPurchaseReminderMappingData) other;
        return Intrinsics.areEqual(this.headerState, recommenderGpPurchaseReminderMappingData.headerState) && Intrinsics.areEqual(this.cardMap, recommenderGpPurchaseReminderMappingData.cardMap);
    }

    @NotNull
    public final Map<String, RecommenderCardStatus> getCardMap() {
        return this.cardMap;
    }

    @Nullable
    public final RecommenderHeaderStatus getHeaderState() {
        return this.headerState;
    }

    public int hashCode() {
        RecommenderHeaderStatus recommenderHeaderStatus = this.headerState;
        return ((recommenderHeaderStatus == null ? 0 : recommenderHeaderStatus.hashCode()) * 31) + this.cardMap.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderGpPurchaseReminderMappingData(headerState=" + this.headerState + ", cardMap=" + this.cardMap + ")";
    }
}
