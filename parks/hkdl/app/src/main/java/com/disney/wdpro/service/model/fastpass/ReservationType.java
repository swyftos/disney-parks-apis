package com.disney.wdpro.service.model.fastpass;

import com.google.common.base.v;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public enum ReservationType {
    MAGIC_KINGDOM_PARK("MAGIC_KINGDOM_PARK"),
    EPCOT_PARK("EPCOT_PARK"),
    HOLLYWOOD_STUDIOS_PARK("HOLLYWOOD_STUDIOS_PARK"),
    ANIMAL_KINGDOM_PARK("ANIMAL_KINGDOM_PARK"),
    OTHER("OTHER");

    private final String reservationType;

    public static class ReservationTypeDeserializer implements JsonDeserializer<ReservationType> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public ReservationType m96deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            String asString = jsonElement.getAsString();
            ReservationType reservationType = ReservationType.MAGIC_KINGDOM_PARK;
            if (reservationType.getName().equalsIgnoreCase(asString)) {
                return reservationType;
            }
            ReservationType reservationType2 = ReservationType.EPCOT_PARK;
            if (reservationType2.getName().equalsIgnoreCase(asString)) {
                return reservationType2;
            }
            ReservationType reservationType3 = ReservationType.HOLLYWOOD_STUDIOS_PARK;
            if (reservationType3.getName().equalsIgnoreCase(asString)) {
                return reservationType3;
            }
            ReservationType reservationType4 = ReservationType.ANIMAL_KINGDOM_PARK;
            return reservationType4.getName().equalsIgnoreCase(asString) ? reservationType4 : ReservationType.OTHER;
        }
    }

    ReservationType(String str) {
        this.reservationType = str;
    }

    public static ReservationType findReservationType(String str) {
        ReservationType reservationType = OTHER;
        if (!v.b(str)) {
            for (ReservationType reservationType2 : values()) {
                if (reservationType2.getName().equalsIgnoreCase(str)) {
                    return reservationType2;
                }
            }
        }
        return reservationType;
    }

    public String getName() {
        return this.reservationType;
    }
}
