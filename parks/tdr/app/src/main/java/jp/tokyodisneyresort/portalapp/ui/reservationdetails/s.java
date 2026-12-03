package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import U7.C1908E0;
import U7.C1911O0;
import U7.r1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import io.realm.W;
import java.util.ArrayList;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.ChildDetail;
import jp.tokyodisneyresort.portalapp.domain.data.EventProgram;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Venue;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.R2;

/* JADX INFO: compiled from: ProgramsReservationDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/s;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LP7/e;", "reservation", "Lza/G;", "k", "(LP7/e;)V", "Lx7/R2;", "m", "Lx7/R2;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class s extends f implements t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final R2 binding;

    public /* synthetic */ s(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.reservationdetails.f
    public void k(P7.e reservation) {
        Venue venueCn;
        String name;
        C1346t.f(reservation, "reservation");
        ProgramReservationV2 programReservationV2 = (ProgramReservationV2) reservation;
        EventProgram eventProgramDn = programReservationV2.dn();
        if (eventProgramDn != null) {
            this.binding.C.setSponsor(eventProgramDn.od());
            FacilityDetailTopView facilityDetailTopView = this.binding.C;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            facilityDetailTopView.setLocationArea(C1911O0.B(eventProgramDn, context));
        }
        Button buttonMap = this.binding.x;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(programReservationV2) ? 0 : 8);
        this.binding.C.setName(programReservationV2.en());
        Button buttonReservation = this.binding.y;
        C1346t.e(buttonReservation, "buttonReservation");
        q(this, buttonReservation, programReservationV2);
        LinearLayout menuButtonContainer = this.binding.B;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        r1.b(menuButtonContainer);
        LinearLayout explanationItem = this.binding.A;
        C1346t.e(explanationItem, "explanationItem");
        e(programReservationV2, explanationItem);
        EventProgram eventProgramDn2 = programReservationV2.dn();
        if (eventProgramDn2 != null && (venueCn = eventProgramDn2.cn()) != null && (name = venueCn.getName()) != null) {
            if (name.length() <= 0) {
                name = null;
            }
            if (name != null) {
                LinearLayout linearLayout = this.binding.A;
                Context context2 = getContext();
                C1346t.e(context2, "getContext(...)");
                linearLayout.addView(new ReservationExplanationItemView(context2, R.string.label_reservation_detail_venue, name));
            }
        }
        W wBn = programReservationV2.bn();
        W<ChildDetail> w = wBn.isEmpty() ? null : wBn;
        if (w != null) {
            LinearLayout linearLayout2 = this.binding.A;
            Context context3 = getContext();
            C1346t.e(context3, "getContext(...)");
            int i = R.string.label_reservation_detail_child;
            ArrayList arrayList = new ArrayList(C1321q.v(w, 10));
            for (ChildDetail childDetail : w) {
                String string = getContext().getString(R.string.label_reservation_detail_child_format, childDetail.getName(), childDetail.Zm());
                C1346t.e(string, "getString(...)");
                arrayList.add(string);
            }
            linearLayout2.addView(new ReservationExplanationItemView(context3, i, arrayList, false, 8, null));
        }
        getGaTracker().Y("Reserve_Detail_LearningProgram_", programReservationV2.Zm());
    }

    public void q(View view, Button button, P7.e eVar) {
        t.a.a(this, view, button, eVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_reservation_programs_detail, this, true);
    }
}
