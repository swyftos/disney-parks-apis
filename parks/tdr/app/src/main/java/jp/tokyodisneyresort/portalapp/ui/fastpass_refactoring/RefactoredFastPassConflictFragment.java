package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import Ka.l;
import O1.m;
import P7.e;
import U7.C1911O0;
import U7.C1939o0;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import U7.v;
import U7.w;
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
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassConflictFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p070x8.C1847v3;
import p079za.G;
import x7.H4;

/* JADX INFO: compiled from: RefactoredFastPassConflictFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassConflictFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/H4;", "b", "Lx7/H4;", "binding", "Lw8/d;", "c", "Lw8/d;", "A", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "B", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lx8/v3;", "e", "Lx8/v3;", "y", "()Lx8/v3;", "setActionCreator", "(Lx8/v3;)V", "actionCreator", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RefactoredFastPassConflictFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private H4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1847v3 actionCreator;

    /* JADX INFO: compiled from: RefactoredFastPassConflictFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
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

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RefactoredFastPassConflictFragment refactoredFastPassConflictFragment = RefactoredFastPassConflictFragment.this;
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0111a.b(refactoredFastPassConflictFragment, P1.d.a(refactoredFastPassConflictFragment), RefactoredFastPassConflictFragment.this.y(), RefactoredFastPassConflictFragment.this.B(), RefactoredFastPassConflictFragment.this.A(), null, 16, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ RefactoredFastPassConflictFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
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

        public d(View view, RefactoredFastPassConflictFragment refactoredFastPassConflictFragment) {
            this.a = view;
            this.b = refactoredFastPassConflictFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            P1.d.a(this.b).L(R.id.action_refactoredFastPassConflictFragment_to_refactoredFastPassConfirmFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, v it) {
        C1346t.f(it, "it");
        P7.a aVarL4 = it.L4();
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) refactoredFastPassConflictFragment.B().c().e();
        if (bVar == null) {
            return G.a;
        }
        H4 h4 = refactoredFastPassConflictFragment.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        h4.w.w.J(aVarL4.mh(), aVarL4.K6(), bVar.getSelectedIconRes());
        H4 h6 = refactoredFastPassConflictFragment.binding;
        if (h6 == null) {
            C1346t.w("binding");
        } else {
            h5 = h6;
        }
        h5.w.x.setText(aVarL4.getName());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(final RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, List it) {
        C1346t.f(it, "it");
        H4 h4 = refactoredFastPassConflictFragment.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        h4.w.z.removeAllViews();
        List listT0 = C1321q.T0(it, new b());
        H4 h6 = refactoredFastPassConflictFragment.binding;
        if (h6 == null) {
            C1346t.w("binding");
        } else {
            h5 = h6;
        }
        LinearLayout reservationListContainer = h5.w.z;
        C1346t.e(reservationListContainer, "reservationListContainer");
        C1939o0.A(listT0, reservationListContainer, new l() { // from class: e9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConflictFragment.F(this.a, (e) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q F(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, e it) {
        C1346t.f(it, "it");
        Context contextRequireContext = refactoredFastPassConflictFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        Q q = new Q(contextRequireContext, null, 0, 6, null);
        q.setReservationData(it);
        return q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, w it) {
        C1346t.f(it, "it");
        Date dateF = it.f();
        String string = refactoredFastPassConflictFragment.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = M.a(dateF, string);
        Date dateB = it.b();
        String string2 = refactoredFastPassConflictFragment.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        String string3 = refactoredFastPassConflictFragment.getString(R.string.label_fastpass_time_format, new Object[]{strA, M.a(dateB, string2)});
        C1346t.e(string3, "getString(...)");
        CharSequence string4 = refactoredFastPassConflictFragment.getString(R.string.label_fastpass_use_time, new Object[]{string3});
        C1346t.e(string4, "getString(...)");
        H4 h4 = refactoredFastPassConflictFragment.binding;
        H4 h5 = null;
        if (h4 == null) {
            C1346t.w("binding");
            h4 = null;
        }
        h4.w.E.setText(string4);
        if (it.c()) {
            H4 h6 = refactoredFastPassConflictFragment.binding;
            if (h6 == null) {
                C1346t.w("binding");
                h6 = null;
            }
            TextView useTimeCaption = h6.w.F;
            C1346t.e(useTimeCaption, "useTimeCaption");
            useTimeCaption.setVisibility(0);
            H4 h7 = refactoredFastPassConflictFragment.binding;
            if (h7 == null) {
                C1346t.w("binding");
                h7 = null;
            }
            AppCompatTextView useBoldTimeTextView = h7.w.E;
            C1346t.e(useBoldTimeTextView, "useBoldTimeTextView");
            d1.c(useBoldTimeTextView, R.style.B2O2);
            H4 h8 = refactoredFastPassConflictFragment.binding;
            if (h8 == null) {
                C1346t.w("binding");
            } else {
                h5 = h8;
            }
            TextView useTimeCaption2 = h5.w.F;
            C1346t.e(useTimeCaption2, "useTimeCaption");
            d1.c(useTimeCaption2, R.style.C2O2);
        } else {
            H4 h10 = refactoredFastPassConflictFragment.binding;
            if (h10 == null) {
                C1346t.w("binding");
                h10 = null;
            }
            TextView useTimeCaption3 = h10.w.F;
            C1346t.e(useTimeCaption3, "useTimeCaption");
            useTimeCaption3.setVisibility(8);
            H4 h11 = refactoredFastPassConflictFragment.binding;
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
    public static final G H(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0111a.b(refactoredFastPassConflictFragment, P1.d.a(refactoredFastPassConflictFragment), refactoredFastPassConflictFragment.y(), refactoredFastPassConflictFragment.B(), refactoredFastPassConflictFragment.A(), null, 16, null);
        return G.a;
    }

    public final p066w8.d A() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final RefactoredFastPassScreenStore B() {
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

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<v> liveDataE = B().e();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE, viewLifecycleOwner, new l() { // from class: e9.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConflictFragment.C(this.a, (v) obj);
            }
        });
        LiveData<List<e>> liveDataL0 = B().L0();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataL0, viewLifecycleOwner2, new l() { // from class: e9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConflictFragment.D(this.a, (List) obj);
            }
        });
        LiveData<w> liveDataQ0 = B().Q0();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataQ0, viewLifecycleOwner3, new l() { // from class: e9.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConflictFragment.G(this.a, (w) obj);
            }
        });
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) B().c().e();
        if (bVar != null) {
            if (a.a[bVar.ordinal()] == 1) {
                w7.d dVar = w7.d.a;
                Context contextRequireContext = requireContext();
                C1346t.e(contextRequireContext, "requireContext(...)");
                dVar.k(contextRequireContext, w7.b.m2);
                return;
            }
            w7.d dVar2 = w7.d.a;
            Context contextRequireContext2 = requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            dVar2.k(contextRequireContext2, w7.b.M1);
        }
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
        toolbar.setNavigationOnClickListener(new c());
        U7.G.a(this, new Ka.a() { // from class: e9.I
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassConflictFragment.H(this.a);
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
        nextStepText.setOnClickListener(new d(nextStepText, this));
    }

    public final C1847v3 y() {
        C1847v3 c1847v3 = this.actionCreator;
        if (c1847v3 != null) {
            return c1847v3;
        }
        C1346t.w("actionCreator");
        return null;
    }
}
