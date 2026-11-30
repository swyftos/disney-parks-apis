package com.disney.wdpro.dinecheckin.walkup;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;", "", "navigateToWaitTimeScreen", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "", "navigateToRestaurantDetailScreen", "restaurantId", "navigateToQuestionnaireScreen", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "isLocationPermissionGranted", "", "finishFlow", "navigateToWalkUpListScreen", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WalkUpListActivityNavigator {
    void finishFlow();

    boolean isLocationPermissionGranted();

    void navigateToQuestionnaireScreen(@NotNull CheckInSession checkInSession);

    void navigateToRestaurantDetailScreen(@NotNull String restaurantId);

    void navigateToWaitTimeScreen(@NotNull String facilityId, int partySize);

    void navigateToWalkUpListScreen();
}
