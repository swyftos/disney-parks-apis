package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import Ka.l;
import M7.e;
import N8.c;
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
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassConflictFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.O;
import kotlin.m;
import p101h8.PriorityPassOffer;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.F4;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.Q3;
import p311xa.A0;
import p311xa.C5738p0;
import p311xa.H;
import p311xa.Q0;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: PriorityPassConflictFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassConflictFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/F4;", "b", "Lt7/F4;", "binding", "Lv8/d;", "c", "Lv8/d;", "z", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "A", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lw8/Q3;", "e", "Lw8/Q3;", "y", "()Lw8/Q3;", "setActionCreator", "(Lw8/Q3;)V", "actionCreator", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriorityPassConflictFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.prioritypass.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private F4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q3 actionCreator;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Q0.Q((e) t10), Q0.Q((e) t11));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PriorityPassConflictFragment priorityPassConflictFragment = PriorityPassConflictFragment.this;
            jp.tokyodisneyresort.portalapp.ui.prioritypass.a.C0424a.b(priorityPassConflictFragment, O1.d.a(priorityPassConflictFragment), PriorityPassConflictFragment.this.y(), PriorityPassConflictFragment.this.A(), PriorityPassConflictFragment.this.z(), null, 16, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PriorityPassConflictFragment f46284b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46285a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f46286b;

            public a(View view, c cVar) {
                this.f46285a = view;
                this.f46286b = cVar;
            }

            public final void a(Long l10) {
                this.f46285a.setOnClickListener(this.f46286b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, PriorityPassConflictFragment priorityPassConflictFragment) {
            this.f46283a = view;
            this.f46284b = priorityPassConflictFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46283a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46283a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46283a, this)));
            O1.d.a(this.f46284b).L(R$id.action_priorityPassConflictFragment_to_priorityPassConfirmFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(PriorityPassConflictFragment priorityPassConflictFragment, N8.c it) {
        C4448t.f(it, "it");
        M7.a facility = it.getFacility();
        F4 f10 = priorityPassConflictFragment.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        f10.f52083w.f54440w.K(facility.Hh(), facility.getParkType(), jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.getSelectedIconRes());
        F4 f12 = priorityPassConflictFragment.binding;
        if (f12 == null) {
            C4448t.w("binding");
        } else {
            f11 = f12;
        }
        f11.f52083w.f54441x.setText(facility.getName());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(final PriorityPassConflictFragment priorityPassConflictFragment, List it) {
        C4448t.f(it, "it");
        d.c(priorityPassConflictFragment.z(), new ActionCreate[]{priorityPassConflictFragment.y().w()}, null, null, 6, null);
        F4 f10 = priorityPassConflictFragment.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        f10.f52083w.f54443z.removeAllViews();
        List listT0 = C4423q.T0(it, new a());
        F4 f12 = priorityPassConflictFragment.binding;
        if (f12 == null) {
            C4448t.w("binding");
        } else {
            f11 = f12;
        }
        LinearLayout reservationListContainer = f11.f52083w.f54443z;
        C4448t.e(reservationListContainer, "reservationListContainer");
        C5738p0.A(listT0, reservationListContainer, new l() { // from class: ia.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConflictFragment.E(this.f34456a, (e) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q E(PriorityPassConflictFragment priorityPassConflictFragment, e it) {
        C4448t.f(it, "it");
        Context contextRequireContext = priorityPassConflictFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        Q q10 = new Q(contextRequireContext, null, 0, 6, null);
        q10.setReservationData(it);
        return q10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(PriorityPassConflictFragment priorityPassConflictFragment, PriorityPassOffer it) {
        C4448t.f(it, "it");
        Date startAt = it.getStartAt();
        String string = priorityPassConflictFragment.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        String strA = O.a(startAt, string);
        Date endAt = it.getEndAt();
        String string2 = priorityPassConflictFragment.getString(R$string.label_time);
        C4448t.e(string2, "getString(...)");
        String string3 = priorityPassConflictFragment.getString(R$string.label_fastpass_time_format, strA, O.a(endAt, string2));
        C4448t.e(string3, "getString(...)");
        String string4 = priorityPassConflictFragment.getString(R$string.label_fastpass_use_time, string3);
        C4448t.e(string4, "getString(...)");
        F4 f10 = priorityPassConflictFragment.binding;
        F4 f11 = null;
        if (f10 == null) {
            C4448t.w("binding");
            f10 = null;
        }
        f10.f52083w.f54437E.setText(string4);
        if (it.getHasOfferChanged()) {
            F4 f12 = priorityPassConflictFragment.binding;
            if (f12 == null) {
                C4448t.w("binding");
                f12 = null;
            }
            TextView useTimeCaption = f12.f52083w.f54438F;
            C4448t.e(useTimeCaption, "useTimeCaption");
            useTimeCaption.setVisibility(0);
            F4 f13 = priorityPassConflictFragment.binding;
            if (f13 == null) {
                C4448t.w("binding");
                f13 = null;
            }
            BoldTimeTextView useBoldTimeTextView = f13.f52083w.f54437E;
            C4448t.e(useBoldTimeTextView, "useBoldTimeTextView");
            f1.c(useBoldTimeTextView, R$style.B2O2);
            F4 f14 = priorityPassConflictFragment.binding;
            if (f14 == null) {
                C4448t.w("binding");
            } else {
                f11 = f14;
            }
            TextView useTimeCaption2 = f11.f52083w.f54438F;
            C4448t.e(useTimeCaption2, "useTimeCaption");
            f1.c(useTimeCaption2, R$style.C2O2);
        } else {
            F4 f15 = priorityPassConflictFragment.binding;
            if (f15 == null) {
                C4448t.w("binding");
                f15 = null;
            }
            TextView useTimeCaption3 = f15.f52083w.f54438F;
            C4448t.e(useTimeCaption3, "useTimeCaption");
            useTimeCaption3.setVisibility(8);
            F4 f16 = priorityPassConflictFragment.binding;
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
    public static final G G(PriorityPassConflictFragment priorityPassConflictFragment) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.a.C0424a.b(priorityPassConflictFragment, O1.d.a(priorityPassConflictFragment), priorityPassConflictFragment.y(), priorityPassConflictFragment.A(), priorityPassConflictFragment.z(), null, 16, null);
        return G.f62060a;
    }

    public final PriorityPassScreenStore A() {
        PriorityPassScreenStore priorityPassScreenStore = this.sharedStore;
        if (priorityPassScreenStore != null) {
            return priorityPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<N8.c> liveDataE = A().e();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataE, viewLifecycleOwner, new l() { // from class: ia.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConflictFragment.C(this.f34505a, (c) obj);
            }
        });
        LiveData<List<e>> liveDataT0 = A().t0();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataT0, viewLifecycleOwner2, new l() { // from class: ia.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConflictFragment.D(this.f34454a, (List) obj);
            }
        });
        LiveData<PriorityPassOffer> liveDataW0 = A().w0();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataW0, viewLifecycleOwner3, new l() { // from class: ia.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConflictFragment.F(this.f34455a, (PriorityPassOffer) obj);
            }
        });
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
        toolbar.setNavigationOnClickListener(new b());
        H.a(this, new Ka.a() { // from class: ia.y
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassConflictFragment.G(this.f34504a);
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
        nextStepText.setOnClickListener(new c(nextStepText, this));
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PRIORITY_PASS_CONFLICT);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.a
    public void r0(m mVar, Q3 q10, PriorityPassScreenStore priorityPassScreenStore, d dVar, Date date) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.a.C0424a.a(this, mVar, q10, priorityPassScreenStore, dVar, date);
    }

    public final Q3 y() {
        Q3 q10 = this.actionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d z() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }
}
