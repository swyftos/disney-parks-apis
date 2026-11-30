package com.disney.wdpro.recommender.domain.premier_pass_banner;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u00072345678Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J}\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010 R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015¨\u00069"}, d2 = {"Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData;", "", RecommenderConstants.ID, "", "status", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$PremierPassStatus;", RecommenderConstants.PRODUCT_ID, "productContentId", "startDateTime", "partyGuestIds", "", "parks", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerPark;", "modifiableProduct", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerModifiableProduct;", "isDayOf", "", "facilityId", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$PremierPassStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerModifiableProduct;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getStatus", "()Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$PremierPassStatus;", "getProductId", "getProductContentId", "getStartDateTime", "getPartyGuestIds", "()Ljava/util/List;", "getParks", "getModifiableProduct", "()Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerModifiableProduct;", "()Z", "getFacilityId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "PremierPassStatus", "RecommenderPremierPassBannerPark", "RecommenderPremierPassBannerEntitlement", "RecommenderPremierPassBannerOrderDetails", "RecommenderPremierPassBannerExperience", "RecommenderPremierPassBannerModifiableProduct", "RecommenderPremierPassBannerModifiableOrder", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPremierPassBannerDisplayData {
    public static final int $stable = 8;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String id;
    private final boolean isDayOf;

    @Nullable
    private final RecommenderPremierPassBannerModifiableProduct modifiableProduct;

    @NotNull
    private final List<RecommenderPremierPassBannerPark> parks;

    @NotNull
    private final List<String> partyGuestIds;

    @NotNull
    private final String productContentId;

    @NotNull
    private final String productId;

    @Nullable
    private final String startDateTime;

    @NotNull
    private final PremierPassStatus status;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$PremierPassStatus;", "", "<init>", "(Ljava/lang/String;I)V", "REDEEMED", "NOT_REDEEMED", "PARTIALLY_REDEEMED", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PremierPassStatus {
        REDEEMED,
        NOT_REDEEMED,
        PARTIALLY_REDEEMED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<PremierPassStatus> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerEntitlement;", "", RecommenderConstants.ID, "", "ownerGuestId", "isRedeemed", "", "orderDetails", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerOrderDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerOrderDetails;)V", "getId", "()Ljava/lang/String;", "getOwnerGuestId", "()Z", "getOrderDetails", "()Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerOrderDetails;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecommenderPremierPassBannerEntitlement {
        public static final int $stable = 0;

        @Nullable
        private final String id;
        private final boolean isRedeemed;

        @Nullable
        private final RecommenderPremierPassBannerOrderDetails orderDetails;

        @Nullable
        private final String ownerGuestId;

        public RecommenderPremierPassBannerEntitlement(@Nullable String str, @Nullable String str2, boolean z, @Nullable RecommenderPremierPassBannerOrderDetails recommenderPremierPassBannerOrderDetails) {
            this.id = str;
            this.ownerGuestId = str2;
            this.isRedeemed = z;
            this.orderDetails = recommenderPremierPassBannerOrderDetails;
        }

        public static /* synthetic */ RecommenderPremierPassBannerEntitlement copy$default(RecommenderPremierPassBannerEntitlement recommenderPremierPassBannerEntitlement, String str, String str2, boolean z, RecommenderPremierPassBannerOrderDetails recommenderPremierPassBannerOrderDetails, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommenderPremierPassBannerEntitlement.id;
            }
            if ((i & 2) != 0) {
                str2 = recommenderPremierPassBannerEntitlement.ownerGuestId;
            }
            if ((i & 4) != 0) {
                z = recommenderPremierPassBannerEntitlement.isRedeemed;
            }
            if ((i & 8) != 0) {
                recommenderPremierPassBannerOrderDetails = recommenderPremierPassBannerEntitlement.orderDetails;
            }
            return recommenderPremierPassBannerEntitlement.copy(str, str2, z, recommenderPremierPassBannerOrderDetails);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOwnerGuestId() {
            return this.ownerGuestId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsRedeemed() {
            return this.isRedeemed;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final RecommenderPremierPassBannerOrderDetails getOrderDetails() {
            return this.orderDetails;
        }

        @NotNull
        public final RecommenderPremierPassBannerEntitlement copy(@Nullable String id, @Nullable String ownerGuestId, boolean isRedeemed, @Nullable RecommenderPremierPassBannerOrderDetails orderDetails) {
            return new RecommenderPremierPassBannerEntitlement(id, ownerGuestId, isRedeemed, orderDetails);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommenderPremierPassBannerEntitlement)) {
                return false;
            }
            RecommenderPremierPassBannerEntitlement recommenderPremierPassBannerEntitlement = (RecommenderPremierPassBannerEntitlement) other;
            return Intrinsics.areEqual(this.id, recommenderPremierPassBannerEntitlement.id) && Intrinsics.areEqual(this.ownerGuestId, recommenderPremierPassBannerEntitlement.ownerGuestId) && this.isRedeemed == recommenderPremierPassBannerEntitlement.isRedeemed && Intrinsics.areEqual(this.orderDetails, recommenderPremierPassBannerEntitlement.orderDetails);
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final RecommenderPremierPassBannerOrderDetails getOrderDetails() {
            return this.orderDetails;
        }

        @Nullable
        public final String getOwnerGuestId() {
            return this.ownerGuestId;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.ownerGuestId;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isRedeemed)) * 31;
            RecommenderPremierPassBannerOrderDetails recommenderPremierPassBannerOrderDetails = this.orderDetails;
            return iHashCode2 + (recommenderPremierPassBannerOrderDetails != null ? recommenderPremierPassBannerOrderDetails.hashCode() : 0);
        }

        public final boolean isRedeemed() {
            return this.isRedeemed;
        }

        @NotNull
        public String toString() {
            return "RecommenderPremierPassBannerEntitlement(id=" + this.id + ", ownerGuestId=" + this.ownerGuestId + ", isRedeemed=" + this.isRedeemed + ", orderDetails=" + this.orderDetails + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerExperience;", "", RecommenderConstants.ID, "", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getState", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecommenderPremierPassBannerExperience {
        public static final int $stable = 0;

        @NotNull
        private final String id;

        @NotNull
        private final String state;

        public RecommenderPremierPassBannerExperience(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, RecommenderConstants.ID);
            Intrinsics.checkNotNullParameter(str2, "state");
            this.id = str;
            this.state = str2;
        }

        public static /* synthetic */ RecommenderPremierPassBannerExperience copy$default(RecommenderPremierPassBannerExperience recommenderPremierPassBannerExperience, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommenderPremierPassBannerExperience.id;
            }
            if ((i & 2) != 0) {
                str2 = recommenderPremierPassBannerExperience.state;
            }
            return recommenderPremierPassBannerExperience.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getState() {
            return this.state;
        }

        @NotNull
        public final RecommenderPremierPassBannerExperience copy(@NotNull String id, @NotNull String state) {
            Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
            Intrinsics.checkNotNullParameter(state, "state");
            return new RecommenderPremierPassBannerExperience(id, state);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommenderPremierPassBannerExperience)) {
                return false;
            }
            RecommenderPremierPassBannerExperience recommenderPremierPassBannerExperience = (RecommenderPremierPassBannerExperience) other;
            return Intrinsics.areEqual(this.id, recommenderPremierPassBannerExperience.id) && Intrinsics.areEqual(this.state, recommenderPremierPassBannerExperience.state);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getState() {
            return this.state;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.state.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommenderPremierPassBannerExperience(id=" + this.id + ", state=" + this.state + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerModifiableOrder;", "", RecommenderConstants.ORDER_ID, "", RecommenderConstants.ORDER_ITEM_ID, "modifiableGuestIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getModifiableGuestIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecommenderPremierPassBannerModifiableOrder {
        public static final int $stable = 8;

        @NotNull
        private final List<String> modifiableGuestIds;

        @NotNull
        private final String orderId;

        @NotNull
        private final String orderItemId;

        public RecommenderPremierPassBannerModifiableOrder(@NotNull String str, @NotNull String str2, @NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(str, RecommenderConstants.ORDER_ID);
            Intrinsics.checkNotNullParameter(str2, RecommenderConstants.ORDER_ITEM_ID);
            Intrinsics.checkNotNullParameter(list, "modifiableGuestIds");
            this.orderId = str;
            this.orderItemId = str2;
            this.modifiableGuestIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RecommenderPremierPassBannerModifiableOrder copy$default(RecommenderPremierPassBannerModifiableOrder recommenderPremierPassBannerModifiableOrder, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommenderPremierPassBannerModifiableOrder.orderId;
            }
            if ((i & 2) != 0) {
                str2 = recommenderPremierPassBannerModifiableOrder.orderItemId;
            }
            if ((i & 4) != 0) {
                list = recommenderPremierPassBannerModifiableOrder.modifiableGuestIds;
            }
            return recommenderPremierPassBannerModifiableOrder.copy(str, str2, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderItemId() {
            return this.orderItemId;
        }

        @NotNull
        public final List<String> component3() {
            return this.modifiableGuestIds;
        }

        @NotNull
        public final RecommenderPremierPassBannerModifiableOrder copy(@NotNull String orderId, @NotNull String orderItemId, @NotNull List<String> modifiableGuestIds) {
            Intrinsics.checkNotNullParameter(orderId, RecommenderConstants.ORDER_ID);
            Intrinsics.checkNotNullParameter(orderItemId, RecommenderConstants.ORDER_ITEM_ID);
            Intrinsics.checkNotNullParameter(modifiableGuestIds, "modifiableGuestIds");
            return new RecommenderPremierPassBannerModifiableOrder(orderId, orderItemId, modifiableGuestIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommenderPremierPassBannerModifiableOrder)) {
                return false;
            }
            RecommenderPremierPassBannerModifiableOrder recommenderPremierPassBannerModifiableOrder = (RecommenderPremierPassBannerModifiableOrder) other;
            return Intrinsics.areEqual(this.orderId, recommenderPremierPassBannerModifiableOrder.orderId) && Intrinsics.areEqual(this.orderItemId, recommenderPremierPassBannerModifiableOrder.orderItemId) && Intrinsics.areEqual(this.modifiableGuestIds, recommenderPremierPassBannerModifiableOrder.modifiableGuestIds);
        }

        @NotNull
        public final List<String> getModifiableGuestIds() {
            return this.modifiableGuestIds;
        }

        @NotNull
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final String getOrderItemId() {
            return this.orderItemId;
        }

        public int hashCode() {
            return (((this.orderId.hashCode() * 31) + this.orderItemId.hashCode()) * 31) + this.modifiableGuestIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommenderPremierPassBannerModifiableOrder(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", modifiableGuestIds=" + this.modifiableGuestIds + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerModifiableProduct;", "", RecommenderConstants.PRODUCT_ID, "", "productContentId", "parkId", "", "modifiableOrders", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerModifiableOrder;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getParkId", "()Ljava/util/List;", "getModifiableOrders", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecommenderPremierPassBannerModifiableProduct {
        public static final int $stable = 8;

        @NotNull
        private final List<RecommenderPremierPassBannerModifiableOrder> modifiableOrders;

        @NotNull
        private final List<String> parkId;

        @NotNull
        private final String productContentId;

        @NotNull
        private final String productId;

        public RecommenderPremierPassBannerModifiableProduct(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull List<RecommenderPremierPassBannerModifiableOrder> list2) {
            Intrinsics.checkNotNullParameter(str, RecommenderConstants.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(str2, "productContentId");
            Intrinsics.checkNotNullParameter(list, "parkId");
            Intrinsics.checkNotNullParameter(list2, "modifiableOrders");
            this.productId = str;
            this.productContentId = str2;
            this.parkId = list;
            this.modifiableOrders = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RecommenderPremierPassBannerModifiableProduct copy$default(RecommenderPremierPassBannerModifiableProduct recommenderPremierPassBannerModifiableProduct, String str, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommenderPremierPassBannerModifiableProduct.productId;
            }
            if ((i & 2) != 0) {
                str2 = recommenderPremierPassBannerModifiableProduct.productContentId;
            }
            if ((i & 4) != 0) {
                list = recommenderPremierPassBannerModifiableProduct.parkId;
            }
            if ((i & 8) != 0) {
                list2 = recommenderPremierPassBannerModifiableProduct.modifiableOrders;
            }
            return recommenderPremierPassBannerModifiableProduct.copy(str, str2, list, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        public final List<String> component3() {
            return this.parkId;
        }

        @NotNull
        public final List<RecommenderPremierPassBannerModifiableOrder> component4() {
            return this.modifiableOrders;
        }

        @NotNull
        public final RecommenderPremierPassBannerModifiableProduct copy(@NotNull String productId, @NotNull String productContentId, @NotNull List<String> parkId, @NotNull List<RecommenderPremierPassBannerModifiableOrder> modifiableOrders) {
            Intrinsics.checkNotNullParameter(productId, RecommenderConstants.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(productContentId, "productContentId");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(modifiableOrders, "modifiableOrders");
            return new RecommenderPremierPassBannerModifiableProduct(productId, productContentId, parkId, modifiableOrders);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommenderPremierPassBannerModifiableProduct)) {
                return false;
            }
            RecommenderPremierPassBannerModifiableProduct recommenderPremierPassBannerModifiableProduct = (RecommenderPremierPassBannerModifiableProduct) other;
            return Intrinsics.areEqual(this.productId, recommenderPremierPassBannerModifiableProduct.productId) && Intrinsics.areEqual(this.productContentId, recommenderPremierPassBannerModifiableProduct.productContentId) && Intrinsics.areEqual(this.parkId, recommenderPremierPassBannerModifiableProduct.parkId) && Intrinsics.areEqual(this.modifiableOrders, recommenderPremierPassBannerModifiableProduct.modifiableOrders);
        }

        @NotNull
        public final List<RecommenderPremierPassBannerModifiableOrder> getModifiableOrders() {
            return this.modifiableOrders;
        }

        @NotNull
        public final List<String> getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            return (((((this.productId.hashCode() * 31) + this.productContentId.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.modifiableOrders.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommenderPremierPassBannerModifiableProduct(productId=" + this.productId + ", productContentId=" + this.productContentId + ", parkId=" + this.parkId + ", modifiableOrders=" + this.modifiableOrders + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerOrderDetails;", "", RecommenderConstants.ORDER_ID, "", RecommenderConstants.ORDER_ITEM_ID, "canModify", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getCanModify", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerOrderDetails;", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecommenderPremierPassBannerOrderDetails {
        public static final int $stable = 0;

        @Nullable
        private final Boolean canModify;

        @Nullable
        private final String orderId;

        @Nullable
        private final String orderItemId;

        public RecommenderPremierPassBannerOrderDetails(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
            this.orderId = str;
            this.orderItemId = str2;
            this.canModify = bool;
        }

        public static /* synthetic */ RecommenderPremierPassBannerOrderDetails copy$default(RecommenderPremierPassBannerOrderDetails recommenderPremierPassBannerOrderDetails, String str, String str2, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommenderPremierPassBannerOrderDetails.orderId;
            }
            if ((i & 2) != 0) {
                str2 = recommenderPremierPassBannerOrderDetails.orderItemId;
            }
            if ((i & 4) != 0) {
                bool = recommenderPremierPassBannerOrderDetails.canModify;
            }
            return recommenderPremierPassBannerOrderDetails.copy(str, str2, bool);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderItemId() {
            return this.orderItemId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getCanModify() {
            return this.canModify;
        }

        @NotNull
        public final RecommenderPremierPassBannerOrderDetails copy(@Nullable String orderId, @Nullable String orderItemId, @Nullable Boolean canModify) {
            return new RecommenderPremierPassBannerOrderDetails(orderId, orderItemId, canModify);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommenderPremierPassBannerOrderDetails)) {
                return false;
            }
            RecommenderPremierPassBannerOrderDetails recommenderPremierPassBannerOrderDetails = (RecommenderPremierPassBannerOrderDetails) other;
            return Intrinsics.areEqual(this.orderId, recommenderPremierPassBannerOrderDetails.orderId) && Intrinsics.areEqual(this.orderItemId, recommenderPremierPassBannerOrderDetails.orderItemId) && Intrinsics.areEqual(this.canModify, recommenderPremierPassBannerOrderDetails.canModify);
        }

        @Nullable
        public final Boolean getCanModify() {
            return this.canModify;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        public final String getOrderItemId() {
            return this.orderItemId;
        }

        public int hashCode() {
            String str = this.orderId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.orderItemId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.canModify;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RecommenderPremierPassBannerOrderDetails(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", canModify=" + this.canModify + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerPark;", "", RecommenderConstants.ID, "", "entitlements", "", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerEntitlement;", RecommenderConstants.EXPERIENCES_DOCUMENT, "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData$RecommenderPremierPassBannerExperience;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getEntitlements", "()Ljava/util/List;", "getExperiences", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecommenderPremierPassBannerPark {
        public static final int $stable = 8;

        @NotNull
        private final List<RecommenderPremierPassBannerEntitlement> entitlements;

        @NotNull
        private final List<RecommenderPremierPassBannerExperience> experiences;

        @NotNull
        private final String id;

        public RecommenderPremierPassBannerPark(@NotNull String str, @NotNull List<RecommenderPremierPassBannerEntitlement> list, @NotNull List<RecommenderPremierPassBannerExperience> list2) {
            Intrinsics.checkNotNullParameter(str, RecommenderConstants.ID);
            Intrinsics.checkNotNullParameter(list, "entitlements");
            Intrinsics.checkNotNullParameter(list2, RecommenderConstants.EXPERIENCES_DOCUMENT);
            this.id = str;
            this.entitlements = list;
            this.experiences = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RecommenderPremierPassBannerPark copy$default(RecommenderPremierPassBannerPark recommenderPremierPassBannerPark, String str, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommenderPremierPassBannerPark.id;
            }
            if ((i & 2) != 0) {
                list = recommenderPremierPassBannerPark.entitlements;
            }
            if ((i & 4) != 0) {
                list2 = recommenderPremierPassBannerPark.experiences;
            }
            return recommenderPremierPassBannerPark.copy(str, list, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final List<RecommenderPremierPassBannerEntitlement> component2() {
            return this.entitlements;
        }

        @NotNull
        public final List<RecommenderPremierPassBannerExperience> component3() {
            return this.experiences;
        }

        @NotNull
        public final RecommenderPremierPassBannerPark copy(@NotNull String id, @NotNull List<RecommenderPremierPassBannerEntitlement> entitlements, @NotNull List<RecommenderPremierPassBannerExperience> experiences) {
            Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
            Intrinsics.checkNotNullParameter(entitlements, "entitlements");
            Intrinsics.checkNotNullParameter(experiences, RecommenderConstants.EXPERIENCES_DOCUMENT);
            return new RecommenderPremierPassBannerPark(id, entitlements, experiences);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommenderPremierPassBannerPark)) {
                return false;
            }
            RecommenderPremierPassBannerPark recommenderPremierPassBannerPark = (RecommenderPremierPassBannerPark) other;
            return Intrinsics.areEqual(this.id, recommenderPremierPassBannerPark.id) && Intrinsics.areEqual(this.entitlements, recommenderPremierPassBannerPark.entitlements) && Intrinsics.areEqual(this.experiences, recommenderPremierPassBannerPark.experiences);
        }

        @NotNull
        public final List<RecommenderPremierPassBannerEntitlement> getEntitlements() {
            return this.entitlements;
        }

        @NotNull
        public final List<RecommenderPremierPassBannerExperience> getExperiences() {
            return this.experiences;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.entitlements.hashCode()) * 31) + this.experiences.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommenderPremierPassBannerPark(id=" + this.id + ", entitlements=" + this.entitlements + ", experiences=" + this.experiences + ")";
        }
    }

    public RecommenderPremierPassBannerDisplayData(@NotNull String str, @NotNull PremierPassStatus premierPassStatus, @NotNull String str2, @NotNull String str3, @Nullable String str4, @NotNull List<String> list, @NotNull List<RecommenderPremierPassBannerPark> list2, @Nullable RecommenderPremierPassBannerModifiableProduct recommenderPremierPassBannerModifiableProduct, boolean z, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, RecommenderConstants.ID);
        Intrinsics.checkNotNullParameter(premierPassStatus, "status");
        Intrinsics.checkNotNullParameter(str2, RecommenderConstants.PRODUCT_ID);
        Intrinsics.checkNotNullParameter(str3, "productContentId");
        Intrinsics.checkNotNullParameter(list, "partyGuestIds");
        Intrinsics.checkNotNullParameter(list2, "parks");
        Intrinsics.checkNotNullParameter(str5, "facilityId");
        this.id = str;
        this.status = premierPassStatus;
        this.productId = str2;
        this.productContentId = str3;
        this.startDateTime = str4;
        this.partyGuestIds = list;
        this.parks = list2;
        this.modifiableProduct = recommenderPremierPassBannerModifiableProduct;
        this.isDayOf = z;
        this.facilityId = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderPremierPassBannerDisplayData copy$default(RecommenderPremierPassBannerDisplayData recommenderPremierPassBannerDisplayData, String str, PremierPassStatus premierPassStatus, String str2, String str3, String str4, List list, List list2, RecommenderPremierPassBannerModifiableProduct recommenderPremierPassBannerModifiableProduct, boolean z, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderPremierPassBannerDisplayData.id;
        }
        if ((i & 2) != 0) {
            premierPassStatus = recommenderPremierPassBannerDisplayData.status;
        }
        if ((i & 4) != 0) {
            str2 = recommenderPremierPassBannerDisplayData.productId;
        }
        if ((i & 8) != 0) {
            str3 = recommenderPremierPassBannerDisplayData.productContentId;
        }
        if ((i & 16) != 0) {
            str4 = recommenderPremierPassBannerDisplayData.startDateTime;
        }
        if ((i & 32) != 0) {
            list = recommenderPremierPassBannerDisplayData.partyGuestIds;
        }
        if ((i & 64) != 0) {
            list2 = recommenderPremierPassBannerDisplayData.parks;
        }
        if ((i & 128) != 0) {
            recommenderPremierPassBannerModifiableProduct = recommenderPremierPassBannerDisplayData.modifiableProduct;
        }
        if ((i & 256) != 0) {
            z = recommenderPremierPassBannerDisplayData.isDayOf;
        }
        if ((i & 512) != 0) {
            str5 = recommenderPremierPassBannerDisplayData.facilityId;
        }
        boolean z2 = z;
        String str6 = str5;
        List list3 = list2;
        RecommenderPremierPassBannerModifiableProduct recommenderPremierPassBannerModifiableProduct2 = recommenderPremierPassBannerModifiableProduct;
        String str7 = str4;
        List list4 = list;
        return recommenderPremierPassBannerDisplayData.copy(str, premierPassStatus, str2, str3, str7, list4, list3, recommenderPremierPassBannerModifiableProduct2, z2, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PremierPassStatus getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    public final List<String> component6() {
        return this.partyGuestIds;
    }

    @NotNull
    public final List<RecommenderPremierPassBannerPark> component7() {
        return this.parks;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RecommenderPremierPassBannerModifiableProduct getModifiableProduct() {
        return this.modifiableProduct;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsDayOf() {
        return this.isDayOf;
    }

    @NotNull
    public final RecommenderPremierPassBannerDisplayData copy(@NotNull String id, @NotNull PremierPassStatus status, @NotNull String productId, @NotNull String productContentId, @Nullable String startDateTime, @NotNull List<String> partyGuestIds, @NotNull List<RecommenderPremierPassBannerPark> parks, @Nullable RecommenderPremierPassBannerModifiableProduct modifiableProduct, boolean isDayOf, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(productId, RecommenderConstants.PRODUCT_ID);
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(partyGuestIds, "partyGuestIds");
        Intrinsics.checkNotNullParameter(parks, "parks");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return new RecommenderPremierPassBannerDisplayData(id, status, productId, productContentId, startDateTime, partyGuestIds, parks, modifiableProduct, isDayOf, facilityId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPremierPassBannerDisplayData)) {
            return false;
        }
        RecommenderPremierPassBannerDisplayData recommenderPremierPassBannerDisplayData = (RecommenderPremierPassBannerDisplayData) other;
        return Intrinsics.areEqual(this.id, recommenderPremierPassBannerDisplayData.id) && this.status == recommenderPremierPassBannerDisplayData.status && Intrinsics.areEqual(this.productId, recommenderPremierPassBannerDisplayData.productId) && Intrinsics.areEqual(this.productContentId, recommenderPremierPassBannerDisplayData.productContentId) && Intrinsics.areEqual(this.startDateTime, recommenderPremierPassBannerDisplayData.startDateTime) && Intrinsics.areEqual(this.partyGuestIds, recommenderPremierPassBannerDisplayData.partyGuestIds) && Intrinsics.areEqual(this.parks, recommenderPremierPassBannerDisplayData.parks) && Intrinsics.areEqual(this.modifiableProduct, recommenderPremierPassBannerDisplayData.modifiableProduct) && this.isDayOf == recommenderPremierPassBannerDisplayData.isDayOf && Intrinsics.areEqual(this.facilityId, recommenderPremierPassBannerDisplayData.facilityId);
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final RecommenderPremierPassBannerModifiableProduct getModifiableProduct() {
        return this.modifiableProduct;
    }

    @NotNull
    public final List<RecommenderPremierPassBannerPark> getParks() {
        return this.parks;
    }

    @NotNull
    public final List<String> getPartyGuestIds() {
        return this.partyGuestIds;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    public final PremierPassStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.productContentId.hashCode()) * 31;
        String str = this.startDateTime;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.partyGuestIds.hashCode()) * 31) + this.parks.hashCode()) * 31;
        RecommenderPremierPassBannerModifiableProduct recommenderPremierPassBannerModifiableProduct = this.modifiableProduct;
        return ((((iHashCode2 + (recommenderPremierPassBannerModifiableProduct != null ? recommenderPremierPassBannerModifiableProduct.hashCode() : 0)) * 31) + Boolean.hashCode(this.isDayOf)) * 31) + this.facilityId.hashCode();
    }

    public final boolean isDayOf() {
        return this.isDayOf;
    }

    @NotNull
    public String toString() {
        return "RecommenderPremierPassBannerDisplayData(id=" + this.id + ", status=" + this.status + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", startDateTime=" + this.startDateTime + ", partyGuestIds=" + this.partyGuestIds + ", parks=" + this.parks + ", modifiableProduct=" + this.modifiableProduct + ", isDayOf=" + this.isDayOf + ", facilityId=" + this.facilityId + ")";
    }
}
