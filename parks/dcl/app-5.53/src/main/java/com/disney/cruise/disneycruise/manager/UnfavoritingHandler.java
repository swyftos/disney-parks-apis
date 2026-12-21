package com.disney.cruise.disneycruise.manager;

import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.notifications.RemindersManager;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UnfavoritingHandler extends DatabaseHandler<Boolean> {
    private final String scheduleTimeId;

    public UnfavoritingHandler(String scheduleTimeId) {
        this.scheduleTimeId = scheduleTimeId;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> $completion) throws Exception {
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        RemindersManager.getInstance().removeReminder(frontDB.itineraryDao().getByScheduleId(this.scheduleTimeId));
        frontDB.scheduleTimeDao().updateAsFavorite(this.scheduleTimeId, false);
        frontDB.itineraryDao().deleteByScheduleId(this.scheduleTimeId);
        return Boolean.TRUE;
    }
}
