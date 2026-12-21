package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.feature.guestmessaging.analytics.PreferenceCenterAnalytics;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.local.PreferenceCenterLocalDataSource;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterApiClient;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterRemoteDataSource;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.PreferenceCenterAdapter;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class DclOnBoardGuestMessagingModule {
    @Provides
    PreferenceCenterAdapter providePreferenceCenterAdapter() {
        return new PreferenceCenterAdapter();
    }

    @Provides
    PreferenceCenterApiClient providePreferenceCenterApiClient(RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, GuestData guestData, RetrofitHelper retrofitHelper) {
        return new PreferenceCenterApiClient(remoteConfig, configBaseProxy, guestData, retrofitHelper);
    }

    @Provides
    PreferenceCenterRemoteDataSource providePreferenceCenterRemoteDataSource(PreferenceCenterApiClient preferenceCenterApiClient) {
        return new PreferenceCenterRemoteDataSource(preferenceCenterApiClient);
    }

    @Provides
    PreferenceCenterLocalDataSource providePreferenceCenterLocalDataSource(Context context) {
        return new PreferenceCenterLocalDataSource(context.getSharedPreferences("preferenceCenterSettings", 0));
    }

    @Provides
    PreferenceCenterRepository providePreferenceCenterRepository(PreferenceCenterLocalDataSource preferenceCenterLocalDataSource, NetworkConnectionHelper networkConnectionHelper, PreferenceCenterRemoteDataSource preferenceCenterRemoteDataSource, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, GuestData guestData) {
        return new PreferenceCenterRepository(preferenceCenterLocalDataSource, networkConnectionHelper, preferenceCenterRemoteDataSource, remoteConfig, parkAppConfiguration, guestData);
    }

    @Provides
    PreferenceCenterViewModelFactory providePreferenceCenterViewModelFactory(PreferenceCenterRepository preferenceCenterRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        return new PreferenceCenterViewModelFactory(preferenceCenterRepository, refreshSchedulerLiveData, shipConnectivityLiveData);
    }

    @Provides
    PreferenceCenterAnalytics providePreferenceCenterAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new PreferenceCenterAnalytics(dclOnBoardAnalyticsHelper);
    }
}
