package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import A8.b;
import K8.Z;
import Ka.l;
import V8.D1;
import X8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTicketConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4361a0;
import kotlin.m;
import p088g8.PremierAccessEntertainment;
import p088g8.PremierAccessTicket;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC5001l6;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.O3;
import p311xa.A0;
import p311xa.C5738p0;
import p311xa.C5742s;
import p311xa.H;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessTicketConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010&\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010\u0004\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTicketConfirmFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/l6;", "b", "Lt7/l6;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "L", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lv8/d;", "d", "Lv8/d;", "J", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Lw8/O3;", "e", "Lw8/O3;", "I", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Ls7/U;", "f", "Ls7/U;", "K", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function0;", "g", "LKa/a;", "onBackHandler", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessTicketConfirmFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC5001l6 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ha.z1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessTicketConfirmFragment.N(this.f34279a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PremierAccessTicketConfirmFragment f46220b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTicketConfirmFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0421a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46221a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f46222b;

            public C0421a(View view, a aVar) {
                this.f46221a = view;
                this.f46222b = aVar;
            }

            public final void a(Long l10) {
                this.f46221a.setOnClickListener(this.f46222b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public a(View view, PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
            this.f46219a = view;
            this.f46220b = premierAccessTicketConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46219a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46219a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0421a(this.f46219a, this)));
            p088g8.d dVarE = this.f46220b.L().e().e();
            if (dVarE == null) {
                return;
            }
            p283v8.d dVarJ = this.f46220b.J();
            O3 o3I = this.f46220b.I();
            String strA4 = dVarE.getFacility().a4();
            List<PremierAccessTicket> listE = this.f46220b.L().x1().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            p283v8.d.c(dVarJ, new ActionCreate[]{o3I.c0(strA4, listE)}, v.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
        premierAccessTicketConfirmFragment.M(O1.d.a(premierAccessTicketConfirmFragment), premierAccessTicketConfirmFragment.I(), premierAccessTicketConfirmFragment.L(), premierAccessTicketConfirmFragment.J(), R$id.premierAccessTicketConfirmFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment) {
        premierAccessTicketConfirmFragment.onBackHandler.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, boolean z10) {
        if (z10) {
            O1.d.a(premierAccessTicketConfirmFragment).L(R$id.action_premierAccessTicketConfirmFragment_to_premierAccessTimeSelectFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(final PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (C5742s.x0(it.getError())) {
            Throwable error = it.getError();
            Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.S(C5742s.h(error, contextRequireContext, false, null, 6, null));
        } else if (C5742s.E0(it.getError())) {
            final Z zB = Z.INSTANCE.b(new l() { // from class: ha.B1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTicketConfirmFragment.T(it, premierAccessTicketConfirmFragment, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: ha.C1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTicketConfirmFragment.V(zB, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
        } else if (C5742s.C0(it.getError())) {
            final Z zB2 = Z.INSTANCE.b(new l() { // from class: ha.D1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTicketConfirmFragment.W(it, premierAccessTicketConfirmFragment, (Z.a) obj);
                }
            });
            zB2.p(new l() { // from class: ha.r1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTicketConfirmFragment.Y(zB2, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB2, "OlcBlurDialogFragment"));
        } else {
            Ka.a aVar = new Ka.a() { // from class: ha.s1
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessTicketConfirmFragment.Z(this.f34253a, it);
                }
            };
            String string = premierAccessTicketConfirmFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            Context contextRequireContext2 = premierAccessTicketConfirmFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: ha.t1
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessTicketConfirmFragment.b0();
                }
            }, aVar, N.DIALOG, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(A8.b bVar, PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessTicketConfirmFragment.getString(R$string.label_premier_access_reselect_facility);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(Z z10, String it) {
        C4448t.f(it, "it");
        O1.d.a(z10).R();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(A8.b bVar, PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessTicketConfirmFragment.getString(R$string.label_premier_access_reselect_begin);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(Z z10, String it) {
        C4448t.f(it, "it");
        O1.d.a(z10).L(R$id.action_premierAccessTicketConfirmFragment_to_premierAccessTicketSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, A8.b bVar) {
        p283v8.d dVarJ = premierAccessTicketConfirmFragment.J();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarJ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(final PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, List list) {
        AbstractC5001l6 abstractC5001l6 = null;
        if (list != null) {
            AbstractC5001l6 abstractC5001l7 = premierAccessTicketConfirmFragment.binding;
            if (abstractC5001l7 == null) {
                C4448t.w("binding");
                abstractC5001l7 = null;
            }
            LinearLayout availableTicketsContainer = abstractC5001l7.f53715y;
            C4448t.e(availableTicketsContainer, "availableTicketsContainer");
        }
        AbstractC5001l6 abstractC5001l8 = premierAccessTicketConfirmFragment.binding;
        if (abstractC5001l8 == null) {
            C4448t.w("binding");
        } else {
            abstractC5001l6 = abstractC5001l8;
        }
        TextView textView = abstractC5001l6.f53708B;
        boolean z10 = false;
        if (list != null && (!list.isEmpty())) {
            z10 = true;
        }
        textView.setEnabled(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 d0(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, PremierAccessTicket ticket) {
        C4448t.f(ticket, "ticket");
        TicketInfoV7 ticketInfoV7Hn = ticket.getTicket().Hn();
        Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        D1 d10 = new D1(contextRequireContext, null, 0, 6, null);
        d10.setNickname(ticketInfoV7Hn != null ? ticketInfoV7Hn.ej() : null);
        d10.H(ticketInfoV7Hn != null ? ticketInfoV7Hn.xk() : null, ticketInfoV7Hn != null ? ticketInfoV7Hn.De() : null);
        d10.setTicketNo(ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null);
        d10.setNeedBorderLine(true);
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(final PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, List it) {
        C4448t.f(it, "it");
        AbstractC5001l6 abstractC5001l6 = premierAccessTicketConfirmFragment.binding;
        if (abstractC5001l6 == null) {
            C4448t.w("binding");
            abstractC5001l6 = null;
        }
        LinearLayout unavailableTicketsContainer = abstractC5001l6.f53711E;
        C4448t.e(unavailableTicketsContainer, "unavailableTicketsContainer");
        C5738p0.A(it, unavailableTicketsContainer, new l() { // from class: ha.A1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.f0(this.f34132a, (PremierAccessTicket) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 f0(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, PremierAccessTicket ticket) {
        C4448t.f(ticket, "ticket");
        TicketInfoV7 ticketInfoV7Hn = ticket.getTicket().Hn();
        Context contextRequireContext = premierAccessTicketConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        D1 d10 = new D1(contextRequireContext, null, 0, 6, null);
        String string = null;
        d10.setNickname(ticketInfoV7Hn != null ? ticketInfoV7Hn.ej() : null);
        d10.H(ticketInfoV7Hn != null ? ticketInfoV7Hn.xk() : null, ticketInfoV7Hn != null ? ticketInfoV7Hn.De() : null);
        d10.setTicketNo(ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null);
        d10.setNeedBorderLine(true);
        if (premierAccessTicketConfirmFragment.L().e().e() instanceof PremierAccessEntertainment) {
            string = premierAccessTicketConfirmFragment.getString(R$string.label_premier_access_ticket_unavailable_reason_show);
        } else {
            p088g8.d dVarE = premierAccessTicketConfirmFragment.L().e().e();
            if (dVarE != null) {
                string = premierAccessTicketConfirmFragment.getString(dVarE.getUnavailableTicketReason());
            }
        }
        d10.setReason(string);
        return d10;
    }

    public final O3 I() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d J() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U K() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore L() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public void M(m mVar, O3 o10, PremierAccessScreenStore premierAccessScreenStore, p283v8.d dVar, int i10) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0422a.a(this, mVar, o10, premierAccessScreenStore, dVar, i10);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC5001l6 abstractC5001l6D = AbstractC5001l6.D(inflater);
        this.binding = abstractC5001l6D;
        if (abstractC5001l6D == null) {
            C4448t.w("binding");
            abstractC5001l6D = null;
        }
        View viewO = abstractC5001l6D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC5001l6 abstractC5001l6 = this.binding;
        if (abstractC5001l6 == null) {
            C4448t.w("binding");
            abstractC5001l6 = null;
        }
        OlcToolbar toolbar = abstractC5001l6.f53709C;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC4361a0(this.onBackHandler));
        H.a(this, new Ka.a() { // from class: ha.q1
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessTicketConfirmFragment.O(this.f34248a);
            }
        });
        if (L().e().e() instanceof PremierAccessEntertainment) {
            AbstractC5001l6 abstractC5001l7 = this.binding;
            if (abstractC5001l7 == null) {
                C4448t.w("binding");
                abstractC5001l7 = null;
            }
            abstractC5001l7.f53707A.setText(getString(R$string.label_premier_access_ticket_confirm_caution_show));
            AbstractC5001l6 abstractC5001l8 = this.binding;
            if (abstractC5001l8 == null) {
                C4448t.w("binding");
                abstractC5001l8 = null;
            }
            TextView nextStep = abstractC5001l8.f53708B;
            C4448t.e(nextStep, "nextStep");
            nextStep.setVisibility(8);
        }
        AbstractC5001l6 abstractC5001l9 = this.binding;
        if (abstractC5001l9 == null) {
            C4448t.w("binding");
            abstractC5001l9 = null;
        }
        TextView nextStep2 = abstractC5001l9.f53708B;
        C4448t.e(nextStep2, "nextStep");
        nextStep2.setOnClickListener(new a(nextStep2, this));
        LiveData<List<PremierAccessTicket>> liveDataX1 = L().x1();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataX1, viewLifecycleOwner, new l() { // from class: ha.v1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.c0(this.f34265a, (List) obj);
            }
        });
        LiveData<List<PremierAccessTicket>> liveDataT1 = L().t1();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataT1, viewLifecycleOwner2, new l() { // from class: ha.w1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.e0(this.f34268a, (List) obj);
            }
        });
        LiveData<Boolean> liveDataY = A0.y(L().n());
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner3, new l() { // from class: ha.x1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.Q(this.f34273a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<A8.b> liveDataA = L().a();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner4, new l() { // from class: ha.y1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTicketConfirmFragment.R(this.f34275a, (b) obj);
            }
        });
        U.x1(K(), "DisneyPremierAccess_TicketConfirmation", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PREMIER_ACCESS_TICKET_CONFIRM);
    }
}
