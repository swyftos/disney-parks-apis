package com.disney.wdpro.facility.business;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface ScheduleApiClient {
    @Deprecated
    void retrieveSchedules(String str, String str2, String str3, String str4) throws IOException;

    void retrieveSchedules(String str, String str2, String str3, String str4, String str5, String str6, boolean z) throws IOException;

    void retrieveSchedules(String str, String str2, String str3, String str4, boolean z) throws IOException;

    @Deprecated
    void retrieveSchedules(String str, String str2, String str3, String str4, boolean z, String str5) throws IOException;

    void retrieveSchedules(String str, String str2, String str3, String str4, boolean z, String str5, boolean z2) throws IOException;
}
