package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
import M7.e;
import V8.Q;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConflictFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4361a0;
import kotlin.m;
import p088g8.PremierAccessOffer;
import p088g8.d;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.F4;
import p283v8.ActionCreate;
import p296w8.O3;
import p311xa.A0;
import p311xa.C5738p0;
import p311xa.H;
import p311xa.Q0;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessConflictFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R(\u0010\u001e\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConflictFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/F4;", "b", "Lt7/F4;", "binding", "Lv8/d;", "c", "Lv8/d;", "A", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "D", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/O3;", "e", "Lw8/O3;", "z", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Ls7/U;", "f", "Ls7/U;", "C", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function0;", "g", "LKa/a;", "onBackHandler", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessConflictFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private F4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ha.W
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessConflictFragment.F(this.f34189a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PremierAccessConflictFragment f46145b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConflictFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0419a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46146a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f46147b;

            public C0419a(View view, a aVar) {
                this.f46146a = view;
                this.f46147b = aVar;
            }

            public final void a(Long l10) {
                this.f46146a.setOnClickListener(this.f46147b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public a(View view, PremierAccessConflictFragment premierAccessConflictFragment) {
            this.f46144a = view;
            this.f46145b = premierAccessConflictFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46144a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46144a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0419a(this.f46144a, this)));
            O1.d.a(this.f46145b).L(R$id.action_premierAccessConflictFragment_to_premierAccessConfirmFragment);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Q0.Q((e) t10), Q0.Q((e) t11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(PremierAccessConflictFragment premierAccessConflictFragment) {
        premierAccessConflictFragment.E(O1.d.a(premierAccessConflictFragment), premierAccessConflictFragment.z(), premierAccessConflictFragment.D(), premierAccessConflictFragment.A(), R$id.premierAccessConflictFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(PremierAccessConflictFragment premierAccessConflictFragment) {
        premierAccessConflictFragment.onBackHandler.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(PremierAccessConflictFragment premierAccessConflictFragment, p088g8.d it) {
        C4448t.f(it, "it");
        M7.a facility = it.getFacility();
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = premierAccessConflictFragment.D().c().e();
        if (bVarE == null) {
            return G.f62060a;
        }
        F4 f10 = premierAccessConflictFragment.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        f10.f52083w.f54440w.K(facility.Hh(), facility.getParkType(), bVarE.getSelectedIconRes());
        F4 f12 = premierAccessConflictFragment.binding;
        if (f12 == null) {
            C4448t.w("binding");
        } else {
            f11 = f12;
        }
        f11.f52083w.f54441x.setText(facility.getName());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(final PremierAccessConflictFragment premierAccessConflictFragment, List it) {
        C4448t.f(it, "it");
        p283v8.d.c(premierAccessConflictFragment.A(), new ActionCreate[]{premierAccessConflictFragment.z().P()}, null, null, 6, null);
        F4 f10 = premierAccessConflictFragment.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        f10.f52083w.f54443z.removeAllViews();
        List listT0 = C4423q.T0(it, new b());
        F4 f12 = premierAccessConflictFragment.binding;
        if (f12 == null) {
            C4448t.w("binding");
        } else {
            f11 = f12;
        }
        LinearLayout reservationListContainer = f11.f52083w.f54443z;
        C4448t.e(reservationListContainer, "reservationListContainer");
        C5738p0.A(listT0, reservationListContainer, new l() { // from class: ha.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConflictFragment.J(this.f34191a, (e) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q J(PremierAccessConflictFragment premierAccessConflictFragment, e it) {
        C4448t.f(it, "it");
        Context contextRequireContext = premierAccessConflictFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        Q q10 = new Q(contextRequireContext, null, 0, 6, null);
        q10.setReservationData(it);
        return q10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(PremierAccessConflictFragment premierAccessConflictFragment, PremierAccessOffer it) {
        C4448t.f(it, "it");
        Date startAt = it.getStartAt();
        String string = premierAccessConflictFragment.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        String strA = O.a(startAt, string);
        Date endAt = it.getEndAt();
        String string2 = premierAccessConflictFragment.getString(R$string.label_time);
        C4448t.e(string2, "getString(...)");
        String string3 = premierAccessConflictFragment.getString(R$string.label_fastpass_time_format, strA, O.a(endAt, string2));
        C4448t.e(string3, "getString(...)");
        String string4 = premierAccessConflictFragment.getString(premierAccessConflictFragment.D().c().e() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k ? R$string.label_fastpass_show_use_time : R$string.label_fastpass_use_time, string3);
        C4448t.e(string4, "getString(...)");
        F4 f10 = premierAccessConflictFragment.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        f10.f52083w.f54437E.setText(string4);
        F4 f12 = premierAccessConflictFragment.binding;
        if (f12 == null) {
            C4448t.w("binding");
        } else {
            f11 = f12;
        }
        TextView useTimeCaption = f11.f52083w.f54438F;
        C4448t.e(useTimeCaption, "useTimeCaption");
        useTimeCaption.setVisibility(8);
        return G.f62060a;
    }

    public final p283v8.d A() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U C() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore D() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public void E(m mVar, O3 o10, PremierAccessScreenStore premierAccessScreenStore, p283v8.d dVar, int i10) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0422a.a(this, mVar, o10, premierAccessScreenStore, dVar, i10);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        F4 f4D = F4.D(inflater);
        this.binding = f4D;
        if (f4D == null) {
            C4448t.w("binding");
            f4D = null;
        }
        return f4D.o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        F4 f10 = this.binding;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        OlcToolbar toolbar = f10.f52085y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC4361a0(this.onBackHandler));
        H.a(this, new Ka.a() { // from class: ha.S
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessConflictFragment.G(this.f34181a);
            }
        });
        F4 f11 = this.binding;
        if (f11 == null) {
            C4448t.w("binding");
            f11 = null;
        }
        TextView nextStepText = f11.f52084x;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new a(nextStepText, this));
        LiveData<p088g8.d> liveDataE = D().e();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataE, viewLifecycleOwner, new l() { // from class: ha.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConflictFragment.H(this.f34184a, (d) obj);
            }
        });
        LiveData<List<e>> liveDataU1 = D().u1();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataU1, viewLifecycleOwner2, new l() { // from class: ha.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConflictFragment.I(this.f34185a, (List) obj);
            }
        });
        LiveData<PremierAccessOffer> liveDataF1 = D().F1();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataF1, viewLifecycleOwner3, new l() { // from class: ha.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConflictFragment.K(this.f34187a, (PremierAccessOffer) obj);
            }
        });
        U.x1(C(), "Reserve_Conflict", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PREMIER_ACCESS_CONFLICT);
    }

    public final O3 z() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }
}
