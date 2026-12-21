package com.disney.wdpro.support.calendar.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
