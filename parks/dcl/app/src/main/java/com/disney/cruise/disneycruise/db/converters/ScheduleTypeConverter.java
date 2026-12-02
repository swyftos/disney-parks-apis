package com.disney.cruise.disneycruise.db.converters;

import com.disney.cruise.disneycruise.model.Schedule;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Instrumented
public class ScheduleTypeConverter {
    public static String scheduleListToString(List<Schedule> schedules) {
        return GsonInstrumentation.toJson(new Gson(), schedules);
    }

    public static List<Schedule> stringToScheduleList(String object) {
        return (List) GsonInstrumentation.fromJson(new Gson(), object, new TypeToken<List<Schedule>>() { // from class: com.disney.cruise.disneycruise.db.converters.ScheduleTypeConverter.1
        }.getType());
    }
}
