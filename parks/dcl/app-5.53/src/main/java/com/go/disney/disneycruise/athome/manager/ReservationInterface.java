package com.go.disney.disneycruise.athome.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface ReservationInterface {

    public static class ReservationEvent extends ResponseEvent<JSONObject> {
        public int statusCode;
    }

    @UIEvent
    ReservationEvent addReservation(String swid, String dateOfBirth, String confirmationId, String lastName);
}
