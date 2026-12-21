package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.local.DashboardViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback;
import com.go.disney.disneycruise.onboard.content.data.mapper.DashboardMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseDashboardRepository;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import javax.inject.Inject;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class DashboardUseCasesImpl implements DashboardUseCases {
    private FutureCruiseDashboardRepository bookingRepository;
    private DashboardMapper dashboardMapper;

    @Inject
    public DashboardUseCasesImpl(FutureCruiseDashboardRepository bookingRepository, DashboardMapper dashboardMapper) {
        this.bookingRepository = bookingRepository;
        this.dashboardMapper = dashboardMapper;
    }

    @Override // com.go.disney.disneycruise.onboard.content.domain.DashboardUseCases
    public void getDashBoardData(final DashboardViewModelCallback callback) {
        this.bookingRepository.getDashboard(new FutureCruiseContentCallback() { // from class: com.go.disney.disneycruise.onboard.content.domain.DashboardUseCasesImpl.1
            @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback
            public void onSuccess(Template template) {
                try {
                    callback.onSuccess(DashboardUseCasesImpl.this.dashboardMapper.arrayToDashboard(new JSONArray(template.getSections().toString())));
                } catch (Exception unused) {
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
