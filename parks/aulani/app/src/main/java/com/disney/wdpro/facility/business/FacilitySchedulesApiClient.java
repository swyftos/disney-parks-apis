package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface FacilitySchedulesApiClient {
    @Cacheable
    List<Schedule> retrieveSchedules(int i, String str) throws IOException;
}
