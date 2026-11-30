package com.disney.wdpro.facility.repository;

import com.disney.wdpro.dash.Result;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface FacilityStatusRepository {
    @Cacheable
    Result<WaitTimeInfo> retrieveWaitTimesForDestination() throws IOException;

    Result<WaitTimeInfo> retrieveWaitTimesForFacilities(String... strArr);

    default Result<WaitTimeInfo> retrieveWaitTimesForFacilitiesByAlternateId(String... strArr) {
        return null;
    }
}
