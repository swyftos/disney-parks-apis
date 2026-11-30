package com.go.disney.disneycruise.onboard.content.data.local;

import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDashboardBookingStateItem;

/* JADX INFO: loaded from: classes5.dex */
public interface DashboardViewModelCallback {
    void onError();

    void onSuccess(VacationPlanningDashboardBookingStateItem state);
}
