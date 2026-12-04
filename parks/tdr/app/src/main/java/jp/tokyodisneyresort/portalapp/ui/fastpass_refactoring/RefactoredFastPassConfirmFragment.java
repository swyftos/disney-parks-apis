package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import B8.b;
import Ka.l;
import U7.C1946s;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import U7.r;
import U7.v;
import U7.w;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p008d9.i0;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1847v3;
import p079za.G;
import p079za.InterfaceC1967g;
import x7.r5;

/* JADX INFO: compiled from: RefactoredFastPassConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0010018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u00107R\u0014\u0010<\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00107¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassConfirmFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/a;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/r5;", "b", "Lx7/r5;", "binding", "Lw8/d;", "c", "Lw8/d;", "K", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "L", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lx8/v3;", "e", "Lx8/v3;", "J", "()Lx8/v3;", "setActionCreator", "(Lx8/v3;)V", "actionCreator", "Lkotlin/Function0;", "f", "LKa/a;", "back", "Lw7/b;", "q", "()Lw7/b;", "attractionScreenName", "h", "shopScreenName", "m", "restaurantScreenName", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RefactoredFastPassConfirmFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a, d {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private r5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1847v3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Ka.a<G> back = new Ka.a() { // from class: e9.C
        @Override // Ka.a
        public final Object invoke() {
            return RefactoredFastPassConfirmFragment.G(this.a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RefactoredFastPassConfirmFragment.this.back.invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ RefactoredFastPassConfirmFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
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

        public b(View view, RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
            this.a = view;
            this.b = refactoredFastPassConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) this.b.L().c().e();
            if (bVar == null) {
                bVar = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g;
            }
            w wVar = (w) this.b.L().Q0().e();
            if (wVar != null) {
                p066w8.d.c(this.b.K(), new ActionCreate[]{this.b.J().N(wVar, bVar)}, u.FULL_SCREEN, null, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassConfirmFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c implements androidx.lifecycle.u, InterfaceC1341n {
        private final /* synthetic */ l a;

        c(l function) {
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
    public static final G G(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
        w wVar = (w) refactoredFastPassConfirmFragment.L().Q0().e();
        refactoredFastPassConfirmFragment.T(P1.d.a(refactoredFastPassConfirmFragment), refactoredFastPassConfirmFragment.J(), refactoredFastPassConfirmFragment.L(), refactoredFastPassConfirmFragment.K(), wVar != null ? wVar.f() : null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(final RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, w wVar) {
        if (wVar == null) {
            return G.a;
        }
        r5 r5Var = refactoredFastPassConfirmFragment.binding;
        r5 r5Var2 = null;
        if (r5Var == null) {
            C1346t.w("binding");
            r5Var = null;
        }
        TextView textView = r5Var.G;
        int i = R.string.label_fastpass_time_format;
        Date dateF = wVar.f();
        String string = refactoredFastPassConfirmFragment.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = M.a(dateF, string);
        Date dateB = wVar.b();
        String string2 = refactoredFastPassConfirmFragment.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        textView.setText(refactoredFastPassConfirmFragment.getString(i, new Object[]{strA, M.a(dateB, string2)}));
        if (wVar.c()) {
            r5 r5Var3 = refactoredFastPassConfirmFragment.binding;
            if (r5Var3 == null) {
                C1346t.w("binding");
                r5Var3 = null;
            }
            TextView useTimeCaption = r5Var3.H;
            C1346t.e(useTimeCaption, "useTimeCaption");
            useTimeCaption.setVisibility(0);
            r5 r5Var4 = refactoredFastPassConfirmFragment.binding;
            if (r5Var4 == null) {
                C1346t.w("binding");
                r5Var4 = null;
            }
            TextView useTimeTitle = r5Var4.J;
            C1346t.e(useTimeTitle, "useTimeTitle");
            d1.c(useTimeTitle, R.style.S1O2);
            r5 r5Var5 = refactoredFastPassConfirmFragment.binding;
            if (r5Var5 == null) {
                C1346t.w("binding");
                r5Var5 = null;
            }
            TextView useTime = r5Var5.G;
            C1346t.e(useTime, "useTime");
            d1.c(useTime, R.style.B2O2);
            r5 r5Var6 = refactoredFastPassConfirmFragment.binding;
            if (r5Var6 == null) {
                C1346t.w("binding");
            } else {
                r5Var2 = r5Var6;
            }
            TextView useTimeCaption2 = r5Var2.H;
            C1346t.e(useTimeCaption2, "useTimeCaption");
            d1.c(useTimeCaption2, R.style.C2O2);
        } else {
            r5 r5Var7 = refactoredFastPassConfirmFragment.binding;
            if (r5Var7 == null) {
                C1346t.w("binding");
                r5Var7 = null;
            }
            TextView useTimeCaption3 = r5Var7.H;
            C1346t.e(useTimeCaption3, "useTimeCaption");
            useTimeCaption3.setVisibility(8);
            r5 r5Var8 = refactoredFastPassConfirmFragment.binding;
            if (r5Var8 == null) {
                C1346t.w("binding");
                r5Var8 = null;
            }
            TextView useTimeTitle2 = r5Var8.J;
            C1346t.e(useTimeTitle2, "useTimeTitle");
            d1.c(useTimeTitle2, R.style.S1B4);
            r5 r5Var9 = refactoredFastPassConfirmFragment.binding;
            if (r5Var9 == null) {
                C1346t.w("binding");
            } else {
                r5Var2 = r5Var9;
            }
            TextView useTime2 = r5Var2.G;
            C1346t.e(useTime2, "useTime");
            d1.c(useTime2, R.style.B2B4);
        }
        LiveData<Boolean> liveDataR0 = refactoredFastPassConfirmFragment.L().R0();
        m viewLifecycleOwner = refactoredFastPassConfirmFragment.getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataR0, viewLifecycleOwner, new l() { // from class: e9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.N(this.a, ((Boolean) obj).booleanValue());
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, boolean z) {
        r5 r5Var = refactoredFastPassConfirmFragment.binding;
        if (r5Var == null) {
            C1346t.w("binding");
            r5Var = null;
        }
        r5Var.z.setEnabled(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(final RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (C1946s.I(it.getError()) || C1946s.f1(it.getError()) || C1946s.Y0(it.getError())) {
            Throwable error = it.getError();
            Context contextRequireContext = refactoredFastPassConfirmFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.S(C1946s.h(error, contextRequireContext, false, null, 6, null));
        } else {
            Ka.a aVar = new Ka.a() { // from class: e9.D
                @Override // Ka.a
                public final Object invoke() {
                    return RefactoredFastPassConfirmFragment.P(this.a, it);
                }
            };
            Context contextRequireContext2 = refactoredFastPassConfirmFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            Throwable error2 = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: e9.E
                @Override // Ka.a
                public final Object invoke() {
                    return RefactoredFastPassConfirmFragment.Q();
                }
            };
            L l = L.DIALOG;
            String string = refactoredFastPassConfirmFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(contextRequireContext2, error2, aVar2, aVar, l, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, B8.b bVar) {
        p066w8.d dVarK = refactoredFastPassConfirmFragment.K();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarK, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(final RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, List list) {
        r5 r5Var = refactoredFastPassConfirmFragment.binding;
        r5 r5Var2 = null;
        if (r5Var == null) {
            C1346t.w("binding");
            r5Var = null;
        }
        ReservationExplanationItemView.e(r5Var.D, R.string.label_fastpass_confirm_quantity_title, refactoredFastPassConfirmFragment.getString(R.string.label_fastpass_use_ticket_num, new Object[]{Integer.valueOf(list != null ? list.size() : 0)}), false, 4, null);
        if (list != null) {
            r5 r5Var3 = refactoredFastPassConfirmFragment.binding;
            if (r5Var3 == null) {
                C1346t.w("binding");
            } else {
                r5Var2 = r5Var3;
            }
            LinearLayout ticketListContainer = r5Var2.A;
            C1346t.e(ticketListContainer, "ticketListContainer");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 S(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, r it) {
        C1346t.f(it, "it");
        Context contextRequireContext = refactoredFastPassConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        i0 i0Var = new i0(contextRequireContext, null, 0, 6, null);
        i0Var.setFastPassTicket(it);
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, v it) {
        C1346t.f(it, "it");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) refactoredFastPassConfirmFragment.L().c().e();
        if (bVar == null) {
            return G.a;
        }
        r5 r5Var = refactoredFastPassConfirmFragment.binding;
        r5 r5Var2 = null;
        if (r5Var == null) {
            C1346t.w("binding");
            r5Var = null;
        }
        r5Var.w.J(it.L4().mh(), it.L4().K6(), bVar.getSelectedIconRes());
        r5 r5Var3 = refactoredFastPassConfirmFragment.binding;
        if (r5Var3 == null) {
            C1346t.w("binding");
            r5Var3 = null;
        }
        r5Var3.x.setText(it.L4().getName());
        r5 r5Var4 = refactoredFastPassConfirmFragment.binding;
        if (r5Var4 == null) {
            C1346t.w("binding");
        } else {
            r5Var2 = r5Var4;
        }
        r5Var2.y.scrollTo(0, 0);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
        refactoredFastPassConfirmFragment.back.invoke();
        return G.a;
    }

    public void H(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        d.a.a(this, context, bVar);
    }

    public final C1847v3 J() {
        C1847v3 c1847v3 = this.actionCreator;
        if (c1847v3 != null) {
            return c1847v3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d K() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final RefactoredFastPassScreenStore L() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a
    public void T(O1.m mVar, C1847v3 c1847v3, RefactoredFastPassScreenStore refactoredFastPassScreenStore, p066w8.d dVar, Date date) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0111a.a(this, mVar, c1847v3, refactoredFastPassScreenStore, dVar, date);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b h() {
        return w7.b.H1;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b m() {
        return w7.b.H1;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<List<r>> liveDataN0 = L().N0();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataN0, viewLifecycleOwner, new l() { // from class: e9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.R(this.a, (List) obj);
            }
        });
        LiveData<v> liveDataE = L().e();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE, viewLifecycleOwner2, new l() { // from class: e9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.V(this.a, (v) obj);
            }
        });
        L().Q0().i(getViewLifecycleOwner(), new c(new l() { // from class: e9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.M(this.a, (w) obj);
            }
        }));
        LiveData<B8.b> liveDataA = L().a();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: e9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.O(this.a, (b) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = r5.D(inflater);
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
        r5 r5Var = this.binding;
        r5 r5Var2 = null;
        if (r5Var == null) {
            C1346t.w("binding");
            r5Var = null;
        }
        OlcToolbar toolbar = r5Var.F;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        U7.G.a(this, new Ka.a() { // from class: e9.B
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassConfirmFragment.X(this.a);
            }
        });
        p066w8.d.c(K(), new ActionCreate[]{J().O()}, null, null, 6, null);
        r5 r5Var3 = this.binding;
        if (r5Var3 == null) {
            C1346t.w("binding");
        } else {
            r5Var2 = r5Var3;
        }
        TextView nextStepText = r5Var2.z;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new b(nextStepText, this));
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        H(contextRequireContext, (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) L().c().e());
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b q() {
        return w7.b.n2;
    }
}
