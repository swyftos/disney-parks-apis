package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import Ka.l;
import M7.e;
import R7.StandbyPassOffer;
import R7.v;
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
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassConflictFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.O;
import kotlin.m;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.F4;
import p296w8.V3;
import p311xa.A0;
import p311xa.C5738p0;
import p311xa.H;
import p311xa.Q0;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: RefactoredFastPassConflictFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassConflictFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/F4;", "b", "Lt7/F4;", "binding", "Lv8/d;", "c", "Lv8/d;", "z", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "A", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lw8/V3;", "e", "Lw8/V3;", "y", "()Lw8/V3;", "setActionCreator", "(Lw8/V3;)V", "actionCreator", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefactoredFastPassConflictFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private F4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V3 actionCreator;

    /* JADX INFO: compiled from: RefactoredFastPassConflictFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44136a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f44136a = iArr;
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

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RefactoredFastPassConflictFragment refactoredFastPassConflictFragment = RefactoredFastPassConflictFragment.this;
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0380a.b(refactoredFastPassConflictFragment, O1.d.a(refactoredFastPassConflictFragment), RefactoredFastPassConflictFragment.this.y(), RefactoredFastPassConflictFragment.this.A(), RefactoredFastPassConflictFragment.this.z(), null, 16, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RefactoredFastPassConflictFragment f44139b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44140a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f44141b;

            public a(View view, d dVar) {
                this.f44140a = view;
                this.f44141b = dVar;
            }

            public final void a(Long l10) {
                this.f44140a.setOnClickListener(this.f44141b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, RefactoredFastPassConflictFragment refactoredFastPassConflictFragment) {
            this.f44138a = view;
            this.f44139b = refactoredFastPassConflictFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f44138a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44138a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44138a, this)));
            O1.d.a(this.f44139b).L(R$id.action_refactoredFastPassConflictFragment_to_refactoredFastPassConfirmFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, v it) {
        C4448t.f(it, "it");
        M7.a facility = it.getFacility();
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = refactoredFastPassConflictFragment.A().c().e();
        if (bVarE == null) {
            return G.f62060a;
        }
        F4 f10 = refactoredFastPassConflictFragment.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        f10.f52083w.f54440w.K(facility.Hh(), facility.getParkType(), bVarE.getSelectedIconRes());
        F4 f12 = refactoredFastPassConflictFragment.binding;
        if (f12 == null) {
            C4448t.w("binding");
        } else {
            f11 = f12;
        }
        f11.f52083w.f54441x.setText(facility.getName());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(final RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, List it) {
        C4448t.f(it, "it");
        F4 f10 = refactoredFastPassConflictFragment.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        f10.f52083w.f54443z.removeAllViews();
        List listT0 = C4423q.T0(it, new b());
        F4 f12 = refactoredFastPassConflictFragment.binding;
        if (f12 == null) {
            C4448t.w("binding");
        } else {
            f11 = f12;
        }
        LinearLayout reservationListContainer = f11.f52083w.f54443z;
        C4448t.e(reservationListContainer, "reservationListContainer");
        C5738p0.A(listT0, reservationListContainer, new l() { // from class: d9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConflictFragment.E(this.f32876a, (e) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q E(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, e it) {
        C4448t.f(it, "it");
        Context contextRequireContext = refactoredFastPassConflictFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        Q q10 = new Q(contextRequireContext, null, 0, 6, null);
        q10.setReservationData(it);
        return q10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, StandbyPassOffer it) {
        C4448t.f(it, "it");
        Date startAt = it.getStartAt();
        String string = refactoredFastPassConflictFragment.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        String strA = O.a(startAt, string);
        Date endAt = it.getEndAt();
        String string2 = refactoredFastPassConflictFragment.getString(R$string.label_time);
        C4448t.e(string2, "getString(...)");
        String string3 = refactoredFastPassConflictFragment.getString(R$string.label_fastpass_time_format, strA, O.a(endAt, string2));
        C4448t.e(string3, "getString(...)");
        String string4 = refactoredFastPassConflictFragment.getString(R$string.label_fastpass_use_time, string3);
        C4448t.e(string4, "getString(...)");
        F4 f10 = refactoredFastPassConflictFragment.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        f10.f52083w.f54437E.setText(string4);
        if (it.getHasOfferChanged()) {
            F4 f12 = refactoredFastPassConflictFragment.binding;
            if (f12 == null) {
                C4448t.w("binding");
                f12 = null;
            }
            TextView useTimeCaption = f12.f52083w.f54438F;
            C4448t.e(useTimeCaption, "useTimeCaption");
            useTimeCaption.setVisibility(0);
            F4 f13 = refactoredFastPassConflictFragment.binding;
            if (f13 == null) {
                C4448t.w("binding");
                f13 = null;
            }
            BoldTimeTextView useBoldTimeTextView = f13.f52083w.f54437E;
            C4448t.e(useBoldTimeTextView, "useBoldTimeTextView");
            f1.c(useBoldTimeTextView, R$style.B2O2);
            F4 f14 = refactoredFastPassConflictFragment.binding;
            if (f14 == null) {
                C4448t.w("binding");
            } else {
                f11 = f14;
            }
            TextView useTimeCaption2 = f11.f52083w.f54438F;
            C4448t.e(useTimeCaption2, "useTimeCaption");
            f1.c(useTimeCaption2, R$style.C2O2);
        } else {
            F4 f15 = refactoredFastPassConflictFragment.binding;
            if (f15 == null) {
                C4448t.w("binding");
                f15 = null;
            }
            TextView useTimeCaption3 = f15.f52083w.f54438F;
            C4448t.e(useTimeCaption3, "useTimeCaption");
            useTimeCaption3.setVisibility(8);
            F4 f16 = refactoredFastPassConflictFragment.binding;
            if (f16 == null) {
                C4448t.w("binding");
            } else {
                f11 = f16;
            }
            BoldTimeTextView useBoldTimeTextView2 = f11.f52083w.f54437E;
            C4448t.e(useBoldTimeTextView2, "useBoldTimeTextView");
            f1.c(useBoldTimeTextView2, R$style.B2B4);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0380a.b(refactoredFastPassConflictFragment, O1.d.a(refactoredFastPassConflictFragment), refactoredFastPassConflictFragment.y(), refactoredFastPassConflictFragment.A(), refactoredFastPassConflictFragment.z(), null, 16, null);
        return G.f62060a;
    }

    public final RefactoredFastPassScreenStore A() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a
    public void P(m mVar, V3 v10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, p283v8.d dVar, Date date) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0380a.a(this, mVar, v10, refactoredFastPassScreenStore, dVar, date);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<v> liveDataE = A().e();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataE, viewLifecycleOwner, new l() { // from class: d9.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConflictFragment.C(this.f32873a, (v) obj);
            }
        });
        LiveData<List<e>> liveDataL0 = A().L0();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataL0, viewLifecycleOwner2, new l() { // from class: d9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConflictFragment.D(this.f32874a, (List) obj);
            }
        });
        LiveData<StandbyPassOffer> liveDataQ0 = A().Q0();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataQ0, viewLifecycleOwner3, new l() { // from class: d9.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConflictFragment.F(this.f32875a, (StandbyPassOffer) obj);
            }
        });
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = A().c().e();
        if (bVarE != null) {
            if (a.f44136a[bVarE.ordinal()] == 1) {
                C4877d c4877d = C4877d.f51552a;
                Context contextRequireContext = requireContext();
                C4448t.e(contextRequireContext, "requireContext(...)");
                c4877d.k(contextRequireContext, EnumC4875b.STANDBY_PASS_ATTRACTION_CONFLICT);
                return;
            }
            C4877d c4877d2 = C4877d.f51552a;
            Context contextRequireContext2 = requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            c4877d2.k(contextRequireContext2, EnumC4875b.STANDBY_RESERVE_CONFLICT);
        }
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
        View viewO = f4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        F4 f10 = this.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        OlcToolbar toolbar = f10.f52085y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        H.a(this, new Ka.a() { // from class: d9.I
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassConflictFragment.G(this.f32872a);
            }
        });
        F4 f12 = this.binding;
        if (f12 == null) {
            C4448t.w("binding");
        } else {
            f11 = f12;
        }
        TextView nextStepText = f11.f52084x;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new d(nextStepText, this));
    }

    public final V3 y() {
        V3 v10 = this.actionCreator;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d z() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }
}
