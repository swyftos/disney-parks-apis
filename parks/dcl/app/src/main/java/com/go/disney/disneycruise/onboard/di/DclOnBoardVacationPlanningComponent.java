package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.Component;

/* JADX INFO: loaded from: classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnBoardVacationPlanningModule.class})
@DclOnBoardVacationPlanningScope
public interface DclOnBoardVacationPlanningComponent {
    DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper();
}
