package jp.tokyodisneyresort.portalapp.ui.details.facility;

import Ka.l;
import L8.F;
import U7.C1908E0;
import U7.C1939o0;
import U7.C1944r;
import U7.C1960z0;
import U7.d1;
import U7.r1;
import V8.t;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.details.facility.EntertainmentDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p079za.G;
import p079za.q;
import x7.P4;

/* JADX INFO: compiled from: EntertainmentDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/facility/EntertainmentDetailFragment;", "LV8/t;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/P4;", "j", "Lx7/P4;", "B0", "()Lx7/P4;", "F0", "(Lx7/P4;)V", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntertainmentDetailFragment extends t {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public P4 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EntertainmentDetailFragment.this.requireActivity().onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x0127  */
    public static final G C0(final EntertainmentDetailFragment entertainmentDetailFragment, Entertainment entertainment) {
        boolean z;
        boolean z2;
        boolean z3;
        C1346t.f(entertainment, "entertainment");
        boolean zA0 = entertainmentDetailFragment.a0(entertainment);
        FacilityDetailTopView facilityDetailTopView = entertainmentDetailFragment.B0().E;
        C1346t.e(facilityDetailTopView, "facilityDetailTopView");
        LinearLayout overviewLayout = entertainmentDetailFragment.B0().K;
        C1346t.e(overviewLayout, "overviewLayout");
        TextView overviewText = entertainmentDetailFragment.B0().L;
        C1346t.e(overviewText, "overviewText");
        LinearLayout announcementLayout = entertainmentDetailFragment.B0().y;
        C1346t.e(announcementLayout, "announcementLayout");
        entertainmentDetailFragment.H(entertainment, facilityDetailTopView, overviewLayout, overviewText, announcementLayout);
        TextView entryRequestText = entertainmentDetailFragment.B0().C;
        C1346t.e(entryRequestText, "entryRequestText");
        entryRequestText.setVisibility(C1944r.C(entertainment, zA0) ? 0 : 8);
        TextView premierAccessText = entertainmentDetailFragment.B0().O;
        C1346t.e(premierAccessText, "premierAccessText");
        premierAccessText.setVisibility(C1944r.B(entertainment, zA0) ? 0 : 8);
        TextView advanceReservationText = entertainmentDetailFragment.B0().w;
        C1346t.e(advanceReservationText, "advanceReservationText");
        advanceReservationText.setVisibility(entertainment.mn() ? 0 : 8);
        final boolean zP = entertainmentDetailFragment.P(entertainment);
        List<EntertainmentOperatingV7> listR = C1944r.r(entertainment);
        if (listR != null && listR.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = listR.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((EntertainmentOperatingV7) it.next()).bn() != null) {
                z = true;
                break;
            }
        }
        if (listR != null && listR.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator<T> it2 = listR.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            if (((EntertainmentOperatingV7) it2.next()).fn() != null) {
                z2 = true;
                break;
            }
        }
        LinearLayout performingTimeLayout = entertainmentDetailFragment.B0().M;
        C1346t.e(performingTimeLayout, "performingTimeLayout");
        entertainmentDetailFragment.n0(performingTimeLayout, zP, z, z2);
        LinearLayout performingTimeLayout2 = entertainmentDetailFragment.B0().M;
        C1346t.e(performingTimeLayout2, "performingTimeLayout");
        C1939o0.A(listR, performingTimeLayout2, new l() { // from class: V8.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntertainmentDetailFragment.D0(this.a, zP, (EntertainmentOperatingV7) obj);
            }
        });
        String strC = C1944r.c(entertainment, zA0);
        TextView facilityStatusText = entertainmentDetailFragment.B0().F;
        C1346t.e(facilityStatusText, "facilityStatusText");
        d1.j(facilityStatusText, strC);
        LinearLayout performingTimeLayout3 = entertainmentDetailFragment.B0().M;
        C1346t.e(performingTimeLayout3, "performingTimeLayout");
        r1.b(performingTimeLayout3);
        TextView allNightDayText = entertainmentDetailFragment.B0().x;
        C1346t.e(allNightDayText, "allNightDayText");
        if (zP) {
            TextView premierAccessText2 = entertainmentDetailFragment.B0().O;
            C1346t.e(premierAccessText2, "premierAccessText");
            z3 = premierAccessText2.getVisibility() == 0;
        }
        allNightDayText.setVisibility(z3 ? 0 : 8);
        LinearLayout operatingLayout = entertainmentDetailFragment.B0().J;
        C1346t.e(operatingLayout, "operatingLayout");
        r1.b(operatingLayout);
        Button mapButton = entertainmentDetailFragment.B0().G;
        C1346t.e(mapButton, "mapButton");
        entertainmentDetailFragment.q0(mapButton, C1908E0.b(entertainment), entertainment);
        Button entryRequestButton = entertainmentDetailFragment.B0().B;
        C1346t.e(entryRequestButton, "entryRequestButton");
        entertainmentDetailFragment.p0(entryRequestButton, entertainment.dn());
        Button reservationButton = entertainmentDetailFragment.B0().P;
        C1346t.e(reservationButton, "reservationButton");
        entertainmentDetailFragment.v0(reservationButton, C1944r.b(entertainment), C1944r.u(entertainment), entertainment.en());
        Button premierAccessButton = entertainmentDetailFragment.B0().N;
        C1346t.e(premierAccessButton, "premierAccessButton");
        entertainmentDetailFragment.s0(premierAccessButton, entertainment.ln(), b.k, entertainment);
        LinearLayout linearLayout = entertainmentDetailFragment.B0().D;
        Context contextRequireContext = entertainmentDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        int i = R.string.label_details_type;
        EntertainmentType entertainmentTypeCn = entertainment.cn();
        linearLayout.addView(new F(contextRequireContext, i, entertainmentTypeCn != null ? entertainmentTypeCn.getName() : null));
        LinearLayout explanationLayout = entertainmentDetailFragment.B0().D;
        C1346t.e(explanationLayout, "explanationLayout");
        entertainmentDetailFragment.F(entertainment, explanationLayout);
        LinearLayout explanationLayout2 = entertainmentDetailFragment.B0().D;
        C1346t.e(explanationLayout2, "explanationLayout");
        entertainmentDetailFragment.D(entertainment, explanationLayout2);
        TextView notesText = entertainmentDetailFragment.B0().I;
        C1346t.e(notesText, "notesText");
        entertainmentDetailFragment.r0(notesText, entertainment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View D0(EntertainmentDetailFragment entertainmentDetailFragment, boolean z, EntertainmentOperatingV7 entertainmentOperatingV7) {
        C1346t.c(entertainmentOperatingV7);
        Context contextRequireContext = entertainmentDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        q qVarG = C1944r.g(entertainmentOperatingV7, contextRequireContext, null, 2, null);
        String str = (String) qVarG.a();
        int iIntValue = ((Number) qVarG.b()).intValue();
        ConstraintLayout container = entertainmentDetailFragment.B0().A;
        C1346t.e(container, "container");
        Date dateIn = entertainmentOperatingV7.in();
        Date dateZm = entertainmentOperatingV7.Zm();
        Context contextRequireContext2 = entertainmentDetailFragment.requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        return entertainmentDetailFragment.M(z, container, dateIn, dateZm, C1944r.e(entertainmentOperatingV7, contextRequireContext2), entertainmentOperatingV7.jn(), C1944r.A(entertainmentOperatingV7, null, 1, null), str, iIntValue, entertainmentOperatingV7.gn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(EntertainmentDetailFragment entertainmentDetailFragment, EntryRequestMasterV2 entryRequestMasterV2) {
        Context contextRequireContext = entertainmentDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        entertainmentDetailFragment.w0(contextRequireContext, 1001, entryRequestMasterV2, false, (P7.a) entertainmentDetailFragment.Z().O().e());
        return G.a;
    }

    public final P4 B0() {
        P4 p4 = this.binding;
        if (p4 != null) {
            return p4;
        }
        C1346t.w("binding");
        return null;
    }

    public final void F0(P4 p4) {
        C1346t.f(p4, "<set-?>");
        this.binding = p4;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        F0(P4.D(getLayoutInflater()));
        ImageButton backButton = B0().z;
        C1346t.e(backButton, "backButton");
        backButton.setOnClickListener(new a());
        View viewO = B0().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // V8.t
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LiveData<Entertainment> liveDataP = Z().P();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP, viewLifecycleOwner, new l() { // from class: V8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntertainmentDetailFragment.C0(this.a, (Entertainment) obj);
            }
        });
        d0(new l() { // from class: V8.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntertainmentDetailFragment.E0(this.a, (EntryRequestMasterV2) obj);
            }
        });
        d.c(R(), new ActionCreate[]{Y().d(S())}, null, null, 6, null);
    }
}
