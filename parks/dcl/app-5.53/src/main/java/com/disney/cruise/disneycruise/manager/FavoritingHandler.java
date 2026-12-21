package com.disney.cruise.disneycruise.manager;

import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.ItineraryItem;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.notifications.RemindersManager;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FavoritingHandler extends DatabaseHandler<Boolean> {
    private final ItineraryItem itineraryItem;

    public FavoritingHandler(ScheduleElement scheduleElement) {
        ItineraryItem itineraryItem = new ItineraryItem(3);
        this.itineraryItem = itineraryItem;
        itineraryItem.setId(scheduleElement.getActivityId());
        itineraryItem.setScheduleId(scheduleElement.getScheduleTimeId());
        itineraryItem.setVenueId(scheduleElement.getVenueId());
        itineraryItem.setName(scheduleElement.getActivityName());
        itineraryItem.setLocationName(scheduleElement.getVenueName());
        itineraryItem.setCategories(scheduleElement.getCategories());
        itineraryItem.setDate(scheduleElement.getDate());
        itineraryItem.setStartTime(scheduleElement.getStartTimeStr());
        itineraryItem.setEndTime(scheduleElement.getEndTimeStr());
        itineraryItem.setDuration(scheduleElement.getDuration());
        itineraryItem.setDisplayDuration(scheduleElement.getDisplayDuration());
        itineraryItem.calculateEndDate();
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> $completion) throws Exception {
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        if (this.itineraryItem.isPastActivity()) {
            throw new Exception("activityLapsed");
        }
        if (frontDB.scheduleTimeDao().getScheduleTimeIdById(this.itineraryItem.getScheduleId()) != null && frontDB.itineraryDao().getByScheduleId(this.itineraryItem.getScheduleId()) == null) {
            frontDB.itineraryDao().insert(new ItineraryItem[]{this.itineraryItem});
            frontDB.scheduleTimeDao().updateAsFavorite(this.itineraryItem.getScheduleId(), true);
            RemindersManager.getInstance().addReminder(frontDB.itineraryDao().getByScheduleId(this.itineraryItem.getScheduleId()));
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
