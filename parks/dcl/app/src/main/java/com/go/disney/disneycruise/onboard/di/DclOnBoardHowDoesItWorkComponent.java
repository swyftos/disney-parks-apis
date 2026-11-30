package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.Component;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardHowDoesItWorkScope
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnBoardHowDoesItWorkModule.class})
public interface DclOnBoardHowDoesItWorkComponent {
    DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper();
}
