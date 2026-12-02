package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import B8.b;
import G7.A;
import Ka.l;
import L8.Y;
import O7.b0;
import O7.d0;
import U7.C1946s;
import U7.C1960z0;
import U7.J;
import U7.P0;
import U7.d1;
import U7.q1;
import Y8.ShowDialogEvent;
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
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import h8.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectAreaFragment;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.c;
import jp.tokyodisneyresort.portalapp.utils.G0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1802o3;
import p079za.G;
import p079za.InterfaceC1967g;
import w7.U;
import x7.h6;

/* JADX INFO: compiled from: PremierAccessSelectAreaFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00108\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b7\u0010\u0004\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000f0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessSelectAreaFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/h6;", "b", "Lx7/h6;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/d;", "c", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/d;", "adapter", "", "d", "Ljava/lang/String;", "oldShowNumber", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "S", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lx8/o3;", "f", "Lx8/o3;", "P", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Lw8/d;", "g", "Lw8/d;", "Q", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Lw7/U;", "h", "Lw7/U;", "R", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function0;", "i", "LKa/a;", "onBackHandler", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessSelectAreaFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private h6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.premieraccess.d adapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String oldShowNumber = "";

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ia.a1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessSelectAreaFragment.o0(this.a);
        }
    };

    /* JADX INFO: compiled from: Handler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            List list = (List) PremierAccessSelectAreaFragment.this.S().u1().e();
            P1.d.a(PremierAccessSelectAreaFragment.this).L((list == null || list.isEmpty()) ? R.id.action_premierAccessSelectAreaFragment_to_premierAccessConfirmFragment : R.id.action_premierAccessSelectAreaFragment_to_premierAccessConflictFragment);
            p066w8.d.c(PremierAccessSelectAreaFragment.this.Q(), new ActionCreate[]{PremierAccessSelectAreaFragment.this.P().Q()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView) t).getPremierAccessArea().e()), Long.valueOf(((jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView) t2).getPremierAccessArea().e()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PremierAccessSelectAreaFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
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

        public c(View view, PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
            this.a = view;
            this.b = premierAccessSelectAreaFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            String strA4;
            String strE;
            String strB;
            P7.a aVarL4;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            p066w8.d dVarQ = this.b.Q();
            ActionCreate actionCreateR = this.b.P().R();
            C1802o3 c1802o3P = this.b.P();
            h8.d dVar = (h8.d) this.b.S().e().e();
            if (dVar == null || (aVarL4 = dVar.L4()) == null || (strA4 = aVarL4.a4()) == null) {
                strA4 = "";
            }
            d0 d0Var = (d0) this.b.S().A1().e();
            if (d0Var == null || (strE = d0Var.e()) == null) {
                strE = "";
            }
            b0 b0Var = (b0) this.b.S().I1().e();
            if (b0Var == null || (strB = b0Var.b()) == null) {
                strB = "";
            }
            List<n> listK = (List) this.b.S().b().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            List<n> list = listK;
            Integer num = (Integer) this.b.S().p1().e();
            p066w8.d.c(dVarQ, new ActionCreate[]{actionCreateR, c1802o3P.g0(strA4, strE, strB, list, num != null ? num.intValue() : 0, (String) this.b.S().d().e())}, u.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: compiled from: PremierAccessSelectAreaFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class d implements androidx.lifecycle.u, InterfaceC1341n {
        private final /* synthetic */ l a;

        d(l function) {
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
            if ((obj instanceof androidx.lifecycle.u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, b0 b0Var) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar = premierAccessSelectAreaFragment.adapter;
        h6 h6Var = null;
        if (dVar == null) {
            C1346t.w("adapter");
            dVar = null;
        }
        dVar.s(b0Var != null ? new jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView(b0Var) : null);
        h6 h6Var2 = premierAccessSelectAreaFragment.binding;
        if (h6Var2 == null) {
            C1346t.w("binding");
        } else {
            h6Var = h6Var2;
        }
        TextView textView = h6Var.A;
        boolean z = false;
        if (b0Var != null && b0Var.a()) {
            z = true;
        }
        textView.setEnabled(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, boolean z) {
        P1.d.a(premierAccessSelectAreaFragment).L(R.id.action_premierAccessSelectAreaFragment_to_premierAccessPurchaseAgreementFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(final PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, boolean z) {
        List listA;
        Object next;
        final Y yB;
        if (!z) {
            return G.a;
        }
        A a2 = (A) premierAccessSelectAreaFragment.S().B1().e();
        if (a2 != null && (listA = a2.a()) != null) {
            Iterator it = listA.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C1346t.a(((d0) next).e(), premierAccessSelectAreaFragment.oldShowNumber));
            final d0 d0Var = (d0) next;
            if (d0Var != null) {
                if (d0Var.a()) {
                    yB = Y.INSTANCE.b(new l() { // from class: ia.b1
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return PremierAccessSelectAreaFragment.Z(this.a, (Y.a) obj);
                        }
                    });
                    yB.o(new l() { // from class: ia.K0
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return PremierAccessSelectAreaFragment.a0(this.a, d0Var, (String) obj);
                        }
                    });
                } else {
                    yB = Y.INSTANCE.b(new l() { // from class: ia.L0
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return PremierAccessSelectAreaFragment.b0(this.a, (Y.a) obj);
                        }
                    });
                    yB.o(new l() { // from class: ia.M0
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return PremierAccessSelectAreaFragment.c0(this.a, yB, (String) obj);
                        }
                    });
                }
                X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
                return G.a;
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(premierAccessSelectAreaFragment.getString(R.string.label_error_premier_access_not_enough_inventory_area_text));
        build.c(false);
        build.d(false);
        String string = premierAccessSelectAreaFragment.getString(R.string.label_error_premier_access_not_enough_inventory_area_button);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, d0 d0Var, String it) {
        C1346t.f(it, "it");
        p066w8.d.c(premierAccessSelectAreaFragment.Q(), new ActionCreate[]{premierAccessSelectAreaFragment.P().N(), premierAccessSelectAreaFragment.P().w0(d0Var)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(premierAccessSelectAreaFragment.getString(R.string.label_error_premier_access_not_enough_inventory_duration_text));
        build.c(false);
        build.d(false);
        String string = premierAccessSelectAreaFragment.getString(R.string.label_error_premier_access_not_enough_inventory_duration_button);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Y y, String it) {
        C1346t.f(it, "it");
        p066w8.d.c(premierAccessSelectAreaFragment.Q(), new ActionCreate[]{premierAccessSelectAreaFragment.P().N(), premierAccessSelectAreaFragment.P().U()}, null, null, 6, null);
        P1.d.a(y).L(R.id.action_premierAccessSelectAreaFragment_to_premierAccessSelectDurationFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, boolean z) {
        if (!z) {
            return G.a;
        }
        new Handler(Looper.getMainLooper()).postDelayed(premierAccessSelectAreaFragment.new a(), premierAccessSelectAreaFragment.getResources().getInteger(android.R.integer.config_longAnimTime));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(final PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, final B8.b it) {
        String strE;
        P7.a aVarL4;
        String strA4;
        C1346t.f(it, "it");
        if (C1946s.z0(it.getError())) {
            Throwable error = it.getError();
            Context contextRequireContext = premierAccessSelectAreaFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.S(C1946s.h(error, contextRequireContext, false, null, 6, null));
        } else if (C1946s.B0(it.getError())) {
            d0 d0Var = (d0) premierAccessSelectAreaFragment.S().A1().e();
            String str = "";
            if (d0Var == null || (strE = d0Var.e()) == null) {
                strE = "";
            }
            premierAccessSelectAreaFragment.oldShowNumber = strE;
            p066w8.d dVarQ = premierAccessSelectAreaFragment.Q();
            C1802o3 c1802o3P = premierAccessSelectAreaFragment.P();
            h8.d dVar = (h8.d) premierAccessSelectAreaFragment.S().e().e();
            if (dVar != null && (aVarL4 = dVar.L4()) != null && (strA4 = aVarL4.a4()) != null) {
                str = strA4;
            }
            List<n> listK = (List) premierAccessSelectAreaFragment.S().b().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            Integer num = (Integer) premierAccessSelectAreaFragment.S().p1().e();
            p066w8.d.c(dVarQ, new ActionCreate[]{c1802o3P.e0(str, listK, num != null ? num.intValue() : 0)}, u.FULL_SCREEN, null, 4, null);
        } else if (C1946s.A0(it.getError())) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: ia.N0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessSelectAreaFragment.f0(it, premierAccessSelectAreaFragment, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: ia.O0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessSelectAreaFragment.g0(this.a, yB, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
        } else if (C1946s.E0(it.getError())) {
            final Y yB2 = Y.INSTANCE.b(new l() { // from class: ia.P0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessSelectAreaFragment.h0(this.a, (Y.a) obj);
                }
            });
            yB2.o(new l() { // from class: ia.Q0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessSelectAreaFragment.i0(this.a, yB2, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB2, "OlcBlurDialogFragment"));
        } else {
            Ka.a aVar = new Ka.a() { // from class: ia.R0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessSelectAreaFragment.j0(this.a, it);
                }
            };
            Context contextRequireContext2 = premierAccessSelectAreaFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: ia.S0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessSelectAreaFragment.m0();
                }
            }, aVar, L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(B8.b bVar, PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessSelectAreaFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessSelectAreaFragment.getString(R.string.label_premier_access_reselect_begin_for_select_area);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Y y, String it) {
        C1346t.f(it, "it");
        p066w8.d.c(premierAccessSelectAreaFragment.Q(), new ActionCreate[]{premierAccessSelectAreaFragment.P().N(), premierAccessSelectAreaFragment.P().U()}, null, null, 6, null);
        P1.d.a(y).L(R.id.action_premierAccessSelectAreaFragment_to_premierAccessTicketSelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(premierAccessSelectAreaFragment.getString(R.string.label_error_premier_access_not_enough_inventory_show_text));
        build.c(false);
        build.d(false);
        String string = premierAccessSelectAreaFragment.getString(R.string.label_error_premier_access_not_enough_inventory_show_button);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, Y y, String it) {
        C1346t.f(it, "it");
        p066w8.d.c(premierAccessSelectAreaFragment.Q(), new ActionCreate[]{premierAccessSelectAreaFragment.P().N(), premierAccessSelectAreaFragment.P().U()}, null, null, 6, null);
        P1.d.a(y).L(R.id.action_premierAccessSelectAreaFragment_to_premierAccessFacilitySelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, B8.b bVar) {
        p066w8.d dVarQ = premierAccessSelectAreaFragment.Q();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarQ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, d0 d0Var) {
        List<? extends jp.tokyodisneyresort.portalapp.ui.premieraccess.c> listT0;
        List listC;
        jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar = null;
        if (d0Var == null || (listC = d0Var.c()) == null) {
            listT0 = null;
        } else {
            ArrayList arrayList = new ArrayList(C1321q.v(listC, 10));
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                arrayList.add(new jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView((b0) it.next()));
            }
            listT0 = C1321q.T0(arrayList, new b());
        }
        if (listT0 != null) {
            jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar2 = premierAccessSelectAreaFragment.adapter;
            if (dVar2 == null) {
                C1346t.w("adapter");
            } else {
                dVar = dVar2;
            }
            dVar.q(listT0);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
        premierAccessSelectAreaFragment.p0(P1.d.a(premierAccessSelectAreaFragment), premierAccessSelectAreaFragment.P(), premierAccessSelectAreaFragment.Q(), R.id.premierAccessSelectAreaFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment) {
        premierAccessSelectAreaFragment.onBackHandler.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r0(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, jp.tokyodisneyresort.portalapp.ui.premieraccess.c it) {
        C1346t.f(it, "it");
        p066w8.d dVarQ = premierAccessSelectAreaFragment.Q();
        C1802o3 c1802o3P = premierAccessSelectAreaFragment.P();
        jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView areaView = it instanceof jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView ? (jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView) it : null;
        p066w8.d.c(dVarQ, new ActionCreate[]{c1802o3P.p0(areaView != null ? areaView.getPremierAccessArea() : null)}, null, null, 6, null);
        return G.a;
    }

    public final C1802o3 P() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d Q() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U R() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore S() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        G0<d0> g0A1 = S().A1();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(g0A1, viewLifecycleOwner, new l() { // from class: ia.J0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.n0(this.a, (d0) obj);
            }
        });
        S().I1().i(getViewLifecycleOwner(), new d(new l() { // from class: ia.T0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.V(this.a, (b0) obj);
            }
        }));
        LiveData<Boolean> liveDataY = C1960z0.y(S().D1());
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner2, new l() { // from class: ia.U0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.X(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = C1960z0.y(S().B1());
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY2, viewLifecycleOwner3, new l() { // from class: ia.V0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.Y(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY3 = C1960z0.y(S().u1());
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY3, viewLifecycleOwner4, new l() { // from class: ia.W0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.d0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<B8.b> liveDataA = S().a();
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner5, new l() { // from class: ia.X0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.e0(this.a, (b) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        this.binding = h6.D(inflater);
        Context context = getContext();
        if (context != null) {
            this.adapter = new jp.tokyodisneyresort.portalapp.ui.premieraccess.d(context);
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
        h6 h6Var = this.binding;
        h6 h6Var2 = null;
        if (h6Var == null) {
            C1346t.w("binding");
            h6Var = null;
        }
        OlcToolbar toolbar = h6Var.F;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new jp.tokyodisneyresort.portalapp.utils.Y(this.onBackHandler));
        U7.G.a(this, new Ka.a() { // from class: ia.Y0
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessSelectAreaFragment.q0(this.a);
            }
        });
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) S().c().e();
        if (bVar != null) {
            h6 h6Var3 = this.binding;
            if (h6Var3 == null) {
                C1346t.w("binding");
                h6Var3 = null;
            }
            FacilityIconView facilityIconView = h6Var3.x;
            h8.d dVar = (h8.d) S().e().e();
            String strMh = (dVar == null || (aVarL6 = dVar.L4()) == null) ? null : aVarL6.mh();
            h8.d dVar2 = (h8.d) S().e().e();
            facilityIconView.J(strMh, (dVar2 == null || (aVarL5 = dVar2.L4()) == null) ? null : aVarL5.K6(), bVar.getSelectedIconRes());
        }
        h6 h6Var4 = this.binding;
        if (h6Var4 == null) {
            C1346t.w("binding");
            h6Var4 = null;
        }
        TextView facilityName = h6Var4.z;
        C1346t.e(facilityName, "facilityName");
        h8.d dVar3 = (h8.d) S().e().e();
        d1.j(facilityName, (dVar3 == null || (aVarL4 = dVar3.L4()) == null) ? null : aVarL4.getName());
        d0 d0Var = (d0) S().A1().e();
        Date dateF = d0Var != null ? d0Var.f() : null;
        if (dateF != null) {
            h6 h6Var5 = this.binding;
            if (h6Var5 == null) {
                C1346t.w("binding");
                h6Var5 = null;
            }
            TextView textView = h6Var5.D;
            int i = R.string.label_premier_access_select_area_start_time;
            String string = getString(R.string.label_premier_access_select_duration_time_format);
            C1346t.e(string, "getString(...)");
            textView.setText(getString(i, new Object[]{M.a(dateF, string)}));
        } else {
            h6 h6Var6 = this.binding;
            if (h6Var6 == null) {
                C1346t.w("binding");
                h6Var6 = null;
            }
            TextView showStartDateTime = h6Var6.D;
            C1346t.e(showStartDateTime, "showStartDateTime");
            showStartDateTime.setVisibility(4);
            h6 h6Var7 = this.binding;
            if (h6Var7 == null) {
                C1346t.w("binding");
                h6Var7 = null;
            }
            TextView showStartDateText = h6Var7.C;
            C1346t.e(showStartDateText, "showStartDateText");
            showStartDateText.setVisibility(4);
        }
        jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar4 = this.adapter;
        if (dVar4 == null) {
            C1346t.w("adapter");
            dVar4 = null;
        }
        dVar4.r(new l() { // from class: ia.Z0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectAreaFragment.r0(this.a, (c) obj);
            }
        });
        h6 h6Var8 = this.binding;
        if (h6Var8 == null) {
            C1346t.w("binding");
            h6Var8 = null;
        }
        RecyclerView recyclerView = h6Var8.B;
        jp.tokyodisneyresort.portalapp.ui.premieraccess.d dVar5 = this.adapter;
        if (dVar5 == null) {
            C1346t.w("adapter");
            dVar5 = null;
        }
        recyclerView.setAdapter(dVar5);
        i iVar = new i(getContext(), 1);
        int i2 = R.drawable.divider_gray;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        Drawable drawableB = P0.b(i2, contextRequireContext);
        if (drawableB != null) {
            iVar.i(drawableB);
        }
        h6 h6Var9 = this.binding;
        if (h6Var9 == null) {
            C1346t.w("binding");
            h6Var9 = null;
        }
        h6Var9.B.n(iVar);
        h6 h6Var10 = this.binding;
        if (h6Var10 == null) {
            C1346t.w("binding");
            h6Var10 = null;
        }
        ImageView areaImageView = h6Var10.w;
        C1346t.e(areaImageView, "areaImageView");
        d0 d0Var2 = (d0) S().A1().e();
        J.i(areaImageView, d0Var2 != null ? d0Var2.b() : null, R.drawable.image_showseat_noimage, null, null, false, 28, null);
        h6 h6Var11 = this.binding;
        if (h6Var11 == null) {
            C1346t.w("binding");
        } else {
            h6Var2 = h6Var11;
        }
        TextView nextStepText = h6Var2.A;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
        R().w1("DisneyPremierAccess_SelectArea");
        w7.d dVar6 = w7.d.a;
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        dVar6.k(contextRequireContext2, w7.b.Z1);
    }

    public void p0(O1.m mVar, C1802o3 c1802o3, p066w8.d dVar, int i) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0153a.b(this, mVar, c1802o3, dVar, i);
    }
}
