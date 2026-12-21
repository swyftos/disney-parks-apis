package com.disney.cruise.disneycruise.db.converters;

import com.disney.cruise.disneycruise.model.Guest;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
