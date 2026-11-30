package com.disney.wdpro.ticket_sales_base_lib.business.checkout.models;

import com.google.common.base.h;
import com.google.common.base.p;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum BookingStatus {
    UNSUBMITTED,
    PENDED,
    BOOKED,
    FAILED,
    IN_PROGRESS,
    PARTIALLY_BOOKED,
    PENDING_PAYMENT,
    UNKNOWN;

    public static class BookingStatusDeserializer implements JsonDeserializer<BookingStatus> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public BookingStatus m93deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            p pVarB = h.b(BookingStatus.class, jsonElement.getAsString());
            return pVarB.d() ? (BookingStatus) pVarB.c() : BookingStatus.UNKNOWN;
        }
    }
}
