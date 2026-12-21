package com.go.disney.disneycruise.onboard.eservices.di;

import android.content.Context;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.cache.RoomServiceSettings;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceTakeoverRepository;
import com.go.disney.disneycruise.onboard.eservices.ui.viewmodel.RoomServiceTakeoverViewModelFactory;
import com.go.disney.disneycruise.onboard.eservices.ui.viewmodel.RoomServiceViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class DclOnboardEServicesModule {
    @DclOnBoardEServicesScope
    @Provides
    RoomServiceSettings provideRoomServicesCache(Context context) {
        return new RoomServiceSettings(context.getSharedPreferences(RoomServiceSettings.PREFS_NAME, 0));
    }

    @DclOnBoardEServicesScope
    @Provides
    RoomServiceTakeoverRepository provideRoomServiceTakeOverRepository(RemoteConfig remoteConfig, RoomServiceSettings roomServiceSettings) {
        return new RoomServiceTakeoverRepository(remoteConfig, roomServiceSettings);
    }

    @Provides
    EservicesMetricsAnalytics eservicesMetricsAnalytics(AppMetricsHelper appMetricsHelper) {
        return new EservicesMetricsAnalytics(appMetricsHelper);
    }

    @Provides
    RoomServiceTakeoverViewModelFactory provideRoomServiceTakeOverViewModelFactory(RoomServiceTakeoverRepository roomServiceTakeoverRepository, EservicesMetricsAnalytics eservicesMetricsAnalytics) {
        return new RoomServiceTakeoverViewModelFactory(roomServiceTakeoverRepository, eservicesMetricsAnalytics);
    }

    @DclOnBoardEServicesScope
    @Provides
    RoomServiceRepository provideRoomServiceRepository(RemoteConfig remoteConfig, GuestData guestData) {
        return new RoomServiceRepository(remoteConfig, guestData);
    }

    @Provides
    RoomServiceViewModelFactory provideRoomServiceViewModelFactory(RoomServiceRepository roomServiceRepository) {
        return new RoomServiceViewModelFactory(roomServiceRepository);
    }
}
