package com.disney.cruise.disneycruise.manager;

import android.text.TextUtils;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.ItineraryItem;
import com.disney.cruise.disneycruise.model.MyPlans;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MyPlansDatabaseHandler extends DatabaseHandler<Boolean> {
    private DCLDatabase dbRoom;
    private final MyPlans myPlans;

    public MyPlansDatabaseHandler(MyPlans myPlans) {
        this.myPlans = myPlans;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> $completion) throws Exception {
        boolean z;
        this.dbRoom = DCLDatabaseManager.getInstance().getBackDB();
        MyPlans myPlans = this.myPlans;
        if (myPlans != null) {
            z = true;
            insertItineraryItems(myPlans.getActivities(), 1);
            insertItineraryItems(this.myPlans.getDiningRotations(), 2);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private void insertItineraryItems(List<ItineraryItem> itineraryItemsToInsert, int type) {
        if (CollectionsUtils.isNullOrEmpty(itineraryItemsToInsert)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ItineraryItem itineraryItem : itineraryItemsToInsert) {
            itineraryItem.setType(type);
            itineraryItem.calculateEndDate();
            ScheduleTime byId = !TextUtils.isEmpty(itineraryItem.getScheduleId()) ? this.dbRoom.scheduleTimeDao().getById(itineraryItem.getScheduleId()) : null;
            if (byId != null) {
                String id = byId.getId();
                itineraryItem.setScheduleId(id);
                if (3 == type) {
                    arrayList2.add(id);
                }
                if (TextUtils.isEmpty(itineraryItem.getVenueId()) && !TextUtils.isEmpty(byId.getVenueId())) {
                    itineraryItem.setVenueId(byId.getVenueId());
                }
                arrayList.add(itineraryItem);
            } else if (3 != type) {
                arrayList.add(itineraryItem);
            }
        }
        this.dbRoom.itineraryDao().insertAll(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        this.dbRoom.scheduleTimeDao().updateAsFavorite(arrayList2);
    }
}
