package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import D7.PremierAccessAvailablePerformanceResponse;
import Ka.l;
import L7.PremierAccessAvailablePerformance;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.p013lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectDurationFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.c;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4361a0;
import kotlin.m;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC4983j6;
import p283v8.ActionCreate;
import p296w8.O3;
import p311xa.H;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: PremierAccessSelectDurationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u00104\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0004\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000f0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessSelectDurationFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/j6;", "b", "Lt7/j6;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/d;", "c", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/d;", "adapter", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "A", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/O3;", "e", "Lw8/O3;", "x", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Lv8/d;", "f", "Lv8/d;", "y", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Ls7/U;", "g", "Ls7/U;", "z", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function0;", "h", "LKa/a;", "onBackHandler", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessSelectDurationFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC4983j6 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private d adapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ha.l1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessSelectDurationFragment.D(this.f34235a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PremierAccessSelectDurationFragment f46209b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectDurationFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0420a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46210a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f46211b;

            public C0420a(View view, a aVar) {
                this.f46210a = view;
                this.f46211b = aVar;
            }

            public final void a(Long l10) {
                this.f46210a.setOnClickListener(this.f46211b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public a(View view, PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
            this.f46208a = view;
            this.f46209b = premierAccessSelectDurationFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46208a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46208a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0420a(this.f46208a, this)));
            O1.d.a(this.f46209b).L(R$id.action_premierAccessSelectDurationFragment_to_premierAccessSelectAreaFragment);
        }
    }

    /* JADX INFO: compiled from: PremierAccessSelectDurationFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f46212a;

        b(l function) {
            C4448t.f(function, "function");
            this.f46212a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f46212a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f46212a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment, PremierAccessAvailablePerformance premierAccessAvailablePerformance) {
        d dVar = premierAccessSelectDurationFragment.adapter;
        AbstractC4983j6 abstractC4983j6 = null;
        if (dVar == null) {
            C4448t.w("adapter");
            dVar = null;
        }
        dVar.s(premierAccessAvailablePerformance != null ? new c.TimeView(premierAccessAvailablePerformance) : null);
        AbstractC4983j6 abstractC4983j7 = premierAccessSelectDurationFragment.binding;
        if (abstractC4983j7 == null) {
            C4448t.w("binding");
        } else {
            abstractC4983j6 = abstractC4983j7;
        }
        TextView textView = abstractC4983j6.f53553y;
        boolean z10 = false;
        if (premierAccessAvailablePerformance != null && premierAccessAvailablePerformance.getAvailable()) {
            z10 = true;
        }
        textView.setEnabled(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
        premierAccessSelectDurationFragment.E(O1.d.a(premierAccessSelectDurationFragment), premierAccessSelectDurationFragment.x(), premierAccessSelectDurationFragment.y(), R$id.premierAccessSelectDurationFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment) {
        premierAccessSelectDurationFragment.onBackHandler.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment, c it) {
        C4448t.f(it, "it");
        PremierAccessAvailablePerformance premierAccessAvailablePerformance = ((c.TimeView) it).getPremierAccessAvailablePerformance();
        p283v8.d.c(premierAccessSelectDurationFragment.y(), new ActionCreate[]{premierAccessSelectDurationFragment.x().s0(premierAccessAvailablePerformance), premierAccessSelectDurationFragment.x().r0(premierAccessAvailablePerformance.getShowStartDateTime())}, null, null, 6, null);
        return G.f62060a;
    }

    public final PremierAccessScreenStore A() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public void E(m mVar, O3 o10, p283v8.d dVar, int i10) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0422a.b(this, mVar, o10, dVar, i10);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        PremierAccessAvailablePerformanceResponse premierAccessAvailablePerformanceResponseE = A().B1().e();
        if (premierAccessAvailablePerformanceResponseE != null) {
            List<PremierAccessAvailablePerformance> listA = premierAccessAvailablePerformanceResponseE.a();
            ArrayList arrayList = new ArrayList(C4423q.v(listA, 10));
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(new c.TimeView((PremierAccessAvailablePerformance) it.next()));
            }
            d dVar = this.adapter;
            if (dVar == null) {
                C4448t.w("adapter");
                dVar = null;
            }
            dVar.q(arrayList);
        }
        A().A1().i(getViewLifecycleOwner(), new b(new l() { // from class: ha.o1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectDurationFragment.C(this.f34242a, (PremierAccessAvailablePerformance) obj);
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        this.binding = AbstractC4983j6.D(inflater);
        Context context = getContext();
        if (context != null) {
            this.adapter = new d(context);
        }
        AbstractC4983j6 abstractC4983j6 = this.binding;
        if (abstractC4983j6 == null) {
            C4448t.w("binding");
            abstractC4983j6 = null;
        }
        View viewO = abstractC4983j6.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        M7.a facility;
        M7.a facility2;
        M7.a facility3;
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC4983j6 abstractC4983j6 = this.binding;
        if (abstractC4983j6 == null) {
            C4448t.w("binding");
            abstractC4983j6 = null;
        }
        OlcToolbar toolbar = abstractC4983j6.f53550B;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC4361a0(this.onBackHandler));
        H.a(this, new Ka.a() { // from class: ha.m1
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessSelectDurationFragment.F(this.f34237a);
            }
        });
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = A().c().e();
        if (bVarE != null) {
            AbstractC4983j6 abstractC4983j7 = this.binding;
            if (abstractC4983j7 == null) {
                C4448t.w("binding");
                abstractC4983j7 = null;
            }
            FacilityIconView facilityIconView = abstractC4983j7.f53551w;
            p088g8.d dVarE = A().e().e();
            String strHh = (dVarE == null || (facility3 = dVarE.getFacility()) == null) ? null : facility3.Hh();
            p088g8.d dVarE2 = A().e().e();
            facilityIconView.K(strHh, (dVarE2 == null || (facility2 = dVarE2.getFacility()) == null) ? null : facility2.getParkType(), bVarE.getSelectedIconRes());
        }
        AbstractC4983j6 abstractC4983j8 = this.binding;
        if (abstractC4983j8 == null) {
            C4448t.w("binding");
            abstractC4983j8 = null;
        }
        TextView facilityName = abstractC4983j8.f53552x;
        C4448t.e(facilityName, "facilityName");
        p088g8.d dVarE3 = A().e().e();
        f1.j(facilityName, (dVarE3 == null || (facility = dVarE3.getFacility()) == null) ? null : facility.getName());
        d dVar = this.adapter;
        if (dVar == null) {
            C4448t.w("adapter");
            dVar = null;
        }
        dVar.r(new l() { // from class: ha.n1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectDurationFragment.G(this.f34239a, (c) obj);
            }
        });
        AbstractC4983j6 abstractC4983j9 = this.binding;
        if (abstractC4983j9 == null) {
            C4448t.w("binding");
            abstractC4983j9 = null;
        }
        RecyclerView recyclerView = abstractC4983j9.f53554z;
        d dVar2 = this.adapter;
        if (dVar2 == null) {
            C4448t.w("adapter");
            dVar2 = null;
        }
        recyclerView.setAdapter(dVar2);
        AbstractC4983j6 abstractC4983j10 = this.binding;
        if (abstractC4983j10 == null) {
            C4448t.w("binding");
            abstractC4983j10 = null;
        }
        TextView nextStepText = abstractC4983j10.f53553y;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new a(nextStepText, this));
        U.x1(z(), "DisneyPremierAccess_SelectDuration", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PREMIER_ACCESS_SELECT_DURATION);
    }

    public final O3 x() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d y() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U z() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }
}
