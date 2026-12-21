package K8;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p259ta.C5127b;
import p311xa.C5715e;

/* JADX INFO: renamed from: K8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u001f\u001a\n \u001d*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR0\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00160 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010/\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"LK8/i;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "d", "()Landroid/widget/LinearLayout;", "Ljava/util/Calendar;", "targetDayCalendar", "calendarType", "Landroid/view/View;", "b", "(Ljava/util/Calendar;I)Landroid/view/View;", "c", "(I)Landroid/view/View;", "year", "month", "Lza/G;", "f", "(III)V", "a", "Lza/k;", "getCalendarLayout", "calendarLayout", "kotlin.jvm.PlatformType", "Ljava/util/Calendar;", "todayCalendar", "Lkotlin/Function1;", "", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "setOnClickDayListener", "(LKa/l;)V", "onClickDayListener", "", "Ljava/util/Date;", "Ljava/util/Set;", "getDateSet", "()Ljava/util/Set;", "setDateSet", "(Ljava/util/Set;)V", "dateSet", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0978i extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k calendarLayout;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Calendar todayCalendar;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Ka.l<Object, p337za.G> onClickDayListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Set<Date> dateSet;

    public /* synthetic */ C0978i(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final View b(Calendar targetDayCalendar, int calendarType) {
        if (calendarType == 0) {
            Context context = getContext();
            C4448t.e(context, "getContext(...)");
            C0976g c0976g = new C0976g(context, null, 0, 6, null);
            c0976g.setDay(targetDayCalendar);
            c0976g.setOnClickDayListener(this.onClickDayListener);
            Calendar todayCalendar = this.todayCalendar;
            C4448t.e(todayCalendar, "todayCalendar");
            c0976g.setEnableDay(!C5715e.b(targetDayCalendar, todayCalendar));
            return c0976g;
        }
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        C5127b c5127b = new C5127b(context2, null, 0, 6, null);
        c5127b.setDay(targetDayCalendar);
        c5127b.setOnClickDayListener(this.onClickDayListener);
        Calendar todayCalendar2 = this.todayCalendar;
        C4448t.e(todayCalendar2, "todayCalendar");
        c5127b.setDateAfterToday(!C5715e.b(targetDayCalendar, todayCalendar2));
        return c5127b;
    }

    private final View c(int calendarType) {
        if (calendarType == 0) {
            Context context = getContext();
            C4448t.e(context, "getContext(...)");
            return new C0976g(context, null, 0, 6, null);
        }
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        return new C5127b(context2, null, 0, 6, null);
    }

    private final LinearLayout d() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G e(Object obj) {
        return p337za.G.f62060a;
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
        int i10 = calendar.get(7);
        calendar.set(5, actualMaximum);
        int i11 = calendar.get(7);
        LinearLayout linearLayoutD = d();
        for (int i12 = 1; i12 < i10; i12++) {
            linearLayoutD.addView(c(calendarType));
        }
        Iterator<Integer> it = new Pa.e(1, actualMaximum).iterator();
        while (it.hasNext()) {
            calendar.set(5, ((p144kotlin.collections.K) it).a());
            Set<Date> set = this.dateSet;
            Date time = calendar.getTime();
            C4448t.e(time, "getTime(...)");
            set.add(time);
            if (calendar.get(7) == 1) {
                getCalendarLayout().addView(linearLayoutD);
                linearLayoutD = d();
            }
            C4448t.c(calendar);
            linearLayoutD.addView(b(calendar, calendarType));
        }
        if (i11 != 7) {
            Iterator<Integer> it2 = new Pa.e(i11 + 1, 7).iterator();
            while (it2.hasNext()) {
                ((p144kotlin.collections.K) it2).a();
                linearLayoutD.addView(c(calendarType));
            }
        }
        getCalendarLayout().addView(linearLayoutD);
    }

    public final Set<Date> getDateSet() {
        return this.dateSet;
    }

    public final Ka.l<Object, p337za.G> getOnClickDayListener() {
        return this.onClickDayListener;
    }

    public final void setDateSet(Set<Date> set) {
        C4448t.f(set, "<set-?>");
        this.dateSet = set;
    }

    public final void setOnClickDayListener(Ka.l<Object, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickDayListener = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0978i(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.calendarLayout = C4382l.e(this, R$id.calendar_layout);
        this.todayCalendar = Calendar.getInstance();
        this.onClickDayListener = new Ka.l() { // from class: K8.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0978i.e(obj);
            }
        };
        this.dateSet = new LinkedHashSet();
        setGravity(1);
        View.inflate(context, R$layout.custom_calendar, this);
    }
}
