package jp.tokyodisneyresort.portalapp.ui.common;

import O7.p;
import P7.e;
import R7.h;
import U7.C1911O0;
import U7.C1959z;
import U7.P0;
import U7.c;
import U7.d1;
import U7.o;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.ScheduleLayoutView;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.X;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;

/* JADX INFO: compiled from: ScheduleLayoutView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u001cR\u001b\u0010#\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010\u001cR\u001b\u0010&\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u001cR(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/ScheduleLayoutView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LP7/e;", "reservationBase", "", "i", "(LP7/e;)Z", "data", "Lza/G;", "setReservationData", "(LP7/e;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "j", "Lza/k;", "getFacilityIconView", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIconView", "Landroid/widget/TextView;", "k", "getPlanTypeTextView", "()Landroid/widget/TextView;", "planTypeTextView", "l", "getTitleTextView", "titleTextView", "m", "getStartTimeText", "startTimeText", "n", "getActionButton", "actionButton", "Lkotlin/Function0;", "o", "LKa/a;", "getOnClickView", "()LKa/a;", "setOnClickView", "(LKa/a;)V", "onClickView", "p", "getOnClickAction", "setOnClickAction", "onClickAction", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ScheduleLayoutView extends CardView {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final k facilityIconView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final k planTypeTextView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final k titleTextView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final k startTimeText;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final k actionButton;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Ka.a<G> onClickView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Ka.a<G> onClickAction;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ScheduleLayoutView.this.getOnClickAction().invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScheduleLayoutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g() {
        return G.a;
    }

    private final TextView getActionButton() {
        return (TextView) this.actionButton.getValue();
    }

    private final FacilityIconView getFacilityIconView() {
        return (FacilityIconView) this.facilityIconView.getValue();
    }

    private final TextView getPlanTypeTextView() {
        return (TextView) this.planTypeTextView.getValue();
    }

    private final TextView getStartTimeText() {
        return (TextView) this.startTimeText.getValue();
    }

    private final TextView getTitleTextView() {
        return (TextView) this.titleTextView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h() {
        return G.a;
    }

    private final boolean i(e reservationBase) {
        if ((reservationBase instanceof o) && C1959z.y((o) reservationBase)) {
            return false;
        }
        if (reservationBase instanceof c) {
            return !C1911O0.w(reservationBase);
        }
        return reservationBase instanceof h;
    }

    public final Ka.a<G> getOnClickAction() {
        return this.onClickAction;
    }

    public final Ka.a<G> getOnClickView() {
        return this.onClickView;
    }

    public final void setOnClickAction(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickAction = aVar;
    }

    public final void setOnClickView(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickView = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x011a  */
    /* JADX WARN: Code duplicated, block: B:74:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setReservationData(e data) {
        Drawable drawableB;
        String string;
        String strI;
        boolean z;
        C1346t.f(data, "data");
        boolean z2 = data instanceof o;
        if ((z2 && ((o) data).b() == p.b) || ((z2 && ((o) data).b() == p.k) || ((z2 && ((o) data).b() == p.m) || ((z2 && ((o) data).b() == p.l) || ((z2 && ((o) data).b() == p.n) || ((z2 && ((o) data).b() == p.c) || ((z2 && ((o) data).b() == p.q) || ((z2 && ((o) data).b() == p.r) || (z2 && C1959z.y((o) data)))))))))) {
            getFacilityIconView().setIconForFastPass((o) data);
        } else {
            getFacilityIconView().J(C1911O0.N(data), C1911O0.F(data), C1911O0.C(data));
        }
        if (C1911O0.R(data)) {
            int i = R.drawable.icon_vacation_package_02;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            drawableB = P0.b(i, context);
            if (drawableB != null) {
                drawableB.setBounds(0, 0, drawableB.getIntrinsicWidth(), drawableB.getIntrinsicHeight());
            } else {
                drawableB = null;
            }
        } else {
            drawableB = null;
        }
        getPlanTypeTextView().setCompoundDrawables(drawableB, null, null, null);
        if (z2) {
            o oVar = (o) data;
            if (oVar.b() == p.j || oVar.b() == p.b || oVar.b() == p.k || oVar.b() == p.m || oVar.b() == p.c || oVar.b() == p.l || oVar.b() == p.n || oVar.b() == p.q || oVar.b() == p.r || C1959z.y(oVar)) {
                string = null;
            } else {
                string = getContext().getString(C1911O0.O(data).getLabelRes());
            }
        } else {
            string = getContext().getString(C1911O0.O(data).getLabelRes());
        }
        d1.j(getPlanTypeTextView(), string);
        if (z2) {
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            strI = C1959z.r((o) data, context2);
        } else {
            strI = C1911O0.I(data);
        }
        d1.j(getTitleTextView(), strI);
        TextView startTimeText = getStartTimeText();
        boolean z3 = true;
        if (z2) {
            o oVar2 = (o) data;
            if (oVar2.b() == p.p || oVar2.b() == p.s) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        startTimeText.setVisibility(z ? 0 : 8);
        if (getStartTimeText().getVisibility() == 0) {
            getStartTimeText().setMaxLines(z2 && !C1959z.z((o) data) ? Integer.MAX_VALUE : 1);
            TextView startTimeText2 = getStartTimeText();
            Context context3 = getContext();
            C1346t.e(context3, "getContext(...)");
            d1.j(startTimeText2, C1911O0.M(data, context3, false, 2, null));
        }
        TextView actionButton = getActionButton();
        if (!i(data) || (z2 && C1959z.w((o) data))) {
            z3 = false;
        }
        actionButton.setVisibility(z3 ? 0 : 8);
        if (getActionButton().getVisibility() == 0) {
            TextView actionButton2 = getActionButton();
            Context context4 = getContext();
            C1346t.e(context4, "getContext(...)");
            d1.j(actionButton2, C1911O0.h(data, context4));
            getActionButton().setOnClickListener(new a());
        }
        setOnClickListener(new X(this.onClickView));
    }

    public /* synthetic */ ScheduleLayoutView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScheduleLayoutView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.facilityIconView = C1287j.e(this, R.id.facility_icon);
        this.planTypeTextView = C1287j.e(this, R.id.text_plan_type);
        this.titleTextView = C1287j.e(this, R.id.text_title);
        this.startTimeText = C1287j.e(this, R.id.start_time);
        this.actionButton = C1287j.e(this, R.id.button_detail);
        this.onClickView = new Ka.a() { // from class: L8.f0
            @Override // Ka.a
            public final Object invoke() {
                return ScheduleLayoutView.h();
            }
        };
        this.onClickAction = new Ka.a() { // from class: L8.g0
            @Override // Ka.a
            public final Object invoke() {
                return ScheduleLayoutView.g();
            }
        };
        View.inflate(context, R.layout.custom_schedule_layout, this);
    }
}
