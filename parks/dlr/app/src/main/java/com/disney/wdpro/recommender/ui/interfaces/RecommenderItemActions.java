package com.disney.wdpro.recommender.ui.interfaces;

import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusFeaturePeekViewData;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&J4\u0010\u0002\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\fH&J(\u0010\u0012\u001a\u00020\u00032\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\u0014j\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u0003`\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u001e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0005H&J\b\u0010\u001b\u001a\u00020\u0003H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u001c\u0010\u001f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\bH&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\b\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\b\u0010&\u001a\u00020\u0003H&J\u001a\u0010'\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010(\u001a\u00020\bH&J\u001a\u0010)\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010(\u001a\u00020\bH&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\b\u0010+\u001a\u00020\u0003H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020-H&J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\bH&J\u001c\u00100\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H&¨\u00061À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "", "displayTopSubMenu", "", "items", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "subMenuTitle", "", RecommenderServiceConstants.PARK_ID, ScanAndGoApiPathConstants.PATH_ITEM, "skipAnalyticsTracking", "", "displayDatePicker", "displayAdjustPartyMenu", "displayReadOnlyPartyMenu", "displayItemDetails", "sendActionAnalytics", "displaySwapExperienceDialog", "details", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "removeItemFromItinerary", "removeItemFromRecommendations", "setGuests", "guests", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "goToTipBoard", "displayGetDirectionsDialog", "removeVQReminder", "cancelWalkUp", "redeem", "deepLink", "viewMenu", "updateCheckIn", "digitalKey", "dismissPeekView", "startCheckIn", "viewMyMap", "editPreferences", "itineraryDate", "editMustDos", "changeGuests", "swapExperiencesDestroyed", "trackGeniePlusFeature", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;", "hideGenieReminder", "navigateToDeepLink", "onModify", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecommenderItemActions {

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void displayItemDetails$default(RecommenderItemActions recommenderItemActions, UIRecommenderItem uIRecommenderItem, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayItemDetails");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        recommenderItemActions.displayItemDetails(uIRecommenderItem, z);
    }

    static /* synthetic */ void displayTopSubMenu$default(RecommenderItemActions recommenderItemActions, List list, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayTopSubMenu");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        recommenderItemActions.displayTopSubMenu(list, str, str2);
    }

    static /* synthetic */ void redeem$default(RecommenderItemActions recommenderItemActions, UIRecommenderItem uIRecommenderItem, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redeem");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        recommenderItemActions.redeem(uIRecommenderItem, str);
    }

    void cancelWalkUp(@NotNull UIRecommenderItem item);

    void changeGuests(@NotNull UIRecommenderItem item);

    void digitalKey(@NotNull UIRecommenderItem item);

    void dismissPeekView();

    void displayAdjustPartyMenu(@NotNull UIRecommenderItem item);

    void displayDatePicker();

    void displayGetDirectionsDialog(@NotNull UIRecommenderItem item);

    void displayItemDetails(@NotNull UIRecommenderItem item, boolean sendActionAnalytics);

    void displayReadOnlyPartyMenu(@NotNull UIRecommenderItem item);

    void displaySwapExperienceDialog(@NotNull HashMap<String, ?> details);

    void displayTopSubMenu(@Nullable UIRecommenderItem item, @Nullable String subMenuTitle, @Nullable String parkId, boolean skipAnalyticsTracking);

    void displayTopSubMenu(@NotNull List<? extends UIRecommenderItem> items, @Nullable String subMenuTitle, @Nullable String parkId);

    void editMustDos(@Nullable String parkId, @NotNull String itineraryDate);

    void editPreferences(@Nullable String parkId, @NotNull String itineraryDate);

    void goToTipBoard();

    void hideGenieReminder(@NotNull UIRecommenderItem item);

    void navigateToDeepLink(@NotNull String deepLink);

    void onModify(@Nullable String deepLink, @Nullable UIRecommenderItem item);

    void redeem(@NotNull UIRecommenderItem item, @Nullable String deepLink);

    void removeItemFromItinerary(@NotNull UIRecommenderItem item);

    void removeItemFromRecommendations(@NotNull UIRecommenderItem item);

    void removeVQReminder(@NotNull UIRecommenderItem item);

    void setGuests(@NotNull UIRecommenderItem item, @NotNull List<? extends Guest> guests);

    void startCheckIn(@NotNull UIRecommenderItem item);

    void swapExperiencesDestroyed();

    void trackGeniePlusFeature(@NotNull GeniePlusFeaturePeekViewData item);

    void updateCheckIn(@NotNull UIRecommenderItem item);

    void viewMenu(@NotNull UIRecommenderItem item);

    void viewMyMap();

    static /* synthetic */ void displayTopSubMenu$default(RecommenderItemActions recommenderItemActions, UIRecommenderItem uIRecommenderItem, String str, String str2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayTopSubMenu");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        recommenderItemActions.displayTopSubMenu(uIRecommenderItem, str, str2, z);
    }
}
