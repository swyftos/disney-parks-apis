package com.go.disney.disneycruise.onboard.content.data.repository;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardContentScope
public class HowDoesItWorkRepository {
    private FutureCruiseLocalDataSource futureCruiseLocalDataSource;

    @Inject
    public HowDoesItWorkRepository(FutureCruiseLocalDataSource futureCruiseLocalDataSource) {
        this.futureCruiseLocalDataSource = futureCruiseLocalDataSource;
    }

    public void getHowDoesItWorkData(final FutureCruiseContentCallback callback) {
        this.futureCruiseLocalDataSource.getHowDoesItWork(callback);
    }
}
