package com.disney.cruise.disneycruise.viewmodels;

import android.content.SharedPreferences;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModel;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.analytics.ConfirmationScreenAnalytics;
import com.disney.cruise.disneycruise.feature.dmuster.workers.DownloadModelWorker;
import com.disney.cruise.disneycruise.manager.RefreshManagerWorker;
import com.disney.cruise.disneycruise.viewmodels.viewstate.ConfirmationScreenViewState;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateLocalDataSource;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import java.util.LinkedHashMap;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ConfirmationScreenViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010\u001dJ\r\u0010 \u001a\u00020\u0010¢\u0006\u0004\b \u0010\u0012J\r\u0010!\u001a\u00020\u0010¢\u0006\u0004\b!\u0010\u0012J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u0012J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u00102R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001d\u00109\u001a\b\u0012\u0004\u0012\u000205088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/ConfirmationScreenViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/work/WorkManager;", "workManager", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "voyageStateManager", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "voyageShipData", "Lcom/disney/cruise/disneycruise/analytics/ConfirmationScreenAnalytics;", "analytics", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Landroid/content/SharedPreferences;", "carryOverPrefs", "<init>", "(Landroidx/work/WorkManager;Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;Lcom/go/disney/disneycruise/cache/VoyageShipData;Lcom/disney/cruise/disneycruise/analytics/ConfirmationScreenAnalytics;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Landroid/content/SharedPreferences;)V", "", "startRefreshManagerWorker", "()V", "", "getConnectedShipNameForAnalytics", "()Ljava/lang/String;", "downloadModel", "confScreenViewState", "action", "sendOnboardTransitionNewRelicData", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isStateInVoyage", "()Z", "isStatePreVoyage", "isVoyageUnRolled", "checkVoyageStatus", "updateErrorStatus", "checkVoyageRolledStatus", "trackAppInfoCtaAction", "Landroidx/work/WorkManager;", "getWorkManager", "()Landroidx/work/WorkManager;", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "getVoyageStateManager", "()Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "getVoyageShipData", "()Lcom/go/disney/disneycruise/cache/VoyageShipData;", "Lcom/disney/cruise/disneycruise/analytics/ConfirmationScreenAnalytics;", "getAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/ConfirmationScreenAnalytics;", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Landroid/content/SharedPreferences;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState;", "_voyageState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/Flow;", VoyageStateLocalDataSource.PREFS_FILE_NAME, "Lkotlinx/coroutines/flow/Flow;", "getVoyageState", "()Lkotlinx/coroutines/flow/Flow;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfirmationScreenViewModel extends ViewModel {
    private final MutableStateFlow<ConfirmationScreenViewState> _voyageState;
    private final ConfirmationScreenAnalytics analytics;
    private final AppMetricsHelper appMetricsHelper;
    private final SharedPreferences carryOverPrefs;
    private final VoyageShipData voyageShipData;
    private final Flow<ConfirmationScreenViewState> voyageState;
    private final VoyageStateManager voyageStateManager;
    private final WorkManager workManager;

    @Inject
    public ConfirmationScreenViewModel(WorkManager workManager, VoyageStateManager voyageStateManager, VoyageShipData voyageShipData, ConfirmationScreenAnalytics analytics, AppMetricsHelper appMetricsHelper, @Named("CarryOverPrefs") SharedPreferences carryOverPrefs) {
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageStateManager");
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(carryOverPrefs, "carryOverPrefs");
        this.workManager = workManager;
        this.voyageStateManager = voyageStateManager;
        this.voyageShipData = voyageShipData;
        this.analytics = analytics;
        this.appMetricsHelper = appMetricsHelper;
        this.carryOverPrefs = carryOverPrefs;
        MutableStateFlow<ConfirmationScreenViewState> MutableStateFlow = StateFlowKt.MutableStateFlow(ConfirmationScreenViewState.LoadingState.INSTANCE);
        this._voyageState = MutableStateFlow;
        this.voyageState = MutableStateFlow;
    }

    public final Flow<ConfirmationScreenViewState> getVoyageState() {
        return this.voyageState;
    }

    private final void startRefreshManagerWorker() throws Throwable {
        OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(RefreshManagerWorker.class);
        Data.Builder builder2 = new Data.Builder();
        builder2.putInt("executionMode", 0);
        Data dataBuild = builder2.build();
        Intrinsics.checkNotNullExpressionValue(dataBuild, "build(...)");
        builder.setInputData(dataBuild);
        this.workManager.enqueueUniqueWork("RefreshManagerWorker", ExistingWorkPolicy.APPEND_OR_REPLACE, builder.build());
    }

    public final boolean isStateInVoyage() {
        return this.voyageStateManager.isStateInVoyage();
    }

    public final boolean isStatePreVoyage() {
        return this.voyageStateManager.isStatePreVoyage();
    }

    public final boolean isVoyageUnRolled() {
        return this.voyageShipData.hasDebarkationUpdatedFromContent().booleanValue() && ((OnBoardDateUtils.getCurrentDateNoTime().getTime() > this.voyageShipData.getEmbarkationDate().getTime() ? 1 : (OnBoardDateUtils.getCurrentDateNoTime().getTime() == this.voyageShipData.getEmbarkationDate().getTime() ? 0 : -1)) < 0);
    }

    public final void checkVoyageStatus() {
        if (isStateInVoyage()) {
            downloadModel();
            this._voyageState.setValue(ConfirmationScreenViewState.InVoyageState.INSTANCE);
            return;
        }
        if (isStatePreVoyage()) {
            this._voyageState.setValue(ConfirmationScreenViewState.PreVoyageState.INSTANCE);
            return;
        }
        if (isVoyageUnRolled()) {
            DclApplication.getInstance().getDclCommonsComponent().provideRetrofitHelper().enableIfNoneMatchStrippingInterceptor();
            this._voyageState.setValue(ConfirmationScreenViewState.ThanksForConnectingVoyageUnrolledState.INSTANCE);
            this.analytics.trackConnectedNotOnboardState();
            sendOnboardTransitionNewRelicData(OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_CONTENT_SERVICES_ON, "ConnectedNotOnboard");
            startRefreshManagerWorker();
            this.analytics.trackConnectingScreenState();
            return;
        }
        DclApplication.getInstance().getDclCommonsComponent().provideRetrofitHelper().enableIfNoneMatchStrippingInterceptor();
        this._voyageState.setValue(ConfirmationScreenViewState.LoadingState.INSTANCE);
        startRefreshManagerWorker();
        this.analytics.trackConnectingScreenState();
        sendOnboardTransitionNewRelicData(OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_CONTENT_SERVICES_NA, "ConnectingToWifi");
    }

    public final void updateErrorStatus() {
        this._voyageState.setValue(ConfirmationScreenViewState.ThanksForConnectingErrorState.INSTANCE);
        this.analytics.trackConnectedNotOnboardState();
        sendOnboardTransitionNewRelicData(OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_CONTENT_SERVICES_OFF, OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_ENTITY_UNABLETOCONNECT);
    }

    public final void checkVoyageRolledStatus() {
        this._voyageState.setValue(ConfirmationScreenViewState.ThanksForConnectingState.INSTANCE);
        this.analytics.trackConnectedConfirmationState(getConnectedShipNameForAnalytics());
        this.voyageStateManager.calculateNextState();
        if (isStateInVoyage()) {
            downloadModel();
            this._voyageState.setValue(ConfirmationScreenViewState.InVoyageState.INSTANCE);
            sendOnboardTransitionNewRelicData(OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_CONTENT_SERVICES_ON, "ConnectedConfirmation");
        } else {
            if (isStatePreVoyage()) {
                this._voyageState.setValue(ConfirmationScreenViewState.PreVoyageState.INSTANCE);
                return;
            }
            this._voyageState.setValue(ConfirmationScreenViewState.ThanksForConnectingVoyageUnrolledState.INSTANCE);
            this.analytics.trackConnectedNotOnboardState();
            sendOnboardTransitionNewRelicData(OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_CONTENT_SERVICES_ON, "ConnectedNotOnboard");
        }
    }

    private final String getConnectedShipNameForAnalytics() {
        String string = this.carryOverPrefs.getString("selectedShipName", null);
        if (string != null && !StringsKt.isBlank(string)) {
            return string;
        }
        String shipName = this.voyageShipData.getShipName();
        return shipName == null ? "" : shipName;
    }

    private final void downloadModel() {
        this.workManager.enqueueUniqueWork("DownloadModelWorker", ExistingWorkPolicy.KEEP, OneTimeWorkRequest.INSTANCE.from(DownloadModelWorker.class));
    }

    public final void trackAppInfoCtaAction() {
        ConfirmationScreenViewState value = this._voyageState.getValue();
        if (Intrinsics.areEqual(value, ConfirmationScreenViewState.ThanksForConnectingVoyageUnrolledState.INSTANCE)) {
            this.analytics.trackAppInfoCtaAction("ConnectedNotOnboard");
            return;
        }
        if (Intrinsics.areEqual(value, ConfirmationScreenViewState.ThanksForConnectingState.INSTANCE)) {
            this.analytics.trackAppInfoCtaAction("ConnectedConfirmation");
            return;
        }
        if (Intrinsics.areEqual(value, ConfirmationScreenViewState.LoadingState.INSTANCE)) {
            this.analytics.trackAppInfoCtaAction("ConnectingToWifi");
        } else if (Intrinsics.areEqual(value, ConfirmationScreenViewState.ThanksForConnectingErrorState.INSTANCE)) {
            this.analytics.trackAppInfoCtaAction("ConnectedNotOnboard");
        } else {
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void sendOnboardTransitionNewRelicData(String confScreenViewState, String action) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_CONTENT_SERVICE, confScreenViewState);
        linkedHashMap.put("entity.type", action);
        if (ContextCompat.checkSelfPermission(DclApplication.getInstance().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            linkedHashMap.put(OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_PERMISSION_LOCATION, OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_LOCATION_PERMISSION_ENABLED);
        } else {
            linkedHashMap.put(OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_PERMISSION_LOCATION, OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION_LOCATION_PERMISSION_DISABLED);
        }
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.APP_ONBOARD_TRANSITION, "", linkedHashMap);
    }
}
