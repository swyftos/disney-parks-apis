package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import B8.b;
import Ka.l;
import O1.m;
import U7.C1939o0;
import U7.C1960z0;
import U7.r;
import U7.v;
import W8.D1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTicketConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.C1847v3;
import p079za.G;
import w7.U;
import x7.v6;

/* JADX INFO: compiled from: StandbyPassTicketConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00109\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00108R\u0014\u0010=\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u00108¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassTicketConfirmFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/a;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/v6;", "b", "Lx7/v6;", "binding", "Lw8/d;", "c", "Lw8/d;", "F", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "H", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lx8/v3;", "e", "Lx8/v3;", "D", "()Lx8/v3;", "setActionCreator", "(Lx8/v3;)V", "actionCreator", "Lw7/U;", "f", "Lw7/U;", "G", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lw7/b;", "q", "()Lw7/b;", "attractionScreenName", "h", "shopScreenName", "m", "restaurantScreenName", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class StandbyPassTicketConfirmFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a, d {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private v6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1847v3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment = StandbyPassTicketConfirmFragment.this;
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0111a.b(standbyPassTicketConfirmFragment, P1.d.a(standbyPassTicketConfirmFragment), StandbyPassTicketConfirmFragment.this.D(), StandbyPassTicketConfirmFragment.this.H(), StandbyPassTicketConfirmFragment.this.F(), null, 16, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(final StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, final B8.b actionError) {
        C1346t.f(actionError, "actionError");
        Throwable error = actionError.getError();
        Ka.a aVar = new Ka.a() { // from class: e9.j0
            @Override // Ka.a
            public final Object invoke() {
                return StandbyPassTicketConfirmFragment.K(this.a, actionError);
            }
        };
        Context contextRequireContext = standbyPassTicketConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        Ka.a aVar2 = new Ka.a() { // from class: e9.k0
            @Override // Ka.a
            public final Object invoke() {
                return StandbyPassTicketConfirmFragment.L();
            }
        };
        L l = L.DIALOG;
        String string = standbyPassTicketConfirmFragment.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        K.s(contextRequireContext, error, aVar2, aVar, l, string, false, 64, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, B8.b bVar) {
        p066w8.d dVarF = standbyPassTicketConfirmFragment.F();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarF, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(final StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, List list) {
        if (list != null) {
            v6 v6Var = standbyPassTicketConfirmFragment.binding;
            if (v6Var == null) {
                C1346t.w("binding");
                v6Var = null;
            }
            LinearLayout availableTicketsContainer = v6Var.z;
            C1346t.e(availableTicketsContainer, "availableTicketsContainer");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 N(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, r ticket) {
        C1346t.f(ticket, "ticket");
        TicketInfoV7 ticketInfoV7Bn = ticket.g().bn();
        Context contextRequireContext = standbyPassTicketConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        D1 d1 = new D1(contextRequireContext, null, 0, 6, null);
        d1.setNickname(ticketInfoV7Bn != null ? ticketInfoV7Bn.Gi() : null);
        d1.G(ticketInfoV7Bn != null ? ticketInfoV7Bn.Xj() : null, ticketInfoV7Bn != null ? ticketInfoV7Bn.oe() : null);
        d1.setTicketNo(ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null);
        d1.setNeedBorderLine(true);
        return d1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(final StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, List it) {
        C1346t.f(it, "it");
        v6 v6Var = standbyPassTicketConfirmFragment.binding;
        if (v6Var == null) {
            C1346t.w("binding");
            v6Var = null;
        }
        LinearLayout unavailableTicketsContainer = v6Var.E;
        C1346t.e(unavailableTicketsContainer, "unavailableTicketsContainer");
        C1939o0.A(it, unavailableTicketsContainer, new l() { // from class: e9.i0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTicketConfirmFragment.P(this.a, (r) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 P(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, r ticket) {
        C1346t.f(ticket, "ticket");
        TicketInfoV7 ticketInfoV7Bn = ticket.g().bn();
        Context contextRequireContext = standbyPassTicketConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        D1 d1 = new D1(contextRequireContext, null, 0, 6, null);
        String strC = null;
        d1.setNickname(ticketInfoV7Bn != null ? ticketInfoV7Bn.Gi() : null);
        d1.G(ticketInfoV7Bn != null ? ticketInfoV7Bn.Xj() : null, ticketInfoV7Bn != null ? ticketInfoV7Bn.oe() : null);
        d1.setTicketNo(ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null);
        d1.setNeedBorderLine(true);
        v vVar = (v) standbyPassTicketConfirmFragment.H().e().e();
        if (vVar != null) {
            Context contextRequireContext2 = standbyPassTicketConfirmFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            strC = vVar.c(contextRequireContext2);
        }
        d1.setReason(strC);
        return d1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0111a.b(standbyPassTicketConfirmFragment, P1.d.a(standbyPassTicketConfirmFragment), standbyPassTicketConfirmFragment.D(), standbyPassTicketConfirmFragment.H(), standbyPassTicketConfirmFragment.F(), null, 16, null);
        return G.a;
    }

    public void C(Context context, b bVar) {
        d.a.a(this, context, bVar);
    }

    public final C1847v3 D() {
        C1847v3 c1847v3 = this.actionCreator;
        if (c1847v3 != null) {
            return c1847v3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d F() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U G() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final RefactoredFastPassScreenStore H() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a
    public void T(m mVar, C1847v3 c1847v3, RefactoredFastPassScreenStore refactoredFastPassScreenStore, p066w8.d dVar, Date date) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0111a.a(this, mVar, c1847v3, refactoredFastPassScreenStore, dVar, date);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b h() {
        return w7.b.G1;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b m() {
        return w7.b.G1;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<List<r>> liveDataN0 = H().N0();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataN0, viewLifecycleOwner, new l() { // from class: e9.f0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTicketConfirmFragment.M(this.a, (List) obj);
            }
        });
        LiveData<List<r>> liveDataK0 = H().K0();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataK0, viewLifecycleOwner2, new l() { // from class: e9.g0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTicketConfirmFragment.O(this.a, (List) obj);
            }
        });
        LiveData<B8.b> liveDataA = H().a();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: e9.h0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTicketConfirmFragment.J(this.a, (b) obj);
            }
        });
        G().w1("StandbyPass_TicketConfirmation");
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        C(contextRequireContext, (b) H().c().e());
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        v6 v6VarD = v6.D(inflater);
        this.binding = v6VarD;
        ViewDataBinding viewDataBinding = null;
        if (v6VarD == null) {
            C1346t.w("binding");
            v6VarD = null;
        }
        OlcToolbar toolbar = v6VarD.B;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        U7.G.a(this, new Ka.a() { // from class: e9.m0
            @Override // Ka.a
            public final Object invoke() {
                return StandbyPassTicketConfirmFragment.Q(this.a);
            }
        });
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

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b q() {
        return w7.b.l2;
    }
}
