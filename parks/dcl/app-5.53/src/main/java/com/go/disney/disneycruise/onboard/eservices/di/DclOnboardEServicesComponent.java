package com.go.disney.disneycruise.onboard.eservices.di;

import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.cache.RoomServiceSettings;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.eservices.ui.RoomServiceTakeoverFragment;
import dagger.Component;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardEServicesScope
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnboardEServicesModule.class})
public interface DclOnboardEServicesComponent {
    void inject(RoomServiceTakeoverFragment roomServiceTakeoverFragment);

    EservicesMetricsAnalytics provideEservicesMetricsAnalytics();

    RoomServiceRepository provideRoomServiceRepository();

    RoomServiceSettings provideRoomServicesCache();
}
