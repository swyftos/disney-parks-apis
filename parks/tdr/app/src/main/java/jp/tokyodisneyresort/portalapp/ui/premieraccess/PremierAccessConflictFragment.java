package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
import P7.e;
import U7.C1911O0;
import U7.C1939o0;
import U7.C1960z0;
import U7.q1;
import W8.Q;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import h8.d;
import h8.m;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConflictFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Y;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p070x8.C1802o3;
import p079za.G;
import w7.U;
import x7.H4;

/* JADX INFO: compiled from: PremierAccessConflictFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R(\u0010\u001e\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConflictFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/H4;", "b", "Lx7/H4;", "binding", "Lw8/d;", "c", "Lw8/d;", "B", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "D", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lx8/o3;", "e", "Lx8/o3;", "A", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Lw7/U;", "f", "Lw7/U;", "C", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function0;", "g", "LKa/a;", "onBackHandler", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessConflictFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private H4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ia.V
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessConflictFragment.G(this.a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PremierAccessConflictFragment b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConflictFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0150a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0150a(View view, a aVar) {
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

        public a(View view, PremierAccessConflictFragment premierAccessConflictFragment) {
            this.a = view;
            this.b = premierAccessConflictFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0150a(this.a, this)));
            P1.d.a(this.b).L(R.id.action_premierAccessConflictFragment_to_premierAccessConfirmFragment);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(C1911O0.Q((e) t), C1911O0.Q((e) t2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(PremierAccessConflictFragment premierAccessConflictFragment) {
        premierAccessConflictFragment.F(P1.d.a(premierAccessConflictFragment), premierAccessConflictFragment.A(), premierAccessConflictFragment.D(), premierAccessConflictFragment.B(), R.id.premierAccessConflictFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(PremierAccessConflictFragment premierAccessConflictFragment) {
        premierAccessConflictFragment.onBackHandler.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(PremierAccessConflictFragment premierAccessConflictFragment, h8.d it) {
        C1346t.f(it, "it");
        P7.a aVarL4 = it.L4();
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) premierAccessConflictFragment.D().c().e();
        if (bVar == null) {
            return G.a;
        }
        H4 h4 = premierAccessConflictFragment.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        h4.w.w.J(aVarL4.mh(), aVarL4.K6(), bVar.getSelectedIconRes());
        H4 h6 = premierAccessConflictFragment.binding;
        if (h6 == null) {
            C1346t.w("binding");
        } else {
            h5 = h6;
        }
        h5.w.x.setText(aVarL4.getName());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(final PremierAccessConflictFragment premierAccessConflictFragment, List it) {
        C1346t.f(it, "it");
        H4 h4 = premierAccessConflictFragment.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        h4.w.z.removeAllViews();
        List listT0 = C1321q.T0(it, new b());
        H4 h6 = premierAccessConflictFragment.binding;
        if (h6 == null) {
            C1346t.w("binding");
        } else {
            h5 = h6;
        }
        LinearLayout reservationListContainer = h5.w.z;
        C1346t.e(reservationListContainer, "reservationListContainer");
        C1939o0.A(listT0, reservationListContainer, new l() { // from class: ia.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConflictFragment.L(this.a, (e) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q L(PremierAccessConflictFragment premierAccessConflictFragment, e it) {
        C1346t.f(it, "it");
        Context contextRequireContext = premierAccessConflictFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        Q q = new Q(contextRequireContext, null, 0, 6, null);
        q.setReservationData(it);
        return q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(PremierAccessConflictFragment premierAccessConflictFragment, m it) {
        C1346t.f(it, "it");
        Date dateD = it.d();
        String string = premierAccessConflictFragment.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = M.a(dateD, string);
        Date dateB = it.b();
        String string2 = premierAccessConflictFragment.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        String string3 = premierAccessConflictFragment.getString(R.string.label_fastpass_time_format, new Object[]{strA, M.a(dateB, string2)});
        C1346t.e(string3, "getString(...)");
        CharSequence string4 = premierAccessConflictFragment.getString(premierAccessConflictFragment.D().c().e() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k ? R.string.label_fastpass_show_use_time : R.string.label_fastpass_use_time, new Object[]{string3});
        C1346t.e(string4, "getString(...)");
        H4 h4 = premierAccessConflictFragment.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        h4.w.E.setText(string4);
        H4 h6 = premierAccessConflictFragment.binding;
        if (h6 == null) {
            C1346t.w("binding");
        } else {
            h5 = h6;
        }
        TextView useTimeCaption = h5.w.F;
        C1346t.e(useTimeCaption, "useTimeCaption");
        useTimeCaption.setVisibility(8);
        return G.a;
    }

    public final C1802o3 A() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d B() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U C() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore D() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void F(O1.m mVar, C1802o3 c1802o3, PremierAccessScreenStore premierAccessScreenStore, p066w8.d dVar, int i) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0153a.a(this, mVar, c1802o3, premierAccessScreenStore, dVar, i);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = H4.D(inflater);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        return viewDataBindingD.o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        H4 h4 = this.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        OlcToolbar toolbar = h4.y;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new Y(this.onBackHandler));
        U7.G.a(this, new Ka.a() { // from class: ia.Q
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessConflictFragment.H(this.a);
            }
        });
        H4 h6 = this.binding;
        if (h6 == null) {
            C1346t.w("binding");
        } else {
            h5 = h6;
        }
        TextView nextStepText = h5.x;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new a(nextStepText, this));
        LiveData<h8.d> liveDataE = D().e();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE, viewLifecycleOwner, new l() { // from class: ia.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConflictFragment.J(this.a, (d) obj);
            }
        });
        LiveData<List<e>> liveDataU1 = D().u1();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataU1, viewLifecycleOwner2, new l() { // from class: ia.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConflictFragment.K(this.a, (List) obj);
            }
        });
        LiveData<m> liveDataF1 = D().F1();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF1, viewLifecycleOwner3, new l() { // from class: ia.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConflictFragment.M(this.a, (m) obj);
            }
        });
        C().w1("Reserve_Conflict");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.V1);
    }
}
