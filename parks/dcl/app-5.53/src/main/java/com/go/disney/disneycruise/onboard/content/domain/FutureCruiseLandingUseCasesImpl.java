package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseRefreshContentCallback;
import com.go.disney.disneycruise.onboard.content.data.local.SelectedVoyageDayDataSource;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseLandingMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseRepository;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import javax.inject.Inject;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class FutureCruiseLandingUseCasesImpl implements FutureCruiseLandingUseCases {
    private ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper;
    private FutureCruiseLandingMapper futureCruiseLandingMapper;
    private FutureCruiseRepository futureCruiseRepository;
    private SelectedVoyageDayDataSource selectedVoyageDayDataSource;

    @Inject
    public FutureCruiseLandingUseCasesImpl(FutureCruiseRepository futureCruiseRepository, SelectedVoyageDayDataSource selectedVoyageDayDataSource, FutureCruiseLandingMapper futureCruiseLandingMapper, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        this.futureCruiseRepository = futureCruiseRepository;
        this.selectedVoyageDayDataSource = selectedVoyageDayDataSource;
        this.futureCruiseLandingMapper = futureCruiseLandingMapper;
        this.contentMetricsAnalyticsHelper = contentMetricsAnalyticsHelper;
    }

    @Override // com.go.disney.disneycruise.onboard.content.domain.FutureCruiseLandingUseCases
    public void getFutureCruiseData(final FutureCruiseContentViewModelCallback callback) {
        this.futureCruiseRepository.getLanding(new FutureCruiseContentCallback() { // from class: com.go.disney.disneycruise.onboard.content.domain.FutureCruiseLandingUseCasesImpl.1
            @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback
            public void onSuccess(Template template) {
                try {
                    callback.onSuccess(FutureCruiseLandingUseCasesImpl.this.futureCruiseLandingMapper.arrayToLandingSectionList(new JSONArray(template.getSections().toString()), FutureCruiseLandingUseCasesImpl.this.selectedVoyageDayDataSource.getVoyageDayDate()));
                } catch (Exception e) {
                    FutureCruiseLandingUseCasesImpl.this.contentMetricsAnalyticsHelper.recordHandledException(e);
                    callback.onError();
                }
            }

            @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback
            public void onError() {
                callback.onError();
            }
        });
    }

    @Override // com.go.disney.disneycruise.onboard.content.domain.FutureCruiseLandingUseCases
    public void refreshFutureCruiseContentData(FutureCruiseRefreshContentCallback callback) {
        this.futureCruiseRepository.getFutureCruiseContent(callback);
    }
}
