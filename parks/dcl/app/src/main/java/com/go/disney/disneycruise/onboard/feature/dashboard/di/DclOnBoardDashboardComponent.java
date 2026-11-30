package com.go.disney.disneycruise.onboard.feature.dashboard.di;

import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.DashboardRepository;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.MusterDrillContentDataManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.Component;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardDashboardScope
@Component(dependencies = {DclOnBoardCommonsComponent.class})
public interface DclOnBoardDashboardComponent {
    DashboardRepository provideDashboardRepository();

    MusterDrillContentDataManager provideMusterDrillContentDataManager();

    RemoteConfig provideRemoteConfig();
}
