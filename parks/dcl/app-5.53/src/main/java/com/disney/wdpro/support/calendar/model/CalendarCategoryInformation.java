package com.disney.wdpro.support.calendar.model;

import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CalendarCategoryInformation {
    private String categoryName;
    private String priceValue;

    private CalendarCategoryInformation() {
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == null || !(obj instanceof CalendarCategoryInformation)) {
            return false;
        }
        CalendarCategoryInformation calendarCategoryInformation = (CalendarCategoryInformation) obj;
        String str2 = this.categoryName;
        return (str2 == null || str2.equals(calendarCategoryInformation.categoryName)) && ((str = this.priceValue) == null || str.equals(calendarCategoryInformation.priceValue));
    }

    public int hashCode() {
        return Objects.hash(this.categoryName, this.priceValue);
    }
}
