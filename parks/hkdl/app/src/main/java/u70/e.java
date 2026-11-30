package u70;

import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.v;
import com.google.common.collect.u0;
import j70.l;
import j70.m;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class e implements c {
    protected boolean accessibilityCategoryNameEnabled;
    protected int accessibleDateFormatId;
    protected int accessibleMonthFormatId;
    protected com.disney.wdpro.support.calendar.a adapter;
    protected List<x70.a> calendarCategoryList;
    protected boolean clearCalendarSelectionEnabled;
    protected int dateFormatId;
    protected int dayHeaderStyle;
    protected int dayModeDateHeaderFormatId;
    protected boolean dayModeOn;
    protected x70.a defaultCalendarCategory;
    protected com.disney.wdpro.support.calendar.internal.h disabledDateStyle;
    protected Calendar endDate;
    protected String endOfCalendarDescription;
    protected String endOfCalendarTitle;
    protected int firstDayOfWeek;
    protected boolean hasMainHeader;
    protected boolean hasMonthHeader;
    protected boolean hasPreviousForwardButton;
    protected List<RecyclerView.p> itemDecorations;
    protected String legendNote;
    protected int legendStyle;
    protected Locale locale;
    protected String mainHeaderLabel;
    protected int mainHeaderStyle;
    protected int maxLegendsPerLine;
    protected int monthHeaderFormatId;
    protected int monthHeaderStyle;
    protected int monthModeDateHeaderFormatId;
    protected boolean showLegend;
    protected Calendar startDate;
    protected TimeZone timeZone;
    protected boolean toggleModeOn;
    protected int yearHeaderFormatId;
    protected int yearHeaderStyle;

    public static abstract class a<T extends a> {
        protected com.disney.wdpro.support.calendar.a adapter;
        protected com.disney.wdpro.support.calendar.internal.h disabledDateStyle;
        protected Calendar endDate;
        protected String endOfCalendarDescription;
        protected String endOfCalendarTitle;
        protected List<RecyclerView.p> itemDecorations;
        protected List<x70.a> calendarCategoryList = u0.h();
        protected Locale locale = Locale.getDefault();
        protected TimeZone timeZone = TimeZone.getDefault();
        protected boolean hasMonthHeader = true;
        protected int monthHeaderStyle = m.CalendarMonthHeader;
        protected int dateFormatId = l.calendar_date_format;
        protected int monthHeaderFormatId = l.calendar_month_header_format;
        protected int yearHeaderFormatId = l.calendar_year_header_format;
        protected int accessibleMonthFormatId = l.calendar_accessible_month_format;
        protected int accessibleDateFormatId = l.calendar_accessible_date_format;
        protected int monthModeDateHeaderFormatId = l.calendar_month_mode_date_header_format;
        protected int dayModeDateHeaderFormatId = l.calendar_day_mode_date_header_format;
        protected int yearHeaderStyle = m.CalendarYearHeader;
        protected boolean hasMainHeader = false;
        protected int mainHeaderStyle = m.CalendarMainHeader;
        protected String mainHeaderLabel = null;
        protected int dayHeaderStyle = m.CalendarDayHeader;
        protected int legendStyleId = 1;
        protected int firstDayOfWeek = 1;
        protected boolean showLegend = false;
        protected String legendNote = null;
        protected boolean dayModeOn = false;
        protected boolean toggleModeOn = false;
        protected x70.a defaultCalendarCategory = null;
        protected boolean accessibilityCategoryNameEnabled = true;
        protected boolean clearCalendarSelectionEnabled = true;
        protected boolean nonSelectableAccessible = false;
        protected int maxLegendsPerLine = 2;
        protected boolean hasPreviousForwardButton = false;
        protected Calendar startDate = new GregorianCalendar(this.timeZone);

        protected a() {
        }

        public T a(com.disney.wdpro.support.calendar.a aVar) {
            this.adapter = aVar;
            return this;
        }

        public T b(Calendar calendar) {
            this.endDate = calendar;
            return this;
        }

        public T c() {
            this.hasPreviousForwardButton = true;
            return this;
        }

        public T d(Calendar calendar) {
            this.startDate = calendar;
            return this;
        }

        public T e(TimeZone timeZone) {
            this.timeZone = timeZone;
            this.startDate = new GregorianCalendar(timeZone);
            return this;
        }
    }

    e(a aVar) {
        this.startDate = aVar.startDate;
        this.endDate = aVar.endDate;
        this.calendarCategoryList = aVar.calendarCategoryList;
        this.locale = aVar.locale;
        this.timeZone = aVar.timeZone;
        this.hasMonthHeader = aVar.hasMonthHeader;
        this.monthHeaderStyle = aVar.monthHeaderStyle;
        this.dateFormatId = aVar.dateFormatId;
        this.monthHeaderFormatId = aVar.monthHeaderFormatId;
        this.yearHeaderFormatId = aVar.yearHeaderFormatId;
        this.accessibleMonthFormatId = aVar.accessibleMonthFormatId;
        this.accessibleDateFormatId = aVar.accessibleDateFormatId;
        this.yearHeaderStyle = aVar.yearHeaderStyle;
        this.hasMainHeader = aVar.hasMainHeader;
        this.mainHeaderStyle = aVar.mainHeaderStyle;
        this.mainHeaderLabel = aVar.mainHeaderLabel;
        this.monthModeDateHeaderFormatId = aVar.monthModeDateHeaderFormatId;
        this.dayModeDateHeaderFormatId = aVar.dayModeDateHeaderFormatId;
        this.dayHeaderStyle = aVar.dayHeaderStyle;
        this.legendStyle = aVar.legendStyleId;
        this.firstDayOfWeek = aVar.firstDayOfWeek;
        this.showLegend = aVar.showLegend;
        this.legendNote = aVar.legendNote;
        this.dayModeOn = aVar.dayModeOn;
        this.toggleModeOn = aVar.toggleModeOn;
        this.endOfCalendarTitle = aVar.endOfCalendarTitle;
        this.endOfCalendarDescription = aVar.endOfCalendarDescription;
        this.defaultCalendarCategory = aVar.defaultCalendarCategory;
        this.adapter = aVar.adapter;
        this.itemDecorations = aVar.itemDecorations;
        this.accessibilityCategoryNameEnabled = aVar.accessibilityCategoryNameEnabled;
        this.clearCalendarSelectionEnabled = aVar.clearCalendarSelectionEnabled;
        this.disabledDateStyle = aVar.disabledDateStyle;
        this.maxLegendsPerLine = aVar.maxLegendsPerLine;
        this.hasPreviousForwardButton = aVar.hasPreviousForwardButton;
    }

    @Override // u70.c
    public Calendar A() {
        return this.endDate;
    }

    @Override // u70.c
    public List<RecyclerView.p> B() {
        return this.itemDecorations;
    }

    @Override // u70.c
    public boolean C() {
        return this.showLegend;
    }

    @Override // u70.c
    public com.disney.wdpro.support.calendar.internal.h D() {
        return this.disabledDateStyle;
    }

    @Override // u70.c
    public int E() {
        return this.firstDayOfWeek;
    }

    @Override // u70.c
    public int F() {
        return this.monthModeDateHeaderFormatId;
    }

    @Override // u70.c
    public String G() {
        return this.mainHeaderLabel;
    }

    @Override // u70.c
    public int H() {
        return this.mainHeaderStyle;
    }

    @Override // u70.c
    public t70.a I() {
        return null;
    }

    @Override // u70.c
    public boolean J() {
        return this.accessibilityCategoryNameEnabled;
    }

    @Override // u70.c
    public void K(Calendar calendar) {
        if (this.dayModeOn || this.toggleModeOn) {
            throw new UnsupportedOperationException("Dynamic end date changes are not supported for Day Mode.");
        }
        if (calendar == null || !calendar.after(this.startDate)) {
            throw new UnsupportedOperationException("Invalid end date.");
        }
        this.endDate = calendar;
    }

    @Override // u70.c
    public Calendar L() {
        return this.startDate;
    }

    @Override // u70.c
    public int a() {
        return this.dateFormatId;
    }

    @Override // u70.c
    public String b() {
        return this.legendNote;
    }

    @Override // u70.c
    public List<x70.a> c() {
        return this.calendarCategoryList;
    }

    @Override // u70.c
    public com.disney.wdpro.support.calendar.a d() {
        return this.adapter;
    }

    @Override // u70.c
    public boolean e() {
        return this.dayModeOn;
    }

    @Override // u70.c
    public int f() {
        return this.monthHeaderFormatId;
    }

    @Override // u70.c
    public int g() {
        return this.maxLegendsPerLine;
    }

    @Override // u70.c
    public Locale getLocale() {
        return this.locale;
    }

    @Override // u70.c
    public boolean h() {
        return (v.b(this.endOfCalendarTitle) || v.b(this.endOfCalendarDescription)) ? false : true;
    }

    @Override // u70.c
    public f i() {
        return null;
    }

    @Override // u70.c
    public boolean j() {
        return this.toggleModeOn;
    }

    @Override // u70.c
    public boolean k() {
        return this.clearCalendarSelectionEnabled;
    }

    @Override // u70.c
    public String l() {
        return this.endOfCalendarDescription;
    }

    @Override // u70.c
    public int m() {
        return this.yearHeaderStyle;
    }

    @Override // u70.c
    public int n() {
        return this.accessibleMonthFormatId;
    }

    @Override // u70.c
    public TimeZone o() {
        return this.timeZone;
    }

    @Override // u70.c
    public int p() {
        return this.dayModeDateHeaderFormatId;
    }

    @Override // u70.c
    public boolean q() {
        return this.hasPreviousForwardButton;
    }

    @Override // u70.c
    public boolean r() {
        return this.hasMonthHeader;
    }

    @Override // u70.c
    public int s() {
        return this.monthHeaderStyle;
    }

    @Override // u70.c
    public int t() {
        return this.yearHeaderFormatId;
    }

    @Override // u70.c
    public x70.a u() {
        return this.defaultCalendarCategory;
    }

    @Override // u70.c
    public d v() {
        return null;
    }

    @Override // u70.c
    public String w() {
        return this.endOfCalendarTitle;
    }

    @Override // u70.c
    public int x() {
        return this.legendStyle;
    }

    @Override // u70.c
    public int y() {
        return this.accessibleDateFormatId;
    }

    @Override // u70.c
    public boolean z() {
        return this.hasMainHeader;
    }
}
