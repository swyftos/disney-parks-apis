package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import G7.A;
import Ka.l;
import O1.m;
import O7.d0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectDurationFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.c;
import jp.tokyodisneyresort.portalapp.utils.Y;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.ActionCreate;
import p070x8.C1802o3;
import p079za.G;
import p079za.InterfaceC1967g;
import w7.U;
import x7.l6;

/* JADX INFO: compiled from: PremierAccessSelectDurationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u00104\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0004\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000f0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessSelectDurationFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/l6;", "b", "Lx7/l6;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/d;", "c", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/d;", "adapter", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "B", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lx8/o3;", "e", "Lx8/o3;", "x", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Lw8/d;", "f", "Lw8/d;", "y", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Lw7/U;", "g", "Lw7/U;", "A", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function0;", "h", "LKa/a;", "onBackHandler", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessSelectDurationFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private l6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private d adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ia.k1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessSelectDurationFragment.D(this.a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PremierAccessSelectDurationFragment b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectDurationFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0151a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0151a(View view, a aVar) {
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

        public a(View view, PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
            this.a = view;
            this.b = premierAccessSelectDurationFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0151a(this.a, this)));
            P1.d.a(this.b).L(R.id.action_premierAccessSelectDurationFragment_to_premierAccessSelectAreaFragment);
        }
    }

    /* JADX INFO: compiled from: PremierAccessSelectDurationFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        b(l function) {
            C1346t.f(function, "function");
            this.a = function;
        }

        @Override // p032kotlin.jvm.internal.InterfaceC1341n
        public final InterfaceC1967g<?> a() {
            return this.a;
        }

        public final /* synthetic */ void b(Object obj) {
            this.a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment, d0 d0Var) {
        d dVar = premierAccessSelectDurationFragment.adapter;
        l6 l6Var = null;
        if (dVar == null) {
            C1346t.w("adapter");
            dVar = null;
        }
        dVar.s(d0Var != null ? new c.TimeView(d0Var) : null);
        l6 l6Var2 = premierAccessSelectDurationFragment.binding;
        if (l6Var2 == null) {
            C1346t.w("binding");
        } else {
            l6Var = l6Var2;
        }
        TextView textView = l6Var.y;
        boolean z = false;
        if (d0Var != null && d0Var.a()) {
            z = true;
        }
        textView.setEnabled(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
        premierAccessSelectDurationFragment.F(P1.d.a(premierAccessSelectDurationFragment), premierAccessSelectDurationFragment.x(), premierAccessSelectDurationFragment.y(), R.id.premierAccessSelectDurationFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
        premierAccessSelectDurationFragment.onBackHandler.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment, c it) {
        C1346t.f(it, "it");
        d0 premierAccessAvailablePerformance = ((c.TimeView) it).getPremierAccessAvailablePerformance();
        p066w8.d.c(premierAccessSelectDurationFragment.y(), new ActionCreate[]{premierAccessSelectDurationFragment.x().t0(premierAccessAvailablePerformance), premierAccessSelectDurationFragment.x().s0(premierAccessAvailablePerformance.f())}, null, null, 6, null);
        return G.a;
    }

    public final U A() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore B() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void F(m mVar, C1802o3 c1802o3, p066w8.d dVar, int i) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0153a.b(this, mVar, c1802o3, dVar, i);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        A a2 = (A) B().B1().e();
        if (a2 != null) {
            List listA = a2.a();
            ArrayList arrayList = new ArrayList(C1321q.v(listA, 10));
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(new c.TimeView((d0) it.next()));
            }
            d dVar = this.adapter;
            if (dVar == null) {
                C1346t.w("adapter");
                dVar = null;
            }
            dVar.q(arrayList);
        }
        B().A1().i(getViewLifecycleOwner(), new b(new l() { // from class: ia.n1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectDurationFragment.C(this.a, (d0) obj);
            }
        }));
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        this.binding = l6.D(inflater);
        Context context = getContext();
        if (context != null) {
            this.adapter = new d(context);
        }
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        P7.a aVarL4;
        P7.a aVarL5;
        P7.a aVarL6;
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        l6 l6Var = this.binding;
        l6 l6Var2 = null;
        if (l6Var == null) {
            C1346t.w("binding");
            l6Var = null;
        }
        OlcToolbar toolbar = l6Var.B;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new Y(this.onBackHandler));
        U7.G.a(this, new Ka.a() { // from class: ia.l1
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessSelectDurationFragment.G(this.a);
            }
        });
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) B().c().e();
        if (bVar != null) {
            l6 l6Var3 = this.binding;
            if (l6Var3 == null) {
                C1346t.w("binding");
                l6Var3 = null;
            }
            FacilityIconView facilityIconView = l6Var3.w;
            h8.d dVar = (h8.d) B().e().e();
            String strMh = (dVar == null || (aVarL6 = dVar.L4()) == null) ? null : aVarL6.mh();
            h8.d dVar2 = (h8.d) B().e().e();
            facilityIconView.J(strMh, (dVar2 == null || (aVarL5 = dVar2.L4()) == null) ? null : aVarL5.K6(), bVar.getSelectedIconRes());
        }
        l6 l6Var4 = this.binding;
        if (l6Var4 == null) {
            C1346t.w("binding");
            l6Var4 = null;
        }
        TextView facilityName = l6Var4.x;
        C1346t.e(facilityName, "facilityName");
        h8.d dVar3 = (h8.d) B().e().e();
        d1.j(facilityName, (dVar3 == null || (aVarL4 = dVar3.L4()) == null) ? null : aVarL4.getName());
        d dVar4 = this.adapter;
        if (dVar4 == null) {
            C1346t.w("adapter");
            dVar4 = null;
        }
        dVar4.r(new l() { // from class: ia.m1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectDurationFragment.H(this.a, (c) obj);
            }
        });
        l6 l6Var5 = this.binding;
        if (l6Var5 == null) {
            C1346t.w("binding");
            l6Var5 = null;
        }
        RecyclerView recyclerView = l6Var5.z;
        d dVar5 = this.adapter;
        if (dVar5 == null) {
            C1346t.w("adapter");
            dVar5 = null;
        }
        recyclerView.setAdapter(dVar5);
        l6 l6Var6 = this.binding;
        if (l6Var6 == null) {
            C1346t.w("binding");
        } else {
            l6Var2 = l6Var6;
        }
        TextView nextStepText = l6Var2.y;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new a(nextStepText, this));
        A().w1("DisneyPremierAccess_SelectDuration");
        w7.d dVar6 = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar6.k(contextRequireContext, w7.b.Y1);
    }

    public final C1802o3 x() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d y() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }
}
