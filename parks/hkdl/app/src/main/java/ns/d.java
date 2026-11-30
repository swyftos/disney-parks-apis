package ns;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import au.x;
import bp.m;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.base.q;
import com.google.common.collect.j0;
import com.google.common.collect.l0;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import ls.m2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d {

    class a implements com.google.common.base.h<x, String> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(x xVar) {
            return xVar.getId();
        }
    }

    class b implements q<x> {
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
                hashSet.add(xVar.x1());
            }
        }
        return j0.q(com.google.common.collect.q.b(list, new q() { // from class: ns.c
            public final boolean apply(Object obj) {
                x xVar2 = (x) obj;
                return (xVar2 != null ? Boolean.valueOf(!hashSet.contains(xVar2.getId())) : null).booleanValue();
            }
        }));
    }

    public static String e(Context context, String str) {
        Matcher matcher = Pattern.compile(String.format("(%s{%s,%s})", context.getResources().getString(n2.diner_price_currency), 1, 4)).matcher(str);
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
            return context.getResources().getQuantityString(m2.diner_price_currency_content, numValueOf.intValue(), numValueOf);
        }
        return m.e(context.getString(n2.diner_price_range), String.valueOf(numValueOf), context.getResources().getQuantityString(m2.diner_price_currency_content, numValueOf2.intValue(), numValueOf2));
    }

    public static String f(Context context, List<FacilityFacet> list, boolean z) {
        k70.d dVar = new k70.d(context);
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                String strE = com.google.common.base.i.i(" - ").e((Iterable) list.stream().map(new Function() { // from class: ns.b
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((FacilityFacet) obj).getUrlFriendlyId();
                    }
                }).collect(Collectors.toList()));
                if (!TextUtils.isEmpty(strE)) {
                    dVar.l(e(context, strE));
                }
            } else {
                String[] strArrSplit = list.get(0).getValue().split("\\(|\\)");
                if (strArrSplit.length > 0) {
                    dVar.l(e(context, strArrSplit[0].trim()));
                }
                if (z && strArrSplit.length > 1) {
                    dVar.l(strArrSplit[1]);
                }
            }
        }
        return dVar.toString();
    }

    public static String g(Context context, String str) {
        String[] strArrSplit = str.split(gu.g.g(context));
        return strArrSplit.length > 1 ? m.e(context.getResources().getString(n2.hours_opens_closes), strArrSplit[0], strArrSplit[1]) : str;
    }

    public static l0<String, x> h(List<x> list) {
        if (list == null) {
            return l0.n();
        }
        HashSet hashSet = new HashSet();
        for (x xVar : list) {
            if (xVar.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) {
                hashSet.add(xVar.x1());
            }
        }
        return com.google.common.collect.x.m(list).i(new b(hashSet)).t(new a());
    }

    public static String i(Context context, String str, String str2) {
        return m.e(context.getResources().getString(n2.cb_hours_opens_closes), str, str2);
    }

    public static String j() {
        return "\n";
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
        return com.google.common.base.i.i(str).j().g(strArr);
    }

    public static String n(String[] strArr) {
        return m(strArr, ", ");
    }

    public static String o(Iterable<?> iterable, String str) {
        return com.google.common.base.i.i(str).j().e(iterable);
    }

    public static String p(Iterable<?> iterable) {
        return o(iterable, ", ");
    }

    public static String q(Iterable<?> iterable) {
        return o(iterable, "\n");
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
