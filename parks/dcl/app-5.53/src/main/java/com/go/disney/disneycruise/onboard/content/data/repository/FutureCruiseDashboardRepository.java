package com.go.disney.disneycruise.onboard.content.data.repository;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
