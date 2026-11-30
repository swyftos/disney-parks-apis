package com.disney.wdpro.support.calendar.mulan_calender.bean;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\t¨\u0006."}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "", "<init>", "()V", "weekTitleColor", "", "getWeekTitleColor", "()I", "setWeekTitleColor", "(I)V", "weekTitleFontSize", "", "getWeekTitleFontSize", "()F", "setWeekTitleFontSize", "(F)V", "weekTitleLabel", "", "getWeekTitleLabel", "()Ljava/lang/String;", "setWeekTitleLabel", "(Ljava/lang/String;)V", "firstDayOfWeek", "getFirstDayOfWeek", "setFirstDayOfWeek", "dayFontSize", "getDayFontSize", "setDayFontSize", "defaultColor", "getDefaultColor", "setDefaultColor", "defaultDimColor", "getDefaultDimColor", "setDefaultDimColor", "weekendColor", "getWeekendColor", "setWeekendColor", "selectedBgColor", "getSelectedBgColor", "setSelectedBgColor", "selectedDayColor", "getSelectedDayColor", "setSelectedDayColor", "selectedDayDimColor", "getSelectedDayDimColor", "setSelectedDayDimColor", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewAttrs {
    private float dayFontSize;
    private int defaultColor;
    private int defaultDimColor;
    private int firstDayOfWeek;
    private int selectedBgColor;
    private int selectedDayColor;
    private int selectedDayDimColor;
    private int weekTitleColor;
    private float weekTitleFontSize;
    private String weekTitleLabel = "";
    private int weekendColor;

    public final float getDayFontSize() {
        return this.dayFontSize;
    }

    public final int getDefaultColor() {
        return this.defaultColor;
    }

    public final int getDefaultDimColor() {
        return this.defaultDimColor;
    }

    public final int getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    public final int getSelectedBgColor() {
        return this.selectedBgColor;
    }

    public final int getSelectedDayColor() {
        return this.selectedDayColor;
    }

    public final int getSelectedDayDimColor() {
        return this.selectedDayDimColor;
    }

    public final int getWeekTitleColor() {
        return this.weekTitleColor;
    }

    public final float getWeekTitleFontSize() {
        return this.weekTitleFontSize;
    }

    public final String getWeekTitleLabel() {
        return this.weekTitleLabel;
    }

    public final int getWeekendColor() {
        return this.weekendColor;
    }

    public final void setDayFontSize(float f) {
        this.dayFontSize = f;
    }

    public final void setDefaultColor(int i) {
        this.defaultColor = i;
    }

    public final void setDefaultDimColor(int i) {
        this.defaultDimColor = i;
    }

    public final void setFirstDayOfWeek(int i) {
        this.firstDayOfWeek = i;
    }

    public final void setSelectedBgColor(int i) {
        this.selectedBgColor = i;
    }

    public final void setSelectedDayColor(int i) {
        this.selectedDayColor = i;
    }

    public final void setSelectedDayDimColor(int i) {
        this.selectedDayDimColor = i;
    }

    public final void setWeekTitleColor(int i) {
        this.weekTitleColor = i;
    }

    public final void setWeekTitleFontSize(float f) {
        this.weekTitleFontSize = f;
    }

    public final void setWeekTitleLabel(String str) {
        this.weekTitleLabel = str;
    }

    public final void setWeekendColor(int i) {
        this.weekendColor = i;
    }
}
