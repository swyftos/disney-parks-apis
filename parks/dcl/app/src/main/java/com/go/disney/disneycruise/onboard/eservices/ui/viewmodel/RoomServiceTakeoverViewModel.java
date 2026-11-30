package com.go.disney.disneycruise.onboard.eservices.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceTakeoverRepository;
import com.go.disney.disneycruise.onboard.eservices.ui.vo.RoomServiceTakeover;

/* JADX INFO: loaded from: classes5.dex */
public class RoomServiceTakeoverViewModel extends ViewModel {
    private final EservicesMetricsAnalytics analytics;
    private final RoomServiceTakeoverRepository repository;

    public RoomServiceTakeoverViewModel(RoomServiceTakeoverRepository roomServiceTakeoverRepository, EservicesMetricsAnalytics eservicesMetricsAnalytics) {
        this.repository = roomServiceTakeoverRepository;
        this.analytics = eservicesMetricsAnalytics;
    }

    public RoomServiceTakeover getRoomServiceTakeover() {
        return this.repository.getRoomServiceTakeover();
    }

    public void setInfoAcknowledged() {
        this.repository.setInfoAcknowledged();
    }

    public void trackCustomEnvent(String str) {
        this.analytics.trackCustomEnvent(str);
    }
}
