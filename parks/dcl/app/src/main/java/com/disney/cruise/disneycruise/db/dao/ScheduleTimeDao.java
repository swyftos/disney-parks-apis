package com.disney.cruise.disneycruise.db.dao;

import androidx.lifecycle.LiveData;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
