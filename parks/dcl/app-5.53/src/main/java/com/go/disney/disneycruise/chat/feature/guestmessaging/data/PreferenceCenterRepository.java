package com.go.disney.disneycruise.chat.feature.guestmessaging.data;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.local.PreferenceCenterLocalDataSource;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.model.PromoPreferenceOption;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterRemoteDataSource;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.disneycruise.vo.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PreferenceCenterRepository {
    private final GuestData guestData;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final ParkAppConfiguration parkAppConfiguration;
    private final PreferenceCenterLocalDataSource preferenceCenterLocalDataSource;
    private final PreferenceCenterRemoteDataSource preferenceCenterRemoteDataSource;
    private final RemoteConfig remoteConfig;

    public PreferenceCenterRepository(PreferenceCenterLocalDataSource preferenceCenterLocalDataSource, NetworkConnectionHelper networkConnectionHelper, PreferenceCenterRemoteDataSource preferenceCenterRemoteDataSource, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, GuestData guestData) {
        this.preferenceCenterLocalDataSource = preferenceCenterLocalDataSource;
        this.networkConnectionHelper = networkConnectionHelper;
        this.preferenceCenterRemoteDataSource = preferenceCenterRemoteDataSource;
        this.remoteConfig = remoteConfig;
        this.parkAppConfiguration = parkAppConfiguration;
        this.guestData = guestData;
    }

    public LiveData<Resource<List<PromoPreferenceOption>>> getPromoPreferenceOptions() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (this.networkConnectionHelper.isConnectedToShipNetwork()) {
            mutableLiveData.setValue(Resource.loading(null));
            this.preferenceCenterRemoteDataSource.getPromoPreferenceOptions(new MegalodonCallback<Map<String, PromoPreferenceOption>>() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository.1
                @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                public void onResponseSuccess(Map<String, PromoPreferenceOption> promoPreferenceOptionMap, boolean fromCache) {
                    ArrayList arrayList = new ArrayList(promoPreferenceOptionMap.values());
                    PreferenceCenterRepository.this.sortPreferenceOptionsBySortOrder(arrayList);
                    mutableLiveData.setValue(Resource.success(arrayList));
                }

                @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                public void onResponseError(int errorCode) {
                    mutableLiveData.setValue(Resource.error("Error code: " + errorCode, null));
                }

                @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                public void onFailure(Exception e) {
                    mutableLiveData.setValue(Resource.error(e.toString(), null));
                }
            });
            return mutableLiveData;
        }
        mutableLiveData.setValue(Resource.error("Error code: 0", null));
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sortPreferenceOptionsBySortOrder(List<PromoPreferenceOption> preferenceOptions) {
        Collections.sort(preferenceOptions, new Comparator<PromoPreferenceOption>() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository.2
            @Override // java.util.Comparator
            public int compare(PromoPreferenceOption preferenceOption, PromoPreferenceOption anotherPreferenceOption) {
                return Integer.compare(preferenceOption.getSortOrder(), anotherPreferenceOption.getSortOrder());
            }
        });
    }

    public LiveData<Resource<Void>> updatePromoPreferenceOption(PromoPreferenceOption preferenceOption) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (this.networkConnectionHelper.isConnectedToShipNetwork()) {
            mutableLiveData.setValue(Resource.loading(null));
            this.preferenceCenterRemoteDataSource.updatePromoPreferenceOption(preferenceOption, new MegalodonCallback<Void>() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository.3
                @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                public void onResponseSuccess(Void ignored, boolean fromCache) {
                    mutableLiveData.setValue(Resource.success(null));
                }

                @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                public void onResponseError(int errorCode) {
                    mutableLiveData.setValue(Resource.error("Error code: " + errorCode, null));
                }

                @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                public void onFailure(Exception e) {
                    mutableLiveData.setValue(Resource.error(e.toString(), null));
                }
            });
            return mutableLiveData;
        }
        mutableLiveData.setValue(Resource.error("Error code: 0", null));
        return mutableLiveData;
    }

    public boolean isPreferenceCenterTutorialAcknowledged() {
        return this.preferenceCenterLocalDataSource.isPreferenceCenterTutorialAcknowledged();
    }

    public void setPreferenceCenterTutorialAcknowledged() {
        this.preferenceCenterLocalDataSource.setPreferenceCenterTutorialAcknowledged();
    }

    public boolean isPreferenceCenterTutorialBeingPresented() {
        return this.preferenceCenterLocalDataSource.isPreferenceCenterTutorialBeingPresented();
    }

    public void setPreferenceCenterTutorialBeingPresented(boolean isBeingPresented) {
        this.preferenceCenterLocalDataSource.setPreferenceCenterTutorialBeingPresented(isBeingPresented);
    }

    public boolean showPreferencesCenter() {
        return !TextUtils.isEmpty(this.remoteConfig.getPromotionalPreferencesMinVersion()) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getPromotionalPreferencesMinVersion()) <= 0 && this.remoteConfig.isPromotionalPreferencesEnabled() && this.guestData.isAdult();
    }
}
