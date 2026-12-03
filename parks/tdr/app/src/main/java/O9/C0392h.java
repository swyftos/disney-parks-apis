package O9;

import L8.C0368i;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.V;

/* JADX INFO: renamed from: O9.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 @2\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010\u0015R\u001c\u0010$\u001a\n \"*\u0004\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR0\u0010/\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00160)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00106\u001a\b\u0012\u0004\u0012\u00020\u0016008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u0010?\u001a\b\u0012\u0004\u0012\u000208078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006A"}, d2 = {"LO9/h;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "", "calendarType", "<init>", "(Landroid/content/Context;I)V", "Landroid/view/ViewGroup;", "container", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "I", "getCalendarType", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "Ljava/util/Calendar;", "targetCalendar", "f", "thisYear", "g", "thisMonth", "Lkotlin/Function1;", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "y", "(LKa/l;)V", "onClickDayListener", "Lkotlin/Function0;", "LKa/a;", "getOnFirstMonthInstantiatedListener", "()LKa/a;", "z", "(LKa/a;)V", "onFirstMonthInstantiatedListener", "", "LL8/i;", "j", "Ljava/util/Set;", "v", "()Ljava/util/Set;", "setCalendarViewSet", "(Ljava/util/Set;)V", "calendarViewSet", "k", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0392h extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int calendarType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Calendar targetCalendar;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int thisYear;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int thisMonth;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Ka.l<Object, p079za.G> onClickDayListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Ka.a<p079za.G> onFirstMonthInstantiatedListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Set<C0368i> calendarViewSet;

    public C0392h(Context context, int i) {
        C1346t.f(context, "context");
        this.context = context;
        this.calendarType = i;
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        this.targetCalendar = calendar;
        this.thisYear = calendar.get(1);
        this.thisMonth = calendar.get(2);
        this.onClickDayListener = new Ka.l() { // from class: O9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0392h.w(obj);
            }
        };
        this.onFirstMonthInstantiatedListener = new Ka.a() { // from class: O9.g
            @Override // Ka.a
            public final Object invoke() {
                return C0392h.x();
            }
        };
        this.calendarViewSet = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G w(Object obj) {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G x() {
        return p079za.G.a;
    }

    public void a(ViewGroup container, int position, Object view) {
        C1346t.f(container, "container");
        C1346t.f(view, "view");
        V.a(this.calendarViewSet).remove(view);
        container.removeView((View) view);
    }

    public int d() {
        return 6;
    }

    public int e(Object object) {
        C1346t.f(object, "object");
        return -2;
    }

    public Object h(ViewGroup container, int position) {
        C1346t.f(container, "container");
        this.targetCalendar.set(1, this.thisYear);
        this.targetCalendar.set(2, this.thisMonth + position);
        int i = this.targetCalendar.get(1);
        int i2 = this.targetCalendar.get(2);
        C0368i c0368i = new C0368i(this.context, null, 0, 6, null);
        c0368i.setOnClickDayListener(this.onClickDayListener);
        c0368i.f(i, i2, this.calendarType);
        container.addView(c0368i);
        if (position == 0) {
            this.onFirstMonthInstantiatedListener.invoke();
        }
        this.calendarViewSet.add(c0368i);
        return c0368i;
    }

    public boolean i(View view, Object object) {
        C1346t.f(view, "view");
        C1346t.f(object, "object");
        return C1346t.a(view, object);
    }

    public final Set<C0368i> v() {
        return this.calendarViewSet;
    }

    public final void y(Ka.l<Object, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickDayListener = lVar;
    }

    public final void z(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onFirstMonthInstantiatedListener = aVar;
    }
}
