package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.calendar.configurations.o;
import com.google.common.base.s;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class ParkHoursHeader extends LinearLayout {
    private DisneyCalendarView disneyCalendar;

    @Inject
    protected com.disney.wdpro.commons.i18n.a disneyLocale;
    private SimpleDateFormat formatter;

    @Inject
    protected l glueTextUtil;

    @Inject
    protected LiveConfigurations liveConfigurations;
    private TextView selectedDate;

    @Inject
    protected x time;

    class a implements DisneyCalendarView.e {
        final /* synthetic */ DisneyCalendarView.e val$onDateSelectedListener;

        a(DisneyCalendarView.e eVar) {
            this.val$onDateSelectedListener = eVar;
        }

        public boolean onDateSelected(Calendar calendar, n70.c cVar) {
            ParkHoursHeader.this.setTextSelectedDate(calendar);
            this.val$onDateSelectedListener.onDateSelected(calendar, cVar);
            ParkHoursHeader.this.c();
            return true;
        }

        public void onNonSelectableDateTapped() {
            this.val$onDateSelectedListener.onNonSelectableDateTapped();
        }

        public void onSelectionCleared() {
            this.val$onDateSelectedListener.onSelectionCleared();
        }
    }

    public interface b extends Serializable {
        String K();

        String W1();

        String getDisplayName();

        String p1();
    }

    public ParkHoursHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    private void a(Context context) {
        ((com.disney.wdpro.facilityui.b) context.getApplicationContext()).m().i(this);
        x time = ((com.disney.wdpro.facilityui.b) context.getApplicationContext()).m().getTime();
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(l2.header_park_hours, (ViewGroup) this, true);
        this.formatter = time.c(this.glueTextUtil.c(getResources().getString(n2.cb_today_tab_date_format)), Locale.getDefault());
        this.selectedDate = (TextView) findViewById(j2.today_date);
        setTextSelectedDate(time.i());
        int parkDaysToShow = this.liveConfigurations.getParkDaysToShow();
        Calendar calendarI = time.i();
        calendarI.add(5, parkDaysToShow);
        TimeZone timeZone = time.i().getTimeZone();
        DisneyCalendarView disneyCalendarViewFindViewById = findViewById(j2.magic_calendar);
        this.disneyCalendar = disneyCalendarViewFindViewById;
        disneyCalendarViewFindViewById.configure(new o.a().g().b(calendarI).i().e(timeZone).f());
    }

    public void b(DisneyCalendarView.e eVar) {
        s.t(eVar, "onDateSelectedListener can not be null");
        this.disneyCalendar.setOnDateSelectedListener(new a(eVar));
    }

    public void c() {
        this.selectedDate.setContentDescription(new d(getContext()).f(this.selectedDate.getText().toString()).toString());
        this.selectedDate.sendAccessibilityEvent(8);
    }

    public void setCalendarDate(Calendar calendar) {
        this.disneyCalendar.setSelectedDate(calendar);
    }

    public void setTextSelectedDate(Calendar calendar) {
        this.selectedDate.setText(this.formatter.format(calendar.getTime()));
    }
}
