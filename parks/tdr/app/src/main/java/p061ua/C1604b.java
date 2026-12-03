package p061ua;

import Ka.l;
import O7.I;
import U7.C1940p;
import U7.P0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;
import p079za.v;

/* JADX INFO: renamed from: ua.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InventoryCalendarDayView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\u0018\u0000 M2\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0010J\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010*\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b)\u0010'R\u001b\u0010,\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b+\u0010'R\u001b\u0010/\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010'R0\u00108\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u000e008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u00109\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010@\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010F\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\b-\u0010A\"\u0004\bE\u0010CR$\u0010I\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bG\u0010?\"\u0004\bH\u0010CR*\u0010K\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010?\u001a\u0004\bK\u0010A\"\u0004\bL\u0010C¨\u0006N"}, d2 = {"Lua/b;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "selected", "c", "(Z)I", "Lza/G;", "h", "()V", "LO7/I;", "inventory", "d", "(LO7/I;)Z", "Ljava/util/Calendar;", "targetCalendar", "setDay", "(Ljava/util/Calendar;)V", "g", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/widget/TextView;", "a", "Lza/k;", "getDay", "()Landroid/widget/TextView;", "day", "Landroid/view/View;", "b", "getSelectDayView", "()Landroid/view/View;", "selectDayView", "getInventoryView", "inventoryView", "getTodayHighlightView", "todayHighlightView", "e", "getUseDateView", "useDateView", "Lkotlin/Function1;", "", "f", "LKa/l;", "getOnClickDayListener", "()LKa/l;", "setOnClickDayListener", "(LKa/l;)V", "onClickDayListener", "value", "LO7/I;", "getInventory", "()LO7/I;", "setInventory", "(LO7/I;)V", "Z", "isUsedDay", "()Z", "setUsedDay", "(Z)V", "i", "setDateAfterToday", "isDateAfterToday", "j", "setSelectedDay", "isSelectedDay", "k", "isHoliday", "setHoliday", "l", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1604b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k day;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k selectDayView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k inventoryView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k todayHighlightView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final k useDateView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private l<Object, G> onClickDayListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private I inventory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isUsedDay;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isDateAfterToday;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isSelectedDay;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean isHoliday;

    /* JADX INFO: renamed from: ua.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InventoryCalendarDayView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class C0190b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[I.values().length];
            try {
                iArr[I.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[I.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[I.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: ua.b$c */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C1604b b;

        /* JADX INFO: renamed from: ua.b$c$a */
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

        public c(View view, C1604b c1604b) {
            this.a = view;
            this.b = c1604b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (this.b.getIsDateAfterToday()) {
                C1604b c1604b = this.b;
                if (c1604b.d(c1604b.getInventory())) {
                    this.b.getOnClickDayListener().invoke(this.b.getTag());
                }
            }
        }
    }

    public /* synthetic */ C1604b(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final int c(boolean selected) {
        I i = this.inventory;
        int i2 = i == null ? -1 : C0190b.a[i.ordinal()];
        if (i2 == 1) {
            return selected ? R.drawable.ic_icon_calendar_open_white : R.drawable.ic_icon_calendar_open_blue;
        }
        if (i2 != 2) {
            return i2 != 3 ? R.drawable.ic_icon_calendar_dash_inactive_gray : R.drawable.ic_icon_calendar_close_inactive_gray;
        }
        return selected ? R.drawable.ic_icon_calendar_remaining_white : R.drawable.ic_icon_calendar_remaining_blue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d(I inventory) {
        return inventory == I.b || inventory == I.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f(Object obj) {
        return G.a;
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
            vVar = new v(Integer.valueOf(this.isHoliday ? R.color.o2_alpha50 : R.color.g3), 0, 0);
        } else if (!d(this.inventory)) {
            vVar = new v(Integer.valueOf(this.isHoliday ? R.color.o2 : R.color.g3), Integer.valueOf(R.drawable.background_reservation_disable_day), Integer.valueOf(c(false)));
        } else if (this.isSelectedDay) {
            vVar = new v(Integer.valueOf(R.color.w1), Integer.valueOf(R.drawable.background_selected_reservation_day), Integer.valueOf(c(this.isSelectedDay)));
        } else {
            vVar = new v(Integer.valueOf(this.isHoliday ? R.color.o2 : R.color.b3), Integer.valueOf(this.isHoliday ? R.drawable.background_not_selected_reservation_holiday_day : R.drawable.background_not_selected_reservation_day), Integer.valueOf(c(this.isSelectedDay)));
        }
        int iIntValue = ((Number) vVar.a()).intValue();
        int iIntValue2 = ((Number) vVar.b()).intValue();
        int iIntValue3 = ((Number) vVar.c()).intValue();
        d1.d(getDay(), iIntValue);
        getUseDateView().setBackgroundResource(iIntValue2);
        getInventoryView().setBackgroundResource(iIntValue3);
    }

    private final void setSelectedDay(boolean z) {
        if (z == this.isSelectedDay) {
            return;
        }
        this.isSelectedDay = z;
        getSelectDayView().setVisibility(z ? 0 : 8);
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
        int i = (int) (size * 1.6f);
        int i2 = R.dimen.inventory_calendar_day_min_height;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        int iC = P0.c(i2, context);
        if (i < iC) {
            i = iC;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(i, mode2));
        setMeasuredDimension(size, i);
    }

    public final void setDateAfterToday(boolean z) {
        if (z == this.isDateAfterToday) {
            return;
        }
        this.isDateAfterToday = z;
        h();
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
        View inventoryView = getInventoryView();
        Date time3 = targetCalendar.getTime();
        C1346t.e(time3, "getTime(...)");
        inventoryView.setVisibility(C1940p.e(time3, new Date()) ? 4 : 0);
        setHoliday(targetCalendar.get(7) == 1);
    }

    public final void setHoliday(boolean z) {
        if (z == this.isHoliday) {
            return;
        }
        this.isHoliday = z;
        h();
    }

    public final void setInventory(I i) {
        if (i == this.inventory) {
            return;
        }
        this.inventory = i;
        h();
    }

    public final void setOnClickDayListener(l<Object, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickDayListener = lVar;
    }

    public final void setUsedDay(boolean z) {
        if (z == this.isUsedDay) {
            return;
        }
        this.isUsedDay = z;
        getUseDateView().setVisibility(z ? 0 : 8);
        h();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1604b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.day = C1287j.e(this, R.id.day_text);
        this.selectDayView = C1287j.e(this, R.id.select_day_view);
        this.inventoryView = C1287j.e(this, R.id.inventory_view);
        this.todayHighlightView = C1287j.e(this, R.id.today_highlight_view);
        this.useDateView = C1287j.e(this, R.id.use_date_view);
        this.onClickDayListener = new l() { // from class: ua.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1604b.f(obj);
            }
        };
        this.isDateAfterToday = true;
        View.inflate(context, R.layout.custom_inventory_calendar_day, this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        setOnClickListener(new c(this, this));
        setLayoutParams(layoutParams);
    }
}
