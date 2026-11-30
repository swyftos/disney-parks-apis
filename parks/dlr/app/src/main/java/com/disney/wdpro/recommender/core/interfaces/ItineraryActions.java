package com.disney.wdpro.recommender.core.interfaces;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\bH&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u001c\u0010\u0012\u001a\u00020\u00032\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0014H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "", "navigateTo", "", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateToOnboarding", "url", "", "navigateToParkHopper", "goToTipBoard", "getDirectionsTo", "facilityId", "displayWhyThisPeekView", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "uiRecommenderItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "trackItineraryCardClick", "analyticsMap", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ItineraryActions {
    void displayWhyThisPeekView(@NotNull Facility facility, @NotNull UIRecommenderItem uiRecommenderItem);

    void getDirectionsTo(@Nullable String facilityId);

    void goToTipBoard();

    void navigateTo(@Nullable NavigationEntry<? extends Object> navigationEntry);

    void navigateToOnboarding(@NotNull String url);

    void navigateToParkHopper();

    void trackItineraryCardClick(@NotNull Map<String, String> analyticsMap);
}
