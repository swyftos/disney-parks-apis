package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import U7.C1908E0;
import U7.C1911O0;
import U7.C1952v;
import U7.r1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import io.realm.W;
import java.util.ArrayList;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.common.ShowSeatExplanationItemView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.V2;

/* JADX INFO: compiled from: ShowReservationDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/A;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LP7/e;", "reservation", "Lza/G;", "k", "(LP7/e;)V", "Lx7/V2;", "m", "Lx7/V2;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class A extends f implements t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final V2 binding;

    public /* synthetic */ A(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.reservationdetails.f
    public void k(P7.e reservation) {
        C1346t.f(reservation, "reservation");
        ShowReservationV2 showReservationV2 = (ShowReservationV2) reservation;
        Entertainment entertainmentFn = showReservationV2.fn();
        if (entertainmentFn != null) {
            this.binding.C.setSponsor(entertainmentFn.od());
            FacilityDetailTopView facilityDetailTopView = this.binding.C;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            facilityDetailTopView.setLocationArea(C1952v.h(entertainmentFn, context));
        }
        Button buttonMap = this.binding.x;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(showReservationV2) ? 0 : 8);
        this.binding.C.setName(showReservationV2.nn());
        Button buttonReservation = this.binding.y;
        C1346t.e(buttonReservation, "buttonReservation");
        q(this, buttonReservation, showReservationV2);
        LinearLayout menuButtonContainer = this.binding.B;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        r1.b(menuButtonContainer);
        String strQn = showReservationV2.qn();
        if (strQn != null) {
            if (strQn.length() <= 0) {
                strQn = null;
            }
            if (strQn != null) {
                LinearLayout linearLayout = this.binding.A;
                Context context2 = getContext();
                C1346t.e(context2, "getContext(...)");
                linearLayout.addView(new ReservationExplanationItemView(context2, R.string.label_reservation_detail_opening_place, strQn));
            }
        }
        LinearLayout linearLayout2 = this.binding.A;
        Context context3 = getContext();
        C1346t.e(context3, "getContext(...)");
        linearLayout2.addView(new ShowSeatExplanationItemView(context3, C1911O0.l(showReservationV2), showReservationV2.kn()));
        Context context4 = getContext();
        C1346t.e(context4, "getContext(...)");
        String strQ = C1911O0.q(showReservationV2, context4);
        if (strQ.length() <= 0) {
            strQ = null;
        }
        if (strQ != null) {
            LinearLayout linearLayout3 = this.binding.A;
            Context context5 = getContext();
            C1346t.e(context5, "getContext(...)");
            linearLayout3.addView(new ReservationExplanationItemView(context5, R.string.label_reservation_detail_admission_start, strQ));
        }
        Context context6 = getContext();
        C1346t.e(context6, "getContext(...)");
        String strN = C1911O0.n(showReservationV2, context6);
        if (strN.length() <= 0) {
            strN = null;
        }
        if (strN != null) {
            LinearLayout linearLayout4 = this.binding.A;
            Context context7 = getContext();
            C1346t.e(context7, "getContext(...)");
            linearLayout4.addView(new ReservationExplanationItemView(context7, R.string.label_reservation_detail_opening_time, strN));
        }
        Context context8 = getContext();
        C1346t.e(context8, "getContext(...)");
        String strJ = C1911O0.j(reservation, context8);
        String str = strJ.length() > 0 ? strJ : null;
        if (str != null) {
            LinearLayout linearLayout5 = this.binding.A;
            Context context9 = getContext();
            C1346t.e(context9, "getContext(...)");
            linearLayout5.addView(new ReservationExplanationItemView(context9, R.string.label_reservation_detail_reservation_date, str));
        }
        Integer numZm = showReservationV2.Zm();
        Integer numDn = showReservationV2.dn();
        W wCn = showReservationV2.cn();
        ArrayList arrayList = new ArrayList(C1321q.v(wCn, 10));
        Iterator it = wCn.iterator();
        while (it.hasNext()) {
            arrayList.add(((RealmString) it.next()).Zm());
        }
        LinearLayout explanationItem = this.binding.A;
        C1346t.e(explanationItem, "explanationItem");
        g(numZm, numDn, arrayList, explanationItem);
        getGaTracker().Y("Reserve_Detail_Show_", showReservationV2.an());
    }

    public void q(View view, Button button, P7.e eVar) {
        t.a.a(this, view, button, eVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_reservation_show_detail, this, true);
    }
}
