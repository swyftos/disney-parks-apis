package com.disney.cruise.disneycruise.db.dao;

import androidx.lifecycle.LiveData;
import com.disney.cruise.disneycruise.model.ItineraryItem;
import com.disney.cruise.disneycruise.model.Plan;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface ItineraryItemDao extends BaseDao<ItineraryItem> {
    void deleteByScheduleId(String scheduleTimeId);

    LiveData<List<Plan>> getAllByType(int type);

    List<Plan> getAllMyPlans(String startDateTime);

    Plan getByScheduleId(String scheduleTimeId);

    LiveData<Plan> getByVenueIdLiveData(String venueId, String eventName, String currentShipDate);

    Plan getDiningRotation(String startDateTime);

    LiveData<Plan> getDiningRotationLiveData(String startDateTime);

    List<Plan> getMyReminders(String startDateTime);

    Plan getNextActivity(String startDateTime);

    LiveData<Plan> getNextActivityLiveData(String startDateTime);
}
