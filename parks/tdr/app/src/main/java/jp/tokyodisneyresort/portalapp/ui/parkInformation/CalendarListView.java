package jp.tokyodisneyresort.portalapp.ui.parkInformation;

import Ka.a;
import Ka.l;
import Ka.q;
import O9.C0392h;
import U7.P0;
import U7.q1;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.CalendarListView;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.h1;

/* JADX INFO: compiled from: CalendarListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010$R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010$R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010$RF\u00109\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u000b002\u0014\u00102\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u000b008\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R:\u0010I\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/parkInformation/CalendarListView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "position", "Lza/G;", "setCalendarTitleWithMonth", "(I)V", "setViewHeight", "targetHeight", "n", "l", "()V", "Ljava/util/Date;", "targetDate", "m", "(Ljava/util/Date;)V", "Lx7/h1;", "a", "Lx7/h1;", "binding", "LO9/h;", "b", "LO9/h;", "getPagerAdapter", "()LO9/h;", "setPagerAdapter", "(LO9/h;)V", "pagerAdapter", "c", "I", "thisYear", "d", "thisMonth", "e", "calendarWeekTitleLayoutHeight", "f", "calendarDayViewHeight", "g", "calendarViewPadding", "h", "calendarType", "Lkotlin/Function1;", "", "value", "i", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "setOnClickDayListener", "(LKa/l;)V", "onClickDayListener", "Lkotlin/Function0;", "j", "LKa/a;", "getOnFirstMonthInstantiatedListener", "()LKa/a;", "setOnFirstMonthInstantiatedListener", "(LKa/a;)V", "onFirstMonthInstantiatedListener", "Lkotlin/Function3;", "k", "LKa/q;", "getOnClickCalendarHeaderListener", "()LKa/q;", "setOnClickCalendarHeaderListener", "(LKa/q;)V", "onClickCalendarHeaderListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class CalendarListView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final h1 binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private C0392h pagerAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int thisYear;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int thisMonth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int calendarWeekTitleLayoutHeight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int calendarDayViewHeight;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int calendarViewPadding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int calendarType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private l<Object, G> onClickDayListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private a<G> onFirstMonthInstantiatedListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private q<? super Integer, ? super Integer, ? super Integer, G> onClickCalendarHeaderListener;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ CalendarListView b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public c(View view, CalendarListView calendarListView) {
            this.a = view;
            this.b = calendarListView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.getOnClickCalendarHeaderListener().invoke(Integer.valueOf(this.b.thisYear), Integer.valueOf(this.b.thisMonth), Integer.valueOf(this.b.binding.w.getCurrentItem()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CalendarListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f(CalendarListView calendarListView) {
        calendarListView.onFirstMonthInstantiatedListener.invoke();
        return G.a;
    }

    private final void l() {
        Point point = new Point();
        Context context = getContext();
        C1346t.d(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getRealSize(point);
        int i = R.dimen.calendar_view_padding;
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        int iC = P0.c(i, context2);
        this.calendarViewPadding = iC;
        int i2 = point.x;
        int i3 = R.dimen.calendar_list_view_padding;
        Context context3 = getContext();
        C1346t.e(context3, "getContext(...)");
        int iC2 = (i2 - ((iC + P0.c(i3, context3)) * 2)) / 7;
        int i4 = R.dimen.calendar_view_week_title_layout_height;
        Context context4 = getContext();
        C1346t.e(context4, "getContext(...)");
        this.calendarWeekTitleLayoutHeight = P0.c(i4, context4);
        if (this.calendarType != 0) {
            int i5 = R.dimen.inventory_calendar_day_min_height;
            Context context5 = getContext();
            C1346t.e(context5, "getContext(...)");
            int iC3 = P0.c(i5, context5);
            iC2 = (int) (iC2 * 1.6f);
            if (iC2 < iC3) {
                iC2 = iC3;
            }
        }
        this.calendarDayViewHeight = iC2;
    }

    private final void n(int targetHeight) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.binding.w.getLayoutParams().height, targetHeight);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: O9.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CalendarListView.o(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(CalendarListView calendarListView, ValueAnimator valueAnimator) {
        C1346t.f(valueAnimator, "valueAnimator");
        ViewGroup.LayoutParams layoutParams = calendarListView.binding.w.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        C1346t.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        calendarListView.binding.w.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p(int i, int i2, int i3) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(Object obj) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCalendarTitleWithMonth(int position) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(5, 1);
        calendar.set(1, this.thisYear);
        calendar.set(2, this.thisMonth + position);
        TextView textView = this.binding.x;
        Date time = calendar.getTime();
        C1346t.e(time, "getTime(...)");
        String string = getContext().getString(R.string.label_date_format_12);
        C1346t.e(string, "getString(...)");
        textView.setText(M.a(time, string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setViewHeight(int position) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        calendar.set(2, calendar.get(2) + position);
        calendar.set(5, calendar.getActualMaximum(5));
        n((calendar.get(4) * this.calendarDayViewHeight) + this.calendarWeekTitleLayoutHeight + this.calendarViewPadding);
    }

    public final q<Integer, Integer, Integer, G> getOnClickCalendarHeaderListener() {
        return this.onClickCalendarHeaderListener;
    }

    public final l<Object, G> getOnClickDayListener() {
        return this.onClickDayListener;
    }

    public final a<G> getOnFirstMonthInstantiatedListener() {
        return this.onFirstMonthInstantiatedListener;
    }

    public final C0392h getPagerAdapter() {
        return this.pagerAdapter;
    }

    public final void m(Date targetDate) {
        C1346t.f(targetDate, "targetDate");
        int i = (this.thisYear * 12) + this.thisMonth;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(targetDate);
        int i2 = ((calendar.get(1) * 12) + calendar.get(2)) - i;
        if (i2 < 0 || i2 >= this.pagerAdapter.d() || i2 == this.binding.w.getCurrentItem()) {
            return;
        }
        this.binding.w.M(i2, true);
    }

    public final void setOnClickCalendarHeaderListener(q<? super Integer, ? super Integer, ? super Integer, G> qVar) {
        C1346t.f(qVar, "<set-?>");
        this.onClickCalendarHeaderListener = qVar;
    }

    public final void setOnClickDayListener(l<Object, G> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.onClickDayListener, value)) {
            return;
        }
        this.onClickDayListener = value;
        this.pagerAdapter.y(value);
    }

    public final void setOnFirstMonthInstantiatedListener(a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onFirstMonthInstantiatedListener = aVar;
    }

    public final void setPagerAdapter(C0392h c0392h) {
        C1346t.f(c0392h, "<set-?>");
        this.pagerAdapter = c0392h;
    }

    public /* synthetic */ CalendarListView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        h1 h1VarD = h1.D(LayoutInflater.from(context), this, true);
        C1346t.e(h1VarD, "inflate(...)");
        this.binding = h1VarD;
        this.thisYear = Calendar.getInstance().get(1);
        this.thisMonth = Calendar.getInstance().get(2);
        this.onClickDayListener = new l() { // from class: O9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CalendarListView.q(obj);
            }
        };
        this.onFirstMonthInstantiatedListener = new a() { // from class: O9.c
            @Override // Ka.a
            public final Object invoke() {
                return CalendarListView.r();
            }
        };
        this.onClickCalendarHeaderListener = new q() { // from class: O9.d
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CalendarListView.p(((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CalendarListView);
        C1346t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.calendarType = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarListView_type, 0);
        typedArrayObtainStyledAttributes.recycle();
        l();
        setOrientation(1);
        C0392h c0392h = new C0392h(context, this.calendarType);
        this.pagerAdapter = c0392h;
        c0392h.z(new a() { // from class: O9.e
            @Override // Ka.a
            public final Object invoke() {
                return CalendarListView.f(this.a);
            }
        });
        ViewPager viewPager = h1VarD.w;
        viewPager.setAdapter(this.pagerAdapter);
        viewPager.setOffscreenPageLimit(6);
        C1346t.c(viewPager);
        viewPager.c(new b());
        TextView title = h1VarD.x;
        C1346t.e(title, "title");
        title.setOnClickListener(new c(title, this));
        setViewHeight(0);
        setCalendarTitleWithMonth(0);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/parkInformation/CalendarListView$b", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements ViewPager.j {
        public b() {
        }

        public void f(int position) {
            CalendarListView.this.setViewHeight(position);
            CalendarListView.this.setCalendarTitleWithMonth(position);
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
