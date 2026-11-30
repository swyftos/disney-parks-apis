package com.go.disney.disneycruise.athome.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public interface ReservationInterface {

    public static class ReservationEvent extends ResponseEvent<JSONObject> {
        public int statusCode;
    }

    @UIEvent
    ReservationEvent addReservation(String swid, String dateOfBirth, String confirmationId, String lastName);
}
