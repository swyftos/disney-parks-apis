package com.disney.cruise.disneycruise.db.dao;

import androidx.lifecycle.LiveData;
import com.disney.cruise.disneycruise.model.ItineraryItem;
import com.disney.cruise.disneycruise.model.Plan;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
