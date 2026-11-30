package com.go.disney.disneycruise.onboard.legacyfolio.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.go.disney.disneycruise.cache.CacheControl;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;
import com.go.disney.disneycruise.onboard.legacyfolio.data.remote.FolioApiClient;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioRepository {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final CacheControl cacheControl;
    private final FolioApiClient folioApiClient;
    private final RemoteConfig remoteConfig;

    public FolioRepository(RemoteConfig remoteConfig, CacheControl cacheControl, FolioApiClient folioApiClient, AssemblyServiceApiClient assemblyServiceApiClient) {
        this.remoteConfig = remoteConfig;
        this.cacheControl = cacheControl;
        this.folioApiClient = folioApiClient;
        this.assemblyServiceApiClient = assemblyServiceApiClient;
    }

    public LiveData<Resource<Folio>> getFolio() {
        this.cacheControl.setCacheDuration(this.remoteConfig.getFolioRefreshIntervalTime());
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (this.cacheControl.isCacheValid()) {
            final LiveData<Folio> liveDataFetchFolioFromCache = fetchFolioFromCache();
            mediatorLiveData.addSource(liveDataFetchFolioFromCache, new Observer<Folio>() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository.1
                @Override // androidx.lifecycle.Observer
                public void onChanged(Folio folio) {
                    mediatorLiveData.removeSource(liveDataFetchFolioFromCache);
                    mediatorLiveData.setValue(Resource.success(folio));
                }
            });
            return mediatorLiveData;
        }
        final LiveData<Resource<Folio>> liveDataFetchFolioFromRemote = fetchFolioFromRemote();
        mediatorLiveData.setValue(Resource.loading(null));
        mediatorLiveData.addSource(liveDataFetchFolioFromRemote, new Observer<Resource<Folio>>() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository.2
            @Override // androidx.lifecycle.Observer
            public void onChanged(Resource<Folio> folioResource) {
                mediatorLiveData.removeSource(liveDataFetchFolioFromRemote);
                mediatorLiveData.setValue(folioResource);
                if (folioResource.status == Status.ERROR) {
                    mediatorLiveData.addSource(FolioRepository.this.fetchFolioFromCache(), new Observer<Folio>() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository.2.1
                        @Override // androidx.lifecycle.Observer
                        public void onChanged(Folio folio) {
                            mediatorLiveData.setValue(Resource.success(folio));
                        }
                    });
                }
            }
        });
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LiveData<Folio> fetchFolioFromCache() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.folioApiClient.getFolio(true, new MegalodonCallback<Folio>() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository.3
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(Folio folio, boolean fromCache) {
                mutableLiveData.setValue(folio);
            }
        });
        return mutableLiveData;
    }

    private LiveData<Resource<Folio>> fetchFolioFromRemote() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.folioApiClient.getFolio(false, new MegalodonCallback<Folio>() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository.4
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(Folio folio, boolean fromCache) {
                if (!fromCache) {
                    FolioRepository.this.cacheControl.validateCache();
                }
                mutableLiveData.setValue(Resource.success(folio));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                FolioRepository.this.cacheControl.invalidateCache();
                mutableLiveData.setValue(Resource.error("Error code: " + errorCode, null));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                FolioRepository.this.cacheControl.invalidateCache();
                mutableLiveData.setValue(Resource.error(e.toString(), null));
            }
        });
        return mutableLiveData;
    }

    public LiveData<Resource<ResponseBody>> getGuestFolioDownload() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.assemblyServiceApiClient.getGuestFolioDownload(new Callback<ResponseBody>() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository.5
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.code() == 200) {
                    if (response.body() != null) {
                        mutableLiveData.setValue(Resource.success(response.body()));
                        return;
                    }
                    mutableLiveData.setValue(Resource.error("Error code: " + response.code(), null));
                    return;
                }
                mutableLiveData.setValue(Resource.error("Error code: " + response.code(), null));
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mutableLiveData.setValue(Resource.error("Error message: " + t.getMessage(), null));
            }
        });
        return mutableLiveData;
    }

    public boolean isCacheValid() {
        return this.cacheControl.isCacheValid();
    }

    public long getCacheTime() {
        return this.cacheControl.getCacheTime();
    }

    public long getCacheDuration() {
        return this.cacheControl.getCacheDuration();
    }
}
