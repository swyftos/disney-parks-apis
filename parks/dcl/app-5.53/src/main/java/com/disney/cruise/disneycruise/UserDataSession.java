package com.disney.cruise.disneycruise;

import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UserDataSession {
    private static UserDataSession INSTANCE;
    private Date daySelectDate = OnBoardDateUtils.getCurrentDateNoTime();
    private String daySelectDay = "1";

    private UserDataSession() {
    }

    public static UserDataSession getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new UserDataSession();
        }
        return INSTANCE;
    }

    public Date getDaySelectDate() {
        return this.daySelectDate;
    }

    public void setDaySelectDate(Date daySelectDate) {
        this.daySelectDate = daySelectDate;
    }

    public String getDaySelectDay() {
        return this.daySelectDay;
    }

    public void setDaySelectDay(String daySelectDay) {
        this.daySelectDay = daySelectDay;
    }
}
