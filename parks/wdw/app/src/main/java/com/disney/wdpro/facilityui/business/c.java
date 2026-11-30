package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.p2;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToLongFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements x {
    protected static final String COMMA_TOUR_SEPARATOR = ", ";
    protected static final String ELLIPSES = "…";
    protected static final int MAX_TOUR_TIMES_FOR_DISPLAY = 2;
    private static final int PATTERN_AM_PM_GROUP_INDEX = 2;
    private static final int PATTERN_HOUR_GROUP_INDEX = 1;
    private static final Pattern SCHEDULE_PATTERN_12HS = Pattern.compile("(\\d*:\\d*)(\\s.*)");
    protected final Context context;
    protected com.disney.wdpro.commons.utils.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;
    private Typeface twdcFontHeavy;
    private Typeface twdcFontLight;

    public c(Context context, com.disney.wdpro.commons.x xVar) {
        this.context = context;
        this.time = xVar;
    }

    public static /* synthetic */ int h(Schedule schedule, Schedule schedule2) {
        return schedule.getStartDate() > schedule2.getStartDate() ? 1 : -1;
    }

    private void i(SpannableStringBuilder spannableStringBuilder, List<SpannableStringBuilder> list) {
        spannableStringBuilder.clear();
        Iterator<SpannableStringBuilder> it = list.iterator();
        spannableStringBuilder.append((CharSequence) it.next());
        while (it.hasNext()) {
            spannableStringBuilder.append(COMMA_TOUR_SEPARATOR);
            spannableStringBuilder.append((CharSequence) it.next());
        }
    }

    private SpannableStringBuilder j(String str) {
        if (TextUtils.isEmpty(str)) {
            return new SpannableStringBuilder("");
        }
        if (this.twdcFontHeavy == null || this.twdcFontLight == null) {
            this.twdcFontLight = l4.h.h(this.context, j2.twdc_font_light);
            this.twdcFontHeavy = l4.h.h(this.context, j2.twdc_font_heavy);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Matcher matcher = SCHEDULE_PATTERN_12HS.matcher(str);
        if (!matcher.find()) {
            spannableStringBuilder.append((CharSequence) com.disney.wdpro.support.font.a.b(this.context, str, p2.TWDCFont_Roman_H2_D_Bold, this.twdcFontHeavy));
            return spannableStringBuilder;
        }
        SpannableString spannableStringB = com.disney.wdpro.support.font.a.b(this.context, matcher.group(1), p2.TWDCFont_Roman_H2_D_Bold, this.twdcFontHeavy);
        spannableStringBuilder.append((CharSequence) spannableStringB).append((CharSequence) com.disney.wdpro.support.font.a.b(this.context, matcher.group(2), p2.TWDCFont_Light_B2_D, this.twdcFontLight));
        return spannableStringBuilder;
    }

    private String l(gp.x xVar) {
        return xVar.getType() != Facility.FacilityDataType.ENTERTAINMENT ? this.glueTextUtil.c(this.context.getString(o2.cb_accessibility_starts_at)) : this.glueTextUtil.c(this.context.getString(o2.cb_fastpass_availability_entertainment_prefix));
    }

    private SpannableStringBuilder p(Schedule schedule) {
        String strC = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule.getStartDate());
        String strC2 = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule.getEndDate());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        if (strC.equals(strC2)) {
            spannableStringBuilder.append((CharSequence) j(strC));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) String.format(this.glueTextUtil.c(this.context.getString(o2.cb_hours_opens_closes)), j(strC), j(strC2)));
        return spannableStringBuilder;
    }

    protected String k(gp.x xVar, String str, com.disney.wdpro.facilityui.event.g gVar) {
        for (Schedule schedule : gVar.c(xVar.getBaseFacilityId())) {
            if (com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule.getStartDate()).equals(com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule.getEndDate()))) {
                return new StringBuilder(str).insert(0, l(xVar)).toString();
            }
        }
        return str;
    }

    protected CharSequence m(gp.x xVar, com.disney.wdpro.facilityui.event.g gVar) {
        List<Schedule> listC = gVar.c(xVar.getBaseFacilityId());
        Collections.sort(listC, Comparator.comparingLong(new ToLongFunction() { // from class: com.disney.wdpro.facilityui.business.b
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((Schedule) obj).getStartDate();
            }
        }));
        List<SpannableStringBuilder> listN = n(listC);
        List<SpannableStringBuilder> listO = o(listC);
        listO.addAll(listN);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < listO.size(); i++) {
            if (i == 2) {
                StringBuilder sb2 = new StringBuilder(sb.substring(0, sb.length() - 2));
                sb2.append(ELLIPSES);
                sb = sb2;
                break;
            }
            sb.append((CharSequence) listO.get(i));
            sb.append(COMMA_TOUR_SEPARATOR);
        }
        String string = sb.toString();
        return (TextUtils.isEmpty(string) || listO.size() > 2) ? string : string.substring(0, string.length() - 2);
    }

    protected List<SpannableStringBuilder> n(List<Schedule> list) {
        ArrayList arrayList = new ArrayList();
        for (Schedule schedule : list) {
            try {
                long startDate = schedule.getStartDate();
                long endDate = schedule.getEndDate();
                if (schedule.getType() == Schedule.ScheduleType.OPERATING) {
                    if (com.disney.wdpro.facilityui.util.g.b(startDate, endDate)) {
                        arrayList.add(new SpannableStringBuilder().append((CharSequence) this.glueTextUtil.c(this.context.getString(o2.cb_finder_detail_open_24_hours))));
                    } else if (com.disney.wdpro.facilityui.adapters.d.k(new Date(schedule.getStartDate()), new Date(schedule.getEndDate()))) {
                        arrayList.add(p(schedule));
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return arrayList;
    }

    protected List<SpannableStringBuilder> o(List<Schedule> list) {
        ArrayList arrayListI = q1.i();
        for (Schedule schedule : list) {
            try {
                long startDate = schedule.getStartDate();
                long endDate = schedule.getEndDate();
                if (schedule.getType() == Schedule.ScheduleType.PERFORMANCE_TIME && !com.disney.wdpro.facilityui.util.g.b(startDate, endDate) && com.disney.wdpro.facilityui.adapters.d.k(new Date(startDate), new Date(endDate))) {
                    arrayListI.add(p(schedule));
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return arrayListI;
    }

    protected String q(gp.x xVar, com.disney.wdpro.facilityui.event.g gVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        List<Schedule> listC = gVar.c(xVar.getBaseFacilityId());
        if (!listC.isEmpty()) {
            Collections.sort(listC, new Comparator() { // from class: com.disney.wdpro.facilityui.business.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return c.h((Schedule) obj, (Schedule) obj2);
                }
            });
            List<SpannableStringBuilder> listO = o(listC);
            if (!listO.isEmpty()) {
                i(spannableStringBuilder, listO);
            }
            List<SpannableStringBuilder> listN = n(listC);
            if (!listN.isEmpty()) {
                i(spannableStringBuilder, listN);
            }
        }
        return spannableStringBuilder.toString();
    }
}
