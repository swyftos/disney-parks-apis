package com.disney.cruise.disneycruise.manager;

import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.Plan;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class NextActivityDataProvider extends DatabaseHandler<List<Plan>> {
    private final boolean onBoardBookableToggleEnabled;

    public NextActivityDataProvider(boolean onBoardBookableToggleEnabled) {
        this.onBoardBookableToggleEnabled = onBoardBookableToggleEnabled;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super List<Plan>> $completion) throws Exception {
        ArrayList arrayList = new ArrayList();
        Plan nextActivity = DCLDatabaseManager.getInstance().getFrontDB().itineraryDao().getNextActivity(DateUtils.formatLocalDateTime(OnBoardDateUtils.addTimeToCurrentDate(-TimeUnit.MINUTES.toMillis(5L))));
        Plan diningRotation = DCLDatabaseManager.getInstance().getFrontDB().itineraryDao().getDiningRotation(DateUtils.formatLocalDateTime(OnBoardDateUtils.getCurrentDate()));
        if (nextActivity != null && nextActivity.getVoyageDay() != null) {
            nextActivity.setOnBoardBookableToggleEnabled(Boolean.valueOf(this.onBoardBookableToggleEnabled));
            arrayList.add(nextActivity);
        }
        if (diningRotation != null && diningRotation.getVoyageDay() != null) {
            arrayList.add(diningRotation);
        }
        return arrayList;
    }
}
