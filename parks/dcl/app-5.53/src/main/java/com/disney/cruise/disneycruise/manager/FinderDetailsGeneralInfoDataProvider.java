package com.disney.cruise.disneycruise.manager;

import android.text.TextUtils;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.FinderDetailsInfo;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderDetailsGeneralInfoDataProvider extends DatabaseHandler<FinderDetailsInfo> {
    private String activityId;
    private String venueId;

    public FinderDetailsGeneralInfoDataProvider(String activityId, String venueId) {
        this.activityId = activityId;
        this.venueId = venueId;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super FinderDetailsInfo> $completion) throws Exception {
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        String currentLocalDate = OnBoardDateUtils.formatCurrentLocalDate();
        if (!TextUtils.isEmpty(this.activityId)) {
            FinderDetailsInfo byActivityId = frontDB.finderDetailsInfoDao().getByActivityId(this.activityId);
            byActivityId.setSchedulesCount(frontDB.ScheduleElementDao().getCountByActivityIdAndDate(this.activityId, currentLocalDate));
            return byActivityId;
        }
        FinderDetailsInfo byVenueId = frontDB.finderDetailsInfoDao().getByVenueId(this.venueId);
        byVenueId.setSchedulesCount(frontDB.ScheduleElementDao().getCountByVenueIdAndDate(this.venueId, currentLocalDate));
        return byVenueId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    public FinderDetailsInfo executeMockTransaction() throws Exception {
        FinderDetailsInfo finderDetailsInfo = new FinderDetailsInfo();
        finderDetailsInfo.setTitle("Eyelasy Extensions");
        finderDetailsInfo.setVenueArea("Deck 11, Forward");
        finderDetailsInfo.setIconCode("0xE160");
        return finderDetailsInfo;
    }
}
