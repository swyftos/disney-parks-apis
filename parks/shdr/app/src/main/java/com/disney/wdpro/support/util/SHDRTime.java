package com.disney.wdpro.support.util;

import android.content.Context;
import android.text.format.DateFormat;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SHDRTime extends Time {
    private Context context;

    @Inject
    public SHDRTime(Context context) {
        this.context = context;
    }

    public SHDRTime(Context context, Locale locale) {
        super(locale);
        this.context = context;
    }

    public SHDRTime(Context context, TimeZone timeZone) {
        super(timeZone);
        this.context = context;
        TimeZone.setDefault(timeZone);
    }

    public SHDRTime(Context context, TimeZone timeZone, Locale locale) {
        super(timeZone, locale);
        this.context = context;
        TimeZone.setDefault(timeZone);
    }

    public String get12or24HourStringFormat(Context context) {
        return context.getString(DateFormat.is24HourFormat(context) ? R.string.format_24_hours : R.string.format_12_hours);
    }

    @Override // com.disney.wdpro.commons.Time
    public SimpleDateFormat getFullDateFormatter() {
        return createFormatter(this.context.getString(R.string.month_day_year_format));
    }

    @Override // com.disney.wdpro.commons.Time
    public SimpleDateFormat getLastUpdatedDateFormatter() {
        return createFormatter(this.context.getString(R.string.last_update_date_format));
    }

    @Override // com.disney.wdpro.commons.Time
    public SimpleDateFormat getShortDateFormatter() {
        return createFormatter(this.context.getString(R.string.short_date_format));
    }

    @Override // com.disney.wdpro.commons.Time
    public SimpleDateFormat getShortTimeFormatter() {
        return createFormatter(get12or24HourStringFormat(this.context));
    }

    public boolean isSameYear(long j, long j2) {
        Calendar calendar = getCalendar();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = getCalendar();
        calendar2.setTimeInMillis(j2);
        return calendar.get(1) == calendar2.get(1);
    }

    public boolean isSameYear(Date date, Date date2) {
        if (date == null || date2 == null) {
            return false;
        }
        return isSameYear(date.getTime(), date2.getTime());
    }
}
