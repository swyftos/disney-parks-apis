package com.disney.wdpro.transportation.car_finder_ui.util;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0017\u0018\u0000 A2\u00020\u0001:\u0001AB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0012¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0012¢\u0006\u0004\b\f\u0010\rJA\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0012¢\u0006\u0004\b\f\u0010\u0013J5\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b \u0010\u001cJ#\u0010\"\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\nJ\u0017\u0010%\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\nJ\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0019J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0019J\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u0019J\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010#J!\u0010.\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\u001cJ\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0019J\u0017\u00103\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\nJ\u0017\u00104\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\nJ\u000f\u00105\u001a\u00020\bH\u0016¢\u0006\u0004\b5\u0010\u0019J+\u00106\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b6\u00107J#\u0010:\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u00010\u000b2\b\u00109\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b:\u0010#J\u000f\u0010;\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010\u0019J\u000f\u0010<\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010\u0019J\u0017\u0010=\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\nJ\u000f\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010\u0019J#\u0010?\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b?\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@¨\u0006B"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorAnalyticsUtils;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "guestParkingModel", "", "trackChangePropertyActionFromSelectRow", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;)V", "", "parseSavedState", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;)Ljava/lang/String;", "propertyId", "lotId", "garageId", "levelId", "rowVal", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "aisleVal", "sectionVal", "parseSavedStateDLR", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "trackNoPropertySelectedState", "()V", "property", "trackNoLotSelectedState", "(Ljava/lang/String;)V", "locationId", "trackNoRowSelectedState", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;Ljava/lang/String;)V", "trackPropertyClickCTA", "lot", "trackLotClickCTA", "(Ljava/lang/String;Ljava/lang/String;)V", "trackChangePropertyClickCTA", "trackChangeSectionClickCTA", "trackCarLocatorBackAction", "trackCarLocatorCloseAction", "trackCarLocatorDismissAction", "tier", "detail", "trackPropertySelectionOptionsState", "", "isUpdated", "trackConfirmationState", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;Z)V", "action", "trackGetStartedClick", "trackGetStartedState", "trackSavedState", "trackSavedStateAction", "trackSelectLevelAction", "trackChangeLevelClickCTA", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "header", "message", "trackTooFarAwayState", "trackContinueButtonCTA", "trackErrorManuallyEnterCTA", "trackConfirmButtonCTA", "trackErrorExitCTA", "trackSelectRowAction", "Lcom/disney/wdpro/analytics/k;", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nCarLocatorAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarLocatorAnalyticsUtils.kt\ncom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorAnalyticsUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,378:1\n1#2:379\n*E\n"})
public class CarLocatorAnalyticsUtils {

    @NotNull
    private static final String ALERT_MESSAGE_KEY = "alert.message";

    @NotNull
    private static final String BACK_ACTION = "Back";

    @NotNull
    private static final String CAR_FINDER = "Car Finder";

    @NotNull
    private static final String CAR_LOCATOR = "CarLocator";

    @NotNull
    private static final String CAR_LOCATOR_CONFIRMATION_STATE = "tools/carlocator/confirmation";

    @NotNull
    private static final String CAR_LOCATOR_ERROR_STATE = "tools/carlocator/error";

    @NotNull
    private static final String CAR_LOCATOR_GET_STARTED = "tools/carlocator/landing/getstarted";

    @NotNull
    private static final String CAR_LOCATOR_SAVED_STATE = "tools/carlocator/landing";

    @NotNull
    private static final String CAR_LOCATOR_SPACED = "Car Locator";

    @NotNull
    private static final String CAR_LOCATOR_UPDATED_CONFIRMATION_STATE = "tools/carlocator/confirmation/update";

    @NotNull
    private static final String CHANGE_PROPERTY = "_ChangeProperty";

    @NotNull
    private static final String CLOSE_ACTION = "Close";

    @NotNull
    private static final String CONFIRM = "_Confirm";

    @NotNull
    private static final String CONTINUE = "_Continue";

    @NotNull
    private static final String DISMISS_ACTION = "Dismiss";

    @NotNull
    private static final String EDIT_LEVEL = "_EditLevel";

    @NotNull
    private static final String EDIT_SECTION = "_EditSection";

    @NotNull
    private static final String ERROR_ACTION = "Error_%s";

    @NotNull
    private static final String EXIT = "Exit";

    @NotNull
    public static final String ITEM_LOCATION_TRACK_TIER_1 = "1";

