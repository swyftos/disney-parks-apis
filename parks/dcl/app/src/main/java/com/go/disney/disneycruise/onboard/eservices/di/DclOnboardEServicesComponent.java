package com.go.disney.disneycruise.onboard.eservices.di;

import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.cache.RoomServiceSettings;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.eservices.ui.RoomServiceTakeoverFragment;
import dagger.Component;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardEServicesScope
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnboardEServicesModule.class})
public interface DclOnboardEServicesComponent {
    void inject(RoomServiceTakeoverFragment roomServiceTakeoverFragment);

    EservicesMetricsAnalytics provideEservicesMetricsAnalytics();

    RoomServiceRepository provideRoomServiceRepository();

    RoomServiceSettings provideRoomServicesCache();
}
