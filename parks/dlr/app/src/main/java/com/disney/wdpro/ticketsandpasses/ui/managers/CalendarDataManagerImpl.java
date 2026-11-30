package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.CalendarData;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.google.common.base.t;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.x0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Singleton
@Instrumented
public class CalendarDataManagerImpl implements CalendarDataManager {
    private static final String BLOCKOUT_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";
    public static final String CALENDAR_LINK = "calendarLink_";
    private static final String TAG = "CalendarDataManagerImpl";
    public static final String TYPE_STATIC_CALENDAR = "Static Calendar";
    private Map<String, List<n70.e>> blockoutDatesMap = q1.t();
    private Map<String, Calendar> blockoutEndDatesMap = q1.t();
    private Map<String, Feature> calendarLinksMap = q1.t();
    private final Locale locale = Locale.getDefault();

    @Inject
    protected TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private x time;
    private final TimeZone timezone;

    @Inject
    public CalendarDataManagerImpl(x xVar) {
        this.time = xVar;
        this.timezone = xVar.F();
    }

    public static /* synthetic */ boolean a(Feature feature) {
        return feature.getType().equalsIgnoreCase(TYPE_STATIC_CALENDAR) && feature.getId().contains(CALENDAR_LINK);
    }

    private List<n70.e> getBlockoutDateRangesByBlockoutDates(List<String> list) throws ParseException {
        ArrayList arrayListI = n1.i();
        List<Calendar> currentBlockoutDates = getCurrentBlockoutDates(getNowTrimedCalendar(), list);
        if (!currentBlockoutDates.isEmpty()) {
            getNowTrimedCalendar().add(2, 12);
            Calendar nowTrimedCalendar = getNowTrimedCalendar();
            nowTrimedCalendar.setTime(currentBlockoutDates.get(0).getTime());
            Calendar nowTrimedCalendar2 = getNowTrimedCalendar();
            nowTrimedCalendar2.setTime(nowTrimedCalendar.getTime());
            Calendar calendar = currentBlockoutDates.get(currentBlockoutDates.size() - 1);
            for (Calendar calendar2 : currentBlockoutDates) {
                if (nowTrimedCalendar2.compareTo(calendar2) != 0) {
                    nowTrimedCalendar2.add(5, -1);
                    arrayListI.add(new n70.e(nowTrimedCalendar, nowTrimedCalendar2));
                    nowTrimedCalendar = getNowTrimedCalendar();
                    nowTrimedCalendar.setTime(calendar2.getTime());
                    nowTrimedCalendar2 = calendar2;
                }
                if (calendar2.compareTo(calendar) == 0) {
                    arrayListI.add(new n70.e(nowTrimedCalendar, nowTrimedCalendar2));
                    return arrayListI;
                }
                nowTrimedCalendar2.add(5, 1);
            }
        }
        return arrayListI;
    }

    private List<Calendar> getCurrentBlockoutDates(Calendar calendar, List<String> list) throws ParseException {
        ArrayList arrayListI = n1.i();
        SimpleDateFormat time = parseTime(BLOCKOUT_TIME_FORMAT);
        if (list != null) {
            for (String str : list) {
                Calendar nowTrimedCalendar = getNowTrimedCalendar();
                nowTrimedCalendar.setTime(time.parse(str));
                if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR || !nowTrimedCalendar.before(calendar)) {
                    arrayListI.add(nowTrimedCalendar);
                }
            }
        }
        return arrayListI;
    }

    private SimpleDateFormat parseTime(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, this.locale);
        simpleDateFormat.setTimeZone(this.timezone);
        return simpleDateFormat;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManager
    public void calculateBlockoutDateRanges(Map<String, List<String>> map, Map<String, String> map2) {
        if (!map.isEmpty()) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                try {
                    this.blockoutDatesMap.put(entry.getKey(), getBlockoutDateRangesByBlockoutDates(entry.getValue()));
                } catch (ParseException e) {
                    LogInstrumentation.e("ParseException", e.getMessage());
                }
            }
        }
        if (map2.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            try {
                SimpleDateFormat time = parseTime(BLOCKOUT_TIME_FORMAT);
                Calendar nowTrimedCalendar = getNowTrimedCalendar();
                nowTrimedCalendar.setTime(time.parse(entry2.getValue()));
                if (!nowTrimedCalendar.before(this.time.x())) {
                    this.blockoutEndDatesMap.put(entry2.getKey(), nowTrimedCalendar);
                }
            } catch (ParseException unused) {
            }
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManager
    public CalendarData getCalendarDataInstance() {
        return new CalendarData(this.blockoutDatesMap, this.blockoutEndDatesMap, this.calendarLinksMap);
    }

    public Calendar getNowTrimedCalendar() {
        Calendar calendar = Calendar.getInstance(this.timezone);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManager
    public void setStaticCalendarLinks(Map<String, Feature> map) {
        if (map.isEmpty()) {
            return;
        }
        this.calendarLinksMap = x0.e(q1.l(map, new t() { // from class: com.disney.wdpro.ticketsandpasses.ui.managers.b
            public final boolean apply(Object obj) {
                return CalendarDataManagerImpl.a((Feature) obj);
            }
        }));
    }
}
