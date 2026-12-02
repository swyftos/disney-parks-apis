package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import L8.C0379u;
import L8.Y;
import O7.l;
import U7.C1939o0;
import U7.C1960z0;
import W8.D1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTicketConfirmFragment;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.P;
import p079za.G;
import p079za.q;
import w7.U;
import x7.b5;

/* JADX INFO: compiled from: EntryRequestTicketConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestTicketConfirmFragment;", "Le7/b;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "areas", "Lza/G;", "S", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/b5;", "b", "Lx7/b5;", "binding", "Lw8/d;", "c", "Lw8/d;", "G", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "J", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lx8/P;", "e", "Lx8/P;", "F", "()Lx8/P;", "setActionCreator", "(Lx8/P;)V", "actionCreator", "Lw7/U;", "f", "Lw7/U;", "H", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestTicketConfirmFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private b5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public P actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: EntryRequestTicketConfirmFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(EntryRequestTicketConfirmFragment.this).R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, EntryRequestSeatTypeInfo it) {
        C1346t.f(it, "it");
        l lVar = (l) entryRequestTicketConfirmFragment.J().q1().e();
        if ((lVar == null ? -1 : a.a[lVar.ordinal()]) == 1) {
            P1.d.a(entryRequestTicketConfirmFragment).L(R.id.action_entryRequestTicketConfirmFragment_to_entryRequestPreConfirmFragment);
        } else {
            C0379u.Companion companion = C0379u.INSTANCE;
            C0379u.b bVar = C0379u.b.ENTRY_REQUEST;
            String strC4 = it.c4();
            if (strC4 == null) {
                strC4 = "";
            }
            final C0379u c0379uA = companion.a(bVar, strC4);
            c0379uA.Y(new Ka.a() { // from class: W8.G0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTicketConfirmFragment.M(c0379uA);
                }
            });
            c0379uA.Z(new Ka.a() { // from class: W8.H0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTicketConfirmFragment.L(c0379uA);
                }
            });
            c0379uA.N(entryRequestTicketConfirmFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(C0379u c0379u) {
        P1.d.a(c0379u).L(R.id.action_entryRequestTicketConfirmFragment_to_entryRequestSelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(C0379u c0379u) {
        P1.d.a(c0379u).L(R.id.action_entryRequestTicketConfirmFragment_to_entryRequestConfirmFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(final EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, q qVar) {
        C1346t.f(qVar, "<destruct>");
        List list = (List) qVar.a();
        List list2 = (List) qVar.b();
        b5 b5Var = entryRequestTicketConfirmFragment.binding;
        b5 b5Var2 = null;
        if (b5Var == null) {
            C1346t.w("binding");
            b5Var = null;
        }
        LinearLayout availableTicketsContainer = b5Var.z;
        C1346t.e(availableTicketsContainer, "availableTicketsContainer");
        C1939o0.A(list, availableTicketsContainer, new Ka.l() { // from class: W8.I0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.O(this.a, (TicketGroupTicketV3) obj);
            }
        });
        b5 b5Var3 = entryRequestTicketConfirmFragment.binding;
        if (b5Var3 == null) {
            C1346t.w("binding");
        } else {
            b5Var2 = b5Var3;
        }
        LinearLayout unavailableTicketsContainer = b5Var2.E;
        C1346t.e(unavailableTicketsContainer, "unavailableTicketsContainer");
        C1939o0.A(list2, unavailableTicketsContainer, new Ka.l() { // from class: W8.J0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.P(this.a, (TicketGroupTicketV3) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 O(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, TicketGroupTicketV3 ticket) {
        C1346t.f(ticket, "ticket");
        Context contextRequireContext = entryRequestTicketConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        D1 d1 = new D1(contextRequireContext, null, 0, 6, null);
        d1.setTicket(ticket);
        d1.setNeedTicketIcon(false);
        d1.setNeedBorderLine(true);
        return d1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 P(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, TicketGroupTicketV3 ticket) {
        C1346t.f(ticket, "ticket");
        Context contextRequireContext = entryRequestTicketConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        D1 d1 = new D1(contextRequireContext, null, 0, 6, null);
        d1.setTicket(ticket);
        d1.setNeedTicketIcon(false);
        d1.setNeedBorderLine(true);
        d1.setReason(entryRequestTicketConfirmFragment.getString(R.string.label_entry_request_ticket_confirm_unavailable_reason));
        return d1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, boolean z) {
        if (z) {
            List listK = (List) entryRequestTicketConfirmFragment.J().h1().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            if (listK.isEmpty()) {
                Object objE = entryRequestTicketConfirmFragment.J().t1().e();
                jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = objE instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) objE : null;
                if (timeRow == null) {
                    return G.a;
                }
                EntryRequestFacilityStage entryRequestFacilityStage = timeRow.getEntryRequestFacilityStage();
                if (entryRequestFacilityStage.bn().size() > 1) {
                    entryRequestTicketConfirmFragment.S(entryRequestFacilityStage.bn());
                } else {
                    EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) entryRequestFacilityStage.bn().first();
                    if (entryRequestAreaInfo != null) {
                        p066w8.d.c(entryRequestTicketConfirmFragment.G(), new ActionCreate[]{entryRequestTicketConfirmFragment.F().r(entryRequestAreaInfo), entryRequestTicketConfirmFragment.F().C(entryRequestAreaInfo)}, null, null, 6, null);
                    }
                }
            } else {
                P1.d.a(entryRequestTicketConfirmFragment).L(R.id.action_entryRequestTicketConfirmFragment_to_entryRequestConflictFragment);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, boolean z) {
        if (z) {
            p066w8.d.c(entryRequestTicketConfirmFragment.G(), new ActionCreate[]{entryRequestTicketConfirmFragment.F().E((Long) entryRequestTicketConfirmFragment.J().s1().e())}, null, null, 6, null);
        }
        return G.a;
    }

    private final void S(final List<? extends EntryRequestAreaInfo> areas) {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: W8.K0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.V(this.a, areas, (L8.Y.a) obj);
            }
        });
        yB.o(new Ka.l() { // from class: W8.L0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.X(areas, this, (String) obj);
            }
        });
        yB.N(getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, List list, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(entryRequestTicketConfirmFragment.getString(R.string.label_area_select_dialog_description));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String name = ((EntryRequestAreaInfo) it.next()).getName();
            if (name == null) {
                name = "";
            }
            build.a(name, Y.b.PRIMARY);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(List list, EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, String label) {
        C1346t.f(label, "label");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) it.next();
            if (C1346t.a(entryRequestAreaInfo.getName(), label)) {
                p066w8.d.c(entryRequestTicketConfirmFragment.G(), new ActionCreate[]{entryRequestTicketConfirmFragment.F().r(entryRequestAreaInfo), entryRequestTicketConfirmFragment.F().C(entryRequestAreaInfo)}, null, null, 6, null);
                return G.a;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final P F() {
        P p = this.actionCreator;
        if (p != null) {
            return p;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d G() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U H() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final EntryRequestScreenStore J() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData liveDataJ = C1960z0.j(J().k1(), J().k());
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ, viewLifecycleOwner, new Ka.l() { // from class: W8.C0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.N(this.a, (p079za.q) obj);
            }
        });
        LiveData<Boolean> liveDataY = C1960z0.y(J().h1());
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner2, new Ka.l() { // from class: W8.D0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.Q(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = C1960z0.y(J().o1());
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY2, viewLifecycleOwner3, new Ka.l() { // from class: W8.E0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.R(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<EntryRequestSeatTypeInfo> liveDataR1 = J().r1();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataR1, viewLifecycleOwner4, new Ka.l() { // from class: W8.F0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.K(this.a, (EntryRequestSeatTypeInfo) obj);
            }
        });
        H().w1("EntryRequest_TicketConfirmation");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.n0);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        b5 b5VarD = b5.D(inflater);
        this.binding = b5VarD;
        ViewDataBinding viewDataBinding = null;
        if (b5VarD == null) {
            C1346t.w("binding");
            b5VarD = null;
        }
        OlcToolbar toolbar = b5VarD.B;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        ViewDataBinding viewDataBinding2 = this.binding;
        if (viewDataBinding2 == null) {
            C1346t.w("binding");
        } else {
            viewDataBinding = viewDataBinding2;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }
}
