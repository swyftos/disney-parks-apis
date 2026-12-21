package jp.tokyodisneyresort.portalapp.ui.details.facility;

import K8.F;
import Ka.l;
import L7.L;
import U8.t;
import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.details.facility.AttractionDetailFragment;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5106x4;
import p283v8.ActionCreate;
import p283v8.d;
import p311xa.A0;
import p311xa.C5711c;
import p311xa.C5738p0;
import p311xa.F0;
import p311xa.f1;
import p311xa.t1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: AttractionDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/facility/AttractionDetailFragment;", "LU8/t;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/x4;", "j", "Lt7/x4;", "A0", "()Lt7/x4;", "G0", "(Lt7/x4;)V", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttractionDetailFragment extends t {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public AbstractC5106x4 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AttractionDetailFragment.this.requireActivity().getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((AttractionEffect) t10).U9()), Long.valueOf(((AttractionEffect) t11).U9()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((Restriction) t10).U9()), Long.valueOf(((Restriction) t11).U9()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(final AttractionDetailFragment attractionDetailFragment, AttractionV2 attraction) {
        q qVar;
        boolean z10;
        List listT0;
        List listT1;
        C4448t.f(attraction, "attraction");
        attractionDetailFragment.A0().f54336z.removeAllViews();
        boolean zW = attractionDetailFragment.W(attraction);
        FacilityDetailTopView facilityDetailTopView = attractionDetailFragment.A0().f54315A;
        C4448t.e(facilityDetailTopView, "facilityDetailTopView");
        LinearLayout overviewLayout = attractionDetailFragment.A0().f54321G;
        C4448t.e(overviewLayout, "overviewLayout");
        TextView overviewText = attractionDetailFragment.A0().f54322H;
        C4448t.e(overviewText, "overviewText");
        LinearLayout announcementLayout = attractionDetailFragment.A0().f54333w;
        C4448t.e(announcementLayout, "announcementLayout");
        attractionDetailFragment.G(attraction, facilityDetailTopView, overviewLayout, overviewText, announcementLayout);
        if (attractionDetailFragment.Y()) {
            Context contextRequireContext = attractionDetailFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            qVar = new q(C5711c.w(attraction, contextRequireContext, zW), Integer.valueOf(R$drawable.icon_photo_spot_03));
        } else {
            Context contextRequireContext2 = attractionDetailFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            qVar = new q(C5711c.x(attraction, contextRequireContext2, zW), Integer.valueOf(R$drawable.icon_32_sbp_orange));
        }
        String str = (String) qVar.a();
        int iIntValue = ((Number) qVar.b()).intValue();
        TextView textView = attractionDetailFragment.A0().f54327M;
        C4448t.c(textView);
        f1.j(textView, str);
        textView.setCompoundDrawablesWithIntrinsicBounds(iIntValue, 0, 0, 0);
        TextView premierAccessStatusText = attractionDetailFragment.A0().f54324J;
        C4448t.e(premierAccessStatusText, "premierAccessStatusText");
        premierAccessStatusText.setVisibility(!attractionDetailFragment.Y() && attraction.Pn() ? 0 : 8);
        TextView textView2 = attractionDetailFragment.A0().f54326L;
        Context context = textView2.getContext();
        C4448t.e(context, "getContext(...)");
        textView2.setText(C5711c.t(attraction, context, zW));
        C4448t.c(textView2);
        textView2.setVisibility(!attractionDetailFragment.Y() && attraction.Qn() ? 0 : 8);
        Context contextRequireContext3 = attractionDetailFragment.requireContext();
        C4448t.e(contextRequireContext3, "requireContext(...)");
        Spanned spannedG = C5711c.g(attraction, contextRequireContext3, zW, null, 4, null);
        TextView standByTimeText = attractionDetailFragment.A0().f54328N;
        C4448t.e(standByTimeText, "standByTimeText");
        f1.j(standByTimeText, spannedG);
        Context contextRequireContext4 = attractionDetailFragment.requireContext();
        C4448t.e(contextRequireContext4, "requireContext(...)");
        String strM = C5711c.m(attraction, contextRequireContext4, zW, null, 4, null);
        TextView facilityStatusText = attractionDetailFragment.A0().f54316B;
        C4448t.e(facilityStatusText, "facilityStatusText");
        f1.j(facilityStatusText, strM);
        List<AttractionConditionOperatingV5> listD = C5711c.d(attraction, zW);
        if (listD != null && listD.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator<T> it = listD.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            if (((AttractionConditionOperatingV5) it.next()).Gn() != L.OPEN_NOTICE) {
                z10 = true;
                break;
            }
        }
        LinearLayout timeOpenLayout = attractionDetailFragment.A0().f54331Q;
        C4448t.e(timeOpenLayout, "timeOpenLayout");
        t.m0(attractionDetailFragment, timeOpenLayout, z10, false, 2, null);
        LinearLayout timeOpenLayout2 = attractionDetailFragment.A0().f54331Q;
        C4448t.e(timeOpenLayout2, "timeOpenLayout");
        C5738p0.A(listD, timeOpenLayout2, new l() { // from class: U8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.C0(this.f11731a, (AttractionConditionOperatingV5) obj);
            }
        });
        LinearLayout timeOpenLayout3 = attractionDetailFragment.A0().f54331Q;
        C4448t.e(timeOpenLayout3, "timeOpenLayout");
        t1.b(timeOpenLayout3);
        LinearLayout operatingLayout = attractionDetailFragment.A0().f54320F;
        C4448t.e(operatingLayout, "operatingLayout");
        t1.b(operatingLayout);
        Button mapButton = attractionDetailFragment.A0().f54317C;
        C4448t.e(mapButton, "mapButton");
        attractionDetailFragment.o0(mapButton, F0.b(attraction), attraction);
        if (!attractionDetailFragment.Y()) {
            Button premierAccessButton = attractionDetailFragment.A0().f54323I;
            C4448t.e(premierAccessButton, "premierAccessButton");
            attractionDetailFragment.q0(premierAccessButton, attraction.Pn(), jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g, attraction);
            Button priorityPassButton = attractionDetailFragment.A0().f54325K;
            C4448t.e(priorityPassButton, "priorityPassButton");
            attractionDetailFragment.s0(priorityPassButton, attraction.Qn());
            Button entryRequestButton = attractionDetailFragment.A0().f54335y;
            C4448t.e(entryRequestButton, "entryRequestButton");
            attractionDetailFragment.n0(entryRequestButton, attraction.Kn());
        }
        W<AttractionEffect> wJn = attraction.Jn();
        if (wJn.isEmpty()) {
            wJn = null;
        }
        if (wJn != null && (listT1 = C4423q.T0(wJn, new b())) != null) {
            ArrayList arrayList = new ArrayList(C4423q.v(listT1, 10));
            Iterator it2 = listT1.iterator();
            while (it2.hasNext()) {
                arrayList.add(((AttractionEffect) it2.next()).getName());
            }
            LinearLayout linearLayout = attractionDetailFragment.A0().f54336z;
            Context contextRequireContext5 = attractionDetailFragment.requireContext();
            C4448t.e(contextRequireContext5, "requireContext(...)");
            linearLayout.addView(new K8.G(contextRequireContext5, R$string.label_details_type, arrayList));
        }
        LinearLayout explanationLayout = attractionDetailFragment.A0().f54336z;
        C4448t.e(explanationLayout, "explanationLayout");
        attractionDetailFragment.E(attraction, explanationLayout);
        W<Restriction> wRn = attraction.Rn();
        W<Restriction> w10 = wRn.isEmpty() ? null : wRn;
        if (w10 != null && (listT0 = C4423q.T0(w10, new c())) != null) {
            ArrayList arrayList2 = new ArrayList(C4423q.v(listT0, 10));
            Iterator it3 = listT0.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((Restriction) it3.next()).Fn());
            }
            LinearLayout linearLayout2 = attractionDetailFragment.A0().f54336z;
            Context contextRequireContext6 = attractionDetailFragment.requireContext();
            C4448t.e(contextRequireContext6, "requireContext(...)");
            linearLayout2.addView(new K8.G(contextRequireContext6, R$string.label_details_restriction, arrayList2));
        }
        LinearLayout explanationLayout2 = attractionDetailFragment.A0().f54336z;
        C4448t.e(explanationLayout2, "explanationLayout");
        attractionDetailFragment.D(attraction, explanationLayout2);
        TextView notesText = attractionDetailFragment.A0().f54319E;
        C4448t.e(notesText, "notesText");
        attractionDetailFragment.p0(notesText, attraction);
        LinearLayout overviewLayout2 = attractionDetailFragment.A0().f54321G;
        C4448t.e(overviewLayout2, "overviewLayout");
        F.a(overviewLayout2, attractionDetailFragment.A0().f54336z, attraction.ua());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View C0(AttractionDetailFragment attractionDetailFragment, AttractionConditionOperatingV5 it) {
        C4448t.f(it, "it");
        Date dateLn = it.Ln();
        Context contextRequireContext = attractionDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        return t.K(attractionDetailFragment, dateLn, C5711c.e(it, contextRequireContext), it.Mn(), C5711c.B(it), it.Hn(), 0, null, 96, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(AttractionDetailFragment attractionDetailFragment, StandbyPassCategory standbyPassCategory) {
        attractionDetailFragment.i0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g, standbyPassCategory, attractionDetailFragment.V().O().e());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(AttractionDetailFragment attractionDetailFragment, PriorityPassMasterByCategory priorityPassMasterByCategory) {
        Context contextRequireContext = attractionDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        attractionDetailFragment.B(contextRequireContext, 1008, priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g, attractionDetailFragment.V().O().e());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(AttractionDetailFragment attractionDetailFragment, EntryRequestMasterV2 entryRequestMasterV2) {
        Context contextRequireContext = attractionDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        attractionDetailFragment.O0(contextRequireContext, 1001, entryRequestMasterV2, false, attractionDetailFragment.V().O().e());
        return G.f62060a;
    }

    public final AbstractC5106x4 A0() {
        AbstractC5106x4 abstractC5106x4 = this.binding;
        if (abstractC5106x4 != null) {
            return abstractC5106x4;
        }
        C4448t.w("binding");
        return null;
    }

    public final void G0(AbstractC5106x4 abstractC5106x4) {
        C4448t.f(abstractC5106x4, "<set-?>");
        this.binding = abstractC5106x4;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        G0(AbstractC5106x4.D(getLayoutInflater()));
        OlcToolbar toolbar = A0().f54332R;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        View viewO = A0().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // U8.t, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LiveData<AttractionV2> liveDataO = V().O();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataO, viewLifecycleOwner, new l() { // from class: U8.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.B0(this.f11727a, (AttractionV2) obj);
            }
        });
        f0(new l() { // from class: U8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.D0(this.f11728a, (StandbyPassCategory) obj);
            }
        });
        d0(new l() { // from class: U8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.E0(this.f11729a, (PriorityPassMasterByCategory) obj);
            }
        });
        b0(new l() { // from class: U8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.F0(this.f11730a, (EntryRequestMasterV2) obj);
            }
        });
        d.c(N(), new ActionCreate[]{T().c(O())}, null, null, 6, null);
    }
}
