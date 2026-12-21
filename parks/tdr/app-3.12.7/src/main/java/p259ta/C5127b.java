package p259ta;

import Ka.l;
import L7.I;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5737p;
import p311xa.R0;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.v;

/* JADX INFO: renamed from: ta.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InventoryCalendarDayView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\u0018\u0000 M2\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0010J\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010*\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b)\u0010'R\u001b\u0010,\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b+\u0010'R\u001b\u0010/\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010'R0\u00108\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u000e008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u00109\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010@\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010F\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\b-\u0010A\"\u0004\bE\u0010CR$\u0010I\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bG\u0010?\"\u0004\bH\u0010CR*\u0010K\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010?\u001a\u0004\bK\u0010A\"\u0004\bL\u0010C¨\u0006N"}, d2 = {"Lta/b;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "selected", "c", "(Z)I", "Lza/G;", "h", "()V", "LL7/I;", "inventory", "d", "(LL7/I;)Z", "Ljava/util/Calendar;", "targetCalendar", "setDay", "(Ljava/util/Calendar;)V", "g", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/widget/TextView;", "a", "Lza/k;", "getDay", "()Landroid/widget/TextView;", "day", "Landroid/view/View;", "b", "getSelectDayView", "()Landroid/view/View;", "selectDayView", "getInventoryView", "inventoryView", "getTodayHighlightView", "todayHighlightView", "e", "getUseDateView", "useDateView", "Lkotlin/Function1;", "", "f", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "setOnClickDayListener", "(LKa/l;)V", "onClickDayListener", "value", "LL7/I;", "getInventory", "()LL7/I;", "setInventory", "(LL7/I;)V", "Z", "isUsedDay", "()Z", "setUsedDay", "(Z)V", "i", "setDateAfterToday", "isDateAfterToday", "j", "setSelectedDay", "isSelectedDay", "k", "isHoliday", "setHoliday", "l", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5127b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k day;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k selectDayView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k inventoryView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k todayHighlightView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k useDateView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l<Object, G> onClickDayListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private I inventory;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isUsedDay;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isDateAfterToday;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectedDay;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isHoliday;

    /* JADX INFO: renamed from: ta.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InventoryCalendarDayView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0501b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f54528a;

        static {
            int[] iArr = new int[I.values().length];
            try {
                iArr[I.IN_STOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[I.ONLY_A_FEW_REMAINING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[I.OUT_OF_STOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f54528a = iArr;
        }
    }

    /* JADX INFO: renamed from: ta.b$c */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f54529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C5127b f54530b;

        /* JADX INFO: renamed from: ta.b$c$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f54531a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f54532b;

            public a(View view, c cVar) {
                this.f54531a = view;
                this.f54532b = cVar;
            }

            public final void a(Long l10) {
                this.f54531a.setOnClickListener(this.f54532b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, C5127b c5127b) {
            this.f54529a = view;
            this.f54530b = c5127b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f54529a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f54529a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f54529a, this)));
            if (this.f54530b.getIsDateAfterToday()) {
                C5127b c5127b = this.f54530b;
                if (c5127b.d(c5127b.getInventory())) {
                    this.f54530b.getOnClickDayListener().invoke(this.f54530b.getTag());
                }
            }
        }
    }

    public /* synthetic */ C5127b(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final int c(boolean selected) {
        I i10 = this.inventory;
        int i11 = i10 == null ? -1 : C0501b.f54528a[i10.ordinal()];
        if (i11 == 1) {
            return selected ? R$drawable.ic_icon_calendar_open_white : R$drawable.ic_icon_calendar_open_blue;
        }
        if (i11 != 2) {
            return i11 != 3 ? R$drawable.ic_icon_calendar_dash_inactive_gray : R$drawable.ic_icon_calendar_close_inactive_gray;
        }
        return selected ? R$drawable.ic_icon_calendar_remaining_white : R$drawable.ic_icon_calendar_remaining_blue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d(I inventory) {
        return inventory == I.IN_STOCK || inventory == I.ONLY_A_FEW_REMAINING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f(Object obj) {
        return G.f62060a;
    }

    private final TextView getDay() {
        return (TextView) this.day.getValue();
    }

    private final View getInventoryView() {
        return (View) this.inventoryView.getValue();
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

    private final void h() {
        v vVar;
        if (!this.isDateAfterToday) {
            vVar = new v(Integer.valueOf(this.isHoliday ? R$color.o2_alpha50 : R$color.f37729g3), 0, 0);
        } else if (!d(this.inventory)) {
            vVar = new v(Integer.valueOf(this.isHoliday ? R$color.f37732o2 : R$color.f37729g3), Integer.valueOf(R$drawable.background_reservation_disable_day), Integer.valueOf(c(false)));
        } else if (this.isSelectedDay) {
            vVar = new v(Integer.valueOf(R$color.f37733w1), Integer.valueOf(R$drawable.background_selected_reservation_day), Integer.valueOf(c(this.isSelectedDay)));
        } else {
            vVar = new v(Integer.valueOf(this.isHoliday ? R$color.f37732o2 : R$color.f37725b3), Integer.valueOf(this.isHoliday ? R$drawable.background_not_selected_reservation_holiday_day : R$drawable.background_not_selected_reservation_day), Integer.valueOf(c(this.isSelectedDay)));
        }
        int iIntValue = ((Number) vVar.a()).intValue();
        int iIntValue2 = ((Number) vVar.b()).intValue();
        int iIntValue3 = ((Number) vVar.c()).intValue();
        f1.d(getDay(), iIntValue);
        getUseDateView().setBackgroundResource(iIntValue2);
        getInventoryView().setBackgroundResource(iIntValue3);
    }

    private final void setSelectedDay(boolean z10) {
        if (z10 == this.isSelectedDay) {
            return;
        }
        this.isSelectedDay = z10;
        getSelectDayView().setVisibility(z10 ? 0 : 8);
        h();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsDateAfterToday() {
        return this.isDateAfterToday;
    }

    public final void g() {
        setSelectedDay(!this.isSelectedDay);
    }

    public final I getInventory() {
        return this.inventory;
    }

    public final l<Object, G> getOnClickDayListener() {
        return this.onClickDayListener;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int i10 = (int) (size * 1.6f);
        int i11 = R$dimen.inventory_calendar_day_min_height;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        int iC = R0.c(i11, context);
        if (i10 < iC) {
            i10 = iC;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(i10, mode2));
        setMeasuredDimension(size, i10);
    }

    public final void setDateAfterToday(boolean z10) {
        if (z10 == this.isDateAfterToday) {
            return;
        }
        this.isDateAfterToday = z10;
        h();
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
        View inventoryView = getInventoryView();
        Date time3 = targetCalendar.getTime();
        C4448t.e(time3, "getTime(...)");
        inventoryView.setVisibility(C5737p.e(time3, new Date()) ? 4 : 0);
        setHoliday(targetCalendar.get(7) == 1);
    }

    public final void setHoliday(boolean z10) {
        if (z10 == this.isHoliday) {
            return;
        }
        this.isHoliday = z10;
        h();
    }

    public final void setInventory(I i10) {
        if (i10 == this.inventory) {
            return;
        }
        this.inventory = i10;
        h();
    }

    public final void setOnClickDayListener(l<Object, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickDayListener = lVar;
    }

    public final void setUsedDay(boolean z10) {
        if (z10 == this.isUsedDay) {
            return;
        }
        this.isUsedDay = z10;
        getUseDateView().setVisibility(z10 ? 0 : 8);
        h();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5127b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.day = C4382l.e(this, R$id.day_text);
        this.selectDayView = C4382l.e(this, R$id.select_day_view);
        this.inventoryView = C4382l.e(this, R$id.inventory_view);
        this.todayHighlightView = C4382l.e(this, R$id.today_highlight_view);
        this.useDateView = C4382l.e(this, R$id.use_date_view);
        this.onClickDayListener = new l() { // from class: ta.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5127b.f(obj);
            }
        };
        this.isDateAfterToday = true;
        View.inflate(context, R$layout.custom_inventory_calendar_day, this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        setOnClickListener(new c(this, this));
        setLayoutParams(layoutParams);
    }
}
