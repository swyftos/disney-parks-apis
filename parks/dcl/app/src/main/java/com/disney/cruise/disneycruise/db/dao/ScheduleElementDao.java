package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.ScheduleElement;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface ScheduleElementDao {
    List<ScheduleElement> getByActivityIdAndDate(String activityId, String date);

    List<ScheduleElement> getByVenueIdAndDate(String venueId, String date);

    int getCountByActivityIdAndDate(String activityId, String date);

    int getCountByVenueIdAndDate(String venueId, String date);
}
