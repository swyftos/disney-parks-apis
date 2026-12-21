package com.disney.cruise.disneycruise.feature.dmuster.scansign;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.id.android.Guest;
import com.go.disney.disneycruise.common.model.Analytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanSignViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001$B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001b8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f¨\u0006%"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/scansign/ScanSignViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "scanSignAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "musterDrillRepository", "Lcom/disney/cruise/disneycruise/feature/dmuster/scansign/ScanSignNewRelicHandler;", "scanSignNewRelicHandler", "Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;", "appFlowControlPreferences", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;Lcom/disney/cruise/disneycruise/feature/dmuster/scansign/ScanSignNewRelicHandler;Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;)V", "", "trackStateAnalytics", "()V", "fetchLandingPageContent", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "Lcom/disney/cruise/disneycruise/feature/dmuster/scansign/ScanSignNewRelicHandler;", "Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "checkInFlow", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/cruise/disneycruise/feature/dmuster/scansign/ScanSignViewState;", "_scanSignViewData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "scanSignViewData", "Landroidx/lifecycle/LiveData;", "getScanSignViewData", "()Landroidx/lifecycle/LiveData;", "", "_finishFlow", "finishFlow", "getFinishFlow", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ScanSignViewModel extends ViewModel {
    private MutableLiveData<Boolean> _finishFlow;
    private final MutableLiveData<ScanSignViewState> _scanSignViewData;
    private final AppFlowControlPreferences appFlowControlPreferences;
    private CheckInFlow checkInFlow;
    private final LiveData<Boolean> finishFlow;
    private final MusterDrillRepository musterDrillRepository;
    private final MusterDrillAnalytics scanSignAnalytics;
    private final ScanSignNewRelicHandler scanSignNewRelicHandler;
    private final LiveData<ScanSignViewState> scanSignViewData;

    @Inject
    public ScanSignViewModel(MusterDrillAnalytics musterDrillAnalytics, MusterDrillRepository musterDrillRepository, ScanSignNewRelicHandler scanSignNewRelicHandler, AppFlowControlPreferences appFlowControlPreferences) {
        Intrinsics.checkNotNullParameter(musterDrillAnalytics, "scanSignAnalytics");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        Intrinsics.checkNotNullParameter(scanSignNewRelicHandler, "scanSignNewRelicHandler");
        Intrinsics.checkNotNullParameter(appFlowControlPreferences, "appFlowControlPreferences");
        this.scanSignAnalytics = musterDrillAnalytics;
        this.musterDrillRepository = musterDrillRepository;
        this.scanSignNewRelicHandler = scanSignNewRelicHandler;
        this.appFlowControlPreferences = appFlowControlPreferences;
        MutableLiveData<ScanSignViewState> mutableLiveData = new MutableLiveData<>();
        this._scanSignViewData = mutableLiveData;
        this.scanSignViewData = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this._finishFlow = mutableLiveData2;
        this.finishFlow = mutableLiveData2;
        fetchLandingPageContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackStateAnalytics() {
        CheckInFlow.ScanSign scanSignScreen;
        Analytics stateAnalytics;
        CheckInFlow checkInFlow = this.checkInFlow;
        if (checkInFlow == null || (scanSignScreen = checkInFlow.getScanSignScreen()) == null || (stateAnalytics = scanSignScreen.getStateAnalytics()) == null) {
            return;
        }
        this.scanSignAnalytics.trackAnalytics(stateAnalytics);
    }

    private final void fetchLandingPageContent() {
        this.musterDrillRepository.getScanSignFlowData(new DatabaseCallback<CheckInFlow>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.scansign.ScanSignViewModel.fetchLandingPageContent.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(CheckInFlow data) {
                Intrinsics.checkNotNullParameter(data, Guest.DATA);
                CheckInFlow.ScanSign scanSignScreen = data.getScanSignScreen();
                if (scanSignScreen != null) {
                    ScanSignViewModel.this._scanSignViewData.setValue(new ScanSignViewState.Success(scanSignScreen));
                }
                ScanSignViewModel.this.checkInFlow = data;
                ScanSignViewModel.this.trackStateAnalytics();
                ScanSignViewModel.this.scanSignNewRelicHandler.trackScanSignScreenMissingData(data.getScanSignScreen());
            }
        });
    }
}
