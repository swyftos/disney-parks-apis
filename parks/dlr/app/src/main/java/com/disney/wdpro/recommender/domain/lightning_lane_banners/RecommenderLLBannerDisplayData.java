package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003#$%BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData;", "", "bannerState", "", "productContentId", "eligibilityDateTime", "Ljava/time/LocalDateTime;", "multiPassDetails", "", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData$LightningLaneBundleDisplay;", "modifiableProduct", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData$ModifiableProduct;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/util/List;Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData$ModifiableProduct;)V", "getBannerState", "()Ljava/lang/String;", "getProductContentId", "getEligibilityDateTime", "()Ljava/time/LocalDateTime;", "getMultiPassDetails", "()Ljava/util/List;", "getModifiableProduct", "()Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData$ModifiableProduct;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "LightningLaneBundleDisplay", "ModifiableProduct", "OrderItemDetails", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderLLBannerDisplayData {
    public static final int $stable = 8;

    @NotNull
    private final String bannerState;

    @Nullable
    private final LocalDateTime eligibilityDateTime;

    @Nullable
    private final ModifiableProduct modifiableProduct;

    @Nullable
    private final List<LightningLaneBundleDisplay> multiPassDetails;

    @Nullable
    private final String productContentId;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003JC\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData$LightningLaneBundleDisplay;", "", "bundleStackDisplayState", "", "facilityParkId", "guestIds", "", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getBundleStackDisplayState", "()Ljava/lang/String;", "getFacilityParkId", "getGuestIds", "()Ljava/util/List;", "getFacilityId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LightningLaneBundleDisplay {
        public static final int $stable = 8;

        @Nullable
        private final String bundleStackDisplayState;

        @NotNull
        private final List<String> facilityId;

        @Nullable
        private final String facilityParkId;

        @Nullable
        private final List<String> guestIds;

        public LightningLaneBundleDisplay(@Nullable String str, @Nullable String str2, @Nullable List<String> list, @NotNull List<String> list2) {
            Intrinsics.checkNotNullParameter(list2, "facilityId");
            this.bundleStackDisplayState = str;
            this.facilityParkId = str2;
            this.guestIds = list;
            this.facilityId = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LightningLaneBundleDisplay copy$default(LightningLaneBundleDisplay lightningLaneBundleDisplay, String str, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lightningLaneBundleDisplay.bundleStackDisplayState;
            }
            if ((i & 2) != 0) {
                str2 = lightningLaneBundleDisplay.facilityParkId;
            }
            if ((i & 4) != 0) {
                list = lightningLaneBundleDisplay.guestIds;
            }
            if ((i & 8) != 0) {
                list2 = lightningLaneBundleDisplay.facilityId;
            }
            return lightningLaneBundleDisplay.copy(str, str2, list, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBundleStackDisplayState() {
            return this.bundleStackDisplayState;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityParkId() {
            return this.facilityParkId;
        }

        @Nullable
        public final List<String> component3() {
            return this.guestIds;
        }

        @NotNull
        public final List<String> component4() {
            return this.facilityId;
        }

        @NotNull
        public final LightningLaneBundleDisplay copy(@Nullable String bundleStackDisplayState, @Nullable String facilityParkId, @Nullable List<String> guestIds, @NotNull List<String> facilityId) {
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            return new LightningLaneBundleDisplay(bundleStackDisplayState, facilityParkId, guestIds, facilityId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LightningLaneBundleDisplay)) {
                return false;
            }
            LightningLaneBundleDisplay lightningLaneBundleDisplay = (LightningLaneBundleDisplay) other;
            return Intrinsics.areEqual(this.bundleStackDisplayState, lightningLaneBundleDisplay.bundleStackDisplayState) && Intrinsics.areEqual(this.facilityParkId, lightningLaneBundleDisplay.facilityParkId) && Intrinsics.areEqual(this.guestIds, lightningLaneBundleDisplay.guestIds) && Intrinsics.areEqual(this.facilityId, lightningLaneBundleDisplay.facilityId);
        }

        @Nullable
        public final String getBundleStackDisplayState() {
            return this.bundleStackDisplayState;
        }

        @NotNull
        public final List<String> getFacilityId() {
            return this.facilityId;
        }

        @Nullable
        public final String getFacilityParkId() {
            return this.facilityParkId;
        }

        @Nullable
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        public int hashCode() {
            String str = this.bundleStackDisplayState;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.facilityParkId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<String> list = this.guestIds;
            return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.facilityId.hashCode();
        }

        @NotNull
        public String toString() {
            return "LightningLaneBundleDisplay(bundleStackDisplayState=" + this.bundleStackDisplayState + ", facilityParkId=" + this.facilityParkId + ", guestIds=" + this.guestIds + ", facilityId=" + this.facilityId + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData$ModifiableProduct;", "", RecommenderConstants.PRODUCT_ID, "", "productContentId", "parkIds", "", "orders", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData$OrderItemDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getParkIds", "()Ljava/util/List;", "getOrders", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ModifiableProduct {
        public static final int $stable = 8;

        @NotNull
        private final List<OrderItemDetails> orders;

        @NotNull
        private final List<String> parkIds;

        @NotNull
        private final String productContentId;

        @NotNull
        private final String productId;

        public ModifiableProduct(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull List<OrderItemDetails> list2) {
            Intrinsics.checkNotNullParameter(str, RecommenderConstants.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(str2, "productContentId");
            Intrinsics.checkNotNullParameter(list, "parkIds");
            Intrinsics.checkNotNullParameter(list2, "orders");
            this.productId = str;
            this.productContentId = str2;
            this.parkIds = list;
            this.orders = list2;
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
                list = modifiableProduct.parkIds;
            }
            if ((i & 8) != 0) {
                list2 = modifiableProduct.orders;
            }
            return modifiableProduct.copy(str, str2, list, list2);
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
            return this.parkIds;
        }

        @NotNull
        public final List<OrderItemDetails> component4() {
            return this.orders;
        }

        @NotNull
        public final ModifiableProduct copy(@NotNull String productId, @NotNull String productContentId, @NotNull List<String> parkIds, @NotNull List<OrderItemDetails> orders) {
            Intrinsics.checkNotNullParameter(productId, RecommenderConstants.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(productContentId, "productContentId");
            Intrinsics.checkNotNullParameter(parkIds, "parkIds");
            Intrinsics.checkNotNullParameter(orders, "orders");
            return new ModifiableProduct(productId, productContentId, parkIds, orders);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModifiableProduct)) {
                return false;
            }
            ModifiableProduct modifiableProduct = (ModifiableProduct) other;
            return Intrinsics.areEqual(this.productId, modifiableProduct.productId) && Intrinsics.areEqual(this.productContentId, modifiableProduct.productContentId) && Intrinsics.areEqual(this.parkIds, modifiableProduct.parkIds) && Intrinsics.areEqual(this.orders, modifiableProduct.orders);
        }

        @NotNull
        public final List<OrderItemDetails> getOrders() {
            return this.orders;
        }

        @NotNull
        public final List<String> getParkIds() {
            return this.parkIds;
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
            return (((((this.productId.hashCode() * 31) + this.productContentId.hashCode()) * 31) + this.parkIds.hashCode()) * 31) + this.orders.hashCode();
        }

        @NotNull
        public String toString() {
            return "ModifiableProduct(productId=" + this.productId + ", productContentId=" + this.productContentId + ", parkIds=" + this.parkIds + ", orders=" + this.orders + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003Ja\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData$OrderItemDetails;", "", RecommenderConstants.ORDER_ID, "", RecommenderConstants.PRODUCT_ID, RecommenderConstants.ORDER_ITEM_ID, "parkIds", "", "eligibleGuestIds", "modifiableGuestIds", "modifiable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "getOrderId", "()Ljava/lang/String;", "getProductId", "getOrderItemId", "getParkIds", "()Ljava/util/List;", "getEligibleGuestIds", "getModifiableGuestIds", "getModifiable", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItemDetails {
        public static final int $stable = 8;

        @NotNull
        private final List<String> eligibleGuestIds;
        private final boolean modifiable;

        @NotNull
        private final List<String> modifiableGuestIds;

        @NotNull
        private final String orderId;

        @NotNull
        private final String orderItemId;

        @NotNull
        private final List<String> parkIds;

        @NotNull
        private final String productId;

        public OrderItemDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, boolean z) {
            Intrinsics.checkNotNullParameter(str, RecommenderConstants.ORDER_ID);
            Intrinsics.checkNotNullParameter(str2, RecommenderConstants.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(str3, RecommenderConstants.ORDER_ITEM_ID);
            Intrinsics.checkNotNullParameter(list, "parkIds");
            Intrinsics.checkNotNullParameter(list2, "eligibleGuestIds");
            Intrinsics.checkNotNullParameter(list3, "modifiableGuestIds");
            this.orderId = str;
            this.productId = str2;
            this.orderItemId = str3;
            this.parkIds = list;
            this.eligibleGuestIds = list2;
            this.modifiableGuestIds = list3;
            this.modifiable = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItemDetails copy$default(OrderItemDetails orderItemDetails, String str, String str2, String str3, List list, List list2, List list3, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orderItemDetails.orderId;
            }
            if ((i & 2) != 0) {
                str2 = orderItemDetails.productId;
            }
            if ((i & 4) != 0) {
                str3 = orderItemDetails.orderItemId;
            }
            if ((i & 8) != 0) {
                list = orderItemDetails.parkIds;
            }
            if ((i & 16) != 0) {
                list2 = orderItemDetails.eligibleGuestIds;
            }
            if ((i & 32) != 0) {
                list3 = orderItemDetails.modifiableGuestIds;
            }
            if ((i & 64) != 0) {
                z = orderItemDetails.modifiable;
            }
            List list4 = list3;
            boolean z2 = z;
            List list5 = list2;
            String str4 = str3;
            return orderItemDetails.copy(str, str2, str4, list, list5, list4, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOrderItemId() {
            return this.orderItemId;
        }

        @NotNull
        public final List<String> component4() {
            return this.parkIds;
        }

        @NotNull
        public final List<String> component5() {
            return this.eligibleGuestIds;
        }

        @NotNull
        public final List<String> component6() {
            return this.modifiableGuestIds;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getModifiable() {
            return this.modifiable;
        }

        @NotNull
        public final OrderItemDetails copy(@NotNull String orderId, @NotNull String productId, @NotNull String orderItemId, @NotNull List<String> parkIds, @NotNull List<String> eligibleGuestIds, @NotNull List<String> modifiableGuestIds, boolean modifiable) {
            Intrinsics.checkNotNullParameter(orderId, RecommenderConstants.ORDER_ID);
            Intrinsics.checkNotNullParameter(productId, RecommenderConstants.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(orderItemId, RecommenderConstants.ORDER_ITEM_ID);
            Intrinsics.checkNotNullParameter(parkIds, "parkIds");
            Intrinsics.checkNotNullParameter(eligibleGuestIds, "eligibleGuestIds");
            Intrinsics.checkNotNullParameter(modifiableGuestIds, "modifiableGuestIds");
            return new OrderItemDetails(orderId, productId, orderItemId, parkIds, eligibleGuestIds, modifiableGuestIds, modifiable);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItemDetails)) {
                return false;
            }
            OrderItemDetails orderItemDetails = (OrderItemDetails) other;
            return Intrinsics.areEqual(this.orderId, orderItemDetails.orderId) && Intrinsics.areEqual(this.productId, orderItemDetails.productId) && Intrinsics.areEqual(this.orderItemId, orderItemDetails.orderItemId) && Intrinsics.areEqual(this.parkIds, orderItemDetails.parkIds) && Intrinsics.areEqual(this.eligibleGuestIds, orderItemDetails.eligibleGuestIds) && Intrinsics.areEqual(this.modifiableGuestIds, orderItemDetails.modifiableGuestIds) && this.modifiable == orderItemDetails.modifiable;
        }

        @NotNull
        public final List<String> getEligibleGuestIds() {
            return this.eligibleGuestIds;
        }

        public final boolean getModifiable() {
            return this.modifiable;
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

        @NotNull
        public final List<String> getParkIds() {
            return this.parkIds;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            return (((((((((((this.orderId.hashCode() * 31) + this.productId.hashCode()) * 31) + this.orderItemId.hashCode()) * 31) + this.parkIds.hashCode()) * 31) + this.eligibleGuestIds.hashCode()) * 31) + this.modifiableGuestIds.hashCode()) * 31) + Boolean.hashCode(this.modifiable);
        }

        @NotNull
        public String toString() {
            return "OrderItemDetails(orderId=" + this.orderId + ", productId=" + this.productId + ", orderItemId=" + this.orderItemId + ", parkIds=" + this.parkIds + ", eligibleGuestIds=" + this.eligibleGuestIds + ", modifiableGuestIds=" + this.modifiableGuestIds + ", modifiable=" + this.modifiable + ")";
        }
    }

    public RecommenderLLBannerDisplayData(@NotNull String str, @Nullable String str2, @Nullable LocalDateTime localDateTime, @Nullable List<LightningLaneBundleDisplay> list, @Nullable ModifiableProduct modifiableProduct) {
        Intrinsics.checkNotNullParameter(str, "bannerState");
        this.bannerState = str;
        this.productContentId = str2;
        this.eligibilityDateTime = localDateTime;
        this.multiPassDetails = list;
        this.modifiableProduct = modifiableProduct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderLLBannerDisplayData copy$default(RecommenderLLBannerDisplayData recommenderLLBannerDisplayData, String str, String str2, LocalDateTime localDateTime, List list, ModifiableProduct modifiableProduct, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderLLBannerDisplayData.bannerState;
        }
        if ((i & 2) != 0) {
            str2 = recommenderLLBannerDisplayData.productContentId;
        }
        if ((i & 4) != 0) {
            localDateTime = recommenderLLBannerDisplayData.eligibilityDateTime;
        }
        if ((i & 8) != 0) {
            list = recommenderLLBannerDisplayData.multiPassDetails;
        }
        if ((i & 16) != 0) {
            modifiableProduct = recommenderLLBannerDisplayData.modifiableProduct;
        }
        ModifiableProduct modifiableProduct2 = modifiableProduct;
        LocalDateTime localDateTime2 = localDateTime;
        return recommenderLLBannerDisplayData.copy(str, str2, localDateTime2, list, modifiableProduct2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBannerState() {
        return this.bannerState;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getEligibilityDateTime() {
        return this.eligibilityDateTime;
    }

    @Nullable
    public final List<LightningLaneBundleDisplay> component4() {
        return this.multiPassDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ModifiableProduct getModifiableProduct() {
        return this.modifiableProduct;
    }

    @NotNull
    public final RecommenderLLBannerDisplayData copy(@NotNull String bannerState, @Nullable String productContentId, @Nullable LocalDateTime eligibilityDateTime, @Nullable List<LightningLaneBundleDisplay> multiPassDetails, @Nullable ModifiableProduct modifiableProduct) {
        Intrinsics.checkNotNullParameter(bannerState, "bannerState");
        return new RecommenderLLBannerDisplayData(bannerState, productContentId, eligibilityDateTime, multiPassDetails, modifiableProduct);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderLLBannerDisplayData)) {
            return false;
        }
        RecommenderLLBannerDisplayData recommenderLLBannerDisplayData = (RecommenderLLBannerDisplayData) other;
        return Intrinsics.areEqual(this.bannerState, recommenderLLBannerDisplayData.bannerState) && Intrinsics.areEqual(this.productContentId, recommenderLLBannerDisplayData.productContentId) && Intrinsics.areEqual(this.eligibilityDateTime, recommenderLLBannerDisplayData.eligibilityDateTime) && Intrinsics.areEqual(this.multiPassDetails, recommenderLLBannerDisplayData.multiPassDetails) && Intrinsics.areEqual(this.modifiableProduct, recommenderLLBannerDisplayData.modifiableProduct);
    }

    @NotNull
    public final String getBannerState() {
        return this.bannerState;
    }

    @Nullable
    public final LocalDateTime getEligibilityDateTime() {
        return this.eligibilityDateTime;
    }

    @Nullable
    public final ModifiableProduct getModifiableProduct() {
        return this.modifiableProduct;
    }

    @Nullable
    public final List<LightningLaneBundleDisplay> getMultiPassDetails() {
        return this.multiPassDetails;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    public int hashCode() {
        int iHashCode = this.bannerState.hashCode() * 31;
        String str = this.productContentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalDateTime localDateTime = this.eligibilityDateTime;
        int iHashCode3 = (iHashCode2 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        List<LightningLaneBundleDisplay> list = this.multiPassDetails;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        ModifiableProduct modifiableProduct = this.modifiableProduct;
        return iHashCode4 + (modifiableProduct != null ? modifiableProduct.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderLLBannerDisplayData(bannerState=" + this.bannerState + ", productContentId=" + this.productContentId + ", eligibilityDateTime=" + this.eligibilityDateTime + ", multiPassDetails=" + this.multiPassDetails + ", modifiableProduct=" + this.modifiableProduct + ")";
    }

    public /* synthetic */ RecommenderLLBannerDisplayData(String str, String str2, LocalDateTime localDateTime, List list, ModifiableProduct modifiableProduct, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : localDateTime, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : modifiableProduct);
    }
}
