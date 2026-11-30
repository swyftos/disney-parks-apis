package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface WaitTimesApiClient {
    Map<String, WaitTimeInfo> retrieveWaitTimesForDestination(String str) throws IOException;
}
