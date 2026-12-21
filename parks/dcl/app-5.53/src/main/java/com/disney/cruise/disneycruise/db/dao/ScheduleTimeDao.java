package com.disney.cruise.disneycruise.db.dao;

import androidx.lifecycle.LiveData;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface ScheduleTimeDao extends BaseDao<ScheduleTime> {
    ScheduleTime getById(String id);

    String getScheduleTimeIdById(String id);

    List<VenueOperatingHours> getVenueOperatingHoursByVenueIdAndDate(String venueId, String date);

    LiveData<List<VenueOperatingHours>> getVenueOperatingHoursByVenueIdAndDateLiveData(String venueId, String date);

    ScheduleTime showMenuByVenueIdDate(String venueId, String date);

    void updateAsFavorite(String id, boolean favorite);

    void updateAsFavorite(List<String> ids);

    void updateFavoriteSynced(String id, boolean synced);
}
