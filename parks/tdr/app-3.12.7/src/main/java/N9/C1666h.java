package N9;

import K8.C0978i;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.V;

/* JADX INFO: renamed from: N9.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 @2\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010\u0015R\u001c\u0010$\u001a\n \"*\u0004\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR0\u0010/\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00160)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00106\u001a\b\u0012\u0004\u0012\u00020\u0016008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u0010?\u001a\b\u0012\u0004\u0012\u000208078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006A"}, d2 = {"LN9/h;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "", "calendarType", "<init>", "(Landroid/content/Context;I)V", "Landroid/view/ViewGroup;", "container", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "I", "getCalendarType", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "Ljava/util/Calendar;", "targetCalendar", "f", "thisYear", "g", "thisMonth", "Lkotlin/Function1;", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "y", "(LKa/l;)V", "onClickDayListener", "Lkotlin/Function0;", "LKa/a;", "getOnFirstMonthInstantiatedListener", "()LKa/a;", "z", "(LKa/a;)V", "onFirstMonthInstantiatedListener", "", "LK8/i;", "j", "Ljava/util/Set;", "v", "()Ljava/util/Set;", "setCalendarViewSet", "(Ljava/util/Set;)V", "calendarViewSet", "k", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1666h extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int calendarType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Calendar targetCalendar;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int thisYear;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int thisMonth;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Ka.l<Object, p337za.G> onClickDayListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onFirstMonthInstantiatedListener;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Set<C0978i> calendarViewSet;

    public C1666h(Context context, int i10) {
        C4448t.f(context, "context");
        this.context = context;
        this.calendarType = i10;
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        this.targetCalendar = calendar;
        this.thisYear = calendar.get(1);
        this.thisMonth = calendar.get(2);
        this.onClickDayListener = new Ka.l() { // from class: N9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1666h.w(obj);
            }
        };
        this.onFirstMonthInstantiatedListener = new Ka.a() { // from class: N9.g
            @Override // Ka.a
            public final Object invoke() {
                return C1666h.x();
            }
        };
        this.calendarViewSet = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G w(Object obj) {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G x() {
        return p337za.G.f62060a;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup container, int position, Object view) {
        C4448t.f(container, "container");
        C4448t.f(view, "view");
        V.a(this.calendarViewSet).remove(view);
        container.removeView((View) view);
    }

    @Override // androidx.viewpager.widget.a
    public int d() {
        return 6;
    }

    @Override // androidx.viewpager.widget.a
    public int e(Object object) {
        C4448t.f(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object h(ViewGroup container, int position) {
        C4448t.f(container, "container");
        this.targetCalendar.set(1, this.thisYear);
        this.targetCalendar.set(2, this.thisMonth + position);
        int i10 = this.targetCalendar.get(1);
        int i11 = this.targetCalendar.get(2);
        C0978i c0978i = new C0978i(this.context, null, 0, 6, null);
        c0978i.setOnClickDayListener(this.onClickDayListener);
        c0978i.f(i10, i11, this.calendarType);
        container.addView(c0978i);
        if (position == 0) {
            this.onFirstMonthInstantiatedListener.invoke();
        }
        this.calendarViewSet.add(c0978i);
        return c0978i;
    }

    @Override // androidx.viewpager.widget.a
    public boolean i(View view, Object object) {
        C4448t.f(view, "view");
        C4448t.f(object, "object");
        return C4448t.a(view, object);
    }

    public final Set<C0978i> v() {
        return this.calendarViewSet;
    }

    public final void y(Ka.l<Object, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickDayListener = lVar;
    }

    public final void z(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onFirstMonthInstantiatedListener = aVar;
    }
}
