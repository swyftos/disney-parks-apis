package com.disney.wdpro.support.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.s;
import com.google.common.collect.n1;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class k extends i {
    public static final String NON_SELECTABLE_CATEGORY = "NON_SELECTABLE_CATEGORY";
    public static final String SELECTABLE_CATEGORY = "SELECTABLE_CATEGORY";
    public static final String SELECTABLE_DEACTIVATED_CATEGORY = "SELECTABLE_DEACTIVATED_CATEGORY";

    public static final class a extends i.a<a> {
        private int nonSelectableStyle;
        private int selectableStyle;
        private int selectedStyle;
        private boolean selectionDeactivatedCategoryEnabled;

        private n70.a h() {
            return new n70.a.C0026a().h(h70.c.white).k(this.nonSelectableStyle).l(true).n(h70.c.text_gray).o(true).j(new n70.c.a().j(k.SELECTABLE_DEACTIVATED_CATEGORY).i()).i();
        }

        private n70.a i() {
            return new n70.a.C0026a().h(h70.c.white).k(this.nonSelectableStyle).l(false).j(new n70.c.a().j(k.NON_SELECTABLE_CATEGORY).i()).i();
        }

        private n70.a j() {
            return new n70.a.C0026a().h(h70.c.white).k(this.selectableStyle).m(this.selectedStyle).o(true).j(new n70.c.a().j(k.SELECTABLE_CATEGORY).i()).i();
        }

        public a f(RecyclerView.p pVar) {
            if (this.itemDecorations == null) {
                this.itemDecorations = n1.i();
            }
            this.itemDecorations.add(pVar);
            return this;
        }

        public k g() {
            s.z(this.selectableStyle > 0, "You need to set the selectableStyle");
            s.z(this.nonSelectableStyle > 0, "You need to set the nonSelectableStyle");
            this.disabledDateStyle = new com.disney.wdpro.support.calendar.internal.k.a().v(this.nonSelectableStyle).z(false).u(this.nonSelectableAccessible).r();
            n70.a aVarJ = j();
            this.defaultCalendarCategory = aVarJ;
            this.calendarCategoryList.add(aVarJ);
            this.calendarCategoryList.add(i());
            if (this.selectionDeactivatedCategoryEnabled) {
                this.calendarCategoryList.add(h());
            }
            return new k(this);
        }

        public a k(String str, String str2) {
            this.endOfCalendarTitle = str;
            this.endOfCalendarDescription = str2;
            return this;
        }

        public a l(com.disney.wdpro.support.calendar.b<? extends com.disney.wdpro.support.calendar.internal.e> bVar) {
            this.calendarMonthCellViewAdapter = bVar;
            return this;
        }

        public a m(j jVar) {
            this.monthCellRecyclerItemAnimatorProvider = jVar;
            return this;
        }

        public a n(int i) {
            this.nonSelectableStyle = i;
            return this;
        }

        public a o(int i) {
            this.selectableStyle = i;
            return this;
        }

        public a p(int i) {
            this.selectedStyle = i;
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

    private k(a aVar) {
        super(aVar);
    }
}
