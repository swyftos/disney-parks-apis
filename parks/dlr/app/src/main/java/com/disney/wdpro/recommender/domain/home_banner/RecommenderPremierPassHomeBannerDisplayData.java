package com.disney.wdpro.recommender.domain.home_banner;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001f !\"#B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;", "", "datesWithPremierPass", "", "", "closestPremierPasses", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$RecommenderClosestPremierPass;", "dateType", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$DateType;", "momentType", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$MomentType;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$DateType;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$MomentType;)V", "getDatesWithPremierPass", "()Ljava/util/List;", "getClosestPremierPasses", "getDateType", "()Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$DateType;", "getMomentType", "()Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$MomentType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RecommenderClosestPremierPass", "ProductContentId", "RedemptionStatus", "DateType", "MomentType", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPremierPassHomeBannerDisplayData {
    public static final int $stable = 8;

    @NotNull
    private final List<RecommenderClosestPremierPass> closestPremierPasses;

    @NotNull
    private final DateType dateType;

    @NotNull
    private final List<String> datesWithPremierPass;

    @NotNull
    private final MomentType momentType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$DateType;", "", "<init>", "(Ljava/lang/String;I)V", "MULTI_DAY", "SINGLE_DAY", "UNKNOWN", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DateType {
        MULTI_DAY,
        SINGLE_DAY,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DateType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$MomentType;", "", "<init>", "(Ljava/lang/String;I)V", "DAY_OF", "PRE_ARRIVAL", "UNKNOWN", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MomentType {
        DAY_OF,
        PRE_ARRIVAL,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MomentType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$ProductContentId;", "", "<init>", "(Ljava/lang/String;I)V", "MULTI_PARKS", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", RecommenderConstants.RESERVATION_TYPE_CALIFORNIA_ADVENTURE_PARK, "UNKNOWN", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ProductContentId {
        MULTI_PARKS,
        MAGIC_KINGDOM,
        EPCOT,
        HOLLYWOOD_STUDIOS,
        ANIMAL_KINGDOM,
        DISNEYLAND,
        CALIFORNIA_ADVENTURE_PARK,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ProductContentId> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$RecommenderClosestPremierPass;", "", "productContentId", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$ProductContentId;", RecommenderConstants.PRODUCT_ID, "", "redemptionStatus", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$RedemptionStatus;", "<init>", "(Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$ProductContentId;Ljava/lang/String;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$RedemptionStatus;)V", "getProductContentId", "()Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$ProductContentId;", "getProductId", "()Ljava/lang/String;", "getRedemptionStatus", "()Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$RedemptionStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecommenderClosestPremierPass {
        public static final int $stable = 0;

        @NotNull
        private final ProductContentId productContentId;

        @NotNull
        private final String productId;

        @NotNull
        private final RedemptionStatus redemptionStatus;

        public RecommenderClosestPremierPass(@NotNull ProductContentId productContentId, @NotNull String str, @NotNull RedemptionStatus redemptionStatus) {
            Intrinsics.checkNotNullParameter(productContentId, "productContentId");
            Intrinsics.checkNotNullParameter(str, RecommenderConstants.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(redemptionStatus, "redemptionStatus");
            this.productContentId = productContentId;
            this.productId = str;
            this.redemptionStatus = redemptionStatus;
        }

        public static /* synthetic */ RecommenderClosestPremierPass copy$default(RecommenderClosestPremierPass recommenderClosestPremierPass, ProductContentId productContentId, String str, RedemptionStatus redemptionStatus, int i, Object obj) {
            if ((i & 1) != 0) {
                productContentId = recommenderClosestPremierPass.productContentId;
            }
            if ((i & 2) != 0) {
                str = recommenderClosestPremierPass.productId;
            }
            if ((i & 4) != 0) {
                redemptionStatus = recommenderClosestPremierPass.redemptionStatus;
            }
            return recommenderClosestPremierPass.copy(productContentId, str, redemptionStatus);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProductContentId getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final RedemptionStatus getRedemptionStatus() {
            return this.redemptionStatus;
        }

        @NotNull
        public final RecommenderClosestPremierPass copy(@NotNull ProductContentId productContentId, @NotNull String productId, @NotNull RedemptionStatus redemptionStatus) {
            Intrinsics.checkNotNullParameter(productContentId, "productContentId");
            Intrinsics.checkNotNullParameter(productId, RecommenderConstants.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(redemptionStatus, "redemptionStatus");
            return new RecommenderClosestPremierPass(productContentId, productId, redemptionStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommenderClosestPremierPass)) {
                return false;
            }
            RecommenderClosestPremierPass recommenderClosestPremierPass = (RecommenderClosestPremierPass) other;
            return this.productContentId == recommenderClosestPremierPass.productContentId && Intrinsics.areEqual(this.productId, recommenderClosestPremierPass.productId) && this.redemptionStatus == recommenderClosestPremierPass.redemptionStatus;
        }

        @NotNull
        public final ProductContentId getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final RedemptionStatus getRedemptionStatus() {
            return this.redemptionStatus;
        }

        public int hashCode() {
            return (((this.productContentId.hashCode() * 31) + this.productId.hashCode()) * 31) + this.redemptionStatus.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommenderClosestPremierPass(productContentId=" + this.productContentId + ", productId=" + this.productId + ", redemptionStatus=" + this.redemptionStatus + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData$RedemptionStatus;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETELY_REDEEMED", "PARTIALLY_REDEEMED", "NOT_REDEEMED", "UNKNOWN", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum RedemptionStatus {
        COMPLETELY_REDEEMED,
        PARTIALLY_REDEEMED,
        NOT_REDEEMED,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<RedemptionStatus> getEntries() {
            return $ENTRIES;
        }
    }

    public RecommenderPremierPassHomeBannerDisplayData(@NotNull List<String> list, @NotNull List<RecommenderClosestPremierPass> list2, @NotNull DateType dateType, @NotNull MomentType momentType) {
        Intrinsics.checkNotNullParameter(list, "datesWithPremierPass");
        Intrinsics.checkNotNullParameter(list2, "closestPremierPasses");
        Intrinsics.checkNotNullParameter(dateType, "dateType");
        Intrinsics.checkNotNullParameter(momentType, "momentType");
        this.datesWithPremierPass = list;
        this.closestPremierPasses = list2;
        this.dateType = dateType;
        this.momentType = momentType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderPremierPassHomeBannerDisplayData copy$default(RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData, List list, List list2, DateType dateType, MomentType momentType, int i, Object obj) {
        if ((i & 1) != 0) {
            list = recommenderPremierPassHomeBannerDisplayData.datesWithPremierPass;
        }
        if ((i & 2) != 0) {
            list2 = recommenderPremierPassHomeBannerDisplayData.closestPremierPasses;
        }
        if ((i & 4) != 0) {
            dateType = recommenderPremierPassHomeBannerDisplayData.dateType;
        }
        if ((i & 8) != 0) {
            momentType = recommenderPremierPassHomeBannerDisplayData.momentType;
        }
        return recommenderPremierPassHomeBannerDisplayData.copy(list, list2, dateType, momentType);
    }

    @NotNull
    public final List<String> component1() {
        return this.datesWithPremierPass;
    }

    @NotNull
    public final List<RecommenderClosestPremierPass> component2() {
        return this.closestPremierPasses;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DateType getDateType() {
        return this.dateType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MomentType getMomentType() {
        return this.momentType;
    }

    @NotNull
    public final RecommenderPremierPassHomeBannerDisplayData copy(@NotNull List<String> datesWithPremierPass, @NotNull List<RecommenderClosestPremierPass> closestPremierPasses, @NotNull DateType dateType, @NotNull MomentType momentType) {
        Intrinsics.checkNotNullParameter(datesWithPremierPass, "datesWithPremierPass");
        Intrinsics.checkNotNullParameter(closestPremierPasses, "closestPremierPasses");
        Intrinsics.checkNotNullParameter(dateType, "dateType");
        Intrinsics.checkNotNullParameter(momentType, "momentType");
        return new RecommenderPremierPassHomeBannerDisplayData(datesWithPremierPass, closestPremierPasses, dateType, momentType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPremierPassHomeBannerDisplayData)) {
            return false;
        }
        RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData = (RecommenderPremierPassHomeBannerDisplayData) other;
        return Intrinsics.areEqual(this.datesWithPremierPass, recommenderPremierPassHomeBannerDisplayData.datesWithPremierPass) && Intrinsics.areEqual(this.closestPremierPasses, recommenderPremierPassHomeBannerDisplayData.closestPremierPasses) && this.dateType == recommenderPremierPassHomeBannerDisplayData.dateType && this.momentType == recommenderPremierPassHomeBannerDisplayData.momentType;
    }

    @NotNull
    public final List<RecommenderClosestPremierPass> getClosestPremierPasses() {
        return this.closestPremierPasses;
    }

    @NotNull
    public final DateType getDateType() {
        return this.dateType;
    }

    @NotNull
    public final List<String> getDatesWithPremierPass() {
        return this.datesWithPremierPass;
    }

    @NotNull
    public final MomentType getMomentType() {
        return this.momentType;
    }

    public int hashCode() {
        return (((((this.datesWithPremierPass.hashCode() * 31) + this.closestPremierPasses.hashCode()) * 31) + this.dateType.hashCode()) * 31) + this.momentType.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderPremierPassHomeBannerDisplayData(datesWithPremierPass=" + this.datesWithPremierPass + ", closestPremierPasses=" + this.closestPremierPasses + ", dateType=" + this.dateType + ", momentType=" + this.momentType + ")";
    }
}
