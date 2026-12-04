package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import Ka.l;
import O1.m;
import O8.c;
import P7.e;
import U7.C1911O0;
import U7.C1939o0;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import W8.Q;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import i8.j;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassConflictFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.C1823q3;
import p079za.G;
import x7.H4;

/* JADX INFO: compiled from: PriorityPassConflictFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassConflictFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/H4;", "b", "Lx7/H4;", "binding", "Lw8/d;", "c", "Lw8/d;", "A", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "B", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lx8/q3;", "e", "Lx8/q3;", "y", "()Lx8/q3;", "setActionCreator", "(Lx8/q3;)V", "actionCreator", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PriorityPassConflictFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.prioritypass.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private H4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1823q3 actionCreator;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(C1911O0.Q((e) t), C1911O0.Q((e) t2));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PriorityPassConflictFragment priorityPassConflictFragment = PriorityPassConflictFragment.this;
            jp.tokyodisneyresort.portalapp.ui.prioritypass.a.C0155a.b(priorityPassConflictFragment, P1.d.a(priorityPassConflictFragment), PriorityPassConflictFragment.this.y(), PriorityPassConflictFragment.this.B(), PriorityPassConflictFragment.this.A(), null, 16, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PriorityPassConflictFragment b;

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

        public c(View view, PriorityPassConflictFragment priorityPassConflictFragment) {
            this.a = view;
            this.b = priorityPassConflictFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            P1.d.a(this.b).L(R.id.action_priorityPassConflictFragment_to_priorityPassConfirmFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(PriorityPassConflictFragment priorityPassConflictFragment, O8.c it) {
        C1346t.f(it, "it");
        P7.a aVarL4 = it.L4();
        H4 h4 = priorityPassConflictFragment.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        h4.w.w.J(aVarL4.mh(), aVarL4.K6(), jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.getSelectedIconRes());
        H4 h6 = priorityPassConflictFragment.binding;
        if (h6 == null) {
            C1346t.w("binding");
        } else {
            h5 = h6;
        }
        h5.w.x.setText(aVarL4.getName());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(final PriorityPassConflictFragment priorityPassConflictFragment, List it) {
        C1346t.f(it, "it");
        d.c(priorityPassConflictFragment.A(), new ActionCreate[]{priorityPassConflictFragment.y().v()}, null, null, 6, null);
        H4 h4 = priorityPassConflictFragment.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        h4.w.z.removeAllViews();
        List listT0 = C1321q.T0(it, new a());
        H4 h6 = priorityPassConflictFragment.binding;
        if (h6 == null) {
            C1346t.w("binding");
        } else {
            h5 = h6;
        }
        LinearLayout reservationListContainer = h5.w.z;
        C1346t.e(reservationListContainer, "reservationListContainer");
        C1939o0.A(listT0, reservationListContainer, new l() { // from class: ja.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConflictFragment.F(this.a, (e) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q F(PriorityPassConflictFragment priorityPassConflictFragment, e it) {
        C1346t.f(it, "it");
        Context contextRequireContext = priorityPassConflictFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        Q q = new Q(contextRequireContext, null, 0, 6, null);
        q.setReservationData(it);
        return q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(PriorityPassConflictFragment priorityPassConflictFragment, j it) {
        C1346t.f(it, "it");
        Date dateD = it.d();
        String string = priorityPassConflictFragment.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = M.a(dateD, string);
        Date dateA = it.a();
        String string2 = priorityPassConflictFragment.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        String string3 = priorityPassConflictFragment.getString(R.string.label_fastpass_time_format, new Object[]{strA, M.a(dateA, string2)});
        C1346t.e(string3, "getString(...)");
        CharSequence string4 = priorityPassConflictFragment.getString(R.string.label_fastpass_use_time, new Object[]{string3});
        C1346t.e(string4, "getString(...)");
        H4 h4 = priorityPassConflictFragment.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        h4.w.E.setText(string4);
        if (it.b()) {
            H4 h6 = priorityPassConflictFragment.binding;
            if (h6 == null) {
                C1346t.w("binding");
                h6 = null;
            }
            TextView useTimeCaption = h6.w.F;
            C1346t.e(useTimeCaption, "useTimeCaption");
            useTimeCaption.setVisibility(0);
            H4 h7 = priorityPassConflictFragment.binding;
            if (h7 == null) {
                C1346t.w("binding");
                h7 = null;
            }
            AppCompatTextView useBoldTimeTextView = h7.w.E;
            C1346t.e(useBoldTimeTextView, "useBoldTimeTextView");
            d1.c(useBoldTimeTextView, R.style.B2O2);
            H4 h8 = priorityPassConflictFragment.binding;
            if (h8 == null) {
                C1346t.w("binding");
            } else {
                h5 = h8;
            }
            TextView useTimeCaption2 = h5.w.F;
            C1346t.e(useTimeCaption2, "useTimeCaption");
            d1.c(useTimeCaption2, R.style.C2O2);
        } else {
            H4 h10 = priorityPassConflictFragment.binding;
            if (h10 == null) {
                C1346t.w("binding");
                h10 = null;
            }
            TextView useTimeCaption3 = h10.w.F;
            C1346t.e(useTimeCaption3, "useTimeCaption");
            useTimeCaption3.setVisibility(8);
            H4 h11 = priorityPassConflictFragment.binding;
            if (h11 == null) {
                C1346t.w("binding");
            } else {
                h5 = h11;
            }
            AppCompatTextView useBoldTimeTextView2 = h5.w.E;
            C1346t.e(useBoldTimeTextView2, "useBoldTimeTextView");
            d1.c(useBoldTimeTextView2, R.style.B2B4);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(PriorityPassConflictFragment priorityPassConflictFragment) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.a.C0155a.b(priorityPassConflictFragment, P1.d.a(priorityPassConflictFragment), priorityPassConflictFragment.y(), priorityPassConflictFragment.B(), priorityPassConflictFragment.A(), null, 16, null);
        return G.a;
    }

    public final d A() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final PriorityPassScreenStore B() {
        PriorityPassScreenStore priorityPassScreenStore = this.sharedStore;
        if (priorityPassScreenStore != null) {
            return priorityPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.a
    public void l(m mVar, C1823q3 c1823q3, PriorityPassScreenStore priorityPassScreenStore, d dVar, Date date) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.a.C0155a.a(this, mVar, c1823q3, priorityPassScreenStore, dVar, date);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<O8.c> liveDataE = B().e();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE, viewLifecycleOwner, new l() { // from class: ja.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConflictFragment.C(this.a, (c) obj);
            }
        });
        LiveData<List<e>> liveDataT0 = B().t0();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataT0, viewLifecycleOwner2, new l() { // from class: ja.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConflictFragment.D(this.a, (List) obj);
            }
        });
        LiveData<j> liveDataW0 = B().w0();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataW0, viewLifecycleOwner3, new l() { // from class: ja.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConflictFragment.G(this.a, (j) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = H4.D(inflater);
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
        H4 h4 = this.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        OlcToolbar toolbar = h4.y;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        U7.G.a(this, new Ka.a() { // from class: ja.y
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassConflictFragment.H(this.a);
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
        nextStepText.setOnClickListener(new c(nextStepText, this));
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.g2);
    }

    public final C1823q3 y() {
        C1823q3 c1823q3 = this.actionCreator;
        if (c1823q3 != null) {
            return c1823q3;
        }
        C1346t.w("actionCreator");
        return null;
    }
}
