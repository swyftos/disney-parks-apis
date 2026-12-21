package jp.tokyodisneyresort.portalapp.ui.parkInformation;

import Ka.a;
import Ka.l;
import Ka.q;
import N9.C1666h;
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
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$styleable;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.CalendarListView;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4942f1;
import p311xa.R0;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: CalendarListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010$R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010$R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010$RF\u00109\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u000b002\u0014\u00102\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u000b008\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R:\u0010I\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/parkInformation/CalendarListView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "position", "Lza/G;", "setCalendarTitleWithMonth", "(I)V", "setViewHeight", "targetHeight", "n", "l", "()V", "Ljava/util/Date;", "targetDate", "m", "(Ljava/util/Date;)V", "Lt7/f1;", "a", "Lt7/f1;", "binding", "LN9/h;", "b", "LN9/h;", "getPagerAdapter", "()LN9/h;", "setPagerAdapter", "(LN9/h;)V", "pagerAdapter", "c", "I", "thisYear", "d", "thisMonth", "e", "calendarWeekTitleLayoutHeight", "f", "calendarDayViewHeight", "g", "calendarViewPadding", "h", "calendarType", "Lkotlin/Function1;", "", "value", "i", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "setOnClickDayListener", "(LKa/l;)V", "onClickDayListener", "Lkotlin/Function0;", "j", "LKa/a;", "getOnFirstMonthInstantiatedListener", "()LKa/a;", "setOnFirstMonthInstantiatedListener", "(LKa/a;)V", "onFirstMonthInstantiatedListener", "Lkotlin/Function3;", "k", "LKa/q;", "getOnClickCalendarHeaderListener", "()LKa/q;", "setOnClickCalendarHeaderListener", "(LKa/q;)V", "onClickCalendarHeaderListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalendarListView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4942f1 binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private C1666h pagerAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int thisYear;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int thisMonth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int calendarWeekTitleLayoutHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int calendarDayViewHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int calendarViewPadding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int calendarType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private l<Object, G> onClickDayListener;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private a<G> onFirstMonthInstantiatedListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private q<? super Integer, ? super Integer, ? super Integer, G> onClickCalendarHeaderListener;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CalendarListView f45758b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45759a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f45760b;

            public a(View view, c cVar) {
                this.f45759a = view;
                this.f45760b = cVar;
            }

            public final void a(Long l10) {
                this.f45759a.setOnClickListener(this.f45760b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, CalendarListView calendarListView) {
            this.f45757a = view;
            this.f45758b = calendarListView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45757a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45757a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45757a, this)));
            this.f45758b.getOnClickCalendarHeaderListener().invoke(Integer.valueOf(this.f45758b.thisYear), Integer.valueOf(this.f45758b.thisMonth), Integer.valueOf(this.f45758b.binding.f53364w.getCurrentItem()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CalendarListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f(CalendarListView calendarListView) {
        calendarListView.onFirstMonthInstantiatedListener.invoke();
        return G.f62060a;
    }

    private final void l() {
        Point point = new Point();
        Context context = getContext();
        C4448t.d(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getRealSize(point);
        int i10 = R$dimen.calendar_view_padding;
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        int iC = R0.c(i10, context2);
        this.calendarViewPadding = iC;
        int i11 = point.x;
        int i12 = R$dimen.calendar_list_view_padding;
        Context context3 = getContext();
        C4448t.e(context3, "getContext(...)");
        int iC2 = (i11 - ((iC + R0.c(i12, context3)) * 2)) / 7;
        int i13 = R$dimen.calendar_view_week_title_layout_height;
        Context context4 = getContext();
        C4448t.e(context4, "getContext(...)");
        this.calendarWeekTitleLayoutHeight = R0.c(i13, context4);
        if (this.calendarType != 0) {
            int i14 = R$dimen.inventory_calendar_day_min_height;
            Context context5 = getContext();
            C4448t.e(context5, "getContext(...)");
            int iC3 = R0.c(i14, context5);
            iC2 = (int) (iC2 * 1.6f);
            if (iC2 < iC3) {
                iC2 = iC3;
            }
        }
        this.calendarDayViewHeight = iC2;
    }

    private final void n(int targetHeight) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.binding.f53364w.getLayoutParams().height, targetHeight);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: N9.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CalendarListView.o(this.f9323a, valueAnimator);
            }
        });
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(CalendarListView calendarListView, ValueAnimator valueAnimator) {
        C4448t.f(valueAnimator, "valueAnimator");
        ViewGroup.LayoutParams layoutParams = calendarListView.binding.f53364w.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        C4448t.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        calendarListView.binding.f53364w.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p(int i10, int i11, int i12) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(Object obj) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCalendarTitleWithMonth(int position) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(5, 1);
        calendar.set(1, this.thisYear);
        calendar.set(2, this.thisMonth + position);
        TextView textView = this.binding.f53365x;
        Date time = calendar.getTime();
        C4448t.e(time, "getTime(...)");
        String string = getContext().getString(R$string.label_date_format_12);
        C4448t.e(string, "getString(...)");
        textView.setText(O.a(time, string));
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

    public final C1666h getPagerAdapter() {
        return this.pagerAdapter;
    }

    public final void m(Date targetDate) {
        C4448t.f(targetDate, "targetDate");
        int i10 = (this.thisYear * 12) + this.thisMonth;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(targetDate);
        int i11 = ((calendar.get(1) * 12) + calendar.get(2)) - i10;
        if (i11 < 0 || i11 >= this.pagerAdapter.d() || i11 == this.binding.f53364w.getCurrentItem()) {
            return;
        }
        this.binding.f53364w.M(i11, true);
    }

    public final void setOnClickCalendarHeaderListener(q<? super Integer, ? super Integer, ? super Integer, G> qVar) {
        C4448t.f(qVar, "<set-?>");
        this.onClickCalendarHeaderListener = qVar;
    }

    public final void setOnClickDayListener(l<Object, G> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.onClickDayListener, value)) {
            return;
        }
        this.onClickDayListener = value;
        this.pagerAdapter.y(value);
    }

    public final void setOnFirstMonthInstantiatedListener(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onFirstMonthInstantiatedListener = aVar;
    }

    public final void setPagerAdapter(C1666h c1666h) {
        C4448t.f(c1666h, "<set-?>");
        this.pagerAdapter = c1666h;
    }

    public /* synthetic */ CalendarListView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        AbstractC4942f1 abstractC4942f1D = AbstractC4942f1.D(LayoutInflater.from(context), this, true);
        C4448t.e(abstractC4942f1D, "inflate(...)");
        this.binding = abstractC4942f1D;
        this.thisYear = Calendar.getInstance().get(1);
        this.thisMonth = Calendar.getInstance().get(2);
        this.onClickDayListener = new l() { // from class: N9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CalendarListView.q(obj);
            }
        };
        this.onFirstMonthInstantiatedListener = new a() { // from class: N9.c
            @Override // Ka.a
            public final Object invoke() {
                return CalendarListView.r();
            }
        };
        this.onClickCalendarHeaderListener = new q() { // from class: N9.d
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CalendarListView.p(((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CalendarListView);
        C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.calendarType = typedArrayObtainStyledAttributes.getInt(R$styleable.CalendarListView_type, 0);
        typedArrayObtainStyledAttributes.recycle();
        l();
        setOrientation(1);
        C1666h c1666h = new C1666h(context, this.calendarType);
        this.pagerAdapter = c1666h;
        c1666h.z(new a() { // from class: N9.e
            @Override // Ka.a
            public final Object invoke() {
                return CalendarListView.f(this.f9324a);
            }
        });
        ViewPager viewPager = abstractC4942f1D.f53364w;
        viewPager.setAdapter(this.pagerAdapter);
        viewPager.setOffscreenPageLimit(6);
        C4448t.c(viewPager);
        viewPager.c(new b());
        TextView title = abstractC4942f1D.f53365x;
        C4448t.e(title, "title");
        title.setOnClickListener(new c(title, this));
        setViewHeight(0);
        setCalendarTitleWithMonth(0);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/parkInformation/CalendarListView$b", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements ViewPager.j {
        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void f(int position) {
            CalendarListView.this.setViewHeight(position);
            CalendarListView.this.setCalendarTitleWithMonth(position);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void e(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
