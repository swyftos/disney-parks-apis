package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.o2;
import com.google.common.base.k;
import com.google.common.base.l;
import com.google.common.base.t;
import com.google.common.collect.a1;
import com.google.common.collect.g0;
import com.google.common.collect.u;
import com.google.common.collect.y0;
import gp.x;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static final int ACCESSIBILITY_DINER_PRICE_MAX = 4;
    private static final int ACCESSIBILITY_DINER_PRICE_MIN = 1;
    private static final String ACCESSIBILITY_DINER_PRICE_REGEX = "(%s{%s,%s})";
    private static final String COMMA = ", ";
    private static final String LINE_BREAK = "\n";

    class a implements k<x, String> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(x xVar) {
            return xVar.getId();
        }
    }

    class b implements t<x> {
        final /* synthetic */ Set val$parentIds;

        b(Set set) {
            this.val$parentIds = set;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(x xVar) {
            return this.val$parentIds.contains(xVar.getId());
        }
    }

    public static CharSequence b(String str, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), 0, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    @SafeVarargs
    public static <T> T c(T... tArr) {
        for (T t : tArr) {
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    public static List<x> d(List<x> list) {
        if (list == null) {
            return null;
        }
        final HashSet hashSet = new HashSet();
        for (x xVar : list) {
            if (xVar.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) {
                hashSet.add(xVar.getAncestorFacilityId());
            }
        }
        return y0.s(u.b(list, new t() { // from class: com.disney.wdpro.facilityui.adapters.c
            public final boolean apply(Object obj) {
                x xVar2 = (x) obj;
                return (xVar2 != null ? Boolean.valueOf(!hashSet.contains(xVar2.getId())) : null).booleanValue();
            }
        }));
    }

    public static String e(Context context, String str) {
        Matcher matcher = Pattern.compile(String.format(ACCESSIBILITY_DINER_PRICE_REGEX, context.getResources().getString(o2.diner_price_currency), 1, 4)).matcher(str);
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        while (matcher.find()) {
            int length = matcher.group().length();
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(length);
            } else {
                numValueOf2 = Integer.valueOf(length);
            }
        }
        if (numValueOf == null) {
            return "";
        }
        if (numValueOf2 == null) {
            return context.getResources().getQuantityString(n2.diner_price_currency_content, numValueOf.intValue(), numValueOf);
        }
        return m.e(context.getString(o2.diner_price_range), new Object[]{String.valueOf(numValueOf), context.getResources().getQuantityString(n2.diner_price_currency_content, numValueOf2.intValue(), numValueOf2)});
    }

    public static String f(Context context, List<FacilityFacet> list, boolean z) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                String strF = l.k(" - ").f((Iterable) list.stream().map(new Function() { // from class: com.disney.wdpro.facilityui.adapters.b
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((FacilityFacet) obj).getUrlFriendlyId();
                    }
                }).collect(Collectors.toList()));
                if (!TextUtils.isEmpty(strF)) {
                    dVar.m(e(context, strF));
                }
            } else {
                String[] strArrSplit = list.get(0).getValue().split("\\(|\\)");
                if (strArrSplit.length > 0) {
                    dVar.m(e(context, strArrSplit[0].trim()));
                }
                if (z && strArrSplit.length > 1) {
                    dVar.m(strArrSplit[1]);
                }
            }
        }
        return dVar.toString();
    }

    public static String g(Context context, String str) {
        String[] strArrSplit = str.split(com.disney.wdpro.facilityui.util.g.g(context));
        return strArrSplit.length > 1 ? m.e(context.getResources().getString(o2.hours_opens_closes), new Object[]{strArrSplit[0], strArrSplit[1]}) : str;
    }

    public static a1<String, x> h(List<x> list) {
        if (list == null) {
            return a1.p();
        }
        HashSet hashSet = new HashSet();
        for (x xVar : list) {
            if (xVar.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) {
                hashSet.add(xVar.getAncestorFacilityId());
            }
        }
        return g0.q(list).k(new b(hashSet)).A(new a());
    }

    public static String i(Context context, String str, String str2) {
        return m.e(context.getResources().getString(o2.cb_hours_opens_closes), new Object[]{str, str2});
    }

    public static String j() {
        return LINE_BREAK;
    }

    public static boolean k(Date date, Date date2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (date2 == null || jCurrentTimeMillis > date2.getTime()) {
            return date != null && jCurrentTimeMillis <= date.getTime();
        }
        return true;
    }

    public static boolean l(Schedule schedule) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return jCurrentTimeMillis >= schedule.getStartDate() && jCurrentTimeMillis <= schedule.getEndDate();
    }

    public static String m(String[] strArr, String str) {
        return l.k(str).l().i(strArr);
    }

    public static String n(String[] strArr) {
        return m(strArr, COMMA);
    }

    public static String o(Iterable<?> iterable, String str) {
        return l.k(str).l().f(iterable);
    }

    public static String p(Iterable<?> iterable) {
        return o(iterable, COMMA);
    }

    public static String q(Iterable<?> iterable) {
        return o(iterable, LINE_BREAK);
    }

    public static void r(TextView textView, CharSequence charSequence) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }
}
