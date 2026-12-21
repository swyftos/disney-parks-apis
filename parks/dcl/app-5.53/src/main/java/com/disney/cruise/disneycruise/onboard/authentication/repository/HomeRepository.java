package com.disney.cruise.disneycruise.onboard.authentication.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.entities.RefreshData;
import com.disney.cruise.disneycruise.manager.HomeScreenContentDatabaseHandler;
import com.disney.cruise.disneycruise.manager.MusterDrillRefreshDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillRefreshHandler;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: HomeRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/repository/HomeRepository;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;)V", "_refreshMusterDrillCard", "Landroidx/lifecycle/MutableLiveData;", "", "_refreshDUACard", "_refreshMagicBandCard", "refreshMusterDrillCard", "Landroidx/lifecycle/LiveData;", "getRefreshMusterDrillCard", "()Landroidx/lifecycle/LiveData;", "refreshDUACard", "getRefreshDUACard", "refreshMagicBandCard", "getRefreshMagicBandCard", "callHomeService", "", "verifyRefreshMusterDrillCard", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HomeRepository {
    private MutableLiveData<Boolean> _refreshDUACard;
    private MutableLiveData<Boolean> _refreshMagicBandCard;
    private MutableLiveData<Boolean> _refreshMusterDrillCard;
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final LiveData<Boolean> refreshDUACard;
    private final LiveData<Boolean> refreshMagicBandCard;
    private final LiveData<Boolean> refreshMusterDrillCard;

    @Inject
    public HomeRepository(AssemblyServiceApiClient assemblyServiceApiClient) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this._refreshMusterDrillCard = new MutableLiveData<>();
        this._refreshDUACard = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._refreshMagicBandCard = mutableLiveData;
        this.refreshMusterDrillCard = this._refreshMusterDrillCard;
        this.refreshDUACard = this._refreshDUACard;
        this.refreshMagicBandCard = mutableLiveData;
    }

    public final LiveData<Boolean> getRefreshMusterDrillCard() {
        return this.refreshMusterDrillCard;
    }

    public final LiveData<Boolean> getRefreshDUACard() {
        return this.refreshDUACard;
    }

    public final LiveData<Boolean> getRefreshMagicBandCard() {
        return this.refreshMagicBandCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callHomeService() {
        this.assemblyServiceApiClient.fetchHomeScreenContentInfo(new DclApiCallback<HomeScreenContent>() { // from class: com.disney.cruise.disneycruise.onboard.authentication.repository.HomeRepository.callHomeService.1
            public void onResponseSuccess(HomeScreenContent homeScreenContentInfo, boolean fromCache) {
                Intrinsics.checkNotNullParameter(homeScreenContentInfo, "homeScreenContentInfo");
                HomeScreenContentDatabaseHandler homeScreenContentDatabaseHandler = new HomeScreenContentDatabaseHandler(homeScreenContentInfo);
                final HomeRepository homeRepository = HomeRepository.this;
                homeScreenContentDatabaseHandler.executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.onboard.authentication.repository.HomeRepository$callHomeService$1$onResponseSuccess$1
                    @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                    public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                        onSuccess(bool.booleanValue());
                    }

                    public void onSuccess(boolean data) {
                        MutableLiveData mutableLiveData = homeRepository._refreshMusterDrillCard;
                        Boolean bool = Boolean.TRUE;
                        mutableLiveData.postValue(bool);
                        homeRepository._refreshDUACard.postValue(bool);
                        homeRepository._refreshMagicBandCard.postValue(bool);
                    }

                    @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                    public void onFailure(Exception e) {
                        MutableLiveData mutableLiveData = homeRepository._refreshMusterDrillCard;
                        Boolean bool = Boolean.FALSE;
                        mutableLiveData.postValue(bool);
                        homeRepository._refreshDUACard.postValue(bool);
                        homeRepository._refreshMagicBandCard.postValue(bool);
                    }
                });
            }

            public void onResponseError(int errorCode, ResponseBody responseBody) {
                MutableLiveData mutableLiveData = HomeRepository.this._refreshMusterDrillCard;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.postValue(bool);
                HomeRepository.this._refreshDUACard.postValue(bool);
                HomeRepository.this._refreshMagicBandCard.postValue(bool);
            }

            public void onFailure(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                MutableLiveData mutableLiveData = HomeRepository.this._refreshMusterDrillCard;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.postValue(bool);
                HomeRepository.this._refreshDUACard.postValue(bool);
                HomeRepository.this._refreshMagicBandCard.postValue(bool);
            }
        });
    }

    public final LiveData<Boolean> verifyRefreshMusterDrillCard() {
        new MusterDrillRefreshDataProvider().executeTransaction(new DatabaseCallback<RefreshData>() { // from class: com.disney.cruise.disneycruise.onboard.authentication.repository.HomeRepository.verifyRefreshMusterDrillCard.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(RefreshData refreshData) {
                Intrinsics.checkNotNullParameter(refreshData, "refreshData");
                if (!refreshData.getRefreshDashboard().booleanValue()) {
                    HomeRepository.this._refreshMusterDrillCard.postValue(Boolean.FALSE);
                } else {
                    new MusterDrillRefreshHandler(false, false).executeTransaction((DatabaseCallback) null);
                    HomeRepository.this.callHomeService();
                }
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                HomeRepository.this._refreshMusterDrillCard.postValue(Boolean.FALSE);
            }
        });
        return this._refreshMusterDrillCard;
    }
}
