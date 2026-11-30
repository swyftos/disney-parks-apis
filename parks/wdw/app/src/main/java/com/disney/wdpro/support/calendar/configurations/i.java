package com.disney.wdpro.support.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes12.dex */
public class i extends g {
    public static final String NON_SELECTABLE_CATEGORY = "NON_SELECTABLE_CATEGORY";
    public static final String SELECTABLE_CATEGORY = "SELECTABLE_CATEGORY";
    public static final String SELECTABLE_DEACTIVATED_CATEGORY = "SELECTABLE_DEACTIVATED_CATEGORY";

    public static final class a extends g.a<a> {
        private int nonSelectableStyle;
        private int selectableStyle;
        private int selectedStyle;
        private boolean selectionDeactivatedCategoryEnabled;

        private n80.a h() {
            return new n80.a.C0025a().h(h80.c.white).k(this.nonSelectableStyle).l(true).n(h80.c.text_gray).o(true).j(new n80.c.a().h(i.SELECTABLE_DEACTIVATED_CATEGORY).g()).i();
        }

        private n80.a i() {
            return new n80.a.C0025a().h(h80.c.white).k(this.nonSelectableStyle).l(false).j(new n80.c.a().h(i.NON_SELECTABLE_CATEGORY).g()).i();
        }

        private n80.a j() {
            return new n80.a.C0025a().h(h80.c.white).k(this.selectableStyle).m(this.selectedStyle).o(true).j(new n80.c.a().h(i.SELECTABLE_CATEGORY).g()).i();
        }

        public a f(RecyclerView.p pVar) {
            if (this.itemDecorations == null) {
                this.itemDecorations = q1.i();
            }
            this.itemDecorations.add(pVar);
            return this;
        }

        public i g() {
            s.z(this.selectableStyle > 0, "You need to set the selectableStyle");
            s.z(this.nonSelectableStyle > 0, "You need to set the nonSelectableStyle");
            this.disabledDateStyle = new com.disney.wdpro.support.calendar.internal.k.a().v(this.nonSelectableStyle).z(false).u(this.nonSelectableAccessible).r();
            n80.a aVarJ = j();
            this.defaultCalendarCategory = aVarJ;
            this.calendarCategoryList.add(aVarJ);
            this.calendarCategoryList.add(i());
            if (this.selectionDeactivatedCategoryEnabled) {
                this.calendarCategoryList.add(h());
            }
            return new i(this);
        }

        public a k(boolean z) {
            this.accessibilityCategoryNameEnabled = z;
            return this;
        }

        public a l(int i) {
            this.accessibleDateFormatId = i;
            return this;
        }

        public a m(com.disney.wdpro.support.calendar.a aVar) {
            this.adapter = aVar;
            return this;
        }

        public a n(com.disney.wdpro.support.calendar.b<? extends com.disney.wdpro.support.calendar.internal.e> bVar) {
            this.calendarMonthCellViewAdapter = bVar;
            return this;
        }

        public a o(boolean z) {
            this.clearCalendarSelectionEnabled = z;
            return this;
        }

        public a p(f fVar) {
            this.dateAccessibilitySuffixProvider = fVar;
            return this;
        }

        public a q(h hVar) {
            this.monthCellRecyclerItemAnimatorProvider = hVar;
            return this;
        }

        public a r(int i) {
            this.nonSelectableStyle = i;
            return this;
        }

        public a s(int i) {
            this.selectableStyle = i;
            return this;
        }

        public a t(int i) {
            this.selectedStyle = i;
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

    private i(a aVar) {
        super(aVar);
    }
}
