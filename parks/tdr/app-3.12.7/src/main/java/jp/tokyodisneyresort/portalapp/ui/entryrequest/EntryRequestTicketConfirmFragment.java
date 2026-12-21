package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import K8.C0989u;
import K8.Z;
import Ka.l;
import L7.EnumC1451l;
import V8.D1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTicketConfirmFragment;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.Z4;
import p283v8.ActionCreate;
import p296w8.P;
import p311xa.A0;
import p311xa.C5738p0;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: EntryRequestTicketConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestTicketConfirmFragment;", "La7/b;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "areas", "Lza/G;", "R", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/Z4;", "b", "Lt7/Z4;", "binding", "Lv8/d;", "c", "Lv8/d;", "F", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "H", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lw8/P;", "e", "Lw8/P;", "E", "()Lw8/P;", "setActionCreator", "(Lw8/P;)V", "actionCreator", "Ls7/U;", "f", "Ls7/U;", "G", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestTicketConfirmFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Z4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public P actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: EntryRequestTicketConfirmFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43932a;

        static {
            int[] iArr = new int[EnumC1451l.values().length];
            try {
                iArr[EnumC1451l.ENTERTAINMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f43932a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(EntryRequestTicketConfirmFragment.this).R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, EntryRequestSeatTypeInfo it) {
        C4448t.f(it, "it");
        EnumC1451l enumC1451lE = entryRequestTicketConfirmFragment.H().q1().e();
        if ((enumC1451lE == null ? -1 : a.f43932a[enumC1451lE.ordinal()]) == 1) {
            O1.d.a(entryRequestTicketConfirmFragment).L(R$id.action_entryRequestTicketConfirmFragment_to_entryRequestPreConfirmFragment);
        } else {
            C0989u.Companion companion = C0989u.INSTANCE;
            C0989u.b bVar = C0989u.b.ENTRY_REQUEST;
            String strC4 = it.c4();
            if (strC4 == null) {
                strC4 = "";
            }
            final C0989u c0989uA = companion.a(bVar, strC4);
            c0989uA.W(new Ka.a() { // from class: V8.G0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTicketConfirmFragment.K(c0989uA);
                }
            });
            c0989uA.Y(new Ka.a() { // from class: V8.H0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTicketConfirmFragment.J(c0989uA);
                }
            });
            c0989uA.L(entryRequestTicketConfirmFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(C0989u c0989u) {
        O1.d.a(c0989u).L(R$id.action_entryRequestTicketConfirmFragment_to_entryRequestSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(C0989u c0989u) {
        O1.d.a(c0989u).L(R$id.action_entryRequestTicketConfirmFragment_to_entryRequestConfirmFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(final EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, q qVar) {
        C4448t.f(qVar, "<destruct>");
        List list = (List) qVar.a();
        List list2 = (List) qVar.b();
        Z4 z10 = entryRequestTicketConfirmFragment.binding;
        Z4 z11 = null;
        if (z10 == null) {
            C4448t.w("binding");
            z10 = null;
        }
        LinearLayout availableTicketsContainer = z10.f53114z;
        C4448t.e(availableTicketsContainer, "availableTicketsContainer");
        C5738p0.A(list, availableTicketsContainer, new l() { // from class: V8.I0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.M(this.f12227a, (TicketGroupTicketV3) obj);
            }
        });
        Z4 z12 = entryRequestTicketConfirmFragment.binding;
        if (z12 == null) {
            C4448t.w("binding");
        } else {
            z11 = z12;
        }
        LinearLayout unavailableTicketsContainer = z11.f53110E;
        C4448t.e(unavailableTicketsContainer, "unavailableTicketsContainer");
        C5738p0.A(list2, unavailableTicketsContainer, new l() { // from class: V8.J0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.N(this.f12229a, (TicketGroupTicketV3) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 M(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, TicketGroupTicketV3 ticket) {
        C4448t.f(ticket, "ticket");
        Context contextRequireContext = entryRequestTicketConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        D1 d10 = new D1(contextRequireContext, null, 0, 6, null);
        d10.setTicket(ticket);
        d10.setNeedTicketIcon(false);
        d10.setNeedBorderLine(true);
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 N(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, TicketGroupTicketV3 ticket) {
        C4448t.f(ticket, "ticket");
        Context contextRequireContext = entryRequestTicketConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        D1 d10 = new D1(contextRequireContext, null, 0, 6, null);
        d10.setTicket(ticket);
        d10.setNeedTicketIcon(false);
        d10.setNeedBorderLine(true);
        d10.setReason(entryRequestTicketConfirmFragment.getString(R$string.label_entry_request_ticket_confirm_unavailable_reason));
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, boolean z10) {
        if (z10) {
            List<M7.e> listE = entryRequestTicketConfirmFragment.H().h1().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            if (listE.isEmpty()) {
                jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVarE = entryRequestTicketConfirmFragment.H().t1().e();
                jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = aVarE instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) aVarE : null;
                if (timeRow == null) {
                    return G.f62060a;
                }
                EntryRequestFacilityStage entryRequestFacilityStage = timeRow.getEntryRequestFacilityStage();
                if (entryRequestFacilityStage.Hn().size() > 1) {
                    entryRequestTicketConfirmFragment.R(entryRequestFacilityStage.Hn());
                } else {
                    EntryRequestAreaInfo entryRequestAreaInfoFirst = entryRequestFacilityStage.Hn().first();
                    if (entryRequestAreaInfoFirst != null) {
                        p283v8.d.c(entryRequestTicketConfirmFragment.F(), new ActionCreate[]{entryRequestTicketConfirmFragment.E().s(entryRequestAreaInfoFirst), entryRequestTicketConfirmFragment.E().D(entryRequestAreaInfoFirst)}, null, null, 6, null);
                    }
                }
            } else {
                O1.d.a(entryRequestTicketConfirmFragment).L(R$id.action_entryRequestTicketConfirmFragment_to_entryRequestConflictFragment);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, boolean z10) {
        if (z10) {
            p283v8.d.c(entryRequestTicketConfirmFragment.F(), new ActionCreate[]{entryRequestTicketConfirmFragment.E().F(entryRequestTicketConfirmFragment.H().s1().e())}, null, null, 6, null);
        }
        return G.f62060a;
    }

    private final void R(final List<? extends EntryRequestAreaInfo> areas) {
        Z zB = Z.INSTANCE.b(new l() { // from class: V8.K0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.T(this.f12231a, areas, (K8.Z.a) obj);
            }
        });
        zB.p(new l() { // from class: V8.L0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.V(areas, this, (String) obj);
            }
        });
        zB.L(getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, List list, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(entryRequestTicketConfirmFragment.getString(R$string.label_area_select_dialog_description));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String name = ((EntryRequestAreaInfo) it.next()).getName();
            if (name == null) {
                name = "";
            }
            build.a(name, Z.b.PRIMARY);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(List list, EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, String label) {
        C4448t.f(label, "label");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) it.next();
            if (C4448t.a(entryRequestAreaInfo.getName(), label)) {
                p283v8.d.c(entryRequestTicketConfirmFragment.F(), new ActionCreate[]{entryRequestTicketConfirmFragment.E().s(entryRequestAreaInfo), entryRequestTicketConfirmFragment.E().D(entryRequestAreaInfo)}, null, null, 6, null);
                return G.f62060a;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final P E() {
        P p10 = this.actionCreator;
        if (p10 != null) {
            return p10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d F() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U G() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final EntryRequestScreenStore H() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData liveDataJ = A0.j(H().k1(), H().k());
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ, viewLifecycleOwner, new l() { // from class: V8.C0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.L(this.f12208a, (p337za.q) obj);
            }
        });
        LiveData<Boolean> liveDataY = A0.y(H().h1());
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner2, new l() { // from class: V8.D0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.O(this.f12212a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = A0.y(H().o1());
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataY2, viewLifecycleOwner3, new l() { // from class: V8.E0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.Q(this.f12217a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<EntryRequestSeatTypeInfo> liveDataR1 = H().r1();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataR1, viewLifecycleOwner4, new l() { // from class: V8.F0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketConfirmFragment.I(this.f12220a, (EntryRequestSeatTypeInfo) obj);
            }
        });
        U.x1(G(), "EntryRequest_TicketConfirmation", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ENTRY_REQUEST_CONFIRM_TICKET);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        Z4 z4D = Z4.D(inflater);
        this.binding = z4D;
        Z4 z10 = null;
        if (z4D == null) {
            C4448t.w("binding");
            z4D = null;
        }
        OlcToolbar toolbar = z4D.f53107B;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        Z4 z11 = this.binding;
        if (z11 == null) {
            C4448t.w("binding");
        } else {
            z10 = z11;
        }
        View viewO = z10.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }
}
