package com.disney.cruise.disneycruise.feature.dmuster.checkin;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.util.SingleLiveEvent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MusterCheckInViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001+B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0013R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u00168\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b8\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010 R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001dR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u001b8\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010 ¨\u0006,"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInAnalytics;", "musterCheckInAnalytics", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "musterDrillRepository", "Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;", "appFlowControlPreferences", "<init>", "(Lcom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInAnalytics;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;)V", "Lcom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInAnalytics;", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;", "Landroidx/lifecycle/MutableLiveData;", "", "_musterCheckInViewStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "_navigateToDrillInstructionsScreen", "Landroidx/lifecycle/LiveData;", "navigateToDrillInstructionsScreen", "Landroidx/lifecycle/LiveData;", "getNavigateToDrillInstructionsScreen", "()Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "_navigateToScanSignScreen", "Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "navigateToScanSignScreen", "getNavigateToScanSignScreen", "()Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "_finishFlow", "finishFlow", "getFinishFlow", "_showCameraErrorBanner", "showCameraErrorBanner", "getShowCameraErrorBanner", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;", "_showErrorBanner", "showErrorBanner", "getShowErrorBanner", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMusterCheckInViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterCheckInViewModel.kt\ncom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,457:1\n1#2:458\n1557#3:459\n1628#3,3:460\n*S KotlinDebug\n*F\n+ 1 MusterCheckInViewModel.kt\ncom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInViewModel\n*L\n311#1:459\n311#1:460,3\n*E\n"})
public final class MusterCheckInViewModel extends ViewModel {
    private MutableLiveData<Boolean> _finishFlow;
    private MutableLiveData<Object> _musterCheckInViewStateLiveData;
    private MutableLiveData<Boolean> _navigateToDrillInstructionsScreen;
    private SingleLiveEvent<Boolean> _navigateToScanSignScreen;
    private SingleLiveEvent<Boolean> _showCameraErrorBanner;
    private SingleLiveEvent<CheckInFlow.CheckInScreen.Feedback.State> _showErrorBanner;
    private final AppFlowControlPreferences appFlowControlPreferences;
    private final AppMetricsHelper appMetricsHelper;
    private final LiveData<Boolean> finishFlow;
    private final MusterCheckInAnalytics musterCheckInAnalytics;
    private final MusterDrillRepository musterDrillRepository;
    private final LiveData<Boolean> navigateToDrillInstructionsScreen;
    private final SingleLiveEvent<Boolean> navigateToScanSignScreen;
    private final SingleLiveEvent<Boolean> showCameraErrorBanner;
    private final SingleLiveEvent<CheckInFlow.CheckInScreen.Feedback.State> showErrorBanner;

    @Inject
    public MusterCheckInViewModel(MusterCheckInAnalytics musterCheckInAnalytics, AppMetricsHelper appMetricsHelper, MusterDrillRepository musterDrillRepository, AppFlowControlPreferences appFlowControlPreferences) {
        Intrinsics.checkNotNullParameter(musterCheckInAnalytics, "musterCheckInAnalytics");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        Intrinsics.checkNotNullParameter(appFlowControlPreferences, "appFlowControlPreferences");
        this.musterCheckInAnalytics = musterCheckInAnalytics;
        this.appMetricsHelper = appMetricsHelper;
        this.musterDrillRepository = musterDrillRepository;
        this.appFlowControlPreferences = appFlowControlPreferences;
        this._musterCheckInViewStateLiveData = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._navigateToDrillInstructionsScreen = mutableLiveData;
        this.navigateToDrillInstructionsScreen = mutableLiveData;
        SingleLiveEvent<Boolean> singleLiveEvent = new SingleLiveEvent<>();
        this._navigateToScanSignScreen = singleLiveEvent;
        this.navigateToScanSignScreen = singleLiveEvent;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this._finishFlow = mutableLiveData2;
        this.finishFlow = mutableLiveData2;
        SingleLiveEvent<Boolean> singleLiveEvent2 = new SingleLiveEvent<>();
        this._showCameraErrorBanner = singleLiveEvent2;
        this.showCameraErrorBanner = singleLiveEvent2;
        SingleLiveEvent<CheckInFlow.CheckInScreen.Feedback.State> singleLiveEvent3 = new SingleLiveEvent<>();
        this._showErrorBanner = singleLiveEvent3;
        this.showErrorBanner = singleLiveEvent3;
    }
}
