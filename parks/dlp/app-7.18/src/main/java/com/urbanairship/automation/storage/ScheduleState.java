package com.urbanairship.automation.storage;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface ScheduleState {
    public static final int EXECUTING = 2;
    public static final int FINISHED = 4;
    public static final int IDLE = 0;
    public static final int PAUSED = 3;
    public static final int PREPARING_SCHEDULE = 6;
    public static final int TIME_DELAYED = 5;
    public static final int WAITING_SCHEDULE_CONDITIONS = 1;
}
