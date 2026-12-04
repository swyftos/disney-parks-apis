package L8;

import U7.C1921e;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p061ua.C1604b;

/* JADX INFO: renamed from: L8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u001f\u001a\n \u001d*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR0\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00160 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010/\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"LL8/i;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "d", "()Landroid/widget/LinearLayout;", "Ljava/util/Calendar;", "targetDayCalendar", "calendarType", "Landroid/view/View;", "b", "(Ljava/util/Calendar;I)Landroid/view/View;", "c", "(I)Landroid/view/View;", "year", "month", "Lza/G;", "f", "(III)V", "a", "Lza/k;", "getCalendarLayout", "calendarLayout", "kotlin.jvm.PlatformType", "Ljava/util/Calendar;", "todayCalendar", "Lkotlin/Function1;", "", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "setOnClickDayListener", "(LKa/l;)V", "onClickDayListener", "", "Ljava/util/Date;", "Ljava/util/Set;", "getDateSet", "()Ljava/util/Set;", "setDateSet", "(Ljava/util/Set;)V", "dateSet", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0368i extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p079za.k calendarLayout;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Calendar todayCalendar;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Ka.l<Object, p079za.G> onClickDayListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Set<Date> dateSet;

    public /* synthetic */ C0368i(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final View b(Calendar targetDayCalendar, int calendarType) {
        if (calendarType == 0) {
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            C0366g c0366g = new C0366g(context, null, 0, 6, null);
            c0366g.setDay(targetDayCalendar);
            c0366g.setOnClickDayListener(this.onClickDayListener);
            Calendar todayCalendar = this.todayCalendar;
            C1346t.e(todayCalendar, "todayCalendar");
            c0366g.setEnableDay(!C1921e.b(targetDayCalendar, todayCalendar));
            return c0366g;
        }
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        C1604b c1604b = new C1604b(context2, null, 0, 6, null);
        c1604b.setDay(targetDayCalendar);
        c1604b.setOnClickDayListener(this.onClickDayListener);
        Calendar todayCalendar2 = this.todayCalendar;
        C1346t.e(todayCalendar2, "todayCalendar");
        c1604b.setDateAfterToday(!C1921e.b(targetDayCalendar, todayCalendar2));
        return c1604b;
    }

    private final View c(int calendarType) {
        if (calendarType == 0) {
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            return new C0366g(context, null, 0, 6, null);
        }
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        return new C1604b(context2, null, 0, 6, null);
    }

    private final LinearLayout d() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G e(Object obj) {
        return p079za.G.a;
    }

    private final LinearLayout getCalendarLayout() {
        return (LinearLayout) this.calendarLayout.getValue();
    }

    public final void f(int year, int month, int calendarType) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        calendar.set(2, month);
        calendar.set(1, year);
        int actualMaximum = calendar.getActualMaximum(5);
        int i = calendar.get(7);
        calendar.set(5, actualMaximum);
        int i2 = calendar.get(7);
        LinearLayout linearLayoutD = d();
        for (int i3 = 1; i3 < i; i3++) {
            linearLayoutD.addView(c(calendarType));
        }
        Iterator<Integer> it = new Pa.e(1, actualMaximum).iterator();
        while (it.hasNext()) {
            calendar.set(5, ((p032kotlin.collections.K) it).a());
            Set<Date> set = this.dateSet;
            Date time = calendar.getTime();
            C1346t.e(time, "getTime(...)");
            set.add(time);
            if (calendar.get(7) == 1) {
                getCalendarLayout().addView(linearLayoutD);
                linearLayoutD = d();
            }
            C1346t.c(calendar);
            linearLayoutD.addView(b(calendar, calendarType));
        }
        if (i2 != 7) {
            Iterator<Integer> it2 = new Pa.e(i2 + 1, 7).iterator();
            while (it2.hasNext()) {
                ((p032kotlin.collections.K) it2).a();
                linearLayoutD.addView(c(calendarType));
            }
        }
        getCalendarLayout().addView(linearLayoutD);
    }

    public final Set<Date> getDateSet() {
        return this.dateSet;
    }

    public final Ka.l<Object, p079za.G> getOnClickDayListener() {
        return this.onClickDayListener;
    }

    public final void setDateSet(Set<Date> set) {
        C1346t.f(set, "<set-?>");
        this.dateSet = set;
    }

    public final void setOnClickDayListener(Ka.l<Object, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickDayListener = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0368i(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.calendarLayout = C1287j.e(this, R.id.calendar_layout);
        this.todayCalendar = Calendar.getInstance();
        this.onClickDayListener = new Ka.l() { // from class: L8.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0368i.e(obj);
            }
        };
        this.dateSet = new LinkedHashSet();
        setGravity(1);
        View.inflate(context, R.layout.custom_calendar, this);
    }
}
