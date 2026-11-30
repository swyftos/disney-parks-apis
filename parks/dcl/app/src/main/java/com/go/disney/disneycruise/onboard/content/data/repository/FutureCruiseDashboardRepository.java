package com.go.disney.disneycruise.onboard.content.data.repository;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardContentScope
public class FutureCruiseDashboardRepository {
    private FutureCruiseLocalDataSource futureCruiseLocalDataSource;

    @Inject
    public FutureCruiseDashboardRepository(FutureCruiseLocalDataSource futureCruiseLocalDataSource) {
        this.futureCruiseLocalDataSource = futureCruiseLocalDataSource;
    }

    public void getDashboard(final FutureCruiseContentCallback callback) {
        this.futureCruiseLocalDataSource.getDashboard(callback);
    }
}
