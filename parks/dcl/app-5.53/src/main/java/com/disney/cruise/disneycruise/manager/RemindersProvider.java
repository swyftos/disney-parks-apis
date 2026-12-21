package com.disney.cruise.disneycruise.manager;

import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.Plan;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class RemindersProvider extends DatabaseHandler<List<Plan>> {
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super List<Plan>> $completion) throws Exception {
        return DCLDatabaseManager.getInstance().getFrontDB().itineraryDao().getMyReminders(DateUtils.formatLocalDateTime(OnBoardDateUtils.getCurrentDate()));
    }
}
