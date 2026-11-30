package com.disney.cruise.disneycruise.utils;

import androidx.lifecycle.MediatorLiveData;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.cache.VoyageData;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class VoyageDateSelectedLiveData extends MediatorLiveData<String> {
    private Date currentDate = OnBoardDateUtils.getCurrentDateNoTime();

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    protected void onActive() {
        super.onActive();
        String localDate = DateUtils.formatLocalDate(UserDataSession.getInstance().getDaySelectDate());
        if (!localDate.equals(getValue())) {
            setValue(localDate);
            return;
        }
        if (OnBoardDateUtils.getCurrentDateNoTime().equals(this.currentDate) || !OnBoardDateUtils.isValid(VoyageData.getInstance().getEmbarkationDate(), VoyageData.getInstance().getDebarkationDate())) {
            return;
        }
        Date currentDateNoTime = OnBoardDateUtils.getCurrentDateNoTime();
        this.currentDate = currentDateNoTime;
        String localDate2 = DateUtils.formatLocalDate(currentDateNoTime);
        UserDataSession.getInstance().setDaySelectDate(this.currentDate);
        setValue(localDate2);
    }
}
