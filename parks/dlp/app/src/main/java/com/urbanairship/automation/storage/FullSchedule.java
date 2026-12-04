package com.urbanairship.automation.storage;

import androidx.annotation.RestrictTo;
import androidx.room.Embedded;
import androidx.room.Ignore;
import androidx.room.Relation;
import ch.qos.logback.core.CoreConstants;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class FullSchedule {

    @Embedded
    public ScheduleEntity schedule;

    @Relation(entityColumn = "parentScheduleId", parentColumn = "scheduleId")
    public List<TriggerEntity> triggers;

    public FullSchedule(ScheduleEntity scheduleEntity, List<TriggerEntity> list) {
        this.schedule = scheduleEntity;
        this.triggers = list;
    }

    @Ignore
    public String toString() {
        return "FullSchedule{schedule=" + this.schedule + ", triggers=" + this.triggers + CoreConstants.CURLY_RIGHT;
    }
}
