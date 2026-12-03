package p054s9;

import O7.p;
import O7.y0;
import P7.e;
import R7.h;
import U7.C1911O0;
import U7.C1959z;
import U7.P0;
import U7.d1;
import U7.q;
import U7.q1;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.b;
import androidx.fragment.app.Fragment;
import b8.i;
import h8.f;
import i8.c;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassNonStandardDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.reservationdetails.ReservationDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail.WinningEntryRequestDetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0;
import m0.d;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p079za.k;

/* JADX INFO: compiled from: ReservationCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0014R.\u0010$\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Ls9/o;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Ljp/tokyodisneyresort/portalapp/utils/b0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "y", "Lza/k;", "getFacilityIcon", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "facilityIcon", "Landroid/widget/TextView;", "z", "getType", "()Landroid/widget/TextView;", "type", "A", "getTitle", "title", "B", "getStartTime", "startTime", "LP7/e;", "value", "C", "LP7/e;", "getReservation", "()LP7/e;", "setReservation", "(LP7/e;)V", "reservation", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class o extends ConstraintLayout implements InterfaceC1272b0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final k title;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final k startTime;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private e reservation;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final k facilityIcon;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final k type;

    public /* synthetic */ o(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void H(o oVar, Context context, View view) {
        String strRl;
        h hVar = oVar.reservation;
        if (hVar != null) {
            C1346t.d(context, "null cannot be cast to non-null type android.app.Activity");
            b bVarA = b.a((Activity) context, new d[]{new d(oVar.getFacilityIcon().getIconContainer(), "image")});
            C1346t.e(bVarA, "makeSceneTransitionAnimation(...)");
            if (hVar instanceof h) {
                q1.z(oVar, WinningEntryRequestDetailActivity.Companion.b(WinningEntryRequestDetailActivity.INSTANCE, context, hVar, false, false, null, 28, null), bVarA);
                return;
            }
            if (hVar instanceof q) {
                q qVar = (q) hVar;
                if (qVar.a() != null) {
                    q1.y(oVar, FastPassDetailActivity.Companion.b(FastPassDetailActivity.INSTANCE, context, ((FastPassStandardEntitlementV2) qVar.Pe().get(0)).rl(), false, null, 12, null), 1015, bVarA);
                    return;
                }
                return;
            }
            if (hVar instanceof f) {
                q1.y(oVar, FastPassDetailActivity.Companion.b(FastPassDetailActivity.INSTANCE, context, ((PremierAccessEntitlementV2) ((f) hVar).Pe().get(0)).rl(), false, null, 12, null), 1024, bVarA);
                return;
            }
            if (!(hVar instanceof U7.o)) {
                if (hVar instanceof c) {
                    q1.y(oVar, FastPassDetailActivity.Companion.b(FastPassDetailActivity.INSTANCE, context, ((FastPassStandardEntitlementV2) ((c) hVar).Pe().get(0)).rl(), false, null, 12, null), 1036, bVarA);
                    return;
                } else if (hVar instanceof i) {
                    oVar.I(oVar, ((i) hVar).a(), n.e.b);
                    return;
                } else {
                    q1.y(oVar, ReservationDetailActivity.INSTANCE.a(context, hVar.getId(), C1911O0.O(hVar), new n.None(0, 1, null)), 1010, bVarA);
                    return;
                }
            }
            U7.o oVar2 = (U7.o) hVar;
            FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) C1321q.n0(oVar2.Pe());
            if (fastPassNonStandardEntitlementV3 == null || (strRl = fastPassNonStandardEntitlementV3.rl()) == null) {
                return;
            }
            if (C1959z.z(oVar2)) {
                q1.z(oVar, FastPassDetailActivity.Companion.b(FastPassDetailActivity.INSTANCE, context, strRl, false, null, 12, null), bVarA);
            } else {
                q1.v(oVar, FastPassNonStandardDetailActivity.INSTANCE.a(context, strRl));
            }
        }
    }

    private final FacilityIconView getFacilityIcon() {
        return (FacilityIconView) this.facilityIcon.getValue();
    }

    private final TextView getStartTime() {
        return (TextView) this.startTime.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.title.getValue();
    }

    private final TextView getType() {
        return (TextView) this.type.getValue();
    }

    public void I(View view, String str, n nVar) {
        InterfaceC1272b0.a.b(this, view, str, nVar);
    }

    public final e getReservation() {
        return this.reservation;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0
    public void l0(Fragment fragment, y0 y0Var, String str, String str2, n nVar) {
        InterfaceC1272b0.a.c(this, fragment, y0Var, str, str2, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setReservation(e eVar) {
        if (C1346t.a(this.reservation, eVar)) {
            return;
        }
        this.reservation = eVar;
        int iC = eVar != null ? C1911O0.C(eVar) : -1;
        P7.c cVar = eVar instanceof P7.c ? (P7.c) eVar : null;
        if (cVar != null) {
            getFacilityIcon().J(C1911O0.N(eVar), cVar.K6(), iC);
            if (C1911O0.R(eVar)) {
                int i = R.drawable.icon_vacation_package_02;
                Context context = getContext();
                C1346t.e(context, "getContext(...)");
                Drawable drawableB = P0.b(i, context);
                if (drawableB != null) {
                    drawableB.setBounds(0, 0, drawableB.getIntrinsicWidth(), drawableB.getIntrinsicHeight());
                    getType().setCompoundDrawables(drawableB, null, null, null);
                }
            }
            d1.j(getType(), ((eVar instanceof U7.o) && ((U7.o) eVar).b() == p.j) ? null : getContext().getString(C1911O0.O(eVar).getLabelRes()));
            d1.j(getTitle(), C1911O0.I(eVar));
            TextView startTime = getStartTime();
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            d1.j(startTime, C1911O0.M(eVar, context2, false, 2, null));
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0
    public void z0(Activity activity, y0 y0Var, String str, String str2, n nVar) {
        InterfaceC1272b0.a.a(this, activity, y0Var, str, str2, nVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.facilityIcon = C1287j.e(this, R.id.facility_icon);
        this.type = C1287j.e(this, R.id.type);
        this.title = C1287j.e(this, R.id.title);
        this.startTime = C1287j.e(this, R.id.start_time);
        View.inflate(context, R.layout.list_item_card_reservation, this);
        setOnClickListener(new View.OnClickListener() { // from class: s9.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o.H(this.a, context, view);
            }
        });
    }
}
