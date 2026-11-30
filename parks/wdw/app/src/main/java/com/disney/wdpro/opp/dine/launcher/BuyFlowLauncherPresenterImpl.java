package com.disney.wdpro.opp.dine.launcher;

import android.os.Bundle;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.g0;
import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.common.FrozenArrivalWindow;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppNavigationConfig;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.VnPlatformInitializedEvent;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowPresenterImp;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.order.mappers.VnMenuMapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.GetFacilitySettingsResponse;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.GetFacilitySettingsResponseKt;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.gating.GuestEligibility;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler;
import com.disney.wdpro.opp.dine.launcher.model.BuyFlowLauncherParams;
import com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;
import com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper;
import com.disney.wdpro.opp.dine.ui.arrival_window.adapter.ArrivalWindowErrorStateDA;
import com.disney.wdpro.opp.dine.ui.model.ArrivalWindowsViewRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OpenGatingRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.SimpleMessageRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ArrivalWindowExtensionKt;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.TrackTimeAction;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.sticky.StickyEventListener;
import com.google.common.base.y;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gp.x;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Pair;
import xq.e;

/* JADX INFO: loaded from: classes14.dex */
public class BuyFlowLauncherPresenterImpl extends BuyFlowPresenterImp<BuyFlowLauncherView> implements BuyFlowLauncherPresenter, OrderPlatformInitializer.InitializationListener, MobileOrderMenuHandler.Listener {
    private static final int INITIALIZATION_LOCATION_VALIDATOR_REQUEST = 1;
    private static final String KEY_SELECTED_ARRIVAL_WINDOW = "KEY_SELECTED_ARRIVAL_WINDOW";
    private final ArrivalWindowManager arrivalWindowManager;
    private String arrivalWindowOfferId;
    List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBrickModelList;
    private final AuthenticationManager authenticationManager;
    private boolean autoSelectArrivalWindow;
    private String completionDeeplink;
    private final BuyFlowLauncherEventRecorders eventRecorders;
    private String facilityId;
    private final p facilityUIManager;
    private x finderItem;
    protected FreezeArrivalWindowResponseModel frozenArrivalWindow;
    private boolean isDeepLink;
    private boolean isQrCode;
    private final MobileOrderCopyProvider mobileOrderCopyProvider;
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;
    private final MobileOrderManager mobileOrderManager;
    private final MobileOrderMenuHandler mobileOrderMenuHandler;
    private final OppNavigationConfig navigationConfig;
    private final OppAnalyticsHelper oppAnalyticsHelper;
    private final OppConfiguration oppConfiguration;
    private final OppCrashHelper oppCrashHelper;
    private boolean oppFeatureGatingPassed;
    private OppSession oppSession;
    private final OppTimeFormatter oppTimeFormatter;
    private final OrderPlatformInitializer orderPlatformInitializer;
    private Class parentClass;
    private boolean pendingArrivalWindowRefreshAfterGeoValidation;
    private boolean recommendedArrivalWindowSelected;
    private MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindow;
    private final StickyEventListener stickyEventListener;

    @Inject
    public BuyFlowLauncherPresenterImpl(StickyEventBus stickyEventBus, MobileOrderManager mobileOrderManager, OrderPlatformInitializer orderPlatformInitializer, AuthenticationManager authenticationManager, OppTimeFormatter oppTimeFormatter, OppAnalyticsHelper oppAnalyticsHelper, OppCrashHelper oppCrashHelper, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppNavigationConfig oppNavigationConfig, ArrivalWindowManager arrivalWindowManager, p pVar, OppConfiguration oppConfiguration, MobileOrderCopyProvider mobileOrderCopyProvider, BuyFlowLauncherEventRecorders buyFlowLauncherEventRecorders, MobileOrderMenuHandler mobileOrderMenuHandler) {
        super(stickyEventBus);
        this.isQrCode = false;
        this.isDeepLink = false;
        this.recommendedArrivalWindowSelected = false;
        this.arrivalWindowTimeBrickModelList = null;
        this.mobileOrderManager = mobileOrderManager;
        this.orderPlatformInitializer = orderPlatformInitializer;
        this.authenticationManager = authenticationManager;
        this.oppTimeFormatter = oppTimeFormatter;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.oppCrashHelper = oppCrashHelper;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.navigationConfig = oppNavigationConfig;
        this.arrivalWindowManager = arrivalWindowManager;
        this.facilityUIManager = pVar;
        this.oppConfiguration = oppConfiguration;
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
        this.eventRecorders = buyFlowLauncherEventRecorders;
        this.mobileOrderMenuHandler = mobileOrderMenuHandler;
        this.stickyEventListener = new StickyEventListener() { // from class: com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenterImpl.1
            @Subscribe
            public void getFinderItem(p.d dVar) {
                BuyFlowLauncherPresenterImpl.this.getFinderItem(dVar);
            }

            public String getStickyListenerId() {
                return getClass().getName();
            }

            @Subscribe
            public void onArrivalWindowsByFacilityEvent(ArrivalWindowManager.ArrivalWindowByFacilityEvent arrivalWindowByFacilityEvent) {
                BuyFlowLauncherPresenterImpl.this.onArrivalWindowsByFacilityEvent(arrivalWindowByFacilityEvent);
            }

            @Subscribe
            public void onFreezeArrivalWindowReceived(ArrivalWindowManager.FreezeArrivalWindowEvent freezeArrivalWindowEvent) {
                BuyFlowLauncherPresenterImpl.this.onFreezeArrivalWindowReceived(freezeArrivalWindowEvent);
            }

            @Subscribe
            public void onLocationSettingsResponse(MobileOrderManager.LocationSettingsEvent locationSettingsEvent) {
                BuyFlowLauncherPresenterImpl.this.onLocationSettingsResponse(locationSettingsEvent);
            }

            @Subscribe
            public void onLoginResult(ProfileManager.LoginDataEvent loginDataEvent) {
                BuyFlowLauncherPresenterImpl.this.onLoginResult(loginDataEvent);
            }

            @Subscribe
            public void onMobileOrderGuestEligibilityFetched(MobileOrderManager.GuestEligibilityEvent guestEligibilityEvent) {
                BuyFlowLauncherPresenterImpl.this.onMobileOrderGuestEligibilityFetched(guestEligibilityEvent);
            }
        };
    }

