package com.disney.wdpro.dine.service.manager.searchcalendar;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.model.DineSearchCalendarPresenter;
import com.disney.wdpro.dine.service.manager.DineSearchCalendarManager;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class DineSearchCalendarDays implements DineSearchCalendarManager {
    private final int calendarDays;

    public DineSearchCalendarDays(RemoteConfiguration remoteConfiguration) {
        int iIntValue = (remoteConfiguration.getAsType("dineBookMaxNumberDays", Integer.class) != null ? ((Integer) remoteConfiguration.getAsType("dineBookMaxNumberDays", Integer.class)).intValue() : 0) + (remoteConfiguration.getAsType("dineBookMaxNumberExtendedDays", Integer.class) != null ? ((Integer) remoteConfiguration.getAsType("dineBookMaxNumberExtendedDays", Integer.class)).intValue() : 0);
        this.calendarDays = iIntValue == 0 ? 60 : iIntValue;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineSearchCalendarManager
    public int retrieveDefaultCalendarDaysToDisplay() {
        return this.calendarDays;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineSearchCalendarManager
    public DineSearchCalendarPresenter retrieveSearchCalendarInfo(String str, String str2) {
        return new DineSearchCalendarPresenter().setCalendarDays(this.calendarDays);
    }

    public DineSearchCalendarDays(int i) {
        this.calendarDays = i;
    }
}
