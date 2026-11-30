package com.disney.wdpro.support.calendar.configurations;

import com.google.common.collect.n1;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class o extends i {

    public static final class a extends i.a<a> {

        /* JADX INFO: renamed from: com.disney.wdpro.support.calendar.configurations.o$a$a, reason: collision with other inner class name */
        class C0010a extends com.disney.wdpro.support.calendar.a {
            C0010a() {
            }

            @Override // com.disney.wdpro.support.calendar.a
            public List<n70.e> getDateRangeListForCategory(n70.c cVar) {
                if (!cVar.equals(a.this.defaultCalendarCategory.b())) {
                    return n1.i();
                }
                a aVar = a.this;
                return n1.l(new n70.e[]{new n70.e(aVar.startDate, aVar.endDate)});
            }
        }

        public o f() {
            this.defaultCalendarCategory = new n70.a.C0026a().h(h70.c.white).k(h70.m.CalendarDate).o(true).j(new n70.c.a().i()).i();
            if (this.adapter == null) {
                this.adapter = new C0010a();
            }
            this.calendarCategoryList.add(this.defaultCalendarCategory);
            return new o(this);
        }

        public a g() {
            this.dayModeOn = true;
            return this;
        }

        public a h(String str) {
            this.mainHeaderLabel = str;
            return this;
        }

        public a i() {
            this.toggleModeOn = true;
            return this;
        }
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int geMaxLegendsPerLine() {
        return super.geMaxLegendsPerLine();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getAccessibleDateFormatId() {
        return super.getAccessibleDateFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getAccessibleMonthFormatId() {
        return super.getAccessibleMonthFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ com.disney.wdpro.support.calendar.a getAdapter() {
        return super.getAdapter();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ List getCalendarCategoryList() {
        return super.getCalendarCategoryList();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ h getDateAccessibilitySuffixProvider() {
        return super.getDateAccessibilitySuffixProvider();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getDateFormatId() {
        return super.getDateFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getDayModeDateHeaderFormatId() {
        return super.getDayModeDateHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ n70.a getDefaultCalendarCategory() {
        return super.getDefaultCalendarCategory();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ com.disney.wdpro.support.calendar.internal.k getDisabledDateStyle() {
        return super.getDisabledDateStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ Calendar getEndDate() {
        return super.getEndDate();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ String getEndOfCalendarDescription() {
        return super.getEndOfCalendarDescription();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ String getEndOfCalendarTitle() {
        return super.getEndOfCalendarTitle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getFirstDayOfWeek() {
        return super.getFirstDayOfWeek();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ List getItemDecorations() {
        return super.getItemDecorations();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ String getLegendNote() {
        return super.getLegendNote();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getLegendStyle() {
        return super.getLegendStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ Locale getLocale() {
        return super.getLocale();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ String getMainHeaderLabel() {
        return super.getMainHeaderLabel();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getMainHeaderStyle() {
        return super.getMainHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ j getMonthCellRecyclerItemAnimatorProvider() {
        return super.getMonthCellRecyclerItemAnimatorProvider();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ com.disney.wdpro.support.calendar.b getMonthCellViewAdapter() {
        return super.getMonthCellViewAdapter();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getMonthHeaderFormatId() {
        return super.getMonthHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getMonthHeaderStyle() {
        return super.getMonthHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getMonthModeDateHeaderFormatId() {
        return super.getMonthModeDateHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ boolean getShowLegend() {
        return super.getShowLegend();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ Calendar getStartDate() {
        return super.getStartDate();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ TimeZone getTimeZone() {
        return super.getTimeZone();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getYearHeaderFormatId() {
        return super.getYearHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ int getYearHeaderStyle() {
        return super.getYearHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ boolean hasMainHeader() {
        return super.hasMainHeader();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ boolean hasMonthHeader() {
        return super.hasMonthHeader();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ boolean isAccessibilityCategoryNameEnabled() {
        return super.isAccessibilityCategoryNameEnabled();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ boolean isClearCalendarSelectionEnabled() {
        return super.isClearCalendarSelectionEnabled();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ boolean isDayModeOn() {
        return super.isDayModeOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ boolean isEndOfCalendarOn() {
        return super.isEndOfCalendarOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ boolean isPreviousForwardButtonOn() {
        return super.isPreviousForwardButtonOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ boolean isToggleModeOn() {
        return super.isToggleModeOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.i, com.disney.wdpro.support.calendar.configurations.g
    public /* bridge */ /* synthetic */ void setEndDate(Calendar calendar) {
        super.setEndDate(calendar);
    }

    private o(a aVar) {
        super(aVar);
    }
}
