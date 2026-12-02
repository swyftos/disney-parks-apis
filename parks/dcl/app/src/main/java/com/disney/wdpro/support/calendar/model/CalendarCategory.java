package com.disney.wdpro.support.calendar.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class CalendarCategory {
    private int boxBackground;
    private CalendarCategoryInformation calendarCategoryInformation;
    private int fontStyle;
    private boolean selectable;
    private int selectionColor;

    private CalendarCategory() {
    }

    public CalendarCategoryInformation getCalendarCategoryInformation() {
        return this.calendarCategoryInformation;
    }

    public int getBoxBackground() {
        return this.boxBackground;
    }

    public int getFontStyle() {
        return this.fontStyle;
    }

    public boolean isSelectable() {
        return this.selectable;
    }

    public int getSelectionColor() {
        return this.selectionColor;
    }
}
