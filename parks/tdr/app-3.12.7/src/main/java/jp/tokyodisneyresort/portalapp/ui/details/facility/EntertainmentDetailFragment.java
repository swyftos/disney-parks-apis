package jp.tokyodisneyresort.portalapp.ui.details.facility;

import K8.F;
import Ka.l;
import U8.t;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.details.facility.EntertainmentDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.N4;
import p283v8.ActionCreate;
import p283v8.d;
import p311xa.A0;
import p311xa.C5738p0;
import p311xa.F0;
import p311xa.f1;
import p311xa.r;
import p311xa.t1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: EntertainmentDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/facility/EntertainmentDetailFragment;", "LU8/t;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/N4;", "j", "Lt7/N4;", "y0", "()Lt7/N4;", "C0", "(Lt7/N4;)V", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntertainmentDetailFragment extends t {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public N4 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EntertainmentDetailFragment.this.requireActivity().onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View A0(EntertainmentDetailFragment entertainmentDetailFragment, EntertainmentOperatingV7 entertainmentOperatingV7) {
        C4448t.c(entertainmentOperatingV7);
        Context contextRequireContext = entertainmentDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        q qVarG = r.g(entertainmentOperatingV7, contextRequireContext, null, 2, null);
        String str = (String) qVarG.a();
        int iIntValue = ((Number) qVarG.b()).intValue();
        Date dateOn = entertainmentOperatingV7.On();
        Context contextRequireContext2 = entertainmentDetailFragment.requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        return entertainmentDetailFragment.J(dateOn, r.e(entertainmentOperatingV7, contextRequireContext2), entertainmentOperatingV7.Pn(), r.A(entertainmentOperatingV7, null, 1, null), str, iIntValue, entertainmentOperatingV7.Mn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(EntertainmentDetailFragment entertainmentDetailFragment, EntryRequestMasterV2 entryRequestMasterV2) {
        Context contextRequireContext = entertainmentDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        entertainmentDetailFragment.O0(contextRequireContext, 1001, entryRequestMasterV2, false, entertainmentDetailFragment.V().O().e());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z0(final EntertainmentDetailFragment entertainmentDetailFragment, Entertainment entertainment) {
        boolean z10;
        C4448t.f(entertainment, "entertainment");
        entertainmentDetailFragment.y0().f52503C.removeAllViews();
        boolean zW = entertainmentDetailFragment.W(entertainment);
        FacilityDetailTopView facilityDetailTopView = entertainmentDetailFragment.y0().f52504D;
        C4448t.e(facilityDetailTopView, "facilityDetailTopView");
        LinearLayout overviewLayout = entertainmentDetailFragment.y0().f52510J;
        C4448t.e(overviewLayout, "overviewLayout");
        TextView overviewText = entertainmentDetailFragment.y0().f52511K;
        C4448t.e(overviewText, "overviewText");
        LinearLayout announcementLayout = entertainmentDetailFragment.y0().f52517x;
        C4448t.e(announcementLayout, "announcementLayout");
        entertainmentDetailFragment.G(entertainment, facilityDetailTopView, overviewLayout, overviewText, announcementLayout);
        TextView entryRequestText = entertainmentDetailFragment.y0().f52502B;
        C4448t.e(entryRequestText, "entryRequestText");
        boolean z11 = false;
        entryRequestText.setVisibility(r.C(entertainment, zW) ? 0 : 8);
        TextView premierAccessText = entertainmentDetailFragment.y0().f52514N;
        C4448t.e(premierAccessText, "premierAccessText");
        premierAccessText.setVisibility(r.B(entertainment, zW) ? 0 : 8);
        TextView advanceReservationText = entertainmentDetailFragment.y0().f52516w;
        C4448t.e(advanceReservationText, "advanceReservationText");
        advanceReservationText.setVisibility(entertainment.Sn() ? 0 : 8);
        List<EntertainmentOperatingV7> listR = r.r(entertainment);
        if (listR != null && listR.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator<T> it = listR.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            if (((EntertainmentOperatingV7) it.next()).Hn() != null) {
                z10 = true;
                break;
            }
        }
        if (listR == null || !listR.isEmpty()) {
            Iterator<T> it2 = listR.iterator();
            while (it2.hasNext()) {
                if (((EntertainmentOperatingV7) it2.next()).Ln() != null) {
                    z11 = true;
                    break;
                }
            }
        }
        LinearLayout performingTimeLayout = entertainmentDetailFragment.y0().f52512L;
        C4448t.e(performingTimeLayout, "performingTimeLayout");
        entertainmentDetailFragment.l0(performingTimeLayout, z10, z11);
        LinearLayout performingTimeLayout2 = entertainmentDetailFragment.y0().f52512L;
        C4448t.e(performingTimeLayout2, "performingTimeLayout");
        C5738p0.A(listR, performingTimeLayout2, new l() { // from class: U8.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntertainmentDetailFragment.A0(this.f11734a, (EntertainmentOperatingV7) obj);
            }
        });
        String strC = r.c(entertainment, zW);
        TextView facilityStatusText = entertainmentDetailFragment.y0().f52505E;
        C4448t.e(facilityStatusText, "facilityStatusText");
        f1.j(facilityStatusText, strC);
        LinearLayout performingTimeLayout3 = entertainmentDetailFragment.y0().f52512L;
        C4448t.e(performingTimeLayout3, "performingTimeLayout");
        t1.b(performingTimeLayout3);
        LinearLayout operatingLayout = entertainmentDetailFragment.y0().f52509I;
        C4448t.e(operatingLayout, "operatingLayout");
        t1.b(operatingLayout);
        Button mapButton = entertainmentDetailFragment.y0().f52506F;
        C4448t.e(mapButton, "mapButton");
        entertainmentDetailFragment.o0(mapButton, F0.b(entertainment), entertainment);
        Button entryRequestButton = entertainmentDetailFragment.y0().f52501A;
        C4448t.e(entryRequestButton, "entryRequestButton");
        entertainmentDetailFragment.n0(entryRequestButton, entertainment.Jn());
        Button reservationButton = entertainmentDetailFragment.y0().f52515O;
        C4448t.e(reservationButton, "reservationButton");
        entertainmentDetailFragment.t0(reservationButton, r.b(entertainment), r.u(entertainment), entertainment.Kn());
        Button premierAccessButton = entertainmentDetailFragment.y0().f52513M;
        C4448t.e(premierAccessButton, "premierAccessButton");
        entertainmentDetailFragment.q0(premierAccessButton, entertainment.Rn(), b.f44177k, entertainment);
        LinearLayout linearLayout = entertainmentDetailFragment.y0().f52503C;
        Context contextRequireContext = entertainmentDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        int i10 = R$string.label_details_type;
        EntertainmentType entertainmentTypeIn = entertainment.In();
        linearLayout.addView(new K8.G(contextRequireContext, i10, entertainmentTypeIn != null ? entertainmentTypeIn.getName() : null));
        LinearLayout explanationLayout = entertainmentDetailFragment.y0().f52503C;
        C4448t.e(explanationLayout, "explanationLayout");
        entertainmentDetailFragment.E(entertainment, explanationLayout);
        LinearLayout explanationLayout2 = entertainmentDetailFragment.y0().f52503C;
        C4448t.e(explanationLayout2, "explanationLayout");
        entertainmentDetailFragment.D(entertainment, explanationLayout2);
        TextView notesText = entertainmentDetailFragment.y0().f52508H;
        C4448t.e(notesText, "notesText");
        entertainmentDetailFragment.p0(notesText, entertainment);
        LinearLayout overviewLayout2 = entertainmentDetailFragment.y0().f52510J;
        C4448t.e(overviewLayout2, "overviewLayout");
        F.a(overviewLayout2, entertainmentDetailFragment.y0().f52503C, entertainment.ua());
        return G.f62060a;
    }

    public final void C0(N4 n10) {
        C4448t.f(n10, "<set-?>");
        this.binding = n10;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        C0(N4.D(getLayoutInflater()));
        ImageButton backButton = y0().f52518y;
        C4448t.e(backButton, "backButton");
        backButton.setOnClickListener(new a());
        View viewO = y0().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // U8.t, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LiveData<Entertainment> liveDataP = V().P();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataP, viewLifecycleOwner, new l() { // from class: U8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntertainmentDetailFragment.z0(this.f11732a, (Entertainment) obj);
            }
        });
        b0(new l() { // from class: U8.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntertainmentDetailFragment.B0(this.f11733a, (EntryRequestMasterV2) obj);
            }
        });
        d.c(N(), new ActionCreate[]{T().d(O())}, null, null, 6, null);
    }

    public final N4 y0() {
        N4 n10 = this.binding;
        if (n10 != null) {
            return n10;
        }
        C4448t.w("binding");
        return null;
    }
}