    @NotNull
    public static final String ITEM_LOCATION_TRACK_TIER_2 = "2";

    @NotNull
    public static final String ITEM_LOCATION_TRACK_TIER_3 = "3";

    @NotNull
    public static final String LEARNMORE_ACTION = "LearnMore";

    @NotNull
    private static final String LINK_CATEGORY_KEY = "link.category";

    @NotNull
    private static final String LOC_POI_KEY = "loc.poi";

    @NotNull
    private static final String MANUALLY_ENTER = "Manually Enter";

    @NotNull
    private static final String MESSAGE_TYPE_KEY = "message.type";

    @NotNull
    private static final String PAGE_DETAILNAME_KEY = "page.detailname";

    @NotNull
    private static final String PROPERTY_COLON_LOT = "%s:%s";

    @NotNull
    private static final String SELECT_LEVEL_CTA_ACTION = "SelectLevel%s";

    @NotNull
    private static final String SELECT_LOT_CTA_ACTION = "SelectLot%s";

    @NotNull
    private static final String SELECT_LOT_STATE = "tools/carlocator/select/lot";

    @NotNull
    private static final String SELECT_PROPERTY_CTA_ACTION = "SelectProperty_%s";

    @NotNull
    private static final String SELECT_PROPERTY_STATE = "tools/carlocator/select/property";

    @NotNull
    private static final String SELECT_ROW_CTA_ACTION = "SelectRow%s";

    @NotNull
    private static final String SELECT_ROW_STATE = "tools/carlocator/select/row";

    @NotNull
    private static final String SEPARATOR = ":";

    @NotNull
    public static final String START_AUTOLOCATION_ACTION = "Start_AutoLocation";

    @NotNull
    public static final String START_MANUALENTRY_ACTION = "Start_ManualEntry";

    @NotNull
    private static final String TIER_TRACKER = "Tier %s";

    @NotNull
    private static final String UPDATE_LOCATION = "UpdateLocation_AutoRelocateCar";

    @NotNull
    private static final String VIEW_TYPE_KEY = "view.type";

    @NotNull
    private final k analyticsHelper;

    @Inject
    public CarLocatorAnalyticsUtils(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    private String parseSavedState(GuestParkingModel guestParkingModel) {
        return Intrinsics.areEqual(guestParkingModel.getIsDLR(), Boolean.TRUE) ? parseSavedStateDLR(guestParkingModel.getParkId(), guestParkingModel.getLevelId(), guestParkingModel.getAisleVal(), guestParkingModel.getSectionVal()) : parseSavedState(guestParkingModel.getParkId(), guestParkingModel.getLotId(), guestParkingModel.getGarageId(), guestParkingModel.getLevelId(), guestParkingModel.getRowVal());
    }

    static /* synthetic */ String parseSavedState$default(CarLocatorAnalyticsUtils carLocatorAnalyticsUtils, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseSavedState");
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        return carLocatorAnalyticsUtils.parseSavedState(str, str2, str3, str4, str5);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX WARN: Code duplicated, block: B:6:0x0024  */
    private String parseSavedStateDLR(String propertyId, String levelId, String aisleVal, String sectionVal) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(propertyId);
        String str3 = "";
        if (levelId != null) {
            str = SEPARATOR + levelId + " Level";
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb.append(str);
        if (aisleVal != null) {
            str2 = ":A" + aisleVal;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        sb.append(str2);
        if (sectionVal != null) {
            String str4 = ":S" + sectionVal;
            if (str4 != null) {
                str3 = str4;
            }
        }
        sb.append(str3);
        return sb.toString();
    }

    private void trackChangePropertyActionFromSelectRow(GuestParkingModel guestParkingModel) {
        String str;
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        mapR.put(PAGE_DETAILNAME_KEY, parseSavedState(guestParkingModel));
        k kVar = this.analyticsHelper;
        if (!ValidationUtilsKt.isNullOrEmpty(guestParkingModel.getLotId()) || Intrinsics.areEqual(guestParkingModel.getIsDLR(), Boolean.TRUE)) {
            str = (!ValidationUtilsKt.isNullOrEmpty(guestParkingModel.getLevelId()) || Intrinsics.areEqual(guestParkingModel.getIsDLR(), Boolean.FALSE)) ? SELECT_ROW_CTA_ACTION : SELECT_LEVEL_CTA_ACTION;
        } else {
            str = SELECT_LOT_CTA_ACTION;
        }
        kVar.b(String.format(str, CHANGE_PROPERTY), mapR);
    }

    public static /* synthetic */ void trackConfirmationState$default(CarLocatorAnalyticsUtils carLocatorAnalyticsUtils, GuestParkingModel guestParkingModel, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackConfirmationState");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        carLocatorAnalyticsUtils.trackConfirmationState(guestParkingModel, z);
    }

    private static final String trackLotClickCTA$lotOrEmptyString(String str) {
        if (str == null) {
            return "";
        }
        return "_" + str;
    }

    public void trackCarLocatorBackAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        this.analyticsHelper.b(BACK_ACTION, mapR);
    }

    public void trackCarLocatorCloseAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        this.analyticsHelper.b(CLOSE_ACTION, mapR);
    }

    public void trackCarLocatorDismissAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        this.analyticsHelper.b(DISMISS_ACTION, mapR);
    }

