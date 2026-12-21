package com.disney.cruise.disneycruise.feature.dmuster.map;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.id.android.Guest;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterMapViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\fJ\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020&0)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "mapAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;", "musterMapNewRelicHandler", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "musterDrillRepository", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;)V", "", "fetchLandingPageContent", "()V", "loadMap", "init", "trackStateAnalytics", "mapLoaded", "mapError", "onBackPressed", "", "inFullScreen", "onMapClicked", "(Z)V", "onErrorBannerRetry", "onStop", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "getMapAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;", "getMusterMapNewRelicHandler", "()Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "getMusterDrillRepository", "()Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "checkInFlow", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState;", "_musterMapViewStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "getMusterMapViewStateLiveData", "()Landroidx/lifecycle/LiveData;", "musterMapViewStateLiveData", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterMapViewModel extends ViewModel {
    private MutableLiveData<MusterMapViewState> _musterMapViewStateLiveData;
    private CheckInFlow checkInFlow;
    private final MusterDrillAnalytics mapAnalytics;
    private final MusterDrillRepository musterDrillRepository;
    private final MusterMapNewRelicHandler musterMapNewRelicHandler;

    public final MusterMapNewRelicHandler getMusterMapNewRelicHandler() {
        return this.musterMapNewRelicHandler;
    }

    @Inject
    public MusterMapViewModel(MusterDrillAnalytics musterDrillAnalytics, MusterMapNewRelicHandler musterMapNewRelicHandler, MusterDrillRepository musterDrillRepository) {
        Intrinsics.checkNotNullParameter(musterDrillAnalytics, "mapAnalytics");
        Intrinsics.checkNotNullParameter(musterMapNewRelicHandler, "musterMapNewRelicHandler");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        this.mapAnalytics = musterDrillAnalytics;
        this.musterMapNewRelicHandler = musterMapNewRelicHandler;
        this.musterDrillRepository = musterDrillRepository;
        this._musterMapViewStateLiveData = new MutableLiveData<>();
    }

    public final LiveData<MusterMapViewState> getMusterMapViewStateLiveData() {
        return this._musterMapViewStateLiveData;
    }

    public final void init() {
        fetchLandingPageContent();
    }

    private final void fetchLandingPageContent() {
        this.musterDrillRepository.getMusterMapData(new DatabaseCallback<CheckInFlow>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapViewModel.fetchLandingPageContent.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(CheckInFlow data) {
                Intrinsics.checkNotNullParameter(data, Guest.DATA);
                MusterMapViewModel.this.getMusterMapNewRelicHandler().trackNewRelicMapScreen(data.getMapScreen(), data.getStatus());
                MusterMapViewModel.this.checkInFlow = data;
                CheckInFlow.MapScreen mapScreen = data.getMapScreen();
                if (mapScreen != null) {
                    MusterMapViewModel.this._musterMapViewStateLiveData.setValue(new MusterMapViewState.Success(mapScreen, data.getStatus()));
                }
                MusterMapViewModel.this.trackStateAnalytics();
                MusterMapViewModel.this.loadMap();
            }
        });
    }

    public final void trackStateAnalytics() {
        CheckInFlow.MapScreen mapScreen;
        CheckInFlow checkInFlow = this.checkInFlow;
        if (checkInFlow == null || (mapScreen = checkInFlow.getMapScreen()) == null) {
            return;
        }
        this.mapAnalytics.trackAnalytics(mapScreen.getStateAnalytics());
    }

    public final void mapLoaded() {
        this._musterMapViewStateLiveData.setValue(MusterMapViewState.MapLoaded.INSTANCE);
    }

    public final void mapError() {
        CheckInFlow checkInFlow = this.checkInFlow;
        if (checkInFlow != null) {
            this._musterMapViewStateLiveData.setValue(new MusterMapViewState.MapError(checkInFlow));
            CheckInFlow.MapScreen mapScreen = checkInFlow.getMapScreen();
            if (mapScreen != null) {
                this.mapAnalytics.trackAnalytics(mapScreen.getMapErrorAnalytics());
            }
        }
    }

    public final void onBackPressed() {
        CheckInFlow.MapScreen mapScreen;
        CheckInFlow checkInFlow = this.checkInFlow;
        if (checkInFlow == null || (mapScreen = checkInFlow.getMapScreen()) == null) {
            return;
        }
        this.mapAnalytics.trackAnalytics(mapScreen.getDismissAnalytics());
    }

    public final void onMapClicked(boolean inFullScreen) {
        CheckInFlow.MapScreen mapScreen;
        CheckInFlow checkInFlow = this.checkInFlow;
        if (checkInFlow == null || (mapScreen = checkInFlow.getMapScreen()) == null) {
            return;
        }
        if (inFullScreen) {
            this.mapAnalytics.trackAnalytics(mapScreen.getExpandMapAnalytics());
        } else {
            this.mapAnalytics.trackAnalytics(mapScreen.getCollapseMapAnalytics());
        }
    }

    public final void onErrorBannerRetry() {
        loadMap();
    }

    public final void onStop() {
        this._musterMapViewStateLiveData.setValue(MusterMapViewState.MapPageHide.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadMap() {
        CheckInFlow.MapScreen mapScreen;
        CheckInFlow.MapScreen.MapMedia mapMedia;
        CheckInFlow.MapScreen mapScreen2;
        CheckInFlow.MapScreen.MapMedia mapMedia2;
        CheckInFlow checkInFlow = this.checkInFlow;
        String alt = null;
        String url = (checkInFlow == null || (mapScreen2 = checkInFlow.getMapScreen()) == null || (mapMedia2 = mapScreen2.getMapMedia()) == null) ? null : mapMedia2.getUrl();
        if (url == null) {
            mapError();
            return;
        }
        MutableLiveData<MusterMapViewState> mutableLiveData = this._musterMapViewStateLiveData;
        CheckInFlow checkInFlow2 = this.checkInFlow;
        if (checkInFlow2 != null && (mapScreen = checkInFlow2.getMapScreen()) != null && (mapMedia = mapScreen.getMapMedia()) != null) {
            alt = mapMedia.getAlt();
        }
        mutableLiveData.setValue(new MusterMapViewState.MapLoading(url, alt));
    }
}
