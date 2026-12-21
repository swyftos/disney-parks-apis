package K8;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5737p;
import p311xa.f1;
import p311xa.s1;

/* JADX INFO: renamed from: K8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarDayView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u0000 ?2\u00020\u0001:\u0001\u0017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001fR\u001b\u0010%\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b$\u0010\u001fR0\u0010-\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\n0&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00104\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b0\u00101\"\u0004\b2\u00103R*\u00106\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b6\u00107\"\u0004\b8\u00103R*\u0010:\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00101\u001a\u0004\b:\u00107\"\u0004\b;\u00103R*\u0010>\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00101\u001a\u0004\b\u001d\u00107\"\u0004\b=\u00103¨\u0006@"}, d2 = {"LK8/g;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "e", "()V", "Ljava/util/Calendar;", "targetCalendar", "setDay", "(Ljava/util/Calendar;)V", "d", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/widget/TextView;", "a", "Lza/k;", "getDay", "()Landroid/widget/TextView;", "day", "Landroid/view/View;", "b", "getTodayHighlightView", "()Landroid/view/View;", "todayHighlightView", "c", "getSelectDayView", "selectDayView", "getUseDateView", "useDateView", "Lkotlin/Function1;", "", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "setOnClickDayListener", "(LKa/l;)V", "onClickDayListener", "", "value", "f", "Z", "setSelectedDay", "(Z)V", "isSelectedDay", "g", "isHoliday", "()Z", "setHoliday", "h", "isUsedDay", "setUsedDay", "i", "setEnableDay", "isEnableDay", "j", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0976g extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k day;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p337za.k todayHighlightView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p337za.k selectDayView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p337za.k useDateView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Ka.l<Object, p337za.G> onClickDayListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectedDay;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isHoliday;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isUsedDay;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isEnableDay;

    /* JADX INFO: renamed from: K8.g$b */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C0976g f4984b;

        /* JADX INFO: renamed from: K8.g$b$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f4985a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f4986b;

            public a(View view, b bVar) {
                this.f4985a = view;
                this.f4986b = bVar;
            }

            public final void a(Long l10) {
                this.f4985a.setOnClickListener(this.f4986b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p337za.G invoke(Long l10) {
                a(l10);
                return p337za.G.f62060a;
            }
        }

        public b(View view, C0976g c0976g) {
            this.f4983a = view;
            this.f4984b = c0976g;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f4983a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f4983a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f4983a, this)));
            if (this.f4984b.getIsEnableDay()) {
                this.f4984b.getOnClickDayListener().invoke(this.f4984b.getTag());
            }
        }
    }

    public /* synthetic */ C0976g(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G c(Object obj) {
        return p337za.G.f62060a;
    }

    private final void e() {
        p337za.q qVarA;
        if (!this.isEnableDay) {
            qVarA = p337za.w.a(Integer.valueOf(this.isHoliday ? R$color.o2_alpha50 : R$color.f37724b1), 0);
        } else if (this.isSelectedDay) {
            qVarA = p337za.w.a(Integer.valueOf(R$color.f37733w1), Integer.valueOf(R$drawable.background_selected_reservation_day));
        } else {
            qVarA = p337za.w.a(Integer.valueOf(this.isHoliday ? R$color.f37732o2 : R$color.f37725b3), Integer.valueOf(this.isHoliday ? R$drawable.background_not_selected_reservation_holiday_day : R$drawable.background_not_selected_reservation_day));
        }
        int iIntValue = ((Number) qVarA.a()).intValue();
        int iIntValue2 = ((Number) qVarA.b()).intValue();
        f1.d(getDay(), iIntValue);
        getUseDateView().setBackgroundResource(iIntValue2);
    }

    private final TextView getDay() {
        return (TextView) this.day.getValue();
    }

    private final View getSelectDayView() {
        return (View) this.selectDayView.getValue();
    }

    private final View getTodayHighlightView() {
        return (View) this.todayHighlightView.getValue();
    }

    private final View getUseDateView() {
        return (View) this.useDateView.getValue();
    }

    private final void setSelectedDay(boolean z10) {
        if (z10 == this.isSelectedDay) {
            return;
        }
        this.isSelectedDay = z10;
        getSelectDayView().setVisibility(z10 ? 0 : 8);
        e();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsEnableDay() {
        return this.isEnableDay;
    }

    public final void d() {
        setSelectedDay(!this.isSelectedDay);
    }

    public final Ka.l<Object, p337za.G> getOnClickDayListener() {
        return this.onClickDayListener;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(widthMeasureSpec)), View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(heightMeasureSpec)));
        setMeasuredDimension(size, size);
    }

    public final void setDay(Calendar targetCalendar) {
        C4448t.f(targetCalendar, "targetCalendar");
        getDay().setText(String.valueOf(targetCalendar.get(5)));
        Date time = targetCalendar.getTime();
        C4448t.e(time, "getTime(...)");
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        setTag(C5737p.m(time, context));
        Date time2 = targetCalendar.getTime();
        C4448t.e(time2, "getTime(...)");
        getTodayHighlightView().setVisibility(!C5737p.l(time2, new Date()) ? 4 : 0);
        setHoliday(targetCalendar.get(7) == 1);
    }

    public final void setEnableDay(boolean z10) {
        if (z10 == this.isEnableDay) {
            return;
        }
        this.isEnableDay = z10;
        e();
    }

    public final void setHoliday(boolean z10) {
        if (z10 == this.isHoliday) {
            return;
        }
        this.isHoliday = z10;
        e();
    }

    public final void setOnClickDayListener(Ka.l<Object, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickDayListener = lVar;
    }

    public final void setUsedDay(boolean z10) {
        if (z10 == this.isUsedDay) {
            return;
        }
        this.isUsedDay = z10;
        getUseDateView().setVisibility(z10 ? 0 : 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0976g(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.day = C4382l.e(this, R$id.text_day);
        this.todayHighlightView = C4382l.e(this, R$id.today_highlight_view);
        this.selectDayView = C4382l.e(this, R$id.view_select_day);
        this.useDateView = C4382l.e(this, R$id.use_date_view);
        this.onClickDayListener = new Ka.l() { // from class: K8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0976g.c(obj);
            }
        };
        this.isEnableDay = true;
        View.inflate(context, R$layout.custom_calendar_day, this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        setOnClickListener(new b(this, this));
        setLayoutParams(layoutParams);
    }
}
