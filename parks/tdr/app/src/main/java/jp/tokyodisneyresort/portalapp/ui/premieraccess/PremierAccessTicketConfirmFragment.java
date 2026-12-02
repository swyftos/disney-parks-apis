package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import B8.b;
import Ka.l;
import L8.Y;
import O1.m;
import U7.C1939o0;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import W8.D1;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import h8.n;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTicketConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1802o3;
import p079za.G;
import w7.U;
import x7.n6;

/* JADX INFO: compiled from: PremierAccessTicketConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010&\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010\u0004\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTicketConfirmFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/n6;", "b", "Lx7/n6;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "N", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/d;", "d", "Lw8/d;", "L", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Lx8/o3;", "e", "Lx8/o3;", "K", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Lw7/U;", "f", "Lw7/U;", "M", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function0;", "g", "LKa/a;", "onBackHandler", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessTicketConfirmFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private n6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ia.y1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessTicketConfirmFragment.P(this.a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PremierAccessTicketConfirmFragment b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTicketConfirmFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0152a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0152a(View view, a aVar) {
                this.a = view;
                this.b = aVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public a(View view, PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
            this.a = view;
            this.b = premierAccessTicketConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0152a(this.a, this)));
            h8.d dVar = (h8.d) this.b.N().e().e();
            if (dVar == null) {
                return;
            }
            p066w8.d dVarL = this.b.L();
            C1802o3 c1802o3K = this.b.K();
            String strA4 = dVar.L4().a4();
            List<n> listK = (List) this.b.N().x1().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            p066w8.d.c(dVarL, new ActionCreate[]{c1802o3K.d0(strA4, listK)}, u.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
        premierAccessTicketConfirmFragment.O(P1.d.a(premierAccessTicketConfirmFragment), premierAccessTicketConfirmFragment.K(), premierAccessTicketConfirmFragment.N(), premierAccessTicketConfirmFragment.L(), R.id.premierAccessTicketConfirmFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
        premierAccessTicketConfirmFragment.onBackHandler.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, boolean z) {
        if (z) {
            P1.d.a(premierAccessTicketConfirmFragment).L(R.id.action_premierAccessTicketConfirmFragment_to_premierAccessTimeSelectFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(final PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (C1946s.y0(it.getError())) {
            Throwable error = it.getError();
            Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.S(C1946s.h(error, contextRequireContext, false, null, 6, null));
        } else if (C1946s.F0(it.getError())) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: ia.A1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTicketConfirmFragment.V(it, premierAccessTicketConfirmFragment, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: ia.B1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTicketConfirmFragment.X(yB, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
        } else if (C1946s.D0(it.getError())) {
            final Y yB2 = Y.INSTANCE.b(new l() { // from class: ia.C1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTicketConfirmFragment.Y(it, premierAccessTicketConfirmFragment, (Y.a) obj);
                }
            });
            yB2.o(new l() { // from class: ia.q1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTicketConfirmFragment.Z(yB2, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB2, "OlcBlurDialogFragment"));
        } else {
            Ka.a aVar = new Ka.a() { // from class: ia.r1
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessTicketConfirmFragment.a0(this.a, it);
                }
            };
            String string = premierAccessTicketConfirmFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            Context contextRequireContext2 = premierAccessTicketConfirmFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: ia.s1
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessTicketConfirmFragment.b0();
                }
            }, aVar, L.DIALOG, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(B8.b bVar, PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessTicketConfirmFragment.getString(R.string.label_premier_access_reselect_facility);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(Y y, String it) {
        C1346t.f(it, "it");
        P1.d.a(y).R();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(B8.b bVar, PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessTicketConfirmFragment.getString(R.string.label_premier_access_reselect_begin);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(Y y, String it) {
        C1346t.f(it, "it");
        P1.d.a(y).L(R.id.action_premierAccessTicketConfirmFragment_to_premierAccessTicketSelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, B8.b bVar) {
        p066w8.d dVarL = premierAccessTicketConfirmFragment.L();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarL, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(final PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, List list) {
        n6 n6Var = null;
        if (list != null) {
            n6 n6Var2 = premierAccessTicketConfirmFragment.binding;
            if (n6Var2 == null) {
                C1346t.w("binding");
                n6Var2 = null;
            }
            LinearLayout availableTicketsContainer = n6Var2.y;
            C1346t.e(availableTicketsContainer, "availableTicketsContainer");
        }
        n6 n6Var3 = premierAccessTicketConfirmFragment.binding;
        if (n6Var3 == null) {
            C1346t.w("binding");
        } else {
            n6Var = n6Var3;
        }
        TextView textView = n6Var.B;
        boolean z = false;
        if (list != null && (!list.isEmpty())) {
            z = true;
        }
        textView.setEnabled(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 d0(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, n ticket) {
        C1346t.f(ticket, "ticket");
        TicketInfoV7 ticketInfoV7Bn = ticket.g().bn();
        Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        D1 d1 = new D1(contextRequireContext, null, 0, 6, null);
        d1.setNickname(ticketInfoV7Bn != null ? ticketInfoV7Bn.Gi() : null);
        d1.G(ticketInfoV7Bn != null ? ticketInfoV7Bn.Xj() : null, ticketInfoV7Bn != null ? ticketInfoV7Bn.oe() : null);
        d1.setTicketNo(ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null);
        d1.setNeedBorderLine(true);
        return d1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(final PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, List it) {
        C1346t.f(it, "it");
        n6 n6Var = premierAccessTicketConfirmFragment.binding;
        if (n6Var == null) {
            C1346t.w("binding");
            n6Var = null;
        }
        LinearLayout unavailableTicketsContainer = n6Var.E;
        C1346t.e(unavailableTicketsContainer, "unavailableTicketsContainer");
        C1939o0.A(it, unavailableTicketsContainer, new l() { // from class: ia.z1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.f0(this.a, (n) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 f0(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, n ticket) {
        C1346t.f(ticket, "ticket");
        TicketInfoV7 ticketInfoV7Bn = ticket.g().bn();
        Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        D1 d1 = new D1(contextRequireContext, null, 0, 6, null);
        String string = null;
        d1.setNickname(ticketInfoV7Bn != null ? ticketInfoV7Bn.Gi() : null);
        d1.G(ticketInfoV7Bn != null ? ticketInfoV7Bn.Xj() : null, ticketInfoV7Bn != null ? ticketInfoV7Bn.oe() : null);
        d1.setTicketNo(ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null);
        d1.setNeedBorderLine(true);
        if (((h8.d) premierAccessTicketConfirmFragment.N().e().e()) instanceof h8.b) {
            string = premierAccessTicketConfirmFragment.getString(R.string.label_premier_access_ticket_unavailable_reason_show);
        } else {
            h8.d dVar = (h8.d) premierAccessTicketConfirmFragment.N().e().e();
            if (dVar != null) {
                string = premierAccessTicketConfirmFragment.getString(dVar.b());
            }
        }
        d1.setReason(string);
        return d1;
    }

    public final C1802o3 K() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d L() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U M() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore N() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void O(m mVar, C1802o3 c1802o3, PremierAccessScreenStore premierAccessScreenStore, p066w8.d dVar, int i) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0153a.a(this, mVar, c1802o3, premierAccessScreenStore, dVar, i);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = n6.D(inflater);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        n6 n6Var = this.binding;
        n6 n6Var2 = null;
        if (n6Var == null) {
            C1346t.w("binding");
            n6Var = null;
        }
        OlcToolbar toolbar = n6Var.C;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new jp.tokyodisneyresort.portalapp.utils.Y(this.onBackHandler));
        U7.G.a(this, new Ka.a() { // from class: ia.p1
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessTicketConfirmFragment.Q(this.a);
            }
        });
        if (((h8.d) N().e().e()) instanceof h8.b) {
            n6 n6Var3 = this.binding;
            if (n6Var3 == null) {
                C1346t.w("binding");
                n6Var3 = null;
            }
            n6Var3.A.setText(getString(R.string.label_premier_access_ticket_confirm_caution_show));
            n6 n6Var4 = this.binding;
            if (n6Var4 == null) {
                C1346t.w("binding");
                n6Var4 = null;
            }
            TextView nextStep = n6Var4.B;
            C1346t.e(nextStep, "nextStep");
            nextStep.setVisibility(8);
        }
        n6 n6Var5 = this.binding;
        if (n6Var5 == null) {
            C1346t.w("binding");
        } else {
            n6Var2 = n6Var5;
        }
        TextView nextStep2 = n6Var2.B;
        C1346t.e(nextStep2, "nextStep");
        nextStep2.setOnClickListener(new a(nextStep2, this));
        LiveData<List<n>> liveDataX1 = N().x1();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX1, viewLifecycleOwner, new l() { // from class: ia.u1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.c0(this.a, (List) obj);
            }
        });
        LiveData<List<n>> liveDataT1 = N().t1();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataT1, viewLifecycleOwner2, new l() { // from class: ia.v1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.e0(this.a, (List) obj);
            }
        });
        LiveData<Boolean> liveDataY = C1960z0.y(N().n());
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner3, new l() { // from class: ia.w1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.R(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<B8.b> liveDataA = N().a();
        androidx.lifecycle.m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner4, new l() { // from class: ia.x1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.S(this.a, (b) obj);
            }
        });
        M().w1("DisneyPremierAccess_TicketConfirmation");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.W1);
    }
}
