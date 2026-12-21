package com.go.disney.disneycruise.onboard.content.data.repository;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseRefreshContentCallback;
import com.go.disney.disneycruise.onboard.content.data.mapper.DashboardMapper;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import com.go.disney.disneycruise.onboard.content.data.remote.ContentApiClient;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class FutureCruiseRepository {
    private ContentApiClient contentApiClient;
    private DashboardMapper dashboardMapper;
    private FutureCruiseLocalDataSource futureCruiseLocalDataSource;

    @Inject
    public FutureCruiseRepository(FutureCruiseLocalDataSource futureCruiseLocalDataSource, ContentApiClient contentApiClient, DashboardMapper dashboardMapper) {
        this.futureCruiseLocalDataSource = futureCruiseLocalDataSource;
        this.contentApiClient = contentApiClient;
        this.dashboardMapper = dashboardMapper;
    }

    public void getLanding(final FutureCruiseContentCallback callback) {
        this.futureCruiseLocalDataSource.getLanding(callback);
    }

    public void getFutureCruiseContent(final FutureCruiseRefreshContentCallback callback) {
        this.contentApiClient.getFutureCruiseContent(new MegalodonCallback<FutureCruiseContent>() { // from class: com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseRepository.1
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(FutureCruiseContent futureCruiseContent, boolean fromCache) {
                if (futureCruiseContent.getDashboard() != null) {
                    futureCruiseContent.setDashboardTemplate(FutureCruiseRepository.this.dashboardMapper.stringToDashboard(futureCruiseContent.getDashboard().toString()));
                }
                FutureCruiseRepository.this.futureCruiseLocalDataSource.saveFutureCruiseContent(futureCruiseContent, callback);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                callback.onError();
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                callback.onError();
            }
        });
    }
}
