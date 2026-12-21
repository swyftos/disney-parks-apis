package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback;
import com.go.disney.disneycruise.onboard.content.data.local.HowDoesItWorkViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.mapper.HowDoesItWorkMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.HowDoesItWorkRepository;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import javax.inject.Inject;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class HowDoesItWorkUseCasesImpl implements HowDoesItWorkUseCases {
    private final ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper;
    private final HowDoesItWorkMapper howDoesItWorkMapper;
    private final HowDoesItWorkRepository howDoesItWorkRepository;

    @Inject
    public HowDoesItWorkUseCasesImpl(HowDoesItWorkRepository howDoesItWorkRepository, HowDoesItWorkMapper howDoesItWorkMapper, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        this.howDoesItWorkRepository = howDoesItWorkRepository;
        this.howDoesItWorkMapper = howDoesItWorkMapper;
        this.contentMetricsAnalyticsHelper = contentMetricsAnalyticsHelper;
    }

    @Override // com.go.disney.disneycruise.onboard.content.domain.HowDoesItWorkUseCases
    public void getHowDoesItWorkData(final HowDoesItWorkViewModelCallback callback) {
        this.howDoesItWorkRepository.getHowDoesItWorkData(new FutureCruiseContentCallback() { // from class: com.go.disney.disneycruise.onboard.content.domain.HowDoesItWorkUseCasesImpl.1
            @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback
            public void onSuccess(Template template) {
                try {
                    callback.onSuccess(HowDoesItWorkUseCasesImpl.this.howDoesItWorkMapper.arrayToHowDoesItWorkSectionList(new JSONArray(template.getSections().toString())));
                } catch (Exception e) {
                    HowDoesItWorkUseCasesImpl.this.contentMetricsAnalyticsHelper.recordHandledException(e);
                    callback.onError();
                }
            }

            @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback
            public void onError() {
                callback.onError();
            }
        });
    }
}
