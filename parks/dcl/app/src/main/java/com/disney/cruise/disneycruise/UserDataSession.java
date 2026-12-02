package com.disney.cruise.disneycruise;

import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
