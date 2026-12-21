package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import A8.b;
import D7.PremierAccessAvailablePerformanceResponse;
import D7.PremierAccessEntertainmentOfferResponse;
import K8.Z;
import Ka.l;
import L7.PremierAccessArea;
import L7.PremierAccessAvailablePerformance;
import M7.e;
import X8.ShowDialogEvent;
import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectAreaFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.c;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.I0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4361a0;
import kotlin.m;
import p088g8.PremierAccessTicket;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC4947f6;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.O3;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.H;
import p311xa.K;
import p311xa.R0;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: PremierAccessSelectAreaFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00108\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b7\u0010\u0004\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000f0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessSelectAreaFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/f6;", "b", "Lt7/f6;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/d;", "c", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/d;", "adapter", "", "d", "Ljava/lang/String;", "oldShowNumber", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "R", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/O3;", "f", "Lw8/O3;", "N", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Lv8/d;", "g", "Lv8/d;", "O", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Ls7/U;", "h", "Ls7/U;", "Q", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function0;", "i", "LKa/a;", "onBackHandler", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessSelectAreaFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC4947f6 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.premieraccess.d adapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String oldShowNumber = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ha.b1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessSelectAreaFragment.o0(this.f34202a);
        }
    };

    /* JADX INFO: compiled from: Handler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<e> listE = PremierAccessSelectAreaFragment.this.R().u1().e();
            O1.d.a(PremierAccessSelectAreaFragment.this).L((listE == null || listE.isEmpty()) ? R$id.action_premierAccessSelectAreaFragment_to_premierAccessConfirmFragment : R$id.action_premierAccessSelectAreaFragment_to_premierAccessConflictFragment);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView) t10).getPremierAccessArea().getWeight()), Long.valueOf(((jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView) t11).getPremierAccessArea().getWeight()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PremierAccessSelectAreaFragment f46183b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46184a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f46185b;

            public a(View view, c cVar) {
                this.f46184a = view;
                this.f46185b = cVar;
            }

            public final void a(Long l10) {
                this.f46184a.setOnClickListener(this.f46185b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
            this.f46182a = view;
            this.f46183b = premierAccessSelectAreaFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            String strA4;
            String showNumber;
            String locationId;
            M7.a facility;
            this.f46182a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46182a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46182a, this)));
            p283v8.d dVarO = this.f46183b.O();
            ActionCreate actionCreateQ = this.f46183b.N().Q();
            O3 o3N = this.f46183b.N();
            p088g8.d dVarE = this.f46183b.R().e().e();
            if (dVarE == null || (facility = dVarE.getFacility()) == null || (strA4 = facility.a4()) == null) {
                strA4 = "";
            }
            PremierAccessAvailablePerformance premierAccessAvailablePerformanceE = this.f46183b.R().A1().e();
            if (premierAccessAvailablePerformanceE == null || (showNumber = premierAccessAvailablePerformanceE.getShowNumber()) == null) {
                showNumber = "";
            }
            PremierAccessArea premierAccessAreaE = this.f46183b.R().I1().e();
            if (premierAccessAreaE == null || (locationId = premierAccessAreaE.getLocationId()) == null) {
                locationId = "";
            }
            List<PremierAccessTicket> listE = this.f46183b.R().b().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            List<PremierAccessTicket> list = listE;
            Integer numE = this.f46183b.R().p1().e();
            int iIntValue = numE != null ? numE.intValue() : 0;
            PremierAccessEntertainmentOfferResponse premierAccessEntertainmentOfferResponseE = this.f46183b.R().D1().e();
            p283v8.d.c(dVarO, new ActionCreate[]{actionCreateQ, o3N.f0(strA4, showNumber, locationId, list, iIntValue, premierAccessEntertainmentOfferResponseE != null ? premierAccessEntertainmentOfferResponseE.getRequestId() : null)}, v.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: compiled from: PremierAccessSelectAreaFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f46186a;

        d(l function) {
            C4448t.f(function, "function");
            this.f46186a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f46186a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f46186a.invoke(obj);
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
    public static final G T(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, PremierAccessArea premierAccessArea) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar = premierAccessSelectAreaFragment.adapter;
        AbstractC4947f6 abstractC4947f6 = null;
        if (dVar == null) {
            C4448t.w("adapter");
            dVar = null;
        }
        dVar.s(premierAccessArea != null ? new jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView(premierAccessArea) : null);
        AbstractC4947f6 abstractC4947f7 = premierAccessSelectAreaFragment.binding;
        if (abstractC4947f7 == null) {
            C4448t.w("binding");
        } else {
            abstractC4947f6 = abstractC4947f7;
        }
        TextView textView = abstractC4947f6.f53396A;
        boolean z10 = false;
        if (premierAccessArea != null && premierAccessArea.getAvailable()) {
            z10 = true;
        }
        textView.setEnabled(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, boolean z10) {
        O1.d.a(premierAccessSelectAreaFragment).L(R$id.action_premierAccessSelectAreaFragment_to_premierAccessPurchaseAgreementFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(final PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, boolean z10) {
        List<PremierAccessAvailablePerformance> listA;
        Object next;
        final Z zB;
        if (!z10) {
            return G.f62060a;
        }
        PremierAccessAvailablePerformanceResponse premierAccessAvailablePerformanceResponseE = premierAccessSelectAreaFragment.R().B1().e();
        if (premierAccessAvailablePerformanceResponseE != null && (listA = premierAccessAvailablePerformanceResponseE.a()) != null) {
            Iterator<T> it = listA.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((PremierAccessAvailablePerformance) next).getShowNumber(), premierAccessSelectAreaFragment.oldShowNumber));
            final PremierAccessAvailablePerformance premierAccessAvailablePerformance = (PremierAccessAvailablePerformance) next;
            if (premierAccessAvailablePerformance != null) {
                if (premierAccessAvailablePerformance.getAvailable()) {
                    zB = Z.INSTANCE.b(new l() { // from class: ha.c1
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return PremierAccessSelectAreaFragment.Y(this.f34205a, (Z.a) obj);
                        }
                    });
                    zB.p(new l() { // from class: ha.L0
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return PremierAccessSelectAreaFragment.Z(this.f34162a, premierAccessAvailablePerformance, (String) obj);
                        }
                    });
                } else {
                    zB = Z.INSTANCE.b(new l() { // from class: ha.M0
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return PremierAccessSelectAreaFragment.b0(this.f34167a, (Z.a) obj);
                        }
                    });
                    zB.p(new l() { // from class: ha.N0
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return PremierAccessSelectAreaFragment.c0(this.f34170a, zB, (String) obj);
                        }
                    });
                }
                W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
                return G.f62060a;
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(premierAccessSelectAreaFragment.getString(R$string.label_error_premier_access_not_enough_inventory_area_text));
        build.c(false);
        build.d(false);
        String string = premierAccessSelectAreaFragment.getString(R$string.label_error_premier_access_not_enough_inventory_area_button);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, PremierAccessAvailablePerformance premierAccessAvailablePerformance, String it) {
        C4448t.f(it, "it");
        p283v8.d.c(premierAccessSelectAreaFragment.O(), new ActionCreate[]{premierAccessSelectAreaFragment.N().M(), premierAccessSelectAreaFragment.N().v0(premierAccessAvailablePerformance)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(premierAccessSelectAreaFragment.getString(R$string.label_error_premier_access_not_enough_inventory_duration_text));
        build.c(false);
        build.d(false);
        String string = premierAccessSelectAreaFragment.getString(R$string.label_error_premier_access_not_enough_inventory_duration_button);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Z z10, String it) {
        C4448t.f(it, "it");
        p283v8.d.c(premierAccessSelectAreaFragment.O(), new ActionCreate[]{premierAccessSelectAreaFragment.N().M(), premierAccessSelectAreaFragment.N().T()}, null, null, 6, null);
        O1.d.a(z10).L(R$id.action_premierAccessSelectAreaFragment_to_premierAccessSelectDurationFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, boolean z10) {
        if (!z10) {
            return G.f62060a;
        }
        new Handler(Looper.getMainLooper()).postDelayed(premierAccessSelectAreaFragment.new a(), premierAccessSelectAreaFragment.getResources().getInteger(R.integer.config_longAnimTime));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(final PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, final A8.b it) {
        String showNumber;
        M7.a facility;
        String strA4;
        C4448t.f(it, "it");
        if (C5742s.y0(it.getError())) {
            Throwable error = it.getError();
            Context contextRequireContext = premierAccessSelectAreaFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.S(C5742s.h(error, contextRequireContext, false, null, 6, null));
        } else if (C5742s.A0(it.getError())) {
            PremierAccessAvailablePerformance premierAccessAvailablePerformanceE = premierAccessSelectAreaFragment.R().A1().e();
            String str = "";
            if (premierAccessAvailablePerformanceE == null || (showNumber = premierAccessAvailablePerformanceE.getShowNumber()) == null) {
                showNumber = "";
            }
            premierAccessSelectAreaFragment.oldShowNumber = showNumber;
            p283v8.d dVarO = premierAccessSelectAreaFragment.O();
            O3 o3N = premierAccessSelectAreaFragment.N();
            p088g8.d dVarE = premierAccessSelectAreaFragment.R().e().e();
            if (dVarE != null && (facility = dVarE.getFacility()) != null && (strA4 = facility.a4()) != null) {
                str = strA4;
            }
            List<PremierAccessTicket> listE = premierAccessSelectAreaFragment.R().b().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            Integer numE = premierAccessSelectAreaFragment.R().p1().e();
            p283v8.d.c(dVarO, new ActionCreate[]{o3N.d0(str, listE, numE != null ? numE.intValue() : 0)}, v.FULL_SCREEN, null, 4, null);
        } else if (C5742s.z0(it.getError())) {
            final Z zB = Z.INSTANCE.b(new l() { // from class: ha.O0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessSelectAreaFragment.f0(it, premierAccessSelectAreaFragment, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: ha.P0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessSelectAreaFragment.g0(this.f34175a, zB, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
        } else if (C5742s.D0(it.getError())) {
            final Z zB2 = Z.INSTANCE.b(new l() { // from class: ha.Q0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessSelectAreaFragment.h0(this.f34178a, (Z.a) obj);
                }
            });
            zB2.p(new l() { // from class: ha.R0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessSelectAreaFragment.i0(this.f34179a, zB2, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB2, "OlcBlurDialogFragment"));
        } else {
            Ka.a aVar = new Ka.a() { // from class: ha.S0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessSelectAreaFragment.l0(this.f34182a, it);
                }
            };
            Context contextRequireContext2 = premierAccessSelectAreaFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: ha.T0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessSelectAreaFragment.m0();
                }
            }, aVar, N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(A8.b bVar, PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessSelectAreaFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessSelectAreaFragment.getString(R$string.label_premier_access_reselect_begin_for_select_area);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Z z10, String it) {
        C4448t.f(it, "it");
        p283v8.d.c(premierAccessSelectAreaFragment.O(), new ActionCreate[]{premierAccessSelectAreaFragment.N().M(), premierAccessSelectAreaFragment.N().T()}, null, null, 6, null);
        O1.d.a(z10).L(R$id.action_premierAccessSelectAreaFragment_to_premierAccessTicketSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(premierAccessSelectAreaFragment.getString(R$string.label_error_premier_access_not_enough_inventory_show_text));
        build.c(false);
        build.d(false);
        String string = premierAccessSelectAreaFragment.getString(R$string.label_error_premier_access_not_enough_inventory_show_button);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Z z10, String it) {
        C4448t.f(it, "it");
        p283v8.d.c(premierAccessSelectAreaFragment.O(), new ActionCreate[]{premierAccessSelectAreaFragment.N().M(), premierAccessSelectAreaFragment.N().T()}, null, null, 6, null);
        O1.d.a(z10).L(R$id.action_premierAccessSelectAreaFragment_to_premierAccessFacilitySelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, A8.b bVar) {
        p283v8.d dVarO = premierAccessSelectAreaFragment.O();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarO, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, PremierAccessAvailablePerformance premierAccessAvailablePerformance) {
        List<? extends jp.tokyodisneyresort.portalapp.ui.premieraccess.c> listT0;
        List<PremierAccessArea> listC;
        jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar = null;
        if (premierAccessAvailablePerformance == null || (listC = premierAccessAvailablePerformance.c()) == null) {
            listT0 = null;
        } else {
            ArrayList arrayList = new ArrayList(C4423q.v(listC, 10));
            Iterator<T> it = listC.iterator();
            while (it.hasNext()) {
                arrayList.add(new jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView((PremierAccessArea) it.next()));
            }
            listT0 = C4423q.T0(arrayList, new b());
        }
        if (listT0 != null) {
            jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar2 = premierAccessSelectAreaFragment.adapter;
            if (dVar2 == null) {
                C4448t.w("adapter");
            } else {
                dVar = dVar2;
            }
            dVar.q(listT0);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
        premierAccessSelectAreaFragment.p0(O1.d.a(premierAccessSelectAreaFragment), premierAccessSelectAreaFragment.N(), premierAccessSelectAreaFragment.O(), R$id.premierAccessSelectAreaFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
        premierAccessSelectAreaFragment.onBackHandler.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, jp.tokyodisneyresort.portalapp.ui.premieraccess.c it) {
        C4448t.f(it, "it");
        p283v8.d dVarO = premierAccessSelectAreaFragment.O();
        O3 o3N = premierAccessSelectAreaFragment.N();
        jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView areaView = it instanceof jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView ? (jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView) it : null;
        p283v8.d.c(dVarO, new ActionCreate[]{o3N.o0(areaView != null ? areaView.getPremierAccessArea() : null)}, null, null, 6, null);
        return G.f62060a;
    }

    public final O3 N() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d O() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U Q() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore R() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        I0<PremierAccessAvailablePerformance> i0A1 = R().A1();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(i0A1, viewLifecycleOwner, new l() { // from class: ha.K0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.n0(this.f34159a, (PremierAccessAvailablePerformance) obj);
            }
        });
        R().I1().i(getViewLifecycleOwner(), new d(new l() { // from class: ha.U0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.T(this.f34186a, (PremierAccessArea) obj);
            }
        }));
        LiveData<Boolean> liveDataY = A0.y(R().D1());
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner2, new l() { // from class: ha.V0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.V(this.f34188a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = A0.y(R().B1());
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataY2, viewLifecycleOwner3, new l() { // from class: ha.W0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.W(this.f34190a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY3 = A0.y(R().u1());
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataY3, viewLifecycleOwner4, new l() { // from class: ha.X0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.d0(this.f34192a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<A8.b> liveDataA = R().a();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner5, new l() { // from class: ha.Y0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.e0(this.f34193a, (b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        this.binding = AbstractC4947f6.D(inflater);
        Context context = getContext();
        if (context != null) {
            this.adapter = new jp.tokyodisneyresort.portalapp.ui.premieraccess.d(context);
        }
        AbstractC4947f6 abstractC4947f6 = this.binding;
        if (abstractC4947f6 == null) {
            C4448t.w("binding");
            abstractC4947f6 = null;
        }
        View viewO = abstractC4947f6.o();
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
        AbstractC4947f6 abstractC4947f6 = this.binding;
        if (abstractC4947f6 == null) {
            C4448t.w("binding");
            abstractC4947f6 = null;
        }
        OlcToolbar toolbar = abstractC4947f6.f53401F;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC4361a0(this.onBackHandler));
        H.a(this, new Ka.a() { // from class: ha.Z0
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessSelectAreaFragment.q0(this.f34195a);
            }
        });
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = R().c().e();
        if (bVarE != null) {
            AbstractC4947f6 abstractC4947f7 = this.binding;
            if (abstractC4947f7 == null) {
                C4448t.w("binding");
                abstractC4947f7 = null;
            }
            FacilityIconView facilityIconView = abstractC4947f7.f53403x;
            p088g8.d dVarE = R().e().e();
            String strHh = (dVarE == null || (facility3 = dVarE.getFacility()) == null) ? null : facility3.Hh();
            p088g8.d dVarE2 = R().e().e();
            facilityIconView.K(strHh, (dVarE2 == null || (facility2 = dVarE2.getFacility()) == null) ? null : facility2.getParkType(), bVarE.getSelectedIconRes());
        }
        AbstractC4947f6 abstractC4947f8 = this.binding;
        if (abstractC4947f8 == null) {
            C4448t.w("binding");
            abstractC4947f8 = null;
        }
        TextView facilityName = abstractC4947f8.f53405z;
        C4448t.e(facilityName, "facilityName");
        p088g8.d dVarE3 = R().e().e();
        f1.j(facilityName, (dVarE3 == null || (facility = dVarE3.getFacility()) == null) ? null : facility.getName());
        PremierAccessAvailablePerformance premierAccessAvailablePerformanceE = R().A1().e();
        Date showStartDateTime = premierAccessAvailablePerformanceE != null ? premierAccessAvailablePerformanceE.getShowStartDateTime() : null;
        if (showStartDateTime != null) {
            AbstractC4947f6 abstractC4947f9 = this.binding;
            if (abstractC4947f9 == null) {
                C4448t.w("binding");
                abstractC4947f9 = null;
            }
            TextView textView = abstractC4947f9.f53399D;
            int i10 = R$string.label_premier_access_select_area_start_time;
            String string = getString(R$string.label_premier_access_select_duration_time_format);
            C4448t.e(string, "getString(...)");
            textView.setText(getString(i10, O.a(showStartDateTime, string)));
        } else {
            AbstractC4947f6 abstractC4947f10 = this.binding;
            if (abstractC4947f10 == null) {
                C4448t.w("binding");
                abstractC4947f10 = null;
            }
            TextView showStartDateTime2 = abstractC4947f10.f53399D;
            C4448t.e(showStartDateTime2, "showStartDateTime");
            showStartDateTime2.setVisibility(4);
            AbstractC4947f6 abstractC4947f11 = this.binding;
            if (abstractC4947f11 == null) {
                C4448t.w("binding");
                abstractC4947f11 = null;
            }
            TextView showStartDateText = abstractC4947f11.f53398C;
            C4448t.e(showStartDateText, "showStartDateText");
            showStartDateText.setVisibility(4);
        }
        jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar = this.adapter;
        if (dVar == null) {
            C4448t.w("adapter");
            dVar = null;
        }
        dVar.r(new l() { // from class: ha.a1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.s0(this.f34198a, (c) obj);
            }
        });
        AbstractC4947f6 abstractC4947f12 = this.binding;
        if (abstractC4947f12 == null) {
            C4448t.w("binding");
            abstractC4947f12 = null;
        }
        RecyclerView recyclerView = abstractC4947f12.f53397B;
        jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar2 = this.adapter;
        if (dVar2 == null) {
            C4448t.w("adapter");
            dVar2 = null;
        }
        recyclerView.setAdapter(dVar2);
        i iVar = new i(getContext(), 1);
        int i11 = R$drawable.divider_gray;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        Drawable drawableB = R0.b(i11, contextRequireContext);
        if (drawableB != null) {
            iVar.i(drawableB);
        }
        AbstractC4947f6 abstractC4947f13 = this.binding;
        if (abstractC4947f13 == null) {
            C4448t.w("binding");
            abstractC4947f13 = null;
        }
        abstractC4947f13.f53397B.o(iVar);
        AbstractC4947f6 abstractC4947f14 = this.binding;
        if (abstractC4947f14 == null) {
            C4448t.w("binding");
            abstractC4947f14 = null;
        }
        ImageView areaImageView = abstractC4947f14.f53402w;
        C4448t.e(areaImageView, "areaImageView");
        PremierAccessAvailablePerformance premierAccessAvailablePerformanceE2 = R().A1().e();
        K.i(areaImageView, premierAccessAvailablePerformanceE2 != null ? premierAccessAvailablePerformanceE2.getPremierAccessAreaAllImageUrl() : null, R$drawable.image_showseat_noimage, null, null, false, 28, null);
        AbstractC4947f6 abstractC4947f15 = this.binding;
        if (abstractC4947f15 == null) {
            C4448t.w("binding");
            abstractC4947f15 = null;
        }
        TextView nextStepText = abstractC4947f15.f53396A;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
        U.x1(Q(), "DisneyPremierAccess_SelectArea", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        c4877d.k(contextRequireContext2, EnumC4875b.PREMIER_ACCESS_SELECT_AREA);
    }

    public void p0(m mVar, O3 o10, p283v8.d dVar, int i10) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0422a.b(this, mVar, o10, dVar, i10);
    }
}
