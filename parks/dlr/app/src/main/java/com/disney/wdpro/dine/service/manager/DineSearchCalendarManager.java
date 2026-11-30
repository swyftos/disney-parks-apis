package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.dine.model.DineSearchCalendarPresenter;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface DineSearchCalendarManager {
    int retrieveDefaultCalendarDaysToDisplay();

    DineSearchCalendarPresenter retrieveSearchCalendarInfo(String str, String str2);
}
