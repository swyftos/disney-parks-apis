package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderItineraryAlertIndicator;
import com.disney.wdpro.recommender.services.model.IItinerary;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState;", "", "Loaded", "ErrorWhileLoading", "UserExpiredError", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState$ErrorWhileLoading;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState$Loaded;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState$UserExpiredError;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecommenderMyDayState {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState$ErrorWhileLoading;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState;", "itinerarySummaryPark", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "vasCallFailed", "", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;Z)V", "getItinerarySummaryPark", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "getVasCallFailed", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ErrorWhileLoading implements RecommenderMyDayState {
        public static final int $stable = 0;

        @NotNull
        private final RecommenderItinerarySummaryPark itinerarySummaryPark;
        private final boolean vasCallFailed;

        public ErrorWhileLoading(@NotNull RecommenderItinerarySummaryPark recommenderItinerarySummaryPark, boolean z) {
            Intrinsics.checkNotNullParameter(recommenderItinerarySummaryPark, "itinerarySummaryPark");
            this.itinerarySummaryPark = recommenderItinerarySummaryPark;
            this.vasCallFailed = z;
        }

        public static /* synthetic */ ErrorWhileLoading copy$default(ErrorWhileLoading errorWhileLoading, RecommenderItinerarySummaryPark recommenderItinerarySummaryPark, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                recommenderItinerarySummaryPark = errorWhileLoading.itinerarySummaryPark;
            }
            if ((i & 2) != 0) {
                z = errorWhileLoading.vasCallFailed;
            }
            return errorWhileLoading.copy(recommenderItinerarySummaryPark, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecommenderItinerarySummaryPark getItinerarySummaryPark() {
            return this.itinerarySummaryPark;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getVasCallFailed() {
            return this.vasCallFailed;
        }

        @NotNull
        public final ErrorWhileLoading copy(@NotNull RecommenderItinerarySummaryPark itinerarySummaryPark, boolean vasCallFailed) {
            Intrinsics.checkNotNullParameter(itinerarySummaryPark, "itinerarySummaryPark");
            return new ErrorWhileLoading(itinerarySummaryPark, vasCallFailed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorWhileLoading)) {
                return false;
            }
            ErrorWhileLoading errorWhileLoading = (ErrorWhileLoading) other;
            return Intrinsics.areEqual(this.itinerarySummaryPark, errorWhileLoading.itinerarySummaryPark) && this.vasCallFailed == errorWhileLoading.vasCallFailed;
        }

        @NotNull
        public final RecommenderItinerarySummaryPark getItinerarySummaryPark() {
            return this.itinerarySummaryPark;
        }

        public final boolean getVasCallFailed() {
            return this.vasCallFailed;
        }

        public int hashCode() {
            return (this.itinerarySummaryPark.hashCode() * 31) + Boolean.hashCode(this.vasCallFailed);
        }

        @NotNull
        public String toString() {
            return "ErrorWhileLoading(itinerarySummaryPark=" + this.itinerarySummaryPark + ", vasCallFailed=" + this.vasCallFailed + ")";
        }
    }

    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0007\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010&J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u00105\u001a\u00020\u000eHÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0007HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007HÆ\u0003J¤\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00072\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00072\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020AHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0011\u0010\u0012\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 ¨\u0006B"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState$Loaded;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState;", "reminderCardContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "itineraryItems", "Lcom/disney/wdpro/recommender/services/model/IItinerary;", "recommendedActivitiesData", "", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "itinerarySummaryPark", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "geniePlusData", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGeniePlus;", "itineraryConflicted", "", "itineraryCacheItems", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "vasCallFailed", "itineraryAlerts", "Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderItineraryAlertIndicator;", "bundleBanners", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "premierBanner", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;Lcom/disney/wdpro/recommender/services/model/IItinerary;Ljava/util/List;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGeniePlus;Ljava/lang/Boolean;Ljava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getReminderCardContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "getItineraryItems", "()Lcom/disney/wdpro/recommender/services/model/IItinerary;", "getRecommendedActivitiesData", "()Ljava/util/List;", "getItinerarySummaryPark", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "getGeniePlusData", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGeniePlus;", "getItineraryConflicted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItineraryCacheItems", "getVasCallFailed", "()Z", "getItineraryAlerts", "getBundleBanners", "getPremierBanner", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;Lcom/disney/wdpro/recommender/services/model/IItinerary;Ljava/util/List;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGeniePlus;Ljava/lang/Boolean;Ljava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState$Loaded;", "equals", "other", "", "hashCode", "", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Loaded implements RecommenderMyDayState {
        public static final int $stable = 8;

        @NotNull
        private final List<RecommenderLLBundleContent> bundleBanners;

        @Nullable
        private final RecommenderGeniePlus geniePlusData;

        @Nullable
        private final List<RecommenderItineraryAlertIndicator> itineraryAlerts;

        @NotNull
        private final List<ItineraryItem> itineraryCacheItems;

        @Nullable
        private final Boolean itineraryConflicted;

        @Nullable
        private final IItinerary itineraryItems;

        @NotNull
        private final RecommenderItinerarySummaryPark itinerarySummaryPark;

        @NotNull
        private final List<RecommenderPremierPassBannerContent> premierBanner;

        @NotNull
        private final List<RecommenderRAContent> recommendedActivitiesData;

        @Nullable
        private final RecommenderGpPurchaseReminderSectionContent reminderCardContent;
        private final boolean vasCallFailed;

        public Loaded(@Nullable RecommenderGpPurchaseReminderSectionContent recommenderGpPurchaseReminderSectionContent, @Nullable IItinerary iItinerary, @NotNull List<RecommenderRAContent> list, @NotNull RecommenderItinerarySummaryPark recommenderItinerarySummaryPark, @Nullable RecommenderGeniePlus recommenderGeniePlus, @Nullable Boolean bool, @NotNull List<ItineraryItem> list2, boolean z, @Nullable List<RecommenderItineraryAlertIndicator> list3, @NotNull List<RecommenderLLBundleContent> list4, @NotNull List<RecommenderPremierPassBannerContent> list5) {
            Intrinsics.checkNotNullParameter(list, "recommendedActivitiesData");
            Intrinsics.checkNotNullParameter(recommenderItinerarySummaryPark, "itinerarySummaryPark");
            Intrinsics.checkNotNullParameter(list2, "itineraryCacheItems");
            Intrinsics.checkNotNullParameter(list4, "bundleBanners");
            Intrinsics.checkNotNullParameter(list5, "premierBanner");
            this.reminderCardContent = recommenderGpPurchaseReminderSectionContent;
            this.itineraryItems = iItinerary;
            this.recommendedActivitiesData = list;
            this.itinerarySummaryPark = recommenderItinerarySummaryPark;
            this.geniePlusData = recommenderGeniePlus;
            this.itineraryConflicted = bool;
            this.itineraryCacheItems = list2;
            this.vasCallFailed = z;
            this.itineraryAlerts = list3;
            this.bundleBanners = list4;
            this.premierBanner = list5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Loaded copy$default(Loaded loaded, RecommenderGpPurchaseReminderSectionContent recommenderGpPurchaseReminderSectionContent, IItinerary iItinerary, List list, RecommenderItinerarySummaryPark recommenderItinerarySummaryPark, RecommenderGeniePlus recommenderGeniePlus, Boolean bool, List list2, boolean z, List list3, List list4, List list5, int i, Object obj) {
            if ((i & 1) != 0) {
                recommenderGpPurchaseReminderSectionContent = loaded.reminderCardContent;
            }
            if ((i & 2) != 0) {
                iItinerary = loaded.itineraryItems;
            }
            if ((i & 4) != 0) {
                list = loaded.recommendedActivitiesData;
            }
            if ((i & 8) != 0) {
                recommenderItinerarySummaryPark = loaded.itinerarySummaryPark;
            }
            if ((i & 16) != 0) {
                recommenderGeniePlus = loaded.geniePlusData;
            }
            if ((i & 32) != 0) {
                bool = loaded.itineraryConflicted;
            }
            if ((i & 64) != 0) {
                list2 = loaded.itineraryCacheItems;
            }
            if ((i & 128) != 0) {
                z = loaded.vasCallFailed;
            }
            if ((i & 256) != 0) {
                list3 = loaded.itineraryAlerts;
            }
            if ((i & 512) != 0) {
                list4 = loaded.bundleBanners;
            }
            if ((i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
                list5 = loaded.premierBanner;
            }
            List list6 = list4;
            List list7 = list5;
            boolean z2 = z;
            List list8 = list3;
            Boolean bool2 = bool;
            List list9 = list2;
            RecommenderGeniePlus recommenderGeniePlus2 = recommenderGeniePlus;
            List list10 = list;
            return loaded.copy(recommenderGpPurchaseReminderSectionContent, iItinerary, list10, recommenderItinerarySummaryPark, recommenderGeniePlus2, bool2, list9, z2, list8, list6, list7);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecommenderGpPurchaseReminderSectionContent getReminderCardContent() {
            return this.reminderCardContent;
        }

        @NotNull
        public final List<RecommenderLLBundleContent> component10() {
            return this.bundleBanners;
        }

        @NotNull
        public final List<RecommenderPremierPassBannerContent> component11() {
            return this.premierBanner;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final IItinerary getItineraryItems() {
            return this.itineraryItems;
        }

        @NotNull
        public final List<RecommenderRAContent> component3() {
            return this.recommendedActivitiesData;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final RecommenderItinerarySummaryPark getItinerarySummaryPark() {
            return this.itinerarySummaryPark;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final RecommenderGeniePlus getGeniePlusData() {
            return this.geniePlusData;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getItineraryConflicted() {
            return this.itineraryConflicted;
        }

        @NotNull
        public final List<ItineraryItem> component7() {
            return this.itineraryCacheItems;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getVasCallFailed() {
            return this.vasCallFailed;
        }

        @Nullable
        public final List<RecommenderItineraryAlertIndicator> component9() {
            return this.itineraryAlerts;
        }

        @NotNull
        public final Loaded copy(@Nullable RecommenderGpPurchaseReminderSectionContent reminderCardContent, @Nullable IItinerary itineraryItems, @NotNull List<RecommenderRAContent> recommendedActivitiesData, @NotNull RecommenderItinerarySummaryPark itinerarySummaryPark, @Nullable RecommenderGeniePlus geniePlusData, @Nullable Boolean itineraryConflicted, @NotNull List<ItineraryItem> itineraryCacheItems, boolean vasCallFailed, @Nullable List<RecommenderItineraryAlertIndicator> itineraryAlerts, @NotNull List<RecommenderLLBundleContent> bundleBanners, @NotNull List<RecommenderPremierPassBannerContent> premierBanner) {
            Intrinsics.checkNotNullParameter(recommendedActivitiesData, "recommendedActivitiesData");
            Intrinsics.checkNotNullParameter(itinerarySummaryPark, "itinerarySummaryPark");
            Intrinsics.checkNotNullParameter(itineraryCacheItems, "itineraryCacheItems");
            Intrinsics.checkNotNullParameter(bundleBanners, "bundleBanners");
            Intrinsics.checkNotNullParameter(premierBanner, "premierBanner");
            return new Loaded(reminderCardContent, itineraryItems, recommendedActivitiesData, itinerarySummaryPark, geniePlusData, itineraryConflicted, itineraryCacheItems, vasCallFailed, itineraryAlerts, bundleBanners, premierBanner);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loaded)) {
                return false;
            }
            Loaded loaded = (Loaded) other;
            return Intrinsics.areEqual(this.reminderCardContent, loaded.reminderCardContent) && Intrinsics.areEqual(this.itineraryItems, loaded.itineraryItems) && Intrinsics.areEqual(this.recommendedActivitiesData, loaded.recommendedActivitiesData) && Intrinsics.areEqual(this.itinerarySummaryPark, loaded.itinerarySummaryPark) && Intrinsics.areEqual(this.geniePlusData, loaded.geniePlusData) && Intrinsics.areEqual(this.itineraryConflicted, loaded.itineraryConflicted) && Intrinsics.areEqual(this.itineraryCacheItems, loaded.itineraryCacheItems) && this.vasCallFailed == loaded.vasCallFailed && Intrinsics.areEqual(this.itineraryAlerts, loaded.itineraryAlerts) && Intrinsics.areEqual(this.bundleBanners, loaded.bundleBanners) && Intrinsics.areEqual(this.premierBanner, loaded.premierBanner);
        }

        @NotNull
        public final List<RecommenderLLBundleContent> getBundleBanners() {
            return this.bundleBanners;
        }

        @Nullable
        public final RecommenderGeniePlus getGeniePlusData() {
            return this.geniePlusData;
        }

        @Nullable
        public final List<RecommenderItineraryAlertIndicator> getItineraryAlerts() {
            return this.itineraryAlerts;
        }

        @NotNull
        public final List<ItineraryItem> getItineraryCacheItems() {
            return this.itineraryCacheItems;
        }

        @Nullable
        public final Boolean getItineraryConflicted() {
            return this.itineraryConflicted;
        }

        @Nullable
        public final IItinerary getItineraryItems() {
            return this.itineraryItems;
        }

        @NotNull
        public final RecommenderItinerarySummaryPark getItinerarySummaryPark() {
            return this.itinerarySummaryPark;
        }

        @NotNull
        public final List<RecommenderPremierPassBannerContent> getPremierBanner() {
            return this.premierBanner;
        }

        @NotNull
        public final List<RecommenderRAContent> getRecommendedActivitiesData() {
            return this.recommendedActivitiesData;
        }

        @Nullable
        public final RecommenderGpPurchaseReminderSectionContent getReminderCardContent() {
            return this.reminderCardContent;
        }

        public final boolean getVasCallFailed() {
            return this.vasCallFailed;
        }

        public int hashCode() {
            RecommenderGpPurchaseReminderSectionContent recommenderGpPurchaseReminderSectionContent = this.reminderCardContent;
            int iHashCode = (recommenderGpPurchaseReminderSectionContent == null ? 0 : recommenderGpPurchaseReminderSectionContent.hashCode()) * 31;
            IItinerary iItinerary = this.itineraryItems;
            int iHashCode2 = (((((iHashCode + (iItinerary == null ? 0 : iItinerary.hashCode())) * 31) + this.recommendedActivitiesData.hashCode()) * 31) + this.itinerarySummaryPark.hashCode()) * 31;
            RecommenderGeniePlus recommenderGeniePlus = this.geniePlusData;
            int iHashCode3 = (iHashCode2 + (recommenderGeniePlus == null ? 0 : recommenderGeniePlus.hashCode())) * 31;
            Boolean bool = this.itineraryConflicted;
            int iHashCode4 = (((((iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31) + this.itineraryCacheItems.hashCode()) * 31) + Boolean.hashCode(this.vasCallFailed)) * 31;
            List<RecommenderItineraryAlertIndicator> list = this.itineraryAlerts;
            return ((((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + this.bundleBanners.hashCode()) * 31) + this.premierBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loaded(reminderCardContent=" + this.reminderCardContent + ", itineraryItems=" + this.itineraryItems + ", recommendedActivitiesData=" + this.recommendedActivitiesData + ", itinerarySummaryPark=" + this.itinerarySummaryPark + ", geniePlusData=" + this.geniePlusData + ", itineraryConflicted=" + this.itineraryConflicted + ", itineraryCacheItems=" + this.itineraryCacheItems + ", vasCallFailed=" + this.vasCallFailed + ", itineraryAlerts=" + this.itineraryAlerts + ", bundleBanners=" + this.bundleBanners + ", premierBanner=" + this.premierBanner + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState$UserExpiredError;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState;", "<init>", "()V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class UserExpiredError implements RecommenderMyDayState {
        public static final int $stable = 0;

        @NotNull
        public static final UserExpiredError INSTANCE = new UserExpiredError();

        private UserExpiredError() {
        }
    }
}
