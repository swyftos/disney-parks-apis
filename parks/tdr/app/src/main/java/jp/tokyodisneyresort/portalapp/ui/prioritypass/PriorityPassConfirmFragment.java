package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import B8.b;
import Ka.l;
import O8.c;
import Tb.h;
import U7.C1939o0;
import U7.C1946s;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import Y8.ShowSnackbarEvent;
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
import i8.j;
import i8.k;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p008d9.i0;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p066w8.u;
import p070x8.C1823q3;
import p079za.G;
import w7.U;
import x7.p6;

/* JADX INFO: compiled from: PriorityPassConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001RB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\tJ\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00070M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006S"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassConfirmFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "R", "(Landroid/os/Bundle;)V", "e0", "h0", "P", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onPause", "outState", "onSaveInstanceState", "onDestroy", "Lx7/p6;", "b", "Lx7/p6;", "binding", "Lw8/d;", "c", "Lw8/d;", "M", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "O", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lx8/q3;", "e", "Lx8/q3;", "L", "()Lx8/q3;", "setActionCreator", "(Lx8/q3;)V", "actionCreator", "Lw7/U;", "f", "Lw7/U;", "N", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "LTb/h;", "g", "LTb/h;", "timerSubscription", "", "h", "J", "startTimeMillis", "", "i", "Z", "isTimedOut", "Lkotlin/Function0;", "j", "LKa/a;", "back", "k", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PriorityPassConfirmFragment extends e7.b implements a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private p6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1823q3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long startTimeMillis;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isTimedOut;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Ka.a<G> back = new Ka.a() { // from class: ja.k
        @Override // Ka.a
        public final Object invoke() {
            return PriorityPassConfirmFragment.K(this.a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PriorityPassConfirmFragment.this.back.invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PriorityPassConfirmFragment b;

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

        public c(View view, PriorityPassConfirmFragment priorityPassConfirmFragment) {
            this.a = view;
            this.b = priorityPassConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) this.b.O().c().e();
            if (bVar == null) {
                bVar = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g;
            }
            j jVar = (j) this.b.O().w0().e();
            if (jVar != null) {
                d.c(this.b.M(), new ActionCreate[]{this.b.L().H(jVar, bVar)}, u.FULL_SCREEN, null, 4, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(PriorityPassConfirmFragment priorityPassConfirmFragment) {
        j jVar = (j) priorityPassConfirmFragment.O().w0().e();
        priorityPassConfirmFragment.l(P1.d.a(priorityPassConfirmFragment), priorityPassConfirmFragment.L(), priorityPassConfirmFragment.O(), priorityPassConfirmFragment.M(), jVar != null ? jVar.d() : null);
        return G.a;
    }

    private final void P() {
        if (this.isTimedOut) {
            return;
        }
        this.isTimedOut = true;
        d.c(M(), new ActionCreate[]{L().M(false)}, null, null, 6, null);
        String string = getString(R.string.label_snack_bar_title_error);
        C1346t.e(string, "getString(...)");
        String string2 = getString(R.string.label_priority_pass_confirm_timeout_error);
        C1346t.e(string2, "getString(...)");
        X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, string2, new Ka.a() { // from class: ja.l
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassConfirmFragment.Q();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q() {
        return G.a;
    }

    private final void R(Bundle savedInstanceState) {
        if (savedInstanceState != null && savedInstanceState.containsKey("key_priority_pass_start_time")) {
            this.startTimeMillis = savedInstanceState.getLong("key_priority_pass_start_time");
        }
        if (this.startTimeMillis == 0) {
            this.startTimeMillis = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(final PriorityPassConfirmFragment priorityPassConfirmFragment, j it) {
        C1346t.f(it, "it");
        p6 p6Var = priorityPassConfirmFragment.binding;
        p6 p6Var2 = null;
        if (p6Var == null) {
            C1346t.w("binding");
            p6Var = null;
        }
        TextView textView = p6Var.G;
        int i = R.string.label_priority_pass_time_format;
        Date dateD = it.d();
        String string = priorityPassConfirmFragment.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = M.a(dateD, string);
        Date dateA = it.a();
        String string2 = priorityPassConfirmFragment.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        textView.setText(priorityPassConfirmFragment.getString(i, new Object[]{strA, M.a(dateA, string2)}));
        if (it.b()) {
            p6 p6Var3 = priorityPassConfirmFragment.binding;
            if (p6Var3 == null) {
                C1346t.w("binding");
                p6Var3 = null;
            }
            TextView useTimeCaption = p6Var3.H;
            C1346t.e(useTimeCaption, "useTimeCaption");
            useTimeCaption.setVisibility(0);
            p6 p6Var4 = priorityPassConfirmFragment.binding;
            if (p6Var4 == null) {
                C1346t.w("binding");
                p6Var4 = null;
            }
            TextView useTimeTitle = p6Var4.J;
            C1346t.e(useTimeTitle, "useTimeTitle");
            d1.c(useTimeTitle, R.style.S1O2);
            p6 p6Var5 = priorityPassConfirmFragment.binding;
            if (p6Var5 == null) {
                C1346t.w("binding");
                p6Var5 = null;
            }
            TextView useTime = p6Var5.G;
            C1346t.e(useTime, "useTime");
            d1.c(useTime, R.style.B2O2);
            p6 p6Var6 = priorityPassConfirmFragment.binding;
            if (p6Var6 == null) {
                C1346t.w("binding");
            } else {
                p6Var2 = p6Var6;
            }
            TextView useTimeCaption2 = p6Var2.H;
            C1346t.e(useTimeCaption2, "useTimeCaption");
            d1.c(useTimeCaption2, R.style.C2O2);
        } else {
            p6 p6Var7 = priorityPassConfirmFragment.binding;
            if (p6Var7 == null) {
                C1346t.w("binding");
                p6Var7 = null;
            }
            TextView useTimeCaption3 = p6Var7.H;
            C1346t.e(useTimeCaption3, "useTimeCaption");
            useTimeCaption3.setVisibility(8);
            p6 p6Var8 = priorityPassConfirmFragment.binding;
            if (p6Var8 == null) {
                C1346t.w("binding");
                p6Var8 = null;
            }
            TextView useTimeTitle2 = p6Var8.J;
            C1346t.e(useTimeTitle2, "useTimeTitle");
            d1.c(useTimeTitle2, R.style.S1B4);
            p6 p6Var9 = priorityPassConfirmFragment.binding;
            if (p6Var9 == null) {
                C1346t.w("binding");
            } else {
                p6Var2 = p6Var9;
            }
            TextView useTime2 = p6Var2.G;
            C1346t.e(useTime2, "useTime");
            d1.c(useTime2, R.style.B2B4);
        }
        LiveData<Boolean> liveDataX0 = priorityPassConfirmFragment.O().x0();
        m viewLifecycleOwner = priorityPassConfirmFragment.getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX0, viewLifecycleOwner, new l() { // from class: ja.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.Z(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<B8.b> liveDataA = priorityPassConfirmFragment.O().a();
        m viewLifecycleOwner2 = priorityPassConfirmFragment.getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner2, new l() { // from class: ja.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.V(this.a, (b) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(final PriorityPassConfirmFragment priorityPassConfirmFragment, final B8.b actionError) {
        C1346t.f(actionError, "actionError");
        if (C1946s.G0(actionError.getError())) {
            Throwable error = actionError.getError();
            Context contextRequireContext = priorityPassConfirmFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.S(C1946s.h(error, contextRequireContext, false, null, 6, null));
        } else {
            Ka.a aVar = new Ka.a() { // from class: ja.m
                @Override // Ka.a
                public final Object invoke() {
                    return PriorityPassConfirmFragment.X(this.a, actionError);
                }
            };
            Context contextRequireContext2 = priorityPassConfirmFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            Throwable error2 = actionError.getError();
            Ka.a aVar2 = new Ka.a() { // from class: ja.n
                @Override // Ka.a
                public final Object invoke() {
                    return PriorityPassConfirmFragment.Y();
                }
            };
            L l = L.DIALOG;
            String string = priorityPassConfirmFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(contextRequireContext2, error2, aVar2, aVar, l, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(PriorityPassConfirmFragment priorityPassConfirmFragment, B8.b bVar) {
        d dVarM = priorityPassConfirmFragment.M();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarM, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(PriorityPassConfirmFragment priorityPassConfirmFragment, boolean z) {
        p6 p6Var = priorityPassConfirmFragment.binding;
        if (p6Var == null) {
            C1346t.w("binding");
            p6Var = null;
        }
        p6Var.z.setEnabled(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(final PriorityPassConfirmFragment priorityPassConfirmFragment, List it) {
        C1346t.f(it, "it");
        p6 p6Var = priorityPassConfirmFragment.binding;
        p6 p6Var2 = null;
        if (p6Var == null) {
            C1346t.w("binding");
            p6Var = null;
        }
        ReservationExplanationItemView.e(p6Var.D, R.string.label_priority_pass_confirm_quantity_title, priorityPassConfirmFragment.getString(R.string.label_priority_pass_use_ticket_num, new Object[]{Integer.valueOf(it.size())}), false, 4, null);
        p6 p6Var3 = priorityPassConfirmFragment.binding;
        if (p6Var3 == null) {
            C1346t.w("binding");
        } else {
            p6Var2 = p6Var3;
        }
        LinearLayout ticketListContainer = p6Var2.A;
        C1346t.e(ticketListContainer, "ticketListContainer");
        C1939o0.A(it, ticketListContainer, new l() { // from class: ja.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.b0(this.a, (k) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 b0(PriorityPassConfirmFragment priorityPassConfirmFragment, k it) {
        C1346t.f(it, "it");
        Context contextRequireContext = priorityPassConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        i0 i0Var = new i0(contextRequireContext, null, 0, 6, null);
        i0Var.setFastPassTicket(it);
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(PriorityPassConfirmFragment priorityPassConfirmFragment, O8.c it) {
        C1346t.f(it, "it");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) priorityPassConfirmFragment.O().c().e();
        if (bVar == null) {
            bVar = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g;
        }
        p6 p6Var = priorityPassConfirmFragment.binding;
        p6 p6Var2 = null;
        if (p6Var == null) {
            C1346t.w("binding");
            p6Var = null;
        }
        p6Var.w.J(it.L4().mh(), it.L4().K6(), bVar.getSelectedIconRes());
        p6 p6Var3 = priorityPassConfirmFragment.binding;
        if (p6Var3 == null) {
            C1346t.w("binding");
            p6Var3 = null;
        }
        p6Var3.x.setText(it.L4().getName());
        p6 p6Var4 = priorityPassConfirmFragment.binding;
        if (p6Var4 == null) {
            C1346t.w("binding");
        } else {
            p6Var2 = p6Var4;
        }
        p6Var2.y.scrollTo(0, 0);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(PriorityPassConfirmFragment priorityPassConfirmFragment) {
        priorityPassConfirmFragment.back.invoke();
        return G.a;
    }

    private final void e0() {
        h0();
        long millis = (this.startTimeMillis + TimeUnit.MINUTES.toMillis(3L)) - System.currentTimeMillis();
        if (millis <= 0) {
            P();
            return;
        }
        Tb.c<Long> cVarO = Tb.c.y(millis, TimeUnit.MILLISECONDS).o(Vb.a.b());
        final l lVar = new l() { // from class: ja.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.f0(this.a, (Long) obj);
            }
        };
        this.timerSubscription = cVarO.v(new Xb.b() { // from class: ja.s
            @Override // Xb.b
            public final void a(Object obj) {
                PriorityPassConfirmFragment.g0(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(PriorityPassConfirmFragment priorityPassConfirmFragment, Long l) {
        priorityPassConfirmFragment.P();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void h0() {
        h hVar = this.timerSubscription;
        if (hVar != null && !hVar.b()) {
            hVar.d();
        }
        this.timerSubscription = null;
    }

    public final C1823q3 L() {
        C1823q3 c1823q3 = this.actionCreator;
        if (c1823q3 != null) {
            return c1823q3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final d M() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U N() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PriorityPassScreenStore O() {
        PriorityPassScreenStore priorityPassScreenStore = this.sharedStore;
        if (priorityPassScreenStore != null) {
            return priorityPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.a
    public void l(O1.m mVar, C1823q3 c1823q3, PriorityPassScreenStore priorityPassScreenStore, d dVar, Date date) {
        a.C0155a.a(this, mVar, c1823q3, priorityPassScreenStore, dVar, date);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<List<k>> liveDataB = O().b();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataB, viewLifecycleOwner, new l() { // from class: ja.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.a0(this.a, (List) obj);
            }
        });
        LiveData<O8.c> liveDataE = O().e();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE, viewLifecycleOwner2, new l() { // from class: ja.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.c0(this.a, (c) obj);
            }
        });
        LiveData<j> liveDataW0 = O().w0();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataW0, viewLifecycleOwner3, new l() { // from class: ja.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.S(this.a, (j) obj);
            }
        });
        N().w1("PriorityPass_Confirmation");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.c2);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = p6.D(inflater);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onDestroy() {
        h0();
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        h0();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        if (this.isTimedOut) {
            return;
        }
        e0();
    }

    public void onSaveInstanceState(Bundle outState) {
        C1346t.f(outState, "outState");
        super/*androidx.fragment.app.Fragment*/.onSaveInstanceState(outState);
        outState.putLong("key_priority_pass_start_time", this.startTimeMillis);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        R(savedInstanceState);
        p6 p6Var = this.binding;
        p6 p6Var2 = null;
        if (p6Var == null) {
            C1346t.w("binding");
            p6Var = null;
        }
        OlcToolbar toolbar = p6Var.F;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        U7.G.a(this, new Ka.a() { // from class: ja.t
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassConfirmFragment.d0(this.a);
            }
        });
        p6 p6Var3 = this.binding;
        if (p6Var3 == null) {
            C1346t.w("binding");
        } else {
            p6Var2 = p6Var3;
        }
        TextView nextStepText = p6Var2.z;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
    }
}
