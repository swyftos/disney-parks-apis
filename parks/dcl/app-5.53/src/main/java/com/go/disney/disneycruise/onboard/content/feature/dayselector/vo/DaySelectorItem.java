package com.go.disney.disneycruise.onboard.content.feature.dayselector.vo;

import com.go.disney.disneycruise.util.DateUtils;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DaySelectorItem {
    private String portHeroImageUrl;
    private String portName;
    private String voyageDayDateStr;
    private int voyageDayDay;
    private String voyageDayId;

    public String getVoyageDayId() {
        return this.voyageDayId;
    }

    public void setVoyageDayId(String voyageDayId) {
        this.voyageDayId = voyageDayId;
    }

    public int getVoyageDayDay() {
        return this.voyageDayDay;
    }

    public void setVoyageDayDay(int voyageDayDay) {
        this.voyageDayDay = voyageDayDay;
    }

    public String getVoyageDayDateStr() {
        return this.voyageDayDateStr;
    }

    public void setVoyageDayDateStr(String voyageDayDateStr) {
        this.voyageDayDateStr = voyageDayDateStr;
    }

    public Date getVoyageDayDate() {
        return DateUtils.parseLocalDate(this.voyageDayDateStr);
    }

    public String getPortName() {
        return this.portName;
    }

    public void setPortName(String portName) {
        this.portName = portName;
    }

    public String getPortHeroImageUrl() {
        return this.portHeroImageUrl;
    }

    public void setPortHeroImageUrl(String portHeroImageUrl) {
        this.portHeroImageUrl = portHeroImageUrl;
    }
}