    public void trackChangeLevelClickCTA(@NotNull String propertyId, @Nullable String lotId, @Nullable String levelId) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        mapR.put(PAGE_DETAILNAME_KEY, parseSavedState$default(this, propertyId, null, lotId, levelId, null, 16, null));
        this.analyticsHelper.b(String.format(SELECT_ROW_CTA_ACTION, EDIT_LEVEL), mapR);
    }

    public void trackChangePropertyClickCTA(@NotNull GuestParkingModel guestParkingModel) {
        Intrinsics.checkNotNullParameter(guestParkingModel, "guestParkingModel");
        trackChangePropertyActionFromSelectRow(guestParkingModel);
    }

    public void trackChangeSectionClickCTA(@NotNull GuestParkingModel guestParkingModel) {
        Intrinsics.checkNotNullParameter(guestParkingModel, "guestParkingModel");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        mapR.put(PAGE_DETAILNAME_KEY, parseSavedState(guestParkingModel));
        this.analyticsHelper.b(String.format(SELECT_ROW_CTA_ACTION, EDIT_SECTION), mapR);
    }

    public void trackConfirmButtonCTA(@NotNull GuestParkingModel guestParkingModel) {
        Intrinsics.checkNotNullParameter(guestParkingModel, "guestParkingModel");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        mapR.put(PAGE_DETAILNAME_KEY, parseSavedState(guestParkingModel));
        this.analyticsHelper.b(String.format(SELECT_ROW_CTA_ACTION, CONFIRM), mapR);
    }

    public void trackConfirmationState(@NotNull GuestParkingModel guestParkingModel, boolean isUpdated) {
        Intrinsics.checkNotNullParameter(guestParkingModel, "guestParkingModel");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(PAGE_DETAILNAME_KEY, parseSavedState(guestParkingModel));
        this.analyticsHelper.d(isUpdated ? CAR_LOCATOR_UPDATED_CONFIRMATION_STATE : CAR_LOCATOR_CONFIRMATION_STATE, getClass().getSimpleName(), mapR);
    }

    public void trackContinueButtonCTA() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        this.analyticsHelper.b(String.format(SELECT_LEVEL_CTA_ACTION, CONTINUE), mapR);
    }

    public void trackErrorExitCTA() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        this.analyticsHelper.b(String.format(ERROR_ACTION, EXIT), mapR);
    }

    public void trackErrorManuallyEnterCTA() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        this.analyticsHelper.b(String.format(ERROR_ACTION, MANUALLY_ENTER), mapR);
    }

    public void trackGetStartedClick(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(PAGE_DETAILNAME_KEY, CAR_LOCATOR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        this.analyticsHelper.b(action, mapR);
    }

    public void trackGetStartedState() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(PAGE_DETAILNAME_KEY, CAR_LOCATOR_SPACED);
        this.analyticsHelper.d(CAR_LOCATOR_GET_STARTED, getClass().getSimpleName(), mapR);
    }

    public void trackLotClickCTA(@Nullable String property, @Nullable String lot) {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        if (property == null) {
            property = "";
        }
        mapR.put(PAGE_DETAILNAME_KEY, String.format(PROPERTY_COLON_LOT, property, lot != null ? lot : ""));
        this.analyticsHelper.b(String.format(SELECT_LOT_CTA_ACTION, trackLotClickCTA$lotOrEmptyString(lot)), mapR);
    }

    public void trackNoLotSelectedState(@Nullable String property) {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(PAGE_DETAILNAME_KEY, property);
        this.analyticsHelper.d(SELECT_LOT_STATE, getClass().getSimpleName(), mapR);
    }

    public void trackNoPropertySelectedState() {
        this.analyticsHelper.d(SELECT_PROPERTY_STATE, getClass().getSimpleName(), this.analyticsHelper.r());
    }

    public void trackNoRowSelectedState(@NotNull GuestParkingModel guestParkingModel, @Nullable String locationId) {
        Intrinsics.checkNotNullParameter(guestParkingModel, "guestParkingModel");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(PAGE_DETAILNAME_KEY, parseSavedState(guestParkingModel));
        if (!ValidationUtilsKt.isNullOrEmpty(locationId)) {
            mapR.put(LOC_POI_KEY, locationId);
        }
        this.analyticsHelper.d(SELECT_ROW_STATE, getClass().getSimpleName(), mapR);
    }

    public void trackPropertyClickCTA(@Nullable String property) {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(PAGE_DETAILNAME_KEY, property);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        k kVar = this.analyticsHelper;
        if (property == null) {
            property = "";
        }
        kVar.b(String.format(SELECT_PROPERTY_CTA_ACTION, property), mapR);
    }

    public void trackPropertySelectionOptionsState(@NotNull String tier, @NotNull String detail) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(VIEW_TYPE_KEY, String.format(TIER_TRACKER, tier));
        mapR.put(PAGE_DETAILNAME_KEY, detail);
        this.analyticsHelper.d(SELECT_PROPERTY_STATE, getClass().getSimpleName(), mapR);
    }

    public void trackSavedState(@NotNull GuestParkingModel guestParkingModel) {
        Intrinsics.checkNotNullParameter(guestParkingModel, "guestParkingModel");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(PAGE_DETAILNAME_KEY, parseSavedState(guestParkingModel));
        this.analyticsHelper.d(CAR_LOCATOR_SAVED_STATE, getClass().getSimpleName(), mapR);
    }

    public void trackSavedStateAction(@NotNull GuestParkingModel guestParkingModel) {
        Intrinsics.checkNotNullParameter(guestParkingModel, "guestParkingModel");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        mapR.put(PAGE_DETAILNAME_KEY, parseSavedState(guestParkingModel));
        this.analyticsHelper.b(UPDATE_LOCATION, mapR);
    }

    public void trackSelectLevelAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        this.analyticsHelper.b(String.format(SELECT_LEVEL_CTA_ACTION, ""), mapR);
    }

    public void trackSelectRowAction(@Nullable String property, @Nullable String lot) {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, CAR_LOCATOR);
        if (property == null) {
            property = "";
        }
        if (lot == null) {
            lot = "";
        }
        mapR.put(PAGE_DETAILNAME_KEY, String.format(PROPERTY_COLON_LOT, property, lot));
        this.analyticsHelper.b(String.format(SELECT_ROW_CTA_ACTION, ""), mapR);
    }

    public void trackTooFarAwayState(@Nullable String header, @Nullable String message) {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(MESSAGE_TYPE_KEY, header);
        mapR.put(ALERT_MESSAGE_KEY, message);
        mapR.put(PAGE_DETAILNAME_KEY, CAR_FINDER);
        this.analyticsHelper.d(CAR_LOCATOR_ERROR_STATE, getClass().getSimpleName(), mapR);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
    private String parseSavedState(String propertyId, String lotId, String garageId, String levelId, String rowVal) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(propertyId);
        String str2 = "";
        if (ValidationUtilsKt.isNullOrEmpty(lotId) && ValidationUtilsKt.isNullOrEmpty(garageId)) {
            sb.append("");
        } else if (ValidationUtilsKt.isNullOrEmpty(lotId)) {
            if (garageId == null) {
                garageId = "";
            }
            sb.append(SEPARATOR + garageId + " Garage");
        } else if (ValidationUtilsKt.isNullOrEmpty(garageId)) {
            if (lotId == null) {
                lotId = "";
            }
            sb.append(SEPARATOR + lotId + " Lot");
        } else {
            sb.append("");
        }
        if (rowVal != null) {
            str = ":R" + rowVal;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb.append(str);
        if (levelId != null) {
            String str3 = ":L" + levelId;
            if (str3 != null) {
                str2 = str3;
            }
        }
        sb.append(str2);
        return sb.toString();
    }
}
