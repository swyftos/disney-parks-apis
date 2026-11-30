package com.disney.wdpro.dinecheckin.analytics;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.MealPeriod;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J0\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J0\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H&J\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$H&J$\u0010%\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u0010'\u001a\u0004\u0018\u00010\nH&J \u0010(\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006+À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "", "trackQrCodeEntryPoint", "", "state", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpState;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "trackQuestionnaireNextOrEditAction", "originId", "", "destinationId", "isEditCtaAction", "", "action", "Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;", "trackQuestionnaireConfirmAction", "trackStateConfirmation", "addWalkUpResponse", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "trackBackAction", "trackCloseAction", "trackDoneAction", "trackLocationConfirm", "trackViewMenuAction", "trackCancelAction", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "mealPeriod", "", "Lcom/disney/wdpro/facility/model/MealPeriod;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "walkUpReservationsResponse", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;", "trackQuestionnaireState", "partySize", "", "trackStateNotSoFast", CheckInServiceConstantsKt.PROPERTY_TITLE, "message", "trackUserAlert", "errorTitle", "errorMessage", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MixedAnalyticsHelper {
    void trackBackAction(@NotNull CheckInSession checkInSession);

    void trackCancelAction(@Nullable Facility facility, @NotNull List<MealPeriod> mealPeriod, @NotNull String confirmationNumber, @NotNull WalkUpReservationsResponse walkUpReservationsResponse);

    void trackCloseAction(@NotNull CheckInSession checkInSession);

    void trackDoneAction(@NotNull CheckInSession checkInSession, @Nullable AddWalkUpResponse addWalkUpResponse);

    void trackLocationConfirm(@NotNull CheckInSession checkInSession);

    void trackQrCodeEntryPoint(@NotNull WalkUpAnalyticsHelper.WalkUpState state, @NotNull CheckInSession checkInSession);

    void trackQuestionnaireConfirmAction(@NotNull CheckInSession checkInSession);

    void trackQuestionnaireNextOrEditAction(@NotNull String originId, @NotNull String destinationId, boolean isEditCtaAction, @NotNull CheckInSession checkInSession, @NotNull QuestionnaireSectionAction action);

    void trackQuestionnaireState(@NotNull CheckInSession checkInSession, int partySize);

    void trackStateConfirmation(@NotNull CheckInSession checkInSession, @Nullable AddWalkUpResponse addWalkUpResponse);

    void trackStateNotSoFast(@NotNull CheckInSession checkInSession, @Nullable String title, @Nullable String message);

    void trackUserAlert(@NotNull CheckInSession checkInSession, @NotNull String errorTitle, @NotNull String errorMessage);

    void trackViewMenuAction(@NotNull CheckInSession checkInSession);
}
