package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderRawTextConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J]\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006&"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderCardStatus;", "", "cardCTA", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderReminderCardCTA;", "cardDescription", "Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;", "cardHeader", "cardThumbnail", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "cardTypeIcon", "cardTypeText", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderReminderCardCTA;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;Ljava/util/Map;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;)V", "getCardCTA", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderReminderCardCTA;", "getCardDescription", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;", "getCardHeader", "getCardThumbnail", "()Ljava/util/Map;", "getCardTypeIcon", "()Ljava/lang/String;", "getCardTypeText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderCardStatus {

    @Nullable
    private final RecommenderReminderCardCTA cardCTA;

    @Nullable
    private final RecommenderRawTextConfig cardDescription;

    @Nullable
    private final RecommenderRawTextConfig cardHeader;

    @Nullable
    private final Map<String, MediaFileData> cardThumbnail;

    @Nullable
    private final String cardTypeIcon;

    @Nullable
    private final RecommenderRawTextConfig cardTypeText;

    public RecommenderCardStatus() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderCardStatus copy$default(RecommenderCardStatus recommenderCardStatus, RecommenderReminderCardCTA recommenderReminderCardCTA, RecommenderRawTextConfig recommenderRawTextConfig, RecommenderRawTextConfig recommenderRawTextConfig2, Map map, String str, RecommenderRawTextConfig recommenderRawTextConfig3, int i, Object obj) {
        if ((i & 1) != 0) {
            recommenderReminderCardCTA = recommenderCardStatus.cardCTA;
        }
        if ((i & 2) != 0) {
            recommenderRawTextConfig = recommenderCardStatus.cardDescription;
        }
        if ((i & 4) != 0) {
            recommenderRawTextConfig2 = recommenderCardStatus.cardHeader;
        }
        if ((i & 8) != 0) {
            map = recommenderCardStatus.cardThumbnail;
        }
        if ((i & 16) != 0) {
            str = recommenderCardStatus.cardTypeIcon;
        }
        if ((i & 32) != 0) {
            recommenderRawTextConfig3 = recommenderCardStatus.cardTypeText;
        }
        String str2 = str;
        RecommenderRawTextConfig recommenderRawTextConfig4 = recommenderRawTextConfig3;
        return recommenderCardStatus.copy(recommenderReminderCardCTA, recommenderRawTextConfig, recommenderRawTextConfig2, map, str2, recommenderRawTextConfig4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RecommenderReminderCardCTA getCardCTA() {
        return this.cardCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RecommenderRawTextConfig getCardDescription() {
        return this.cardDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RecommenderRawTextConfig getCardHeader() {
        return this.cardHeader;
    }

    @Nullable
    public final Map<String, MediaFileData> component4() {
        return this.cardThumbnail;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCardTypeIcon() {
        return this.cardTypeIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RecommenderRawTextConfig getCardTypeText() {
        return this.cardTypeText;
    }

    @NotNull
    public final RecommenderCardStatus copy(@Nullable RecommenderReminderCardCTA cardCTA, @Nullable RecommenderRawTextConfig cardDescription, @Nullable RecommenderRawTextConfig cardHeader, @Nullable Map<String, MediaFileData> cardThumbnail, @Nullable String cardTypeIcon, @Nullable RecommenderRawTextConfig cardTypeText) {
        return new RecommenderCardStatus(cardCTA, cardDescription, cardHeader, cardThumbnail, cardTypeIcon, cardTypeText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderCardStatus)) {
            return false;
        }
        RecommenderCardStatus recommenderCardStatus = (RecommenderCardStatus) other;
        return Intrinsics.areEqual(this.cardCTA, recommenderCardStatus.cardCTA) && Intrinsics.areEqual(this.cardDescription, recommenderCardStatus.cardDescription) && Intrinsics.areEqual(this.cardHeader, recommenderCardStatus.cardHeader) && Intrinsics.areEqual(this.cardThumbnail, recommenderCardStatus.cardThumbnail) && Intrinsics.areEqual(this.cardTypeIcon, recommenderCardStatus.cardTypeIcon) && Intrinsics.areEqual(this.cardTypeText, recommenderCardStatus.cardTypeText);
    }

    @Nullable
    public final RecommenderReminderCardCTA getCardCTA() {
        return this.cardCTA;
    }

    @Nullable
    public final RecommenderRawTextConfig getCardDescription() {
        return this.cardDescription;
    }

    @Nullable
    public final RecommenderRawTextConfig getCardHeader() {
        return this.cardHeader;
    }

    @Nullable
    public final Map<String, MediaFileData> getCardThumbnail() {
        return this.cardThumbnail;
    }

    @Nullable
    public final String getCardTypeIcon() {
        return this.cardTypeIcon;
    }

    @Nullable
    public final RecommenderRawTextConfig getCardTypeText() {
        return this.cardTypeText;
    }

    public int hashCode() {
        RecommenderReminderCardCTA recommenderReminderCardCTA = this.cardCTA;
        int iHashCode = (recommenderReminderCardCTA == null ? 0 : recommenderReminderCardCTA.hashCode()) * 31;
        RecommenderRawTextConfig recommenderRawTextConfig = this.cardDescription;
        int iHashCode2 = (iHashCode + (recommenderRawTextConfig == null ? 0 : recommenderRawTextConfig.hashCode())) * 31;
        RecommenderRawTextConfig recommenderRawTextConfig2 = this.cardHeader;
        int iHashCode3 = (iHashCode2 + (recommenderRawTextConfig2 == null ? 0 : recommenderRawTextConfig2.hashCode())) * 31;
        Map<String, MediaFileData> map = this.cardThumbnail;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.cardTypeIcon;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        RecommenderRawTextConfig recommenderRawTextConfig3 = this.cardTypeText;
        return iHashCode5 + (recommenderRawTextConfig3 != null ? recommenderRawTextConfig3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderCardStatus(cardCTA=" + this.cardCTA + ", cardDescription=" + this.cardDescription + ", cardHeader=" + this.cardHeader + ", cardThumbnail=" + this.cardThumbnail + ", cardTypeIcon=" + this.cardTypeIcon + ", cardTypeText=" + this.cardTypeText + ")";
    }

    public RecommenderCardStatus(@Nullable RecommenderReminderCardCTA recommenderReminderCardCTA, @Nullable RecommenderRawTextConfig recommenderRawTextConfig, @Nullable RecommenderRawTextConfig recommenderRawTextConfig2, @Nullable Map<String, MediaFileData> map, @Nullable String str, @Nullable RecommenderRawTextConfig recommenderRawTextConfig3) {
        this.cardCTA = recommenderReminderCardCTA;
        this.cardDescription = recommenderRawTextConfig;
        this.cardHeader = recommenderRawTextConfig2;
        this.cardThumbnail = map;
        this.cardTypeIcon = str;
        this.cardTypeText = recommenderRawTextConfig3;
    }

    public /* synthetic */ RecommenderCardStatus(RecommenderReminderCardCTA recommenderReminderCardCTA, RecommenderRawTextConfig recommenderRawTextConfig, RecommenderRawTextConfig recommenderRawTextConfig2, Map map, String str, RecommenderRawTextConfig recommenderRawTextConfig3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : recommenderReminderCardCTA, (i & 2) != 0 ? null : recommenderRawTextConfig, (i & 4) != 0 ? null : recommenderRawTextConfig2, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : recommenderRawTextConfig3);
    }
}
