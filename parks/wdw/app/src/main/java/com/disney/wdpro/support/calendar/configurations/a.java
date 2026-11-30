package com.disney.wdpro.support.calendar.configurations;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes12.dex */
public final class a extends g {

    /* JADX INFO: renamed from: com.disney.wdpro.support.calendar.configurations.a$a, reason: collision with other inner class name */
    public static final class C0008a extends g.a<C0008a> {
        public a f() {
            return new a(this);
        }

        public C0008a g(n80.c cVar) {
            this.calendarCategoryList.add(new n80.a.C0025a().h(h80.c.snowball_default_grey).k(h80.m.TWDCFont_Light_B2_W).l(false).j(cVar).i());
            return this;
        }

        public C0008a h(n80.c cVar) {
            n80.a aVarI = new n80.a.C0025a().h(h80.c.snowball_good_to_go_green).k(h80.m.TWDCFont_Light_B2_W).l(false).j(cVar).i();
            this.defaultCalendarCategory = aVarI;
            this.calendarCategoryList.add(aVarI);
            return this;
        }
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int geMaxLegendsPerLine() {
        return super.geMaxLegendsPerLine();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getAccessibleDateFormatId() {
        return super.getAccessibleDateFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getAccessibleMonthFormatId() {
        return super.getAccessibleMonthFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ com.disney.wdpro.support.calendar.a getAdapter() {
        return super.getAdapter();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ List getCalendarCategoryList() {
        return super.getCalendarCategoryList();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ f getDateAccessibilitySuffixProvider() {
        return super.getDateAccessibilitySuffixProvider();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getDateFormatId() {
        return super.getDateFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getDayModeDateHeaderFormatId() {
        return super.getDayModeDateHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ n80.a getDefaultCalendarCategory() {
        return super.getDefaultCalendarCategory();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ com.disney.wdpro.support.calendar.internal.k getDisabledDateStyle() {
        return super.getDisabledDateStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ Calendar getEndDate() {
        return super.getEndDate();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ String getEndOfCalendarDescription() {
        return super.getEndOfCalendarDescription();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ String getEndOfCalendarTitle() {
        return super.getEndOfCalendarTitle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getFirstDayOfWeek() {
        return super.getFirstDayOfWeek();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ List getItemDecorations() {
        return super.getItemDecorations();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ String getLegendNote() {
        return super.getLegendNote();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getLegendStyle() {
        return super.getLegendStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ Locale getLocale() {
        return super.getLocale();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ String getMainHeaderLabel() {
        return super.getMainHeaderLabel();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getMainHeaderStyle() {
        return super.getMainHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ h getMonthCellRecyclerItemAnimatorProvider() {
        return super.getMonthCellRecyclerItemAnimatorProvider();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ com.disney.wdpro.support.calendar.b getMonthCellViewAdapter() {
        return super.getMonthCellViewAdapter();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getMonthHeaderFormatId() {
        return super.getMonthHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getMonthHeaderStyle() {
        return super.getMonthHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getMonthModeDateHeaderFormatId() {
        return super.getMonthModeDateHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ boolean getShowLegend() {
        return super.getShowLegend();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ Calendar getStartDate() {
        return super.getStartDate();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ TimeZone getTimeZone() {
        return super.getTimeZone();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getYearHeaderFormatId() {
        return super.getYearHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ int getYearHeaderStyle() {
        return super.getYearHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ boolean hasMainHeader() {
        return super.hasMainHeader();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ boolean hasMonthHeader() {
        return super.hasMonthHeader();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ boolean isAccessibilityCategoryNameEnabled() {
        return super.isAccessibilityCategoryNameEnabled();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ boolean isClearCalendarSelectionEnabled() {
        return super.isClearCalendarSelectionEnabled();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ boolean isDayModeOn() {
        return super.isDayModeOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ boolean isEndOfCalendarOn() {
        return super.isEndOfCalendarOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ boolean isPreviousForwardButtonOn() {
        return super.isPreviousForwardButtonOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ boolean isToggleModeOn() {
        return super.isToggleModeOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g, com.disney.wdpro.support.calendar.configurations.e
    public /* bridge */ /* synthetic */ void setEndDate(Calendar calendar) {
        super.setEndDate(calendar);
    }

    private a(C0008a c0008a) {
        super(c0008a);
        this.showLegend = true;
    }
}
