package jp.tokyodisneyresort.portalapp.ui.details.facility;

import Ka.l;
import L8.F;
import O7.L;
import U7.C1908E0;
import U7.C1917c;
import U7.C1939o0;
import U7.C1960z0;
import U7.d1;
import U7.r1;
import V8.t;
import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import io.realm.W;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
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
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p079za.G;
import p079za.q;
import x7.z4;

/* JADX INFO: compiled from: AttractionDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/facility/AttractionDetailFragment;", "LV8/t;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/z4;", "j", "Lx7/z4;", "D0", "()Lx7/z4;", "J0", "(Lx7/z4;)V", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class AttractionDetailFragment extends t {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public z4 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AttractionDetailFragment.this.requireActivity().getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((AttractionEffect) t).N9()), Long.valueOf(((AttractionEffect) t2).N9()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Restriction) t).N9()), Long.valueOf(((Restriction) t2).N9()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0195  */
    public static final G E0(final AttractionDetailFragment attractionDetailFragment, AttractionV2 attraction) {
        q qVar;
        boolean z;
        boolean z2;
        List listT0;
        List listT1;
        C1346t.f(attraction, "attraction");
        boolean zA0 = attractionDetailFragment.a0(attraction);
        FacilityDetailTopView facilityDetailTopView = attractionDetailFragment.D0().B;
        C1346t.e(facilityDetailTopView, "facilityDetailTopView");
        LinearLayout overviewLayout = attractionDetailFragment.D0().H;
        C1346t.e(overviewLayout, "overviewLayout");
        TextView overviewText = attractionDetailFragment.D0().I;
        C1346t.e(overviewText, "overviewText");
        LinearLayout announcementLayout = attractionDetailFragment.D0().x;
        C1346t.e(announcementLayout, "announcementLayout");
        attractionDetailFragment.H(attraction, facilityDetailTopView, overviewLayout, overviewText, announcementLayout);
        if (attractionDetailFragment.b0()) {
            Context contextRequireContext = attractionDetailFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            qVar = new q(C1917c.w(attraction, contextRequireContext, zA0), Integer.valueOf(R.drawable.icon_photo_spot_03));
        } else {
            Context contextRequireContext2 = attractionDetailFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            qVar = new q(C1917c.x(attraction, contextRequireContext2, zA0), Integer.valueOf(R.drawable.icon_32_sbp_orange));
        }
        String str = (String) qVar.a();
        int iIntValue = ((Number) qVar.b()).intValue();
        TextView textView = attractionDetailFragment.D0().N;
        C1346t.c(textView);
        d1.j(textView, str);
        textView.setCompoundDrawablesWithIntrinsicBounds(iIntValue, 0, 0, 0);
        TextView premierAccessStatusText = attractionDetailFragment.D0().K;
        C1346t.e(premierAccessStatusText, "premierAccessStatusText");
        premierAccessStatusText.setVisibility(!attractionDetailFragment.b0() && attraction.jn() ? 0 : 8);
        TextView textView2 = attractionDetailFragment.D0().M;
        Context context = textView2.getContext();
        C1346t.e(context, "getContext(...)");
        textView2.setText(C1917c.t(attraction, context, zA0));
        C1346t.c(textView2);
        textView2.setVisibility(!attractionDetailFragment.b0() && attraction.kn() ? 0 : 8);
        Context contextRequireContext3 = attractionDetailFragment.requireContext();
        C1346t.e(contextRequireContext3, "requireContext(...)");
        Spanned spannedG = C1917c.g(attraction, contextRequireContext3, zA0, null, 4, null);
        TextView standByTimeText = attractionDetailFragment.D0().O;
        C1346t.e(standByTimeText, "standByTimeText");
        d1.j(standByTimeText, spannedG);
        Context contextRequireContext4 = attractionDetailFragment.requireContext();
        C1346t.e(contextRequireContext4, "requireContext(...)");
        String strM = C1917c.m(attraction, contextRequireContext4, zA0, null, 4, null);
        TextView facilityStatusText = attractionDetailFragment.D0().C;
        C1346t.e(facilityStatusText, "facilityStatusText");
        d1.j(facilityStatusText, strM);
        final boolean zP = attractionDetailFragment.P(attraction);
        List<AttractionConditionOperatingV5> listD = C1917c.d(attraction, zA0);
        if (listD != null && listD.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = listD.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((AttractionConditionOperatingV5) it.next()).an() != L.c) {
                z = true;
                break;
            }
        }
        LinearLayout timeOpenLayout = attractionDetailFragment.D0().R;
        C1346t.e(timeOpenLayout, "timeOpenLayout");
        t.o0(attractionDetailFragment, timeOpenLayout, zP, z, false, 4, null);
        LinearLayout timeOpenLayout2 = attractionDetailFragment.D0().R;
        C1346t.e(timeOpenLayout2, "timeOpenLayout");
        C1939o0.A(listD, timeOpenLayout2, new l() { // from class: V8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.F0(this.a, zP, (AttractionConditionOperatingV5) obj);
            }
        });
        LinearLayout timeOpenLayout3 = attractionDetailFragment.D0().R;
        C1346t.e(timeOpenLayout3, "timeOpenLayout");
        r1.b(timeOpenLayout3);
        TextView allNightDayText = attractionDetailFragment.D0().w;
        C1346t.e(allNightDayText, "allNightDayText");
        if (zP) {
            LinearLayout timeOpenLayout4 = attractionDetailFragment.D0().R;
            C1346t.e(timeOpenLayout4, "timeOpenLayout");
            z2 = timeOpenLayout4.getVisibility() == 0;
        }
        allNightDayText.setVisibility(z2 ? 0 : 8);
        LinearLayout operatingLayout = attractionDetailFragment.D0().G;
        C1346t.e(operatingLayout, "operatingLayout");
        r1.b(operatingLayout);
        Button mapButton = attractionDetailFragment.D0().D;
        C1346t.e(mapButton, "mapButton");
        attractionDetailFragment.q0(mapButton, C1908E0.b(attraction), attraction);
        if (!attractionDetailFragment.b0()) {
            Button premierAccessButton = attractionDetailFragment.D0().J;
            C1346t.e(premierAccessButton, "premierAccessButton");
            attractionDetailFragment.s0(premierAccessButton, attraction.jn(), jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g, attraction);
            Button priorityPassButton = attractionDetailFragment.D0().L;
            C1346t.e(priorityPassButton, "priorityPassButton");
            attractionDetailFragment.u0(priorityPassButton, attraction.kn());
            Button entryRequestButton = attractionDetailFragment.D0().z;
            C1346t.e(entryRequestButton, "entryRequestButton");
            attractionDetailFragment.p0(entryRequestButton, attraction.en());
        }
        Collection collectionDn = attraction.dn();
        if (collectionDn.isEmpty()) {
            collectionDn = null;
        }
        if (collectionDn != null && (listT1 = C1321q.T0(collectionDn, new b())) != null) {
            ArrayList arrayList = new ArrayList(C1321q.v(listT1, 10));
            Iterator it2 = listT1.iterator();
            while (it2.hasNext()) {
                arrayList.add(((AttractionEffect) it2.next()).getName());
            }
            LinearLayout linearLayout = attractionDetailFragment.D0().A;
            Context contextRequireContext5 = attractionDetailFragment.requireContext();
            C1346t.e(contextRequireContext5, "requireContext(...)");
            linearLayout.addView(new F(contextRequireContext5, R.string.label_details_type, arrayList));
        }
        LinearLayout explanationLayout = attractionDetailFragment.D0().A;
        C1346t.e(explanationLayout, "explanationLayout");
        attractionDetailFragment.F(attraction, explanationLayout);
        W wLn = attraction.ln();
        W w = wLn.isEmpty() ? null : wLn;
        if (w != null && (listT0 = C1321q.T0(w, new c())) != null) {
            ArrayList arrayList2 = new ArrayList(C1321q.v(listT0, 10));
            Iterator it3 = listT0.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((Restriction) it3.next()).Zm());
            }
            LinearLayout linearLayout2 = attractionDetailFragment.D0().A;
            Context contextRequireContext6 = attractionDetailFragment.requireContext();
            C1346t.e(contextRequireContext6, "requireContext(...)");
            linearLayout2.addView(new F(contextRequireContext6, R.string.label_details_restriction, arrayList2));
        }
        LinearLayout explanationLayout2 = attractionDetailFragment.D0().A;
        C1346t.e(explanationLayout2, "explanationLayout");
        attractionDetailFragment.D(attraction, explanationLayout2);
        TextView notesText = attractionDetailFragment.D0().F;
        C1346t.e(notesText, "notesText");
        attractionDetailFragment.r0(notesText, attraction);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View F0(AttractionDetailFragment attractionDetailFragment, boolean z, AttractionConditionOperatingV5 it) {
        C1346t.f(it, "it");
        ConstraintLayout container = attractionDetailFragment.D0().y;
        C1346t.e(container, "container");
        Date dateFn = it.fn();
        Date dateZm = it.Zm();
        Context contextRequireContext = attractionDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        return t.N(attractionDetailFragment, z, container, dateFn, dateZm, C1917c.e(it, contextRequireContext), it.gn(), C1917c.B(it), it.bn(), 0, null, 768, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(AttractionDetailFragment attractionDetailFragment, StandbyPassCategory standbyPassCategory) {
        attractionDetailFragment.m0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g, standbyPassCategory, (P7.a) attractionDetailFragment.Z().O().e());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(AttractionDetailFragment attractionDetailFragment, PriorityPassMasterByCategory priorityPassMasterByCategory) {
        Context contextRequireContext = attractionDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        attractionDetailFragment.k0(contextRequireContext, 1008, priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g, (P7.a) attractionDetailFragment.Z().O().e());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(AttractionDetailFragment attractionDetailFragment, EntryRequestMasterV2 entryRequestMasterV2) {
        Context contextRequireContext = attractionDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        attractionDetailFragment.w0(contextRequireContext, 1001, entryRequestMasterV2, false, (P7.a) attractionDetailFragment.Z().O().e());
        return G.a;
    }

    public final z4 D0() {
        z4 z4Var = this.binding;
        if (z4Var != null) {
            return z4Var;
        }
        C1346t.w("binding");
        return null;
    }

    public final void J0(z4 z4Var) {
        C1346t.f(z4Var, "<set-?>");
        this.binding = z4Var;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        J0(z4.D(getLayoutInflater()));
        OlcToolbar toolbar = D0().S;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        View viewO = D0().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // V8.t
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LiveData<AttractionV2> liveDataO = Z().O();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataO, viewLifecycleOwner, new l() { // from class: V8.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.E0(this.a, (AttractionV2) obj);
            }
        });
        h0(new l() { // from class: V8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.G0(this.a, (StandbyPassCategory) obj);
            }
        });
        f0(new l() { // from class: V8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.H0(this.a, (PriorityPassMasterByCategory) obj);
            }
        });
        d0(new l() { // from class: V8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttractionDetailFragment.I0(this.a, (EntryRequestMasterV2) obj);
            }
        });
        d.c(R(), new ActionCreate[]{Y().c(S())}, null, null, 6, null);
    }
}
