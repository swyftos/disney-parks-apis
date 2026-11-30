package com.go.disney.disneycruise.onboard.content.data.local;

import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Date;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardContentScope
public class SelectedVoyageDayDataSource {
    private String voyageDayDateStr;
    private int voyageDayDay;

    @Inject
    public SelectedVoyageDayDataSource() {
    }

    public int getVoyageDayDay() {
        return this.voyageDayDay;
    }

    public void setVoyageDayDay(int voyageDayDay) {
        this.voyageDayDay = voyageDayDay;
    }

    public String getVoyageDayDateStr() {
        String str = this.voyageDayDateStr;
        return str == null ? OnBoardDateUtils.formatCurrentLocalDate() : str;
    }

    public void setVoyageDayDateStr(String voyageDayDateStr) {
        this.voyageDayDateStr = voyageDayDateStr;
    }

    public Date getVoyageDayDate() {
        String str = this.voyageDayDateStr;
        if (str == null) {
            return OnBoardDateUtils.getCurrentDateNoTime();
        }
        return DateUtils.parseLocalDate(str);
    }

    public void clearSelection() {
        this.voyageDayDay = 0;
        this.voyageDayDateStr = null;
    }
}
