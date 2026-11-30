package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0007,-./012Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ju\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00063"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse;", "", "id", "", RecommenderServiceConstants.START_DATE_TIME, RecommenderServiceConstants.END_DATE_TIME, "status", "product", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$PremierPassProductInformation;", "partyGuestIds", "", "parks", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$Park;", "modifiableProduct", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$ModifiableProduct;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$PremierPassProductInformation;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$ModifiableProduct;)V", "getId", "()Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "getStatus", "getProduct", "()Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$PremierPassProductInformation;", "getPartyGuestIds", "()Ljava/util/List;", "getParks", "getModifiableProduct", "()Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$ModifiableProduct;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "PremierPassProductInformation", "Park", "Experience", "Entitlement", "OrderDetails", "ModifiableProduct", "ModifiableOrder", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PremierPassBannerResponse {

    @Nullable
    private final String endDateTime;

    @Nullable
    private final String id;

    @Nullable
    private final ModifiableProduct modifiableProduct;

    @Nullable
    private final List<Park> parks;

    @Nullable
    private final List<String> partyGuestIds;

    @Nullable
    private final PremierPassProductInformation product;

    @Nullable
    private final String startDateTime;

    @Nullable
    private final String status;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0005\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$Entitlement;", "", "id", "", "ownerGuestId", "isRedeemed", "", "orderDetails", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$OrderDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$OrderDetails;)V", "getId", "()Ljava/lang/String;", "getOwnerGuestId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOrderDetails", "()Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$OrderDetails;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$OrderDetails;)Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$Entitlement;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Entitlement {

        @Nullable
        private final String id;

        @Nullable
        private final Boolean isRedeemed;

        @Nullable
        private final OrderDetails orderDetails;

        @Nullable
        private final String ownerGuestId;

        public Entitlement(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable OrderDetails orderDetails) {
            this.id = str;
            this.ownerGuestId = str2;
            this.isRedeemed = bool;
            this.orderDetails = orderDetails;
        }

        public static /* synthetic */ Entitlement copy$default(Entitlement entitlement, String str, String str2, Boolean bool, OrderDetails orderDetails, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entitlement.id;
            }
            if ((i & 2) != 0) {
                str2 = entitlement.ownerGuestId;
            }
            if ((i & 4) != 0) {
                bool = entitlement.isRedeemed;
            }
            if ((i & 8) != 0) {
                orderDetails = entitlement.orderDetails;
            }
            return entitlement.copy(str, str2, bool, orderDetails);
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

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getIsRedeemed() {
            return this.isRedeemed;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrderDetails getOrderDetails() {
            return this.orderDetails;
        }

        @NotNull
        public final Entitlement copy(@Nullable String id, @Nullable String ownerGuestId, @Nullable Boolean isRedeemed, @Nullable OrderDetails orderDetails) {
            return new Entitlement(id, ownerGuestId, isRedeemed, orderDetails);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entitlement)) {
                return false;
            }
            Entitlement entitlement = (Entitlement) other;
            return Intrinsics.areEqual(this.id, entitlement.id) && Intrinsics.areEqual(this.ownerGuestId, entitlement.ownerGuestId) && Intrinsics.areEqual(this.isRedeemed, entitlement.isRedeemed) && Intrinsics.areEqual(this.orderDetails, entitlement.orderDetails);
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final OrderDetails getOrderDetails() {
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
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.isRedeemed;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            OrderDetails orderDetails = this.orderDetails;
            return iHashCode3 + (orderDetails != null ? orderDetails.hashCode() : 0);
        }

        @Nullable
        public final Boolean isRedeemed() {
            return this.isRedeemed;
        }

        @NotNull
        public String toString() {
            return "Entitlement(id=" + this.id + ", ownerGuestId=" + this.ownerGuestId + ", isRedeemed=" + this.isRedeemed + ", orderDetails=" + this.orderDetails + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$Experience;", "", "id", "", "state", "redeemedGuestIds", "", "notRedeemedGuestIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getState", "getRedeemedGuestIds", "()Ljava/util/List;", "getNotRedeemedGuestIds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Experience {

        @Nullable
        private final String id;

        @Nullable
        private final List<String> notRedeemedGuestIds;

        @Nullable
        private final List<String> redeemedGuestIds;

        @Nullable
        private final String state;

        public Experience(@Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable List<String> list2) {
            this.id = str;
            this.state = str2;
            this.redeemedGuestIds = list;
            this.notRedeemedGuestIds = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Experience copy$default(Experience experience, String str, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = experience.id;
            }
            if ((i & 2) != 0) {
                str2 = experience.state;
            }
            if ((i & 4) != 0) {
                list = experience.redeemedGuestIds;
            }
            if ((i & 8) != 0) {
                list2 = experience.notRedeemedGuestIds;
            }
            return experience.copy(str, str2, list, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getState() {
            return this.state;
        }

        @Nullable
        public final List<String> component3() {
            return this.redeemedGuestIds;
        }

        @Nullable
        public final List<String> component4() {
            return this.notRedeemedGuestIds;
        }

        @NotNull
        public final Experience copy(@Nullable String id, @Nullable String state, @Nullable List<String> redeemedGuestIds, @Nullable List<String> notRedeemedGuestIds) {
            return new Experience(id, state, redeemedGuestIds, notRedeemedGuestIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Experience)) {
                return false;
            }
            Experience experience = (Experience) other;
            return Intrinsics.areEqual(this.id, experience.id) && Intrinsics.areEqual(this.state, experience.state) && Intrinsics.areEqual(this.redeemedGuestIds, experience.redeemedGuestIds) && Intrinsics.areEqual(this.notRedeemedGuestIds, experience.notRedeemedGuestIds);
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final List<String> getNotRedeemedGuestIds() {
            return this.notRedeemedGuestIds;
        }

        @Nullable
        public final List<String> getRedeemedGuestIds() {
            return this.redeemedGuestIds;
        }

        @Nullable
        public final String getState() {
            return this.state;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.state;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<String> list = this.redeemedGuestIds;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.notRedeemedGuestIds;
            return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Experience(id=" + this.id + ", state=" + this.state + ", redeemedGuestIds=" + this.redeemedGuestIds + ", notRedeemedGuestIds=" + this.notRedeemedGuestIds + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$ModifiableOrder;", "", "orderId", "", "orderItemId", "modifiableGuestIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getModifiableGuestIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ModifiableOrder {

        @Nullable
        private final List<String> modifiableGuestIds;

        @Nullable
        private final String orderId;

        @Nullable
        private final String orderItemId;

        public ModifiableOrder(@Nullable String str, @Nullable String str2, @Nullable List<String> list) {
            this.orderId = str;
            this.orderItemId = str2;
            this.modifiableGuestIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ModifiableOrder copy$default(ModifiableOrder modifiableOrder, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = modifiableOrder.orderId;
            }
            if ((i & 2) != 0) {
                str2 = modifiableOrder.orderItemId;
            }
            if ((i & 4) != 0) {
                list = modifiableOrder.modifiableGuestIds;
            }
            return modifiableOrder.copy(str, str2, list);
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
        public final List<String> component3() {
            return this.modifiableGuestIds;
        }

        @NotNull
        public final ModifiableOrder copy(@Nullable String orderId, @Nullable String orderItemId, @Nullable List<String> modifiableGuestIds) {
            return new ModifiableOrder(orderId, orderItemId, modifiableGuestIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModifiableOrder)) {
                return false;
            }
            ModifiableOrder modifiableOrder = (ModifiableOrder) other;
            return Intrinsics.areEqual(this.orderId, modifiableOrder.orderId) && Intrinsics.areEqual(this.orderItemId, modifiableOrder.orderItemId) && Intrinsics.areEqual(this.modifiableGuestIds, modifiableOrder.modifiableGuestIds);
        }

        @Nullable
        public final List<String> getModifiableGuestIds() {
            return this.modifiableGuestIds;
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
            List<String> list = this.modifiableGuestIds;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ModifiableOrder(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", modifiableGuestIds=" + this.modifiableGuestIds + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$ModifiableProduct;", "", "productId", "", "productContentId", RecommenderServiceConstants.PARK_ID, "", "modifiableOrders", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$ModifiableOrder;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getParkId", "()Ljava/util/List;", "getModifiableOrders", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ModifiableProduct {

        @Nullable
        private final List<ModifiableOrder> modifiableOrders;

        @Nullable
        private final List<String> parkId;

        @Nullable
        private final String productContentId;

        @Nullable
        private final String productId;

        public ModifiableProduct(@Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable List<ModifiableOrder> list2) {
            this.productId = str;
            this.productContentId = str2;
            this.parkId = list;
            this.modifiableOrders = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ModifiableProduct copy$default(ModifiableProduct modifiableProduct, String str, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = modifiableProduct.productId;
            }
            if ((i & 2) != 0) {
                str2 = modifiableProduct.productContentId;
            }
            if ((i & 4) != 0) {
                list = modifiableProduct.parkId;
            }
            if ((i & 8) != 0) {
                list2 = modifiableProduct.modifiableOrders;
            }
            return modifiableProduct.copy(str, str2, list, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @Nullable
        public final List<String> component3() {
            return this.parkId;
        }

        @Nullable
        public final List<ModifiableOrder> component4() {
            return this.modifiableOrders;
        }

        @NotNull
        public final ModifiableProduct copy(@Nullable String productId, @Nullable String productContentId, @Nullable List<String> parkId, @Nullable List<ModifiableOrder> modifiableOrders) {
            return new ModifiableProduct(productId, productContentId, parkId, modifiableOrders);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModifiableProduct)) {
                return false;
            }
            ModifiableProduct modifiableProduct = (ModifiableProduct) other;
            return Intrinsics.areEqual(this.productId, modifiableProduct.productId) && Intrinsics.areEqual(this.productContentId, modifiableProduct.productContentId) && Intrinsics.areEqual(this.parkId, modifiableProduct.parkId) && Intrinsics.areEqual(this.modifiableOrders, modifiableProduct.modifiableOrders);
        }

        @Nullable
        public final List<ModifiableOrder> getModifiableOrders() {
            return this.modifiableOrders;
        }

        @Nullable
        public final List<String> getParkId() {
            return this.parkId;
        }

        @Nullable
        public final String getProductContentId() {
            return this.productContentId;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            String str = this.productId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productContentId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<String> list = this.parkId;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<ModifiableOrder> list2 = this.modifiableOrders;
            return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ModifiableProduct(productId=" + this.productId + ", productContentId=" + this.productContentId + ", parkId=" + this.parkId + ", modifiableOrders=" + this.modifiableOrders + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$OrderDetails;", "", "orderId", "", "orderItemId", "canModify", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getCanModify", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$OrderDetails;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class OrderDetails {

        @Nullable
        private final Boolean canModify;

        @Nullable
        private final String orderId;

        @Nullable
        private final String orderItemId;

        public OrderDetails(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
            this.orderId = str;
            this.orderItemId = str2;
            this.canModify = bool;
        }

        public static /* synthetic */ OrderDetails copy$default(OrderDetails orderDetails, String str, String str2, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orderDetails.orderId;
            }
            if ((i & 2) != 0) {
                str2 = orderDetails.orderItemId;
            }
            if ((i & 4) != 0) {
                bool = orderDetails.canModify;
            }
            return orderDetails.copy(str, str2, bool);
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
        public final OrderDetails copy(@Nullable String orderId, @Nullable String orderItemId, @Nullable Boolean canModify) {
            return new OrderDetails(orderId, orderItemId, canModify);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderDetails)) {
                return false;
            }
            OrderDetails orderDetails = (OrderDetails) other;
            return Intrinsics.areEqual(this.orderId, orderDetails.orderId) && Intrinsics.areEqual(this.orderItemId, orderDetails.orderItemId) && Intrinsics.areEqual(this.canModify, orderDetails.canModify);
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
            return "OrderDetails(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", canModify=" + this.canModify + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$Park;", "", "id", "", "entitlements", "", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$Entitlement;", "experiences", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$Experience;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getEntitlements", "()Ljava/util/List;", "getExperiences", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Park {

        @Nullable
        private final List<Entitlement> entitlements;

        @Nullable
        private final List<Experience> experiences;

        @Nullable
        private final String id;

        public Park(@Nullable String str, @Nullable List<Entitlement> list, @Nullable List<Experience> list2) {
            this.id = str;
            this.entitlements = list;
            this.experiences = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Park copy$default(Park park, String str, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = park.id;
            }
            if ((i & 2) != 0) {
                list = park.entitlements;
            }
            if ((i & 4) != 0) {
                list2 = park.experiences;
            }
            return park.copy(str, list, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final List<Entitlement> component2() {
            return this.entitlements;
        }

        @Nullable
        public final List<Experience> component3() {
            return this.experiences;
        }

        @NotNull
        public final Park copy(@Nullable String id, @Nullable List<Entitlement> entitlements, @Nullable List<Experience> experiences) {
            return new Park(id, entitlements, experiences);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Park)) {
                return false;
            }
            Park park = (Park) other;
            return Intrinsics.areEqual(this.id, park.id) && Intrinsics.areEqual(this.entitlements, park.entitlements) && Intrinsics.areEqual(this.experiences, park.experiences);
        }

        @Nullable
        public final List<Entitlement> getEntitlements() {
            return this.entitlements;
        }

        @Nullable
        public final List<Experience> getExperiences() {
            return this.experiences;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Entitlement> list = this.entitlements;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Experience> list2 = this.experiences;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Park(id=" + this.id + ", entitlements=" + this.entitlements + ", experiences=" + this.experiences + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse$PremierPassProductInformation;", "", "productId", "", "productContentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class PremierPassProductInformation {

        @Nullable
        private final String productContentId;

        @Nullable
        private final String productId;

        public PremierPassProductInformation(@Nullable String str, @Nullable String str2) {
            this.productId = str;
            this.productContentId = str2;
        }

        public static /* synthetic */ PremierPassProductInformation copy$default(PremierPassProductInformation premierPassProductInformation, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = premierPassProductInformation.productId;
            }
            if ((i & 2) != 0) {
                str2 = premierPassProductInformation.productContentId;
            }
            return premierPassProductInformation.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        public final PremierPassProductInformation copy(@Nullable String productId, @Nullable String productContentId) {
            return new PremierPassProductInformation(productId, productContentId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierPassProductInformation)) {
                return false;
            }
            PremierPassProductInformation premierPassProductInformation = (PremierPassProductInformation) other;
            return Intrinsics.areEqual(this.productId, premierPassProductInformation.productId) && Intrinsics.areEqual(this.productContentId, premierPassProductInformation.productContentId);
        }

        @Nullable
        public final String getProductContentId() {
            return this.productContentId;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            String str = this.productId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productContentId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PremierPassProductInformation(productId=" + this.productId + ", productContentId=" + this.productContentId + ")";
        }
    }

    public PremierPassBannerResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable PremierPassProductInformation premierPassProductInformation, @Nullable List<String> list, @Nullable List<Park> list2, @Nullable ModifiableProduct modifiableProduct) {
        this.id = str;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.status = str4;
        this.product = premierPassProductInformation;
        this.partyGuestIds = list;
        this.parks = list2;
        this.modifiableProduct = modifiableProduct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PremierPassBannerResponse copy$default(PremierPassBannerResponse premierPassBannerResponse, String str, String str2, String str3, String str4, PremierPassProductInformation premierPassProductInformation, List list, List list2, ModifiableProduct modifiableProduct, int i, Object obj) {
        if ((i & 1) != 0) {
            str = premierPassBannerResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = premierPassBannerResponse.startDateTime;
        }
        if ((i & 4) != 0) {
            str3 = premierPassBannerResponse.endDateTime;
        }
        if ((i & 8) != 0) {
            str4 = premierPassBannerResponse.status;
        }
        if ((i & 16) != 0) {
            premierPassProductInformation = premierPassBannerResponse.product;
        }
        if ((i & 32) != 0) {
            list = premierPassBannerResponse.partyGuestIds;
        }
        if ((i & 64) != 0) {
            list2 = premierPassBannerResponse.parks;
        }
        if ((i & 128) != 0) {
            modifiableProduct = premierPassBannerResponse.modifiableProduct;
        }
        List list3 = list2;
        ModifiableProduct modifiableProduct2 = modifiableProduct;
        PremierPassProductInformation premierPassProductInformation2 = premierPassProductInformation;
        List list4 = list;
        return premierPassBannerResponse.copy(str, str2, str3, str4, premierPassProductInformation2, list4, list3, modifiableProduct2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PremierPassProductInformation getProduct() {
        return this.product;
    }

    @Nullable
    public final List<String> component6() {
        return this.partyGuestIds;
    }

    @Nullable
    public final List<Park> component7() {
        return this.parks;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ModifiableProduct getModifiableProduct() {
        return this.modifiableProduct;
    }

    @NotNull
    public final PremierPassBannerResponse copy(@Nullable String id, @Nullable String startDateTime, @Nullable String endDateTime, @Nullable String status, @Nullable PremierPassProductInformation product, @Nullable List<String> partyGuestIds, @Nullable List<Park> parks, @Nullable ModifiableProduct modifiableProduct) {
        return new PremierPassBannerResponse(id, startDateTime, endDateTime, status, product, partyGuestIds, parks, modifiableProduct);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierPassBannerResponse)) {
            return false;
        }
        PremierPassBannerResponse premierPassBannerResponse = (PremierPassBannerResponse) other;
        return Intrinsics.areEqual(this.id, premierPassBannerResponse.id) && Intrinsics.areEqual(this.startDateTime, premierPassBannerResponse.startDateTime) && Intrinsics.areEqual(this.endDateTime, premierPassBannerResponse.endDateTime) && Intrinsics.areEqual(this.status, premierPassBannerResponse.status) && Intrinsics.areEqual(this.product, premierPassBannerResponse.product) && Intrinsics.areEqual(this.partyGuestIds, premierPassBannerResponse.partyGuestIds) && Intrinsics.areEqual(this.parks, premierPassBannerResponse.parks) && Intrinsics.areEqual(this.modifiableProduct, premierPassBannerResponse.modifiableProduct);
    }

    @Nullable
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final ModifiableProduct getModifiableProduct() {
        return this.modifiableProduct;
    }

    @Nullable
    public final List<Park> getParks() {
        return this.parks;
    }

    @Nullable
    public final List<String> getPartyGuestIds() {
        return this.partyGuestIds;
    }

    @Nullable
    public final PremierPassProductInformation getProduct() {
        return this.product;
    }

    @Nullable
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startDateTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endDateTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PremierPassProductInformation premierPassProductInformation = this.product;
        int iHashCode5 = (iHashCode4 + (premierPassProductInformation == null ? 0 : premierPassProductInformation.hashCode())) * 31;
        List<String> list = this.partyGuestIds;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<Park> list2 = this.parks;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ModifiableProduct modifiableProduct = this.modifiableProduct;
        return iHashCode7 + (modifiableProduct != null ? modifiableProduct.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PremierPassBannerResponse(id=" + this.id + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", status=" + this.status + ", product=" + this.product + ", partyGuestIds=" + this.partyGuestIds + ", parks=" + this.parks + ", modifiableProduct=" + this.modifiableProduct + ")";
    }
}
