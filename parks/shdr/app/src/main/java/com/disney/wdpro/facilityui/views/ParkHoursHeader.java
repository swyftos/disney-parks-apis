package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.calendar.configurations.StandardCalendarConfiguration;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ParkHoursHeader extends LinearLayout {
    private DisneyCalendarView disneyCalendar;
    private SimpleDateFormat formatter;
    private TextView selectedDate;

    @Inject
    protected Time time;

    public interface Filter extends Serializable {
        int getDisplayName();

        String getKey();

        Schedule.ScheduleType getScheduleType();
    }

    public ParkHoursHeader(Context context) {
        super(context);
        init(context);
    }

    public ParkHoursHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public ParkHoursHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
        Time time = ((FacilityUIComponentProvider) context.getApplicationContext()).getFacilityUiComponent().getTime();
        ACPUtils aCPUtils = ((FacilityUIComponentProvider) context.getApplicationContext()).getFacilityUiComponent().getACPUtils();
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.header_park_hours, (ViewGroup) this, true);
        this.formatter = time.createFormatter(getResources().getString(R.string.today_tab_date_format));
        this.selectedDate = (TextView) findViewById(R.id.today_date);
        setTextSelectedDate(time.getCalendar());
        int acpConfigScheduleDaysNumber = FinderUtils.INSTANCE.getAcpConfigScheduleDaysNumber(aCPUtils) - 1;
        Calendar calendar = time.getCalendar();
        calendar.add(5, acpConfigScheduleDaysNumber);
        TimeZone timeZone = time.getCalendar().getTimeZone();
        DisneyCalendarView disneyCalendarView = (DisneyCalendarView) findViewById(R.id.magic_calendar);
        this.disneyCalendar = disneyCalendarView;
        disneyCalendarView.configure(new StandardCalendarConfiguration.Builder().endDate(calendar).toggleModeOn().timeZone(timeZone).build());
    }

    public void registerCalendarListener(DisneyCalendarView.OnDateSelectedListener onDateSelectedListener) {
        this.disneyCalendar.setOnDateSelectedListener(onDateSelectedListener);
    }

    public void setCalendarDate(Calendar calendar) {
        this.disneyCalendar.setSelectedDate(calendar);
    }

    public void setTextSelectedDate(Calendar calendar) {
        this.selectedDate.setText(this.formatter.format(calendar.getTime()));
    }
}
