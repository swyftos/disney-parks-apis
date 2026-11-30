package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import bp.l;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.google.common.base.p;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import k70.d;
import ls.j2;
import ls.l2;
import ls.n2;
import u70.i;
import x70.c;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ParkHoursHeader extends LinearLayout {
    private DisneyCalendarView disneyCalendar;

    @Inject
    protected so.a disneyLocale;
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

        public void b() {
            this.val$onDateSelectedListener.b();
        }

        public boolean c(Calendar calendar, c cVar) {
            ParkHoursHeader.this.setTextSelectedDate(calendar);
            this.val$onDateSelectedListener.c(calendar, cVar);
            ParkHoursHeader.this.c();
            return true;
        }

        public void e() {
            this.val$onDateSelectedListener.e();
        }
    }

    public interface b extends Serializable {
        String g2();

        String getDisplayName();

        String i0();

        String z1();
    }

    public ParkHoursHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    private void a(Context context) {
        ((ls.b) context.getApplicationContext()).k().l(this);
        x xVarA = ((ls.b) context.getApplicationContext()).k().a();
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(l2.header_park_hours, (ViewGroup) this, true);
        this.formatter = xVarA.c(this.glueTextUtil.c(getResources().getString(n2.cb_today_tab_date_format)), Locale.getDefault());
        this.selectedDate = (TextView) findViewById(j2.today_date);
        setTextSelectedDate(xVarA.h());
        int parkDaysToShow = this.liveConfigurations.getParkDaysToShow();
        Calendar calendarH = xVarA.h();
        calendarH.add(5, parkDaysToShow);
        TimeZone timeZone = xVarA.h().getTimeZone();
        DisneyCalendarView disneyCalendarViewFindViewById = findViewById(j2.magic_calendar);
        this.disneyCalendar = disneyCalendarViewFindViewById;
        disneyCalendarViewFindViewById.o(new i.a().g().b(calendarH).h().e(timeZone).f());
    }

    public void b(DisneyCalendarView.e eVar) {
        p.t(eVar, "onDateSelectedListener can not be null");
        this.disneyCalendar.setOnDateSelectedListener(new a(eVar));
    }

    public void c() {
        this.selectedDate.setContentDescription(new d(getContext()).e(this.selectedDate.getText().toString()).toString());
        this.selectedDate.sendAccessibilityEvent(8);
    }

    public void setCalendarDate(Calendar calendar) {
        this.disneyCalendar.setSelectedDate(calendar);
    }

    public void setTextSelectedDate(Calendar calendar) {
        this.selectedDate.setText(this.formatter.format(calendar.getTime()));
    }
}
