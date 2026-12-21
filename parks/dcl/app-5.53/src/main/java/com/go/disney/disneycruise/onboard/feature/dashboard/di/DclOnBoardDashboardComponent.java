package com.go.disney.disneycruise.onboard.feature.dashboard.di;

import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.DashboardRepository;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.MusterDrillContentDataManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.Component;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDashboardScope
@Component(dependencies = {DclOnBoardCommonsComponent.class})
public interface DclOnBoardDashboardComponent {
    DashboardRepository provideDashboardRepository();

    MusterDrillContentDataManager provideMusterDrillContentDataManager();

    RemoteConfig provideRemoteConfig();
}
