package com.disney.cruise.disneycruise.manager;

import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.ItineraryItem;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FavoritingSyncedHandler extends DatabaseHandler<Boolean> {
    private final ItineraryItem itineraryItem;
    private boolean synced;

    public FavoritingSyncedHandler(ScheduleElement scheduleElement, boolean synced) {
        ItineraryItem itineraryItem = new ItineraryItem(3);
        this.itineraryItem = itineraryItem;
        itineraryItem.setScheduleId(scheduleElement.getScheduleTimeId());
        this.synced = synced;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> $completion) throws Exception {
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        if (frontDB.scheduleTimeDao().getScheduleTimeIdById(this.itineraryItem.getScheduleId()) != null) {
            frontDB.scheduleTimeDao().updateFavoriteSynced(this.itineraryItem.getScheduleId(), this.synced);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