    private FacilityDetailRecyclerModel buildFacilityDetailRecyclerModel() {
        String name;
        String ancestorLand;
        String strRemoveWaterOrThemeParkFromParkName;
        x xVar = this.finderItem;
        if (xVar != null) {
            name = xVar.getName();
            ancestorLand = this.finderItem.getAncestorLand();
            strRemoveWaterOrThemeParkFromParkName = VnMenuMapper.removeWaterOrThemeParkFromParkName(this.finderItem.getAncestorThemePark());
            if (strRemoveWaterOrThemeParkFromParkName == null) {
                strRemoveWaterOrThemeParkFromParkName = this.finderItem.getAncestorResortArea();
            }
        } else {
            name = "";
            ancestorLand = "";
            strRemoveWaterOrThemeParkFromParkName = ancestorLand;
        }
        return new FacilityDetailRecyclerModel(name, RecyclerModelMapper.buildFacilityLocationFormattedString(strRemoveWaterOrThemeParkFromParkName, ancestorLand));
    }

    private List<ContentModel> buildLocationValidatorContentOverride() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ContentModel(this.mobileOrderCopyProvider.getBuildYourOrderLocationDisabledTitlePage(), this.mobileOrderCopyProvider.getBuildYourOrderLocationDisabledHeader(), this.mobileOrderCopyProvider.getBuildYourOrderLocationDisabledSubHeader(), this.mobileOrderCopyProvider.getBuildYourOrderLocationDisabledButton(), "", sq.a.LOCATION_DISABLED));
        arrayList.add(new ContentModel(this.mobileOrderCopyProvider.getBuildYourOrderPreciseLocationDisabledTitlePage(), this.mobileOrderCopyProvider.getBuildYourOrderPreciseLocationDisabledHeader(), this.mobileOrderCopyProvider.getBuildYourOrderPreciseLocationDisabledSubHeader(), this.mobileOrderCopyProvider.getBuildYourOrderPreciseLocationDisabledButton(), "", sq.a.PRECISE_LOCATION));
        x xVar = this.finderItem;
        String name = xVar != null ? xVar.getName() : "";
        arrayList.add(new ContentModel(name, this.mobileOrderCopyProvider.getBuildYourOrderLocationTooFarHeader(), this.mobileOrderCopyProvider.buildYourOrderLocationTooFarSubHeader(name), this.mobileOrderCopyProvider.getBuildYourOrderLocationTooFarButton(), "", sq.a.TOO_FAR));
        return arrayList;
    }

    private void checkATWAndInitializeSDK() {
        if (!this.oppSession.getFeatureToggle().isATWEnabled() || this.oppSession.getArrivalWindow().hasArrivalWindowOffer()) {
            initializeVnSDK();
        } else if (!isArrivalWindowOfferIdAvailable()) {
            getArrivalWindows();
        } else {
            ((BuyFlowLauncherView) this.view).setMenuHeader(this.mobileOrderCopyProvider.getBuildYourOrderScreenHeader());
            freezeArrivalWindow(this.arrivalWindowOfferId);
        }
    }

    private void continueFlowForAutoSelectArrivalWindow() {
        freezeFirstAvailableOffer();
    }

    private void displayArrivalWindowBricks() {
        ((BuyFlowLauncherView) this.view).displayArrivalWindowsState(buildFacilityDetailRecyclerModel(), new ArrivalWindowsViewRecyclerModel(this.arrivalWindowTimeBrickModelList, this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableErrorAccessibility(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsSelect(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadErrorAccessibility()), isArrivalWindowOfferIdAvailable() ? new SimpleMessageRecyclerModel(this.mobileOrderCopyProvider.getBuildYourOrderArrivalWindowNoLongerAvailable()) : null, this.mobileOrderCopyProvider.getBuildYourOrderScreenHeader());
    }

    private void displayErrorAndTrackState(int i) {
        displayErrorAndTrackState(i, null);
    }

    private void displayOrdersNotAvailableAndThaw() {
        thawSelectedArrivalWindow();
        displayErrorAndTrackState(1);
    }

    private void freezeArrivalWindow(String str) {
        recordChooseAwFreezeAwBegin(str);
        this.arrivalWindowManager.freezeArrivalWindow(com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager), str, this.facilityId);
    }

    private void freezeFirstAvailableOffer() {
        ((BuyFlowLauncherView) this.view).showLoader();
        MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel = this.arrivalWindowTimeBrickModelList.get(0);
        String offerId = mobileOrderArrivalWindowTimeBrickModel.getOfferId();
        this.arrivalWindowOfferId = offerId;
        recordChooseAwFreezeAwBegin(offerId);
        this.arrivalWindowManager.freezeArrivalWindow(com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager), mobileOrderArrivalWindowTimeBrickModel.getOfferId(), this.facilityId);
    }

    private void getArrivalWindows() {
        recordChooseAwInitializationBegin();
        this.arrivalWindowManager.getArrivalWindowsByFacility(this.facilityId, com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager));
    }

    private Coordinates getCoordinatesOverride() {
        String locationCoordinatesOverride = this.oppConfiguration.getLocationCoordinatesOverride();
        if (y.b(locationCoordinatesOverride)) {
            return null;
        }
        return com.disney.wdpro.fnb.commons.util.y.h(locationCoordinatesOverride);
    }

    private void initializeVnSDK() {
        this.eventRecorders.getVnEventRecorder().vnInitialization(new MobileOrderVnEventRecorder.VnInitialization.Begin());
        this.orderPlatformInitializer.initializeSDK(this);
    }

    private boolean isArrivalWindowOfferIdAvailable() {
        return this.arrivalWindowOfferId != null;
    }

    private void launchLocationValidatorFlow() {
        Coordinates coordinates;
        String name;
        String id;
        if (this.finderItem != null) {
            coordinates = new Coordinates(this.finderItem.getLatitude(), this.finderItem.getLongitude());
            name = this.finderItem.getName();
            id = this.finderItem.getId();
        } else {
            coordinates = null;
            name = "";
            id = "";
        }
        Coordinates coordinates2 = coordinates;
        GetFacilitySettingsResponse facilitySettings = this.oppSession.getFacilitySettings();
        ((BuyFlowLauncherView) this.view).displayGeolocationValidator(facilitySettings.getGeolocationCoordinates(), GetFacilitySettingsResponseKt.getDistanceInMeters(facilitySettings), coordinates2, buildLocationValidatorContentOverride(), this.oppAnalyticsHelper.buildGeolocationAnalyticsModels(name, id), getCoordinatesOverride(), this.mobileOrderCopyProvider.getBuildYourOrderLocationDisabledTitlePage(), 1);
    }

    private void recordChooseArrivalWindowLoadMenuFailure(Throwable th, LoadMenuErrorType loadMenuErrorType) {
        this.eventRecorders.getChooseArrivalWindowRecorder().loadMenu(new MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Failure(e.ERROR, xq.c.Failure, loadMenuErrorType, this.facilityId, this.arrivalWindowOfferId, th, this.isQrCode, this.isDeepLink));
    }

    private void recordChooseAwFreezeAwBegin(String str) {
        this.eventRecorders.getChooseArrivalWindowRecorder().freezeOffer(new MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Begin(this.facilityId, str));
    }

    private void recordChooseAwFreezeAwFailure(String str, MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferError freezeOfferError, Throwable th) {
        this.eventRecorders.getChooseArrivalWindowRecorder().freezeOffer(new MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Failure(this.facilityId, str, freezeOfferError, th));
    }

    private void recordChooseAwFreezeAwSuccess(String str) {
        this.eventRecorders.getChooseArrivalWindowRecorder().freezeOffer(new MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Success(this.facilityId, str));
    }

    private void recordChooseAwInitializationBegin() {
        this.eventRecorders.getChooseArrivalWindowRecorder().initialization(new MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Begin(this.facilityId));
    }

    private void recordChooseAwInitializationFailure(Throwable th) {
        this.eventRecorders.getChooseArrivalWindowRecorder().initialization(new MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Failure(this.facilityId, "", LoadMenuErrorType.Services, th));
    }

    private void recordChooseAwInitializationSuccess() {
        this.eventRecorders.getChooseArrivalWindowRecorder().initialization(new MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Success(shouldValidateGeolocation(), this.facilityId));
    }

    private void recordLoadMenuFailure(Throwable th, LoadMenuErrorType loadMenuErrorType) {
        if (isArrivalWindowOfferIdAvailable()) {
            recordChooseArrivalWindowLoadMenuFailure(th, loadMenuErrorType);
        } else if (MobileOrderFinderDetailsActivity.class.isAssignableFrom(this.parentClass)) {
            this.eventRecorders.getLocationDetailsRecorder().loadMenu(new MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Failure(loadMenuErrorType, this.facilityId, this.oppSession.getArrivalWindow().getOfferId(), e.ERROR, xq.c.Failure, th, this.isQrCode, this.isDeepLink));
        } else {
            this.eventRecorders.getListRecorder().loadMenu(new MobileOrderHomeListEventRecorder.LoadMenuParams.Failure(loadMenuErrorType, this.facilityId, this.oppSession.getArrivalWindow().getOfferId(), e.ERROR, xq.c.Failure, th, this.isQrCode, this.isDeepLink));
        }
    }

    private void recordThawArrivalWindowEvent() {
        this.eventRecorders.getMenuRecorder().thawOffer(new MobileOrderMenuEventRecorder.ThawOfferParams.Failure(this.facilityId));
    }

    private void resumeArrivalWindowFreezeSuccess() {
        this.oppSession.setArrivalWindow(new ArrivalWindow(new FrozenArrivalWindow(this.frozenArrivalWindow.getRequestId(), this.frozenArrivalWindow.getOffer()), this.oppSession.isNowBrickSelected()));
        initializeVnSDK();
        recordChooseAwFreezeAwSuccess(this.arrivalWindowOfferId);
    }

    private void resumeInitialization() {
        if (!this.mobileOrderLiveConfigurations.isMobileOrderGatingEnabled() || this.oppFeatureGatingPassed) {
            checkATWAndInitializeSDK();
        } else {
            this.mobileOrderManager.getMobileOrderGuestEligibility();
        }
    }

    private void selectArrivalWindow(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        this.selectedArrivalWindow = mobileOrderArrivalWindowTimeBrickModel;
        mobileOrderArrivalWindowTimeBrickModel.setSelected(true);
        ((BuyFlowLauncherView) this.view).notifyArrivalWindowSelectionChanged(mobileOrderArrivalWindowTimeBrickModel);
        this.oppSession.nowBrickSelected(OppDineArrivalWindowOrderUtils.isNowBrickSelected(mobileOrderArrivalWindowTimeBrickModel.getStartTime()));
        this.oppAnalyticsHelper.trackActionSelectTimeFinderDetails(this.finderItem, mobileOrderArrivalWindowTimeBrickModel, this.arrivalWindowTimeBrickModelList, this.oppSession.isNowBrickSelected());
        ((BuyFlowLauncherView) this.view).showLoader();
        String offerId = this.selectedArrivalWindow.getOfferId();
        this.arrivalWindowOfferId = offerId;
        freezeArrivalWindow(offerId);
        ((BuyFlowLauncherView) this.view).disableScreenNavigationActions();
    }

    private boolean shouldValidateGeolocation() {
        if (!this.mobileOrderLiveConfigurations.geolocationValidationEnabled()) {
            return false;
        }
        GetFacilitySettingsResponse facilitySettings = this.oppSession.getFacilitySettings();
        if (this.isQrCode) {
            return !GetFacilitySettingsResponseKt.byPassGeolocationEnabled(facilitySettings) && GetFacilitySettingsResponseKt.geolocationValidationEnabled(facilitySettings);
        }
        return GetFacilitySettingsResponseKt.geolocationValidationEnabled(facilitySettings);
    }

    private void showNotAvailableTime() {
        ((BuyFlowLauncherView) this.view).hideLoader();
        this.mobileOrderMenuHandler.isShowingNotAvailableTime(true);
        ((BuyFlowLauncherView) this.view).showNotAvailableTimeView(new ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel(this.mobileOrderCopyProvider.getBuildYourOrderTimeNotAvailableError(), this.mobileOrderCopyProvider.getBuildYourOrderTimeNotAvailableButton(), new ArrivalWindowErrorStateDA.Actions() { // from class: com.disney.wdpro.opp.dine.launcher.c
            public final void onErrorStateButtonClicked() {
                this.a.refreshTimes();
            }
        }));
    }

    private void thawSelectedArrivalWindow() {
        MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel = this.selectedArrivalWindow;
        if (mobileOrderArrivalWindowTimeBrickModel != null) {
            this.arrivalWindowManager.thawArrivalWindows(mobileOrderArrivalWindowTimeBrickModel.getRequestId());
            recordThawArrivalWindowEvent();
            this.selectedArrivalWindow = null;
        }
    }

    private void updateSelectedArrivalTimeWindow(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        this.selectedArrivalWindow = mobileOrderArrivalWindowTimeBrickModel;
        mobileOrderArrivalWindowTimeBrickModel.setSelected(false);
        this.oppSession.nowBrickSelected(false);
        ((BuyFlowLauncherView) this.view).notifyArrivalWindowSelectionChanged(this.selectedArrivalWindow);
        this.selectedArrivalWindow = null;
    }

    private void validateGeolocationIfNeeded() {
        if (shouldValidateGeolocation() && this.oppSession.getFeatureToggle().isATWEnabled()) {
            launchLocationValidatorFlow();
        } else {
            resumeInitialization();
        }
    }

    protected String appendPreviewToFacilityId(String str) {
        if (!this.oppConfiguration.isPreviewMenuEnabled() || str.isEmpty()) {
            return str;
        }
        String[] strArrSplit = str.split(";", 2);
        if (strArrSplit.length <= 1) {
            return strArrSplit[0].concat("PREVIEW;");
        }
        return strArrSplit[0].concat("PREVIEW;") + strArrSplit[1];
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler.Listener
    public void displayErrorMessage(MenuErrorRecyclerModel menuErrorRecyclerModel, String str) {
        if (isViewAttached()) {
            ((BuyFlowLauncherView) this.view).displayErrorMessage(menuErrorRecyclerModel, str);
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler.Listener
    public void displayLoader() {
        if (isViewAttached()) {
            ((BuyFlowLauncherView) this.view).showLoader();
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public MobileOrderCopyProvider getCopyProvider() {
        return this.mobileOrderCopyProvider;
    }

    public String getErrorCtaName(int i) {
        return i != 4 ? this.mobileOrderCopyProvider.getBuildYourOrderSelectAnotherLocationButton() : this.mobileOrderCopyProvider.getBuildYourOrderLoadFailedButton();
    }

    public String getErrorMessage(int i) {
        if (i == 0) {
            return this.mobileOrderCopyProvider.getLocationClosedMessage();
        }
        if (i == 1) {
            return this.mobileOrderCopyProvider.getBuildYourOrderOrderDisableError();
        }
        if (i == 2) {
            return this.mobileOrderCopyProvider.getBuildYourOrderNoArrivalWindowError();
        }
        if (i == 3) {
            return this.mobileOrderCopyProvider.getBuildYourOrderRestaurantClosedError();
        }
        if (i != 4) {
            return i != 5 ? "" : this.mobileOrderCopyProvider.getBuildYourOrderGatedAffiliationsErrorMessage();
        }
        return this.mobileOrderCopyProvider.getBuildYourOrderMenuFailureError();
    }

    void getFinderItem(p.d dVar) {
        if (dVar.isSuccess()) {
            this.finderItem = (x) dVar.getPayload();
        }
        validateGeolocationIfNeeded();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler.Listener
    public void hideLoader() {
        if (isViewAttached()) {
            ((BuyFlowLauncherView) this.view).hideLoader();
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public void initializeFetchMenu() {
        ((BuyFlowLauncherView) this.view).showLoader();
        initializeVnSDK();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler.Listener
    public void navigateToMenu() {
        if (isViewAttached()) {
            this.mobileOrderMenuHandler.isShowingNotAvailableTime(false);
            ((BuyFlowLauncherView) this.view).navigateToMenu();
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public void onArrivalWindowSelected(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        if (mobileOrderArrivalWindowTimeBrickModel == null || mobileOrderArrivalWindowTimeBrickModel.equals(this.selectedArrivalWindow)) {
            return;
        }
        selectArrivalWindow(mobileOrderArrivalWindowTimeBrickModel);
    }

    void onArrivalWindowsByFacilityEvent(ArrivalWindowManager.ArrivalWindowByFacilityEvent arrivalWindowByFacilityEvent) {
        if (isViewAttached()) {
            ((BuyFlowLauncherView) this.view).hideLoader();
            if (arrivalWindowByFacilityEvent.isSuccess()) {
                List<MobileOrderArrivalWindowTimeBrickModel> listMapArrivalWindowResponseToRecyclerModels = OppDineArrivalWindowOrderUtils.mapArrivalWindowResponseToRecyclerModels(this.oppTimeFormatter, (ArrivalWindowResponseModel) arrivalWindowByFacilityEvent.getPayload());
                this.arrivalWindowTimeBrickModelList = listMapArrivalWindowResponseToRecyclerModels;
                if (CollectionUtils.isNullOrEmpty(listMapArrivalWindowResponseToRecyclerModels)) {
                    recordChooseAwInitializationFailure(new Throwable("Empty arrival window list"));
                    displayErrorAndTrackState(2);
                } else {
                    recordChooseAwInitializationSuccess();
                    if (GetFacilitySettingsResponseKt.isAutoSelectArrivalWindow(this.oppSession.getFacilitySettings()) && this.autoSelectArrivalWindow) {
                        continueFlowForAutoSelectArrivalWindow();
                    } else {
                        displayArrivalWindowBricks();
                    }
                }
            } else {
                recordChooseAwInitializationFailure(arrivalWindowByFacilityEvent.getThrowable());
                this.oppCrashHelper.recordInitializationFetchArrivalWindowsErrorEvent(arrivalWindowByFacilityEvent.getThrowable(), this.oppCrashHelper.checkFinderItemId(this.finderItem));
                if (arrivalWindowByFacilityEvent.isMissingAvailableOffers()) {
                    displayErrorAndTrackState(2);
                    return;
                } else {
                    ((BuyFlowLauncherView) this.view).displayArrivalWindowsState(buildFacilityDetailRecyclerModel(), new ArrivalWindowsViewRecyclerModel(1L, this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableErrorAccessibility(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsSelect(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadErrorAccessibility()), null, this.mobileOrderCopyProvider.getBuildYourOrderScreenHeader());
                    ((BuyFlowLauncherView) this.view).showArrivalWindowErrorBanner(this.mobileOrderCopyProvider.getBuildYourOrderArrivalWindowError());
                }
            }
            this.oppAnalyticsHelper.trackArrivalWindowLoadAction(this.finderItem, this.arrivalWindowTimeBrickModelList);
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public void onClickSelectAnotherLocation() {
        this.oppAnalyticsHelper.trackActionSelectAnotherLocation(this.finderItem);
        ((BuyFlowLauncherView) this.view).navigateToFindAnotherRestaurant();
    }

    void onFreezeArrivalWindowReceived(ArrivalWindowManager.FreezeArrivalWindowEvent freezeArrivalWindowEvent) {
        if (isViewAttached()) {
            ((BuyFlowLauncherView) this.view).enableScreenNavigationActions();
            if (!freezeArrivalWindowEvent.isSuccess()) {
                this.oppCrashHelper.recordInitializationFreezeArrivalWindowsErrorEvent(freezeArrivalWindowEvent.getThrowable(), this.facilityId);
                if (freezeArrivalWindowEvent.isErrorCodeMaxBooking()) {
                    recordChooseAwFreezeAwFailure(this.arrivalWindowOfferId, MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferError.MaxOrders, freezeArrivalWindowEvent.getThrowable());
                    ((BuyFlowLauncherView) this.view).navigateToOrdersLimitReached();
                    return;
                } else {
                    recordChooseAwFreezeAwFailure(this.arrivalWindowOfferId, MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferError.Services, freezeArrivalWindowEvent.getThrowable());
                    ((BuyFlowLauncherView) this.view).navigateToArrivalWindowErrorScreen(new ArrivalWindowErrorModel(true, OppDineActivity.class.getSimpleName(), this.finderItem, this.completionDeeplink), this.selectedArrivalWindow == null);
                    return;
                }
            }
            FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel = (FreezeArrivalWindowResponseModel) freezeArrivalWindowEvent.getPayload();
            this.frozenArrivalWindow = freezeArrivalWindowResponseModel;
            if (!ArrivalWindowExtensionKt.isValidInformation(freezeArrivalWindowResponseModel, this.facilityId)) {
                showNotAvailableTime();
                return;
            }
            if (!ArrivalWindowExtensionKt.isRecommendedArrivalWindow(this.frozenArrivalWindow)) {
                resumeArrivalWindowFreezeSuccess();
                return;
            }
            ((BuyFlowLauncherView) this.view).navigateToArrivalWindowErrorScreen(new ArrivalWindowErrorModel(false, OppDineActivity.class.getSimpleName(), this.finderItem, ArrivalWindowExtensionKt.mapPreviousOfferToRecommendArrivalWindowModel(this.frozenArrivalWindow), this.frozenArrivalWindow.getOffer(), this.frozenArrivalWindow.getRequestId() == null ? "" : this.frozenArrivalWindow.getRequestId(), this.oppSession.isNowBrickSelected(), false, this.completionDeeplink), this.selectedArrivalWindow == null);
            MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel = this.selectedArrivalWindow;
            if (mobileOrderArrivalWindowTimeBrickModel != null) {
                updateSelectedArrivalTimeWindow(mobileOrderArrivalWindowTimeBrickModel);
            }
        }
    }

    void onLocationSettingsResponse(MobileOrderManager.LocationSettingsEvent locationSettingsEvent) {
        if (locationSettingsEvent.isSuccess()) {
            GetFacilitySettingsResponse getFacilitySettingsResponse = (GetFacilitySettingsResponse) locationSettingsEvent.getPayload();
            OppSession oppSession = this.oppSession;
            if (oppSession != null) {
                oppSession.setFacilitySettings(getFacilitySettingsResponse);
            }
        }
        if (this.finderItem == null) {
            this.facilityUIManager.p(this.facilityId);
        } else {
            validateGeolocationIfNeeded();
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public void onLocationValidationResult(sq.b bVar, int i) {
        if (bVar != sq.b.InRange) {
            this.pendingArrivalWindowRefreshAfterGeoValidation = false;
            ((BuyFlowLauncherView) this.view).dismiss();
        } else if (!this.pendingArrivalWindowRefreshAfterGeoValidation) {
            resumeInitialization();
        } else {
            this.pendingArrivalWindowRefreshAfterGeoValidation = false;
            getArrivalWindows();
        }
    }

    void onLoginResult(ProfileManager.LoginDataEvent loginDataEvent) {
        if (isViewAttached()) {
            if (this.selectedArrivalWindow != null) {
                initializeVnSDK();
                return;
            }
            String str = this.facilityId;
            OppSession oppSession = this.oppSession;
            startInitialization(str, oppSession, this.finderItem, this.oppFeatureGatingPassed, oppSession.isNowBrickSelected(), this.arrivalWindowOfferId, this.parentClass, new BuyFlowLauncherParams(this.isQrCode, this.isDeepLink, this.recommendedArrivalWindowSelected, this.autoSelectArrivalWindow, this.completionDeeplink));
        }
    }

    void onMobileOrderGuestEligibilityFetched(MobileOrderManager.GuestEligibilityEvent guestEligibilityEvent) {
        if (guestEligibilityEvent.isSuccess() && ((GuestEligibility) guestEligibilityEvent.getPayload()).isGuestEligible()) {
            checkATWAndInitializeSDK();
        } else {
            ((BuyFlowLauncherView) this.view).hideLoader();
            ((BuyFlowLauncherView) this.view).showOppGatingView(this.mobileOrderCopyProvider.getBuildYourOrderScreenHeader(), new OpenGatingRecyclerModel(this.mobileOrderCopyProvider.getBuildYourOrderReserveDiningButton(), this.mobileOrderCopyProvider.getBuildYourOrderGatingTitle(), this.mobileOrderCopyProvider.getBuildYourOrderGatingSubtitleOneText(), this.mobileOrderCopyProvider.getBuildYourOrderGatingSubtitleOneLabel(), this.mobileOrderCopyProvider.getBuildYourOrderGatingSubtitleTwoText(), this.mobileOrderCopyProvider.getBuildYourOrderGatingSubtitleTwoLabel()));
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowPresenterImp, com.disney.wdpro.opp.dine.common.MvpPresenterImpl, com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onPause() {
        super.onPause();
        this.bus.unregister(this.stickyEventListener);
        this.orderPlatformInitializer.unregisterForBusEvent();
        this.mobileOrderMenuHandler.unregisterForBusEvent();
    }

    public void onPlatformInitializationFailed(int i) {
        if (i == 6) {
            LoadMenuErrorType loadMenuErrorType = LoadMenuErrorType.MenuJwt;
            recordLoadMenuFailure(new Throwable(loadMenuErrorType.getErrorDescription()), loadMenuErrorType);
        } else {
            this.eventRecorders.getVnEventRecorder().vnInitialization(new MobileOrderVnEventRecorder.VnInitialization.Failure(Integer.valueOf(i)));
        }
        ((BuyFlowLauncherView) this.view).hideLoader();
        displayOrdersNotAvailableAndThaw();
    }

    public void onPlatformInitialized() {
        this.eventRecorders.getVnEventRecorder().vnInitialization(new MobileOrderVnEventRecorder.VnInitialization.Success());
        this.bus.post(new VnPlatformInitializedEvent());
        this.mobileOrderMenuHandler.init(this.facilityId, this.parentClass, this.isQrCode, this.isDeepLink, this.finderItem, isArrivalWindowOfferIdAvailable());
        this.mobileOrderMenuHandler.fetchMenu(this);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public void onReserveDiningCTAClicked() {
        ((BuyFlowLauncherView) this.view).navigateToReserveDining(this.navigationConfig.getReserveDiningNavigationEntry());
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenterImpl, com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onRestore(Bundle bundle) {
        super.onRestore(bundle);
        this.selectedArrivalWindow = bundle.getParcelable(KEY_SELECTED_ARRIVAL_WINDOW);
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowPresenterImp, com.disney.wdpro.opp.dine.common.MvpPresenterImpl, com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onResume() {
        super.onResume();
        this.bus.register(this.stickyEventListener);
        this.orderPlatformInitializer.registerForBusEvent();
        this.mobileOrderMenuHandler.registerForBusEvent();
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenterImpl, com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(KEY_SELECTED_ARRIVAL_WINDOW, this.selectedArrivalWindow);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public void onStartOrderClick() {
        this.mobileOrderMenuHandler.startOrderFromTutorial();
        ((BuyFlowLauncherView) this.view).navigateToMenuFromTutorial();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public void refreshArrivalWindows() {
        if (this.facilityId == null) {
            return;
        }
        ((BuyFlowLauncherView) this.view).displayArrivalWindowsState(buildFacilityDetailRecyclerModel(), new ArrivalWindowsViewRecyclerModel(0L, this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableErrorAccessibility(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsSelect(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadErrorAccessibility()), null, this.mobileOrderCopyProvider.getBuildYourOrderScreenHeader());
        if (!shouldValidateGeolocation() || !this.oppSession.getFeatureToggle().isATWEnabled()) {
            getArrivalWindows();
        } else {
            this.pendingArrivalWindowRefreshAfterGeoValidation = true;
            launchLocationValidatorFlow();
        }
    }

    void refreshTimes() {
        ((BuyFlowLauncherView) this.view).showLoader();
        this.mobileOrderMenuHandler.isShowingNotAvailableTime(false);
        getArrivalWindows();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler.Listener
    public void showTutorial(String str, TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel) {
        if (isViewAttached()) {
            hideLoader();
            ((BuyFlowLauncherView) this.view).showTutorial(str, tutorialInterstitialRecyclerModel);
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public void startInitialization(String str, OppSession oppSession, x xVar, boolean z, boolean z2, String str2, Class cls, BuyFlowLauncherParams buyFlowLauncherParams) {
        this.autoSelectArrivalWindow = buyFlowLauncherParams.getAutoSelectArrivalWindow();
        this.recommendedArrivalWindowSelected = buyFlowLauncherParams.getRecommendedArrivalWindowSelected();
        this.oppSession = oppSession;
        this.facilityId = str;
        this.finderItem = xVar;
        this.isQrCode = buyFlowLauncherParams.isQrCode();
        this.isDeepLink = buyFlowLauncherParams.isDeepLink();
        this.oppFeatureGatingPassed = z;
        this.oppSession.nowBrickSelected(z2);
        this.arrivalWindowOfferId = str2;
        this.parentClass = cls;
        this.completionDeeplink = buyFlowLauncherParams.getCompletionDeeplink();
        ((BuyFlowLauncherView) this.view).showLoader();
        if (this.frozenArrivalWindow != null && this.recommendedArrivalWindowSelected) {
            resumeArrivalWindowFreezeSuccess();
            return;
        }
        this.oppAnalyticsHelper.startTimeTrackingAction(TrackTimeAction.orderFood);
        if (oppSession.getFacilitySettings() == null) {
            this.mobileOrderManager.getLocationSettings(str);
        } else {
            validateGeolocationIfNeeded();
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter
    public void trackActionMenuError(int i) {
        this.mobileOrderMenuHandler.trackActionMenuError(i);
    }

    private void displayErrorAndTrackState(int i, List<? extends g0.a> list) {
        String str;
        String errorMessage = getErrorMessage(i);
        String errorCtaName = getErrorCtaName(i);
        if (CollectionUtils.isNullOrEmpty(list)) {
            str = "";
        } else {
            Pair<String, String> pairMenuGatingErrorCopy = this.mobileOrderCopyProvider.menuGatingErrorCopy(list.get(0).getSystemErrorCode());
            String str2 = (String) pairMenuGatingErrorCopy.getFirst();
            errorMessage = (String) pairMenuGatingErrorCopy.getSecond();
            str = str2;
        }
        ((BuyFlowLauncherView) this.view).displayErrorMessage(new MenuErrorRecyclerModel(i, errorMessage, errorCtaName, str), this.mobileOrderCopyProvider.getBuildYourOrderScreenHeader());
        this.oppAnalyticsHelper.trackStateMenuError(this.finderItem, errorMessage);
    }
}
