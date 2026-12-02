package com.disney.wdpro.support.calendar.model;

import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
