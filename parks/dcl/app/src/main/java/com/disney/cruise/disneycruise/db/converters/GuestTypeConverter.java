package com.disney.cruise.disneycruise.db.converters;

import com.disney.cruise.disneycruise.model.Guest;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Instrumented
public class GuestTypeConverter {
    public static String guestListToString(List<Guest> guests) {
        return GsonInstrumentation.toJson(new Gson(), guests);
    }

    public static List<Guest> stringToGuestList(String object) {
        return (List) GsonInstrumentation.fromJson(new Gson(), object, new TypeToken<List<Guest>>() { // from class: com.disney.cruise.disneycruise.db.converters.GuestTypeConverter.1
        }.getType());
    }
}
