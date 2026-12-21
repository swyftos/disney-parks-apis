package com.disney.cruise.disneycruise.manager;

import android.text.TextUtils;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderDetailsScheduleDataProvider extends DatabaseHandler<List<ScheduleElement>> {
    private String activityId;
    private String venueId;

    public FinderDetailsScheduleDataProvider(String activityId, String venueId) {
        super(false);
        this.activityId = activityId;
        this.venueId = venueId;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super List<ScheduleElement>> $completion) throws Exception {
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        String currentLocalDate = OnBoardDateUtils.formatCurrentLocalDate();
        if (!TextUtils.isEmpty(this.activityId)) {
            return frontDB.ScheduleElementDao().getByActivityIdAndDate(this.activityId, currentLocalDate);
        }
        return frontDB.ScheduleElementDao().getByVenueIdAndDate(this.venueId, currentLocalDate);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    public List<ScheduleElement> executeMockTransaction() throws Exception {
        ArrayList arrayList = new ArrayList();
        ScheduleElement scheduleElement = new ScheduleElement();
        scheduleElement.setStartTimeStr("10:00:00");
        scheduleElement.setEndTimeStr("11:30:00");
        scheduleElement.setDate("2017-10-11");
        scheduleElement.setDuration("1 Hr 30 Mins");
        scheduleElement.setArea("Deck 3, Fwd");
        scheduleElement.setAgeGroup("All Ages");
        scheduleElement.setVoyageDay("1");
        ScheduleElement scheduleElement2 = new ScheduleElement();
        scheduleElement2.setStartTimeStr("12:45:00");
        scheduleElement2.setEndTimeStr("13:15:00");
        scheduleElement2.setDate("2017-10-11");
        scheduleElement2.setDuration("30 Mins");
        scheduleElement2.setArea("Deck 3, Fwd");
        scheduleElement2.setAgeGroup("Ages 18+");
        scheduleElement2.setVoyageDay("1");
        ScheduleElement scheduleElement3 = new ScheduleElement();
        scheduleElement3.setStartTimeStr("13:30:00");
        scheduleElement3.setEndTimeStr("14:15:00");
        scheduleElement3.setDate("2017-10-11");
        scheduleElement3.setDuration("45 Mins");
        scheduleElement3.setArea("Deck 3, Fwd");
        scheduleElement3.setAgeGroup("All Ages");
        scheduleElement3.setVoyageDay("1");
        ScheduleElement scheduleElement4 = new ScheduleElement();
        scheduleElement4.setStartTimeStr("4:30:00");
        scheduleElement4.setEndTimeStr("5:30:00");
        scheduleElement4.setDate("2017-10-12");
        scheduleElement4.setDuration("60 Mins");
        scheduleElement4.setArea("Deck 3, Fwd");
        scheduleElement4.setAgeGroup("Ages 18+");
        scheduleElement.setVoyageDay("2");
        ScheduleElement scheduleElement5 = new ScheduleElement();
        scheduleElement5.setStartTimeStr("5:30:00");
        scheduleElement5.setEndTimeStr("6:30:00");
        scheduleElement5.setDate("2017-10-12");
        scheduleElement5.setDuration("60 Mins");
        scheduleElement5.setArea("Deck 5, Midship");
        scheduleElement5.setAgeGroup("Ages 18+");
        scheduleElement.setVoyageDay("2");
        ScheduleElement scheduleElement6 = new ScheduleElement();
        scheduleElement6.setStartTimeStr("6:30:00");
        scheduleElement6.setEndTimeStr("7:30:00");
        scheduleElement6.setDate("2017-10-12");
        scheduleElement6.setDuration("60 Mins");
        scheduleElement6.setArea("Deck 11, Midship");
        scheduleElement6.setAgeGroup("Ages 18+");
        scheduleElement.setVoyageDay("2");
        ScheduleElement scheduleElement7 = new ScheduleElement();
        scheduleElement7.setStartTimeStr("7:30:00");
        scheduleElement7.setEndTimeStr("8:30:00");
        scheduleElement7.setDate("2017-10-13");
        scheduleElement7.setDuration("60 Mins");
        scheduleElement7.setArea("Deck 11, Midship");
        scheduleElement7.setAgeGroup("Ages 18+");
        scheduleElement.setVoyageDay("3");
        if (TextUtils.isEmpty(this.activityId)) {
            scheduleElement.setTitle("Senses Spa & Salon");
            scheduleElement2.setTitle("Frozone Treats");
            scheduleElement3.setTitle("Family Beach");
            scheduleElement4.setTitle("Disney's Oceaneer Club");
            scheduleElement5.setTitle("Edge");
            scheduleElement6.setTitle("Vibe");
            scheduleElement7.setTitle("Bibbidi Bobbidi Boutique");
        } else {
            scheduleElement.setTitle("Board Games Avaliable");
            scheduleElement2.setTitle("TV Tunes Trivia");
            scheduleElement3.setTitle("Live Guitar With Bernie Griffith");
            scheduleElement4.setTitle("Double Jackpot Bingo");
            scheduleElement5.setTitle("Create a Postcard");
            scheduleElement6.setTitle("Robin Hood");
            scheduleElement7.setTitle("Zootopia");
        }
        arrayList.add(scheduleElement);
        arrayList.add(scheduleElement2);
        arrayList.add(scheduleElement3);
        arrayList.add(scheduleElement4);
        arrayList.add(scheduleElement5);
        arrayList.add(scheduleElement6);
        arrayList.add(scheduleElement7);
        return filterMockPastActivities(arrayList);
    }

    private List<ScheduleElement> filterMockPastActivities(List<ScheduleElement> scheduleElementList) {
        ArrayList arrayList = new ArrayList();
        Date currentDateNoTime = OnBoardDateUtils.getCurrentDateNoTime();
        for (ScheduleElement scheduleElement : scheduleElementList) {
            if (scheduleElement.getStartDate().compareTo(currentDateNoTime) >= 0) {
                arrayList.add(scheduleElement);
            }
        }
        return arrayList;
    }
}
