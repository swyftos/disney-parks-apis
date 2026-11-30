package com.disney.wdpro.facility.repository;

import com.disney.wdpro.dash.Result;
import com.disney.wdpro.facility.model.BusStopInformation;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface NextBusRepository {

    public interface InitializationFinishedCallback {
        void onFinished();
    }

    void close();

    Result<BusStopInformation> getAllBusStopInformation();

    void initialize(String str, InitializationFinishedCallback initializationFinishedCallback);
}
