package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.ScheduleElement;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface ScheduleElementDao {
    List<ScheduleElement> getByActivityIdAndDate(String activityId, String date);

    List<ScheduleElement> getByVenueIdAndDate(String venueId, String date);

    int getCountByActivityIdAndDate(String activityId, String date);

    int getCountByVenueIdAndDate(String venueId, String date);
}
