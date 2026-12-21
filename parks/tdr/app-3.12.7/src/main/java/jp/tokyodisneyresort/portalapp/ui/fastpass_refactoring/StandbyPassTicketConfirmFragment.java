package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import A8.b;
import Ka.l;
import R7.FastPassTicket;
import R7.v;
import V8.D1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTicketConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import kotlin.m;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC5072t6;
import p283v8.ActionCreate;
import p296w8.V3;
import p311xa.A0;
import p311xa.C5738p0;
import p311xa.H;
import p337za.G;

/* JADX INFO: compiled from: StandbyPassTicketConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00109\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00108R\u0014\u0010=\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u00108¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassTicketConfirmFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/a;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/t6;", "b", "Lt7/t6;", "binding", "Lv8/d;", "c", "Lv8/d;", "E", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "G", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lw8/V3;", "e", "Lw8/V3;", "D", "()Lw8/V3;", "setActionCreator", "(Lw8/V3;)V", "actionCreator", "Ls7/U;", "f", "Ls7/U;", "F", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Ls7/b;", "q", "()Ls7/b;", "attractionScreenName", "i", "shopScreenName", "j", "restaurantScreenName", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StandbyPassTicketConfirmFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC5072t6 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment = StandbyPassTicketConfirmFragment.this;
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0380a.b(standbyPassTicketConfirmFragment, O1.d.a(standbyPassTicketConfirmFragment), StandbyPassTicketConfirmFragment.this.D(), StandbyPassTicketConfirmFragment.this.G(), StandbyPassTicketConfirmFragment.this.E(), null, 16, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(final StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, final A8.b actionError) {
        C4448t.f(actionError, "actionError");
        Throwable error = actionError.getError();
        Ka.a aVar = new Ka.a() { // from class: d9.j0
            @Override // Ka.a
            public final Object invoke() {
                return StandbyPassTicketConfirmFragment.I(this.f32923a, actionError);
            }
        };
        Context contextRequireContext = standbyPassTicketConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        Ka.a aVar2 = new Ka.a() { // from class: d9.k0
            @Override // Ka.a
            public final Object invoke() {
                return StandbyPassTicketConfirmFragment.J();
            }
        };
        N n10 = N.DIALOG;
        String string = standbyPassTicketConfirmFragment.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        M.s(contextRequireContext, error, aVar2, aVar, n10, string, false, 64, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, A8.b bVar) {
        p283v8.d dVarE = standbyPassTicketConfirmFragment.E();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarE, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(final StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, List list) {
        if (list != null) {
            AbstractC5072t6 abstractC5072t6 = standbyPassTicketConfirmFragment.binding;
            if (abstractC5072t6 == null) {
                C4448t.w("binding");
                abstractC5072t6 = null;
            }
            LinearLayout availableTicketsContainer = abstractC5072t6.f54128z;
            C4448t.e(availableTicketsContainer, "availableTicketsContainer");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 L(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, FastPassTicket ticket) {
        C4448t.f(ticket, "ticket");
        TicketInfoV7 ticketInfoV7Hn = ticket.getTicket().Hn();
        Context contextRequireContext = standbyPassTicketConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        D1 d10 = new D1(contextRequireContext, null, 0, 6, null);
        d10.setNickname(ticketInfoV7Hn != null ? ticketInfoV7Hn.ej() : null);
        d10.H(ticketInfoV7Hn != null ? ticketInfoV7Hn.xk() : null, ticketInfoV7Hn != null ? ticketInfoV7Hn.De() : null);
        d10.setTicketNo(ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null);
        d10.setNeedBorderLine(true);
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(final StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, List it) {
        C4448t.f(it, "it");
        AbstractC5072t6 abstractC5072t6 = standbyPassTicketConfirmFragment.binding;
        if (abstractC5072t6 == null) {
            C4448t.w("binding");
            abstractC5072t6 = null;
        }
        LinearLayout unavailableTicketsContainer = abstractC5072t6.f54124E;
        C4448t.e(unavailableTicketsContainer, "unavailableTicketsContainer");
        C5738p0.A(it, unavailableTicketsContainer, new l() { // from class: d9.i0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTicketConfirmFragment.N(this.f32921a, (FastPassTicket) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 N(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, FastPassTicket ticket) {
        C4448t.f(ticket, "ticket");
        TicketInfoV7 ticketInfoV7Hn = ticket.getTicket().Hn();
        Context contextRequireContext = standbyPassTicketConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        D1 d10 = new D1(contextRequireContext, null, 0, 6, null);
        String strC = null;
        d10.setNickname(ticketInfoV7Hn != null ? ticketInfoV7Hn.ej() : null);
        d10.H(ticketInfoV7Hn != null ? ticketInfoV7Hn.xk() : null, ticketInfoV7Hn != null ? ticketInfoV7Hn.De() : null);
        d10.setTicketNo(ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null);
        d10.setNeedBorderLine(true);
        v vVarE = standbyPassTicketConfirmFragment.G().e().e();
        if (vVarE != null) {
            Context contextRequireContext2 = standbyPassTicketConfirmFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            strC = vVarE.c(contextRequireContext2);
        }
        d10.setReason(strC);
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0380a.b(standbyPassTicketConfirmFragment, O1.d.a(standbyPassTicketConfirmFragment), standbyPassTicketConfirmFragment.D(), standbyPassTicketConfirmFragment.G(), standbyPassTicketConfirmFragment.E(), null, 16, null);
        return G.f62060a;
    }

    public void C(Context context, b bVar) {
        d.a.a(this, context, bVar);
    }

    public final V3 D() {
        V3 v10 = this.actionCreator;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d E() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U F() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final RefactoredFastPassScreenStore G() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a
    public void P(m mVar, V3 v10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, p283v8.d dVar, Date date) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0380a.a(this, mVar, v10, refactoredFastPassScreenStore, dVar, date);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b i() {
        return EnumC4875b.STANDBY_PASS_CONFIRM_TICKET;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b j() {
        return EnumC4875b.STANDBY_PASS_CONFIRM_TICKET;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<List<FastPassTicket>> liveDataN0 = G().N0();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataN0, viewLifecycleOwner, new l() { // from class: d9.f0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTicketConfirmFragment.K(this.f32912a, (List) obj);
            }
        });
        LiveData<List<FastPassTicket>> liveDataK0 = G().K0();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataK0, viewLifecycleOwner2, new l() { // from class: d9.g0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTicketConfirmFragment.M(this.f32915a, (List) obj);
            }
        });
        LiveData<A8.b> liveDataA = G().a();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: d9.h0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTicketConfirmFragment.H(this.f32918a, (b) obj);
            }
        });
        U.x1(F(), "StandbyPass_TicketConfirmation", null, 2, null);
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        C(contextRequireContext, G().c().e());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC5072t6 abstractC5072t6D = AbstractC5072t6.D(inflater);
        this.binding = abstractC5072t6D;
        AbstractC5072t6 abstractC5072t6 = null;
        if (abstractC5072t6D == null) {
            C4448t.w("binding");
            abstractC5072t6D = null;
        }
        OlcToolbar toolbar = abstractC5072t6D.f54121B;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        H.a(this, new Ka.a() { // from class: d9.m0
            @Override // Ka.a
            public final Object invoke() {
                return StandbyPassTicketConfirmFragment.O(this.f32931a);
            }
        });
        AbstractC5072t6 abstractC5072t7 = this.binding;
        if (abstractC5072t7 == null) {
            C4448t.w("binding");
        } else {
            abstractC5072t6 = abstractC5072t7;
        }
        View viewO = abstractC5072t6.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b q() {
        return EnumC4875b.STANDBY_PASS_ATTRACTION_CONFIRM_TICKET;
    }
}
