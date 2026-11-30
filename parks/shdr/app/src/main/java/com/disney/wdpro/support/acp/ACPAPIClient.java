package com.disney.wdpro.support.acp;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface ACPAPIClient {

    public static class AcpDataEvent extends ResponseEvent<Void> {
    }

    @UIEvent
    void retrieveACP();

    void retrieveACPForWaitTime();

    @UIEvent
    AcpDataEvent retrieveACPWithResponse();

    void retrieveGlimmerACP();

    void retrieveZootopiaACP();
}
