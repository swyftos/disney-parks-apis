package com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.preview;

import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusFeaturePeekViewData;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"recommenderLLPremierBannerItemActionsPreview", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "getRecommenderLLPremierBannerItemActionsPreview", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "recommender-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderLLPremierBannerPreviewKt {

    @NotNull
    private static final RecommenderItemActions recommenderLLPremierBannerItemActionsPreview = new RecommenderItemActions() { // from class: com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.preview.RecommenderLLPremierBannerPreviewKt$recommenderLLPremierBannerItemActionsPreview$1
        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void cancelWalkUp(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void changeGuests(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void digitalKey(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void dismissPeekView() {
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void displayAdjustPartyMenu(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void displayDatePicker() {
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void displayGetDirectionsDialog(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void displayItemDetails(UIRecommenderItem item, boolean sendActionAnalytics) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void displayReadOnlyPartyMenu(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void displaySwapExperienceDialog(HashMap<String, ?> details) {
            Intrinsics.checkNotNullParameter(details, "details");
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void displayTopSubMenu(UIRecommenderItem item, String subMenuTitle, String parkId, boolean skipAnalyticsTracking) {
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void editMustDos(String parkId, String itineraryDate) {
            Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void editPreferences(String parkId, String itineraryDate) {
            Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void goToTipBoard() {
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void hideGenieReminder(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void navigateToDeepLink(String deepLink) {
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void onModify(String deepLink, UIRecommenderItem item) {
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void redeem(UIRecommenderItem item, String deepLink) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void removeItemFromItinerary(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void removeItemFromRecommendations(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void removeVQReminder(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void setGuests(UIRecommenderItem item, List<? extends Guest> guests) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
            Intrinsics.checkNotNullParameter(guests, "guests");
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void startCheckIn(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void swapExperiencesDestroyed() {
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void trackGeniePlusFeature(GeniePlusFeaturePeekViewData item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void updateCheckIn(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void viewMenu(UIRecommenderItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void viewMyMap() {
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions
        public void displayTopSubMenu(List<? extends UIRecommenderItem> items, String subMenuTitle, String parkId) {
            Intrinsics.checkNotNullParameter(items, "items");
        }
    };

    @NotNull
    public static final RecommenderItemActions getRecommenderLLPremierBannerItemActionsPreview() {
        return recommenderLLPremierBannerItemActionsPreview;
    }
}
