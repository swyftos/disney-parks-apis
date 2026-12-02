package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import U7.C1908E0;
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
import jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.L2;

/* JADX INFO: compiled from: GreetingReservationDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/h;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LP7/e;", "reservation", "Lza/G;", "k", "(LP7/e;)V", "Lx7/L2;", "m", "Lx7/L2;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h extends f implements t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final L2 binding;

    public /* synthetic */ h(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.reservationdetails.f
    public void k(P7.e reservation) {
        String strZm;
        C1346t.f(reservation, "reservation");
        GreetingReservationV2 greetingReservationV2 = (GreetingReservationV2) reservation;
        P7.a aVarFn = greetingReservationV2.fn();
        this.binding.C.setFacility(aVarFn);
        Button buttonMap = this.binding.x;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(greetingReservationV2) ? 0 : 8);
        Button buttonReservation = this.binding.y;
        C1346t.e(buttonReservation, "buttonReservation");
        q(this, buttonReservation, greetingReservationV2);
        LinearLayout menuButtonContainer = this.binding.B;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        r1.b(menuButtonContainer);
        LinearLayout explanationItem = this.binding.A;
        C1346t.e(explanationItem, "explanationItem");
        e(greetingReservationV2, explanationItem);
        String strNn = greetingReservationV2.nn();
        if (strNn != null) {
            if (strNn.length() <= 0) {
                strNn = null;
            }
            if (strNn != null) {
                LinearLayout linearLayout = this.binding.A;
                Context context = getContext();
                C1346t.e(context, "getContext(...)");
                linearLayout.addView(new ReservationExplanationItemView(context, R.string.label_reservation_detail_venue, strNn));
            }
        }
        Integer numZm = greetingReservationV2.Zm();
        Integer numDn = greetingReservationV2.dn();
        W wCn = greetingReservationV2.cn();
        ArrayList arrayList = new ArrayList(C1321q.v(wCn, 10));
        Iterator it = wCn.iterator();
        while (it.hasNext()) {
            arrayList.add(((RealmString) it.next()).Zm());
        }
        LinearLayout explanationItem2 = this.binding.A;
        C1346t.e(explanationItem2, "explanationItem");
        g(numZm, numDn, arrayList, explanationItem2);
        if (aVarFn == null || (strZm = aVarFn.Zm()) == null) {
            return;
        }
        getGaTracker().Y("Reserve_Detail_CharacterGreeting_", strZm);
    }

    public void q(View view, Button button, P7.e eVar) {
        t.a.a(this, view, button, eVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_reservation_greeting_detail, this, true);
    }
}
