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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\b\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001eB!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse;", "", "purchasedBanners", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLanePurchasedBannerDisplay;", "notPurchasedBanner", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneNotPurchasedBannerDisplay;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneNotPurchasedBannerDisplay;)V", "getPurchasedBanners", "()Ljava/util/List;", "getNotPurchasedBanner", "()Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneNotPurchasedBannerDisplay;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LightningLanePurchasedBannerDisplay", "RedeemableExperience", "LightningLaneBundleDisplay", "LightningLanePurchasedBannerModifiableProduct", "OrderItemDetails", "BundleDetails", "LightningLaneNotPurchasedBannerDisplay", "LightningLaneBannerReminder", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ItineraryLightningLaneBannerDisplayResponse {

    @Nullable
    private final LightningLaneNotPurchasedBannerDisplay notPurchasedBanner;

    @Nullable
    private final List<LightningLanePurchasedBannerDisplay> purchasedBanners;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$BundleDetails;", "", "bundleStackDisplayState", "", RecommenderServiceConstants.GUEST_IDS, "", "orderIds", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getBundleStackDisplayState", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getOrderIds", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class BundleDetails {

        @Nullable
        private final String bundleStackDisplayState;

        @Nullable
        private final List<String> guestIds;

        @Nullable
        private final List<String> orderIds;

        public BundleDetails(@Nullable String str, @Nullable List<String> list, @Nullable List<String> list2) {
            this.bundleStackDisplayState = str;
            this.guestIds = list;
            this.orderIds = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BundleDetails copy$default(BundleDetails bundleDetails, String str, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bundleDetails.bundleStackDisplayState;
            }
            if ((i & 2) != 0) {
                list = bundleDetails.guestIds;
            }
            if ((i & 4) != 0) {
                list2 = bundleDetails.orderIds;
            }
            return bundleDetails.copy(str, list, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBundleStackDisplayState() {
            return this.bundleStackDisplayState;
        }

        @Nullable
        public final List<String> component2() {
            return this.guestIds;
        }

        @Nullable
        public final List<String> component3() {
            return this.orderIds;
        }

        @NotNull
        public final BundleDetails copy(@Nullable String bundleStackDisplayState, @Nullable List<String> guestIds, @Nullable List<String> orderIds) {
            return new BundleDetails(bundleStackDisplayState, guestIds, orderIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleDetails)) {
                return false;
            }
            BundleDetails bundleDetails = (BundleDetails) other;
            return Intrinsics.areEqual(this.bundleStackDisplayState, bundleDetails.bundleStackDisplayState) && Intrinsics.areEqual(this.guestIds, bundleDetails.guestIds) && Intrinsics.areEqual(this.orderIds, bundleDetails.orderIds);
        }

        @Nullable
        public final String getBundleStackDisplayState() {
            return this.bundleStackDisplayState;
        }

        @Nullable
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        @Nullable
        public final List<String> getOrderIds() {
            return this.orderIds;
        }

        public int hashCode() {
            String str = this.bundleStackDisplayState;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.guestIds;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.orderIds;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BundleDetails(bundleStackDisplayState=" + this.bundleStackDisplayState + ", guestIds=" + this.guestIds + ", orderIds=" + this.orderIds + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneBannerReminder;", "", "eligibilityDateTime", "", "<init>", "(Ljava/lang/String;)V", "getEligibilityDateTime", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class LightningLaneBannerReminder {

        @Nullable
        private final String eligibilityDateTime;

        public LightningLaneBannerReminder(@Nullable String str) {
            this.eligibilityDateTime = str;
        }

        public static /* synthetic */ LightningLaneBannerReminder copy$default(LightningLaneBannerReminder lightningLaneBannerReminder, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lightningLaneBannerReminder.eligibilityDateTime;
            }
            return lightningLaneBannerReminder.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEligibilityDateTime() {
            return this.eligibilityDateTime;
        }

        @NotNull
        public final LightningLaneBannerReminder copy(@Nullable String eligibilityDateTime) {
            return new LightningLaneBannerReminder(eligibilityDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LightningLaneBannerReminder) && Intrinsics.areEqual(this.eligibilityDateTime, ((LightningLaneBannerReminder) other).eligibilityDateTime);
        }

        @Nullable
        public final String getEligibilityDateTime() {
            return this.eligibilityDateTime;
        }

        public int hashCode() {
            String str = this.eligibilityDateTime;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "LightningLaneBannerReminder(eligibilityDateTime=" + this.eligibilityDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneBundleDisplay;", "", RecommenderServiceConstants.GUEST_IDS, "", "", "bundleStackDisplayState", "nextRedeemableExperiences", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$RedeemableExperience;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getGuestIds", "()Ljava/util/List;", "getBundleStackDisplayState", "()Ljava/lang/String;", "getNextRedeemableExperiences", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class LightningLaneBundleDisplay {

        @Nullable
        private final String bundleStackDisplayState;

        @Nullable
        private final List<String> guestIds;

        @Nullable
        private final List<RedeemableExperience> nextRedeemableExperiences;

        public LightningLaneBundleDisplay(@Nullable List<String> list, @Nullable String str, @Nullable List<RedeemableExperience> list2) {
            this.guestIds = list;
            this.bundleStackDisplayState = str;
            this.nextRedeemableExperiences = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LightningLaneBundleDisplay copy$default(LightningLaneBundleDisplay lightningLaneBundleDisplay, List list, String str, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = lightningLaneBundleDisplay.guestIds;
            }
            if ((i & 2) != 0) {
                str = lightningLaneBundleDisplay.bundleStackDisplayState;
            }
            if ((i & 4) != 0) {
                list2 = lightningLaneBundleDisplay.nextRedeemableExperiences;
            }
            return lightningLaneBundleDisplay.copy(list, str, list2);
        }

        @Nullable
        public final List<String> component1() {
            return this.guestIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBundleStackDisplayState() {
            return this.bundleStackDisplayState;
        }

        @Nullable
        public final List<RedeemableExperience> component3() {
            return this.nextRedeemableExperiences;
        }

        @NotNull
        public final LightningLaneBundleDisplay copy(@Nullable List<String> guestIds, @Nullable String bundleStackDisplayState, @Nullable List<RedeemableExperience> nextRedeemableExperiences) {
            return new LightningLaneBundleDisplay(guestIds, bundleStackDisplayState, nextRedeemableExperiences);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LightningLaneBundleDisplay)) {
                return false;
            }
            LightningLaneBundleDisplay lightningLaneBundleDisplay = (LightningLaneBundleDisplay) other;
            return Intrinsics.areEqual(this.guestIds, lightningLaneBundleDisplay.guestIds) && Intrinsics.areEqual(this.bundleStackDisplayState, lightningLaneBundleDisplay.bundleStackDisplayState) && Intrinsics.areEqual(this.nextRedeemableExperiences, lightningLaneBundleDisplay.nextRedeemableExperiences);
        }

        @Nullable
        public final String getBundleStackDisplayState() {
            return this.bundleStackDisplayState;
        }

        @Nullable
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        @Nullable
        public final List<RedeemableExperience> getNextRedeemableExperiences() {
            return this.nextRedeemableExperiences;
        }

        public int hashCode() {
            List<String> list = this.guestIds;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.bundleStackDisplayState;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<RedeemableExperience> list2 = this.nextRedeemableExperiences;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LightningLaneBundleDisplay(guestIds=" + this.guestIds + ", bundleStackDisplayState=" + this.bundleStackDisplayState + ", nextRedeemableExperiences=" + this.nextRedeemableExperiences + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneNotPurchasedBannerDisplay;", "", "bannerNotPurchasedDisplayState", "", "bannerReminder", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneBannerReminder;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneBannerReminder;)V", "getBannerNotPurchasedDisplayState", "()Ljava/lang/String;", "getBannerReminder", "()Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneBannerReminder;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class LightningLaneNotPurchasedBannerDisplay {

        @Nullable
        private final String bannerNotPurchasedDisplayState;

        @Nullable
        private final LightningLaneBannerReminder bannerReminder;

        public LightningLaneNotPurchasedBannerDisplay(@Nullable String str, @Nullable LightningLaneBannerReminder lightningLaneBannerReminder) {
            this.bannerNotPurchasedDisplayState = str;
            this.bannerReminder = lightningLaneBannerReminder;
        }

        public static /* synthetic */ LightningLaneNotPurchasedBannerDisplay copy$default(LightningLaneNotPurchasedBannerDisplay lightningLaneNotPurchasedBannerDisplay, String str, LightningLaneBannerReminder lightningLaneBannerReminder, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lightningLaneNotPurchasedBannerDisplay.bannerNotPurchasedDisplayState;
            }
            if ((i & 2) != 0) {
                lightningLaneBannerReminder = lightningLaneNotPurchasedBannerDisplay.bannerReminder;
            }
            return lightningLaneNotPurchasedBannerDisplay.copy(str, lightningLaneBannerReminder);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBannerNotPurchasedDisplayState() {
            return this.bannerNotPurchasedDisplayState;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LightningLaneBannerReminder getBannerReminder() {
            return this.bannerReminder;
        }

        @NotNull
        public final LightningLaneNotPurchasedBannerDisplay copy(@Nullable String bannerNotPurchasedDisplayState, @Nullable LightningLaneBannerReminder bannerReminder) {
            return new LightningLaneNotPurchasedBannerDisplay(bannerNotPurchasedDisplayState, bannerReminder);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LightningLaneNotPurchasedBannerDisplay)) {
                return false;
            }
            LightningLaneNotPurchasedBannerDisplay lightningLaneNotPurchasedBannerDisplay = (LightningLaneNotPurchasedBannerDisplay) other;
            return Intrinsics.areEqual(this.bannerNotPurchasedDisplayState, lightningLaneNotPurchasedBannerDisplay.bannerNotPurchasedDisplayState) && Intrinsics.areEqual(this.bannerReminder, lightningLaneNotPurchasedBannerDisplay.bannerReminder);
        }

        @Nullable
        public final String getBannerNotPurchasedDisplayState() {
            return this.bannerNotPurchasedDisplayState;
        }

        @Nullable
        public final LightningLaneBannerReminder getBannerReminder() {
            return this.bannerReminder;
        }

        public int hashCode() {
            String str = this.bannerNotPurchasedDisplayState;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            LightningLaneBannerReminder lightningLaneBannerReminder = this.bannerReminder;
            return iHashCode + (lightningLaneBannerReminder != null ? lightningLaneBannerReminder.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LightningLaneNotPurchasedBannerDisplay(bannerNotPurchasedDisplayState=" + this.bannerNotPurchasedDisplayState + ", bannerReminder=" + this.bannerReminder + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLanePurchasedBannerDisplay;", "", "bannerPurchasedDisplayState", "", "productContentId", "bannerNextRedeemableExperiences", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$RedeemableExperience;", "multiPassDetails", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLaneBundleDisplay;", "modifiableProduct", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLanePurchasedBannerModifiableProduct;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLanePurchasedBannerModifiableProduct;)V", "getBannerPurchasedDisplayState", "()Ljava/lang/String;", "getProductContentId", "getBannerNextRedeemableExperiences", "()Ljava/util/List;", "getMultiPassDetails", "getModifiableProduct", "()Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLanePurchasedBannerModifiableProduct;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class LightningLanePurchasedBannerDisplay {

        @Nullable
        private final List<RedeemableExperience> bannerNextRedeemableExperiences;

        @Nullable
        private final String bannerPurchasedDisplayState;

        @Nullable
        private final LightningLanePurchasedBannerModifiableProduct modifiableProduct;

        @Nullable
        private final List<LightningLaneBundleDisplay> multiPassDetails;

        @Nullable
        private final String productContentId;

        public LightningLanePurchasedBannerDisplay(@Nullable String str, @Nullable String str2, @Nullable List<RedeemableExperience> list, @Nullable List<LightningLaneBundleDisplay> list2, @Nullable LightningLanePurchasedBannerModifiableProduct lightningLanePurchasedBannerModifiableProduct) {
            this.bannerPurchasedDisplayState = str;
            this.productContentId = str2;
            this.bannerNextRedeemableExperiences = list;
            this.multiPassDetails = list2;
            this.modifiableProduct = lightningLanePurchasedBannerModifiableProduct;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LightningLanePurchasedBannerDisplay copy$default(LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay, String str, String str2, List list, List list2, LightningLanePurchasedBannerModifiableProduct lightningLanePurchasedBannerModifiableProduct, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lightningLanePurchasedBannerDisplay.bannerPurchasedDisplayState;
            }
            if ((i & 2) != 0) {
                str2 = lightningLanePurchasedBannerDisplay.productContentId;
            }
            if ((i & 4) != 0) {
                list = lightningLanePurchasedBannerDisplay.bannerNextRedeemableExperiences;
            }
            if ((i & 8) != 0) {
                list2 = lightningLanePurchasedBannerDisplay.multiPassDetails;
            }
            if ((i & 16) != 0) {
                lightningLanePurchasedBannerModifiableProduct = lightningLanePurchasedBannerDisplay.modifiableProduct;
            }
            LightningLanePurchasedBannerModifiableProduct lightningLanePurchasedBannerModifiableProduct2 = lightningLanePurchasedBannerModifiableProduct;
            List list3 = list;
            return lightningLanePurchasedBannerDisplay.copy(str, str2, list3, list2, lightningLanePurchasedBannerModifiableProduct2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBannerPurchasedDisplayState() {
            return this.bannerPurchasedDisplayState;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @Nullable
        public final List<RedeemableExperience> component3() {
            return this.bannerNextRedeemableExperiences;
        }

        @Nullable
        public final List<LightningLaneBundleDisplay> component4() {
            return this.multiPassDetails;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LightningLanePurchasedBannerModifiableProduct getModifiableProduct() {
            return this.modifiableProduct;
        }

        @NotNull
        public final LightningLanePurchasedBannerDisplay copy(@Nullable String bannerPurchasedDisplayState, @Nullable String productContentId, @Nullable List<RedeemableExperience> bannerNextRedeemableExperiences, @Nullable List<LightningLaneBundleDisplay> multiPassDetails, @Nullable LightningLanePurchasedBannerModifiableProduct modifiableProduct) {
            return new LightningLanePurchasedBannerDisplay(bannerPurchasedDisplayState, productContentId, bannerNextRedeemableExperiences, multiPassDetails, modifiableProduct);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LightningLanePurchasedBannerDisplay)) {
                return false;
            }
            LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay = (LightningLanePurchasedBannerDisplay) other;
            return Intrinsics.areEqual(this.bannerPurchasedDisplayState, lightningLanePurchasedBannerDisplay.bannerPurchasedDisplayState) && Intrinsics.areEqual(this.productContentId, lightningLanePurchasedBannerDisplay.productContentId) && Intrinsics.areEqual(this.bannerNextRedeemableExperiences, lightningLanePurchasedBannerDisplay.bannerNextRedeemableExperiences) && Intrinsics.areEqual(this.multiPassDetails, lightningLanePurchasedBannerDisplay.multiPassDetails) && Intrinsics.areEqual(this.modifiableProduct, lightningLanePurchasedBannerDisplay.modifiableProduct);
        }

        @Nullable
        public final List<RedeemableExperience> getBannerNextRedeemableExperiences() {
            return this.bannerNextRedeemableExperiences;
        }

        @Nullable
        public final String getBannerPurchasedDisplayState() {
            return this.bannerPurchasedDisplayState;
        }

        @Nullable
        public final LightningLanePurchasedBannerModifiableProduct getModifiableProduct() {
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
            String str = this.bannerPurchasedDisplayState;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productContentId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<RedeemableExperience> list = this.bannerNextRedeemableExperiences;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<LightningLaneBundleDisplay> list2 = this.multiPassDetails;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            LightningLanePurchasedBannerModifiableProduct lightningLanePurchasedBannerModifiableProduct = this.modifiableProduct;
            return iHashCode4 + (lightningLanePurchasedBannerModifiableProduct != null ? lightningLanePurchasedBannerModifiableProduct.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LightningLanePurchasedBannerDisplay(bannerPurchasedDisplayState=" + this.bannerPurchasedDisplayState + ", productContentId=" + this.productContentId + ", bannerNextRedeemableExperiences=" + this.bannerNextRedeemableExperiences + ", multiPassDetails=" + this.multiPassDetails + ", modifiableProduct=" + this.modifiableProduct + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$LightningLanePurchasedBannerModifiableProduct;", "", "productId", "", "productContentId", "parkIds", "", "orders", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$OrderItemDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getParkIds", "()Ljava/util/List;", "getOrders", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class LightningLanePurchasedBannerModifiableProduct {

        @Nullable
        private final List<OrderItemDetails> orders;

        @Nullable
        private final List<String> parkIds;

        @Nullable
        private final String productContentId;

        @Nullable
        private final String productId;

        public LightningLanePurchasedBannerModifiableProduct(@Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable List<OrderItemDetails> list2) {
            this.productId = str;
            this.productContentId = str2;
            this.parkIds = list;
            this.orders = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LightningLanePurchasedBannerModifiableProduct copy$default(LightningLanePurchasedBannerModifiableProduct lightningLanePurchasedBannerModifiableProduct, String str, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lightningLanePurchasedBannerModifiableProduct.productId;
            }
            if ((i & 2) != 0) {
                str2 = lightningLanePurchasedBannerModifiableProduct.productContentId;
            }
            if ((i & 4) != 0) {
                list = lightningLanePurchasedBannerModifiableProduct.parkIds;
            }
            if ((i & 8) != 0) {
                list2 = lightningLanePurchasedBannerModifiableProduct.orders;
            }
            return lightningLanePurchasedBannerModifiableProduct.copy(str, str2, list, list2);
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
            return this.parkIds;
        }

        @Nullable
        public final List<OrderItemDetails> component4() {
            return this.orders;
        }

        @NotNull
        public final LightningLanePurchasedBannerModifiableProduct copy(@Nullable String productId, @Nullable String productContentId, @Nullable List<String> parkIds, @Nullable List<OrderItemDetails> orders) {
            return new LightningLanePurchasedBannerModifiableProduct(productId, productContentId, parkIds, orders);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LightningLanePurchasedBannerModifiableProduct)) {
                return false;
            }
            LightningLanePurchasedBannerModifiableProduct lightningLanePurchasedBannerModifiableProduct = (LightningLanePurchasedBannerModifiableProduct) other;
            return Intrinsics.areEqual(this.productId, lightningLanePurchasedBannerModifiableProduct.productId) && Intrinsics.areEqual(this.productContentId, lightningLanePurchasedBannerModifiableProduct.productContentId) && Intrinsics.areEqual(this.parkIds, lightningLanePurchasedBannerModifiableProduct.parkIds) && Intrinsics.areEqual(this.orders, lightningLanePurchasedBannerModifiableProduct.orders);
        }

        @Nullable
        public final List<OrderItemDetails> getOrders() {
            return this.orders;
        }

        @Nullable
        public final List<String> getParkIds() {
            return this.parkIds;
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
            List<String> list = this.parkIds;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<OrderItemDetails> list2 = this.orders;
            return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LightningLanePurchasedBannerModifiableProduct(productId=" + this.productId + ", productContentId=" + this.productContentId + ", parkIds=" + this.parkIds + ", orders=" + this.orders + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017Jt\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$OrderItemDetails;", "", "orderId", "", "productId", "orderItemId", "parkIds", "", "eligibleGuestIds", "modifiableGuestIds", "modifiable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V", "getOrderId", "()Ljava/lang/String;", "getProductId", "getOrderItemId", "getParkIds", "()Ljava/util/List;", "getEligibleGuestIds", "getModifiableGuestIds", "getModifiable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$OrderItemDetails;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class OrderItemDetails {

        @Nullable
        private final List<String> eligibleGuestIds;

        @Nullable
        private final Boolean modifiable;

        @Nullable
        private final List<String> modifiableGuestIds;

        @Nullable
        private final String orderId;

        @Nullable
        private final String orderItemId;

        @Nullable
        private final List<String> parkIds;

        @Nullable
        private final String productId;

        public OrderItemDetails(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable Boolean bool) {
            this.orderId = str;
            this.productId = str2;
            this.orderItemId = str3;
            this.parkIds = list;
            this.eligibleGuestIds = list2;
            this.modifiableGuestIds = list3;
            this.modifiable = bool;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItemDetails copy$default(OrderItemDetails orderItemDetails, String str, String str2, String str3, List list, List list2, List list3, Boolean bool, int i, Object obj) {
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
                bool = orderItemDetails.modifiable;
            }
            List list4 = list3;
            Boolean bool2 = bool;
            List list5 = list2;
            String str4 = str3;
            return orderItemDetails.copy(str, str2, str4, list, list5, list4, bool2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOrderItemId() {
            return this.orderItemId;
        }

        @Nullable
        public final List<String> component4() {
            return this.parkIds;
        }

        @Nullable
        public final List<String> component5() {
            return this.eligibleGuestIds;
        }

        @Nullable
        public final List<String> component6() {
            return this.modifiableGuestIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Boolean getModifiable() {
            return this.modifiable;
        }

        @NotNull
        public final OrderItemDetails copy(@Nullable String orderId, @Nullable String productId, @Nullable String orderItemId, @Nullable List<String> parkIds, @Nullable List<String> eligibleGuestIds, @Nullable List<String> modifiableGuestIds, @Nullable Boolean modifiable) {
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
            return Intrinsics.areEqual(this.orderId, orderItemDetails.orderId) && Intrinsics.areEqual(this.productId, orderItemDetails.productId) && Intrinsics.areEqual(this.orderItemId, orderItemDetails.orderItemId) && Intrinsics.areEqual(this.parkIds, orderItemDetails.parkIds) && Intrinsics.areEqual(this.eligibleGuestIds, orderItemDetails.eligibleGuestIds) && Intrinsics.areEqual(this.modifiableGuestIds, orderItemDetails.modifiableGuestIds) && Intrinsics.areEqual(this.modifiable, orderItemDetails.modifiable);
        }

        @Nullable
        public final List<String> getEligibleGuestIds() {
            return this.eligibleGuestIds;
        }

        @Nullable
        public final Boolean getModifiable() {
            return this.modifiable;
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

        @Nullable
        public final List<String> getParkIds() {
            return this.parkIds;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            String str = this.orderId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.orderItemId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<String> list = this.parkIds;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.eligibleGuestIds;
            int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<String> list3 = this.modifiableGuestIds;
            int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
            Boolean bool = this.modifiable;
            return iHashCode6 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrderItemDetails(orderId=" + this.orderId + ", productId=" + this.productId + ", orderItemId=" + this.orderItemId + ", parkIds=" + this.parkIds + ", eligibleGuestIds=" + this.eligibleGuestIds + ", modifiableGuestIds=" + this.modifiableGuestIds + ", modifiable=" + this.modifiable + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse$RedeemableExperience;", "", "facilityId", "", "<init>", "(Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class RedeemableExperience {

        @Nullable
        private final String facilityId;

        public RedeemableExperience(@Nullable String str) {
            this.facilityId = str;
        }

        public static /* synthetic */ RedeemableExperience copy$default(RedeemableExperience redeemableExperience, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = redeemableExperience.facilityId;
            }
            return redeemableExperience.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @NotNull
        public final RedeemableExperience copy(@Nullable String facilityId) {
            return new RedeemableExperience(facilityId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RedeemableExperience) && Intrinsics.areEqual(this.facilityId, ((RedeemableExperience) other).facilityId);
        }

        @Nullable
        public final String getFacilityId() {
            return this.facilityId;
        }

        public int hashCode() {
            String str = this.facilityId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "RedeemableExperience(facilityId=" + this.facilityId + ")";
        }
    }

    public ItineraryLightningLaneBannerDisplayResponse(@Nullable List<LightningLanePurchasedBannerDisplay> list, @Nullable LightningLaneNotPurchasedBannerDisplay lightningLaneNotPurchasedBannerDisplay) {
        this.purchasedBanners = list;
        this.notPurchasedBanner = lightningLaneNotPurchasedBannerDisplay;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItineraryLightningLaneBannerDisplayResponse copy$default(ItineraryLightningLaneBannerDisplayResponse itineraryLightningLaneBannerDisplayResponse, List list, LightningLaneNotPurchasedBannerDisplay lightningLaneNotPurchasedBannerDisplay, int i, Object obj) {
        if ((i & 1) != 0) {
            list = itineraryLightningLaneBannerDisplayResponse.purchasedBanners;
        }
        if ((i & 2) != 0) {
            lightningLaneNotPurchasedBannerDisplay = itineraryLightningLaneBannerDisplayResponse.notPurchasedBanner;
        }
        return itineraryLightningLaneBannerDisplayResponse.copy(list, lightningLaneNotPurchasedBannerDisplay);
    }

    @Nullable
    public final List<LightningLanePurchasedBannerDisplay> component1() {
        return this.purchasedBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LightningLaneNotPurchasedBannerDisplay getNotPurchasedBanner() {
        return this.notPurchasedBanner;
    }

    @NotNull
    public final ItineraryLightningLaneBannerDisplayResponse copy(@Nullable List<LightningLanePurchasedBannerDisplay> purchasedBanners, @Nullable LightningLaneNotPurchasedBannerDisplay notPurchasedBanner) {
        return new ItineraryLightningLaneBannerDisplayResponse(purchasedBanners, notPurchasedBanner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryLightningLaneBannerDisplayResponse)) {
            return false;
        }
        ItineraryLightningLaneBannerDisplayResponse itineraryLightningLaneBannerDisplayResponse = (ItineraryLightningLaneBannerDisplayResponse) other;
        return Intrinsics.areEqual(this.purchasedBanners, itineraryLightningLaneBannerDisplayResponse.purchasedBanners) && Intrinsics.areEqual(this.notPurchasedBanner, itineraryLightningLaneBannerDisplayResponse.notPurchasedBanner);
    }

    @Nullable
    public final LightningLaneNotPurchasedBannerDisplay getNotPurchasedBanner() {
        return this.notPurchasedBanner;
    }

    @Nullable
    public final List<LightningLanePurchasedBannerDisplay> getPurchasedBanners() {
        return this.purchasedBanners;
    }

    public int hashCode() {
        List<LightningLanePurchasedBannerDisplay> list = this.purchasedBanners;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        LightningLaneNotPurchasedBannerDisplay lightningLaneNotPurchasedBannerDisplay = this.notPurchasedBanner;
        return iHashCode + (lightningLaneNotPurchasedBannerDisplay != null ? lightningLaneNotPurchasedBannerDisplay.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItineraryLightningLaneBannerDisplayResponse(purchasedBanners=" + this.purchasedBanners + ", notPurchasedBanner=" + this.notPurchasedBanner + ")";
    }
}
