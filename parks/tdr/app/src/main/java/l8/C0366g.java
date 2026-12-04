package L8;

import U7.C1940p;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: L8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarDayView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u0000 ?2\u00020\u0001:\u0001\u0017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001fR\u001b\u0010%\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b$\u0010\u001fR0\u0010-\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\n0&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00104\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b0\u00101\"\u0004\b2\u00103R*\u00106\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b6\u00107\"\u0004\b8\u00103R*\u0010:\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00101\u001a\u0004\b:\u00107\"\u0004\b;\u00103R*\u0010>\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00101\u001a\u0004\b\u001d\u00107\"\u0004\b=\u00103¨\u0006@"}, d2 = {"LL8/g;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "e", "()V", "Ljava/util/Calendar;", "targetCalendar", "setDay", "(Ljava/util/Calendar;)V", "d", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/widget/TextView;", "a", "Lza/k;", "getDay", "()Landroid/widget/TextView;", "day", "Landroid/view/View;", "b", "getTodayHighlightView", "()Landroid/view/View;", "todayHighlightView", "c", "getSelectDayView", "selectDayView", "getUseDateView", "useDateView", "Lkotlin/Function1;", "", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "setOnClickDayListener", "(LKa/l;)V", "onClickDayListener", "", "value", "f", "Z", "setSelectedDay", "(Z)V", "isSelectedDay", "g", "isHoliday", "()Z", "setHoliday", "h", "isUsedDay", "setUsedDay", "i", "setEnableDay", "isEnableDay", "j", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0366g extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p079za.k day;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p079za.k todayHighlightView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p079za.k selectDayView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p079za.k useDateView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Ka.l<Object, p079za.G> onClickDayListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isSelectedDay;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isHoliday;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isUsedDay;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isEnableDay;

    /* JADX INFO: renamed from: L8.g$b */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C0366g b;

        /* JADX INFO: renamed from: L8.g$b$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public b(View view, C0366g c0366g) {
            this.a = view;
            this.b = c0366g;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            if (this.b.getIsEnableDay()) {
                this.b.getOnClickDayListener().invoke(this.b.getTag());
            }
        }
    }

    public /* synthetic */ C0366g(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G c(Object obj) {
        return p079za.G.a;
    }

    private final void e() {
        p079za.q qVarA;
        if (!this.isEnableDay) {
            qVarA = p079za.w.a(Integer.valueOf(this.isHoliday ? R.color.o2_alpha50 : R.color.b1), 0);
        } else if (this.isSelectedDay) {
            qVarA = p079za.w.a(Integer.valueOf(R.color.w1), Integer.valueOf(R.drawable.background_selected_reservation_day));
        } else {
            qVarA = p079za.w.a(Integer.valueOf(this.isHoliday ? R.color.o2 : R.color.b3), Integer.valueOf(this.isHoliday ? R.drawable.background_not_selected_reservation_holiday_day : R.drawable.background_not_selected_reservation_day));
        }
        int iIntValue = ((Number) qVarA.a()).intValue();
        int iIntValue2 = ((Number) qVarA.b()).intValue();
        d1.d(getDay(), iIntValue);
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

    private final void setSelectedDay(boolean z) {
        if (z == this.isSelectedDay) {
            return;
        }
        this.isSelectedDay = z;
        getSelectDayView().setVisibility(z ? 0 : 8);
        e();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsEnableDay() {
        return this.isEnableDay;
    }

    public final void d() {
        setSelectedDay(!this.isSelectedDay);
    }

    public final Ka.l<Object, p079za.G> getOnClickDayListener() {
        return this.onClickDayListener;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(widthMeasureSpec)), View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(heightMeasureSpec)));
        setMeasuredDimension(size, size);
    }

    public final void setDay(Calendar targetCalendar) {
        C1346t.f(targetCalendar, "targetCalendar");
        getDay().setText(String.valueOf(targetCalendar.get(5)));
        Date time = targetCalendar.getTime();
        C1346t.e(time, "getTime(...)");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        setTag(C1940p.m(time, context));
        Date time2 = targetCalendar.getTime();
        C1346t.e(time2, "getTime(...)");
        getTodayHighlightView().setVisibility(!C1940p.l(time2, new Date()) ? 4 : 0);
        setHoliday(targetCalendar.get(7) == 1);
    }

    public final void setEnableDay(boolean z) {
        if (z == this.isEnableDay) {
            return;
        }
        this.isEnableDay = z;
        e();
    }

    public final void setHoliday(boolean z) {
        if (z == this.isHoliday) {
            return;
        }
        this.isHoliday = z;
        e();
    }

    public final void setOnClickDayListener(Ka.l<Object, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickDayListener = lVar;
    }

    public final void setUsedDay(boolean z) {
        if (z == this.isUsedDay) {
            return;
        }
        this.isUsedDay = z;
        getUseDateView().setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0366g(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.day = C1287j.e(this, R.id.text_day);
        this.todayHighlightView = C1287j.e(this, R.id.today_highlight_view);
        this.selectDayView = C1287j.e(this, R.id.view_select_day);
        this.useDateView = C1287j.e(this, R.id.use_date_view);
        this.onClickDayListener = new Ka.l() { // from class: L8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0366g.c(obj);
            }
        };
        this.isEnableDay = true;
        View.inflate(context, R.layout.custom_calendar_day, this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        setOnClickListener(new b(this, this));
        setLayoutParams(layoutParams);
    }
}
