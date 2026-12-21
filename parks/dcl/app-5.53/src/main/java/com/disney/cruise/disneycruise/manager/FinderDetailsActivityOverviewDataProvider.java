package com.disney.cruise.disneycruise.manager;

import android.text.TextUtils;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.FinderDetailsInfo;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderDetailsActivityOverviewDataProvider extends DatabaseHandler<FinderDetailsInfo> {
    private String activityId;
    private String scheduleDate;
    private String venueId;

    public FinderDetailsActivityOverviewDataProvider(String activityId, String venueId, String scheduleDate) {
        this.activityId = activityId;
        this.venueId = venueId;
        this.scheduleDate = scheduleDate;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super FinderDetailsInfo> $completion) throws Exception {
        FinderDetailsInfo byActivityId;
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        if (TextUtils.isEmpty(this.activityId)) {
            byActivityId = frontDB.finderDetailsInfoDao().getByVenueId(this.venueId);
            byActivityId.setVenueOperatingHoursList(frontDB.scheduleTimeDao().getVenueOperatingHoursByVenueIdAndDate(this.venueId, this.scheduleDate));
        } else {
            byActivityId = frontDB.finderDetailsInfoDao().getByActivityId(this.activityId);
        }
        byActivityId.setActivityId(this.activityId);
        ScheduleTime scheduleTimeShowMenuByVenueIdDate = frontDB.scheduleTimeDao().showMenuByVenueIdDate(this.venueId, this.scheduleDate);
        byActivityId.setVenueId(this.venueId);
        if (scheduleTimeShowMenuByVenueIdDate != null) {
            byActivityId.setHasMenu(scheduleTimeShowMenuByVenueIdDate.hasMenu());
            byActivityId.setScheduleTimeId(scheduleTimeShowMenuByVenueIdDate.getId());
            byActivityId.setRoomService(scheduleTimeShowMenuByVenueIdDate.isRoomService());
            return byActivityId;
        }
        byActivityId.setHasMenu(Boolean.FALSE);
        return byActivityId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    public FinderDetailsInfo executeMockTransaction() throws Exception {
        ArrayList arrayList = new ArrayList();
        FinderDetailsInfo finderDetailsInfo = new FinderDetailsInfo();
        VenueOperatingHours venueOperatingHours = new VenueOperatingHours();
        venueOperatingHours.setMealPeriodName("Breakfast");
        venueOperatingHours.setMealPeriodType("Breakfast");
        venueOperatingHours.setMealPeriod("Breakfast");
        venueOperatingHours.setDisplayHours("7:30 AM - 10:30 AM");
        venueOperatingHours.setDiningVenue(true);
        VenueOperatingHours venueOperatingHours2 = new VenueOperatingHours();
        venueOperatingHours2.setMealPeriodName("Lunch");
        venueOperatingHours2.setMealPeriodType("Lunch");
        venueOperatingHours2.setMealPeriod("Lunch");
        venueOperatingHours2.setDisplayHours("12:30 PM - 1:30 PM");
        venueOperatingHours2.setDiningVenue(true);
        VenueOperatingHours venueOperatingHours3 = new VenueOperatingHours();
        venueOperatingHours3.setMealPeriodName("Main Seating");
        venueOperatingHours3.setMealPeriodType("Dinner");
        venueOperatingHours3.setMealPeriod("Main Seating");
        venueOperatingHours3.setDisplayHours("Arrive at 5:45 PM");
        venueOperatingHours3.setDiningVenue(true);
        VenueOperatingHours venueOperatingHours4 = new VenueOperatingHours();
        venueOperatingHours3.setMealPeriodName("Second Seating");
        venueOperatingHours3.setMealPeriodType("Dinner");
        venueOperatingHours3.setMealPeriod("Second Seating");
        venueOperatingHours4.setDisplayHours("Arrive at 8:15 PM");
        venueOperatingHours4.setDiningVenue(true);
        arrayList.add(venueOperatingHours);
        arrayList.add(venueOperatingHours2);
        arrayList.add(venueOperatingHours3);
        arrayList.add(venueOperatingHours4);
        finderDetailsInfo.setVenueOperatingHoursList(arrayList);
        finderDetailsInfo.setVenueType("DINING");
        finderDetailsInfo.setDescription("Feast your eyes on the magic of Disney animation at this restaurant that serves up a unique dinner show starring Disney characters.");
        return finderDetailsInfo;
    }
}
