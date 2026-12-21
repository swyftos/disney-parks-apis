package com.disney.cruise.disneycruise.model;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Schedule implements Serializable {
    private String date;
    private ScheduleTime[] times;
    private String venue;

    public ScheduleTime[] getTimes() {
        return this.times;
    }

    public String getVenue() {
        return this.venue;
    }

    public String getDate() {
        return this.date;
    }

    public String toString() {
        return "Schedule [times = " + Arrays.toString(this.times) + ", venue = " + this.venue + ", date = " + this.date + "]";
    }
}
