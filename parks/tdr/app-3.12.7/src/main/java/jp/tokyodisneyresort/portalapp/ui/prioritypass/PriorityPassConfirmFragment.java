package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import A8.b;
import Ka.l;
import N8.c;
import Tb.h;
import X8.ShowSnackbarEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.O;
import kotlin.m;
import p037c9.i0;
import p101h8.PriorityPassOffer;
import p101h8.PriorityPassTicket;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC5019n6;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.v;
import p296w8.Q3;
import p311xa.A0;
import p311xa.C5738p0;
import p311xa.C5742s;
import p311xa.H;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: PriorityPassConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001QB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\tJ\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00104R\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00070L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006R"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassConfirmFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "Q", "(Landroid/os/Bundle;)V", "e0", "h0", "N", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onPause", "outState", "onSaveInstanceState", "onDestroy", "Lt7/n6;", "b", "Lt7/n6;", "binding", "Lv8/d;", "c", "Lv8/d;", "K", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "M", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lw8/Q3;", "e", "Lw8/Q3;", "J", "()Lw8/Q3;", "setActionCreator", "(Lw8/Q3;)V", "actionCreator", "Ls7/U;", "f", "Ls7/U;", "L", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "LTb/h;", "g", "LTb/h;", "timerSubscription", "", "h", "startTimeMillis", "", "i", "Z", "isTimedOut", "Lkotlin/Function0;", "j", "LKa/a;", "back", "k", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriorityPassConfirmFragment extends p008a7.b implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC5019n6 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long startTimeMillis;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isTimedOut;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> back = new Ka.a() { // from class: ia.k
        @Override // Ka.a
        public final Object invoke() {
            return PriorityPassConfirmFragment.I(this.f34492a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PriorityPassConfirmFragment.this.back.invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PriorityPassConfirmFragment f46275b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46276a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f46277b;

            public a(View view, c cVar) {
                this.f46276a = view;
                this.f46277b = cVar;
            }

            public final void a(Long l10) {
                this.f46276a.setOnClickListener(this.f46277b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, PriorityPassConfirmFragment priorityPassConfirmFragment) {
            this.f46274a = view;
            this.f46275b = priorityPassConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46274a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46274a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46274a, this)));
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = this.f46275b.M().c().e();
            if (bVarE == null) {
                bVarE = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g;
            }
            PriorityPassOffer priorityPassOfferE = this.f46275b.M().w0().e();
            if (priorityPassOfferE != null) {
                d.c(this.f46275b.K(), new ActionCreate[]{this.f46275b.J().G(priorityPassOfferE, bVarE)}, v.FULL_SCREEN, null, 4, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(PriorityPassConfirmFragment priorityPassConfirmFragment) {
        PriorityPassOffer priorityPassOfferE = priorityPassConfirmFragment.M().w0().e();
        priorityPassConfirmFragment.r0(O1.d.a(priorityPassConfirmFragment), priorityPassConfirmFragment.J(), priorityPassConfirmFragment.M(), priorityPassConfirmFragment.K(), priorityPassOfferE != null ? priorityPassOfferE.getStartAt() : null);
        return G.f62060a;
    }

    private final void N() {
        if (this.isTimedOut) {
            return;
        }
        this.isTimedOut = true;
        d.c(K(), new ActionCreate[]{J().L(false)}, null, null, 6, null);
        String string = getString(R$string.label_snack_bar_title_error);
        C4448t.e(string, "getString(...)");
        String string2 = getString(R$string.label_priority_pass_confirm_timeout_error);
        C4448t.e(string2, "getString(...)");
        W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, string2, new Ka.a() { // from class: ia.l
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassConfirmFragment.O();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O() {
        return G.f62060a;
    }

    private final void Q(Bundle savedInstanceState) {
        if (savedInstanceState != null && savedInstanceState.containsKey("key_priority_pass_start_time")) {
            this.startTimeMillis = savedInstanceState.getLong("key_priority_pass_start_time");
        }
        if (this.startTimeMillis == 0) {
            this.startTimeMillis = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(final PriorityPassConfirmFragment priorityPassConfirmFragment, PriorityPassOffer it) {
        C4448t.f(it, "it");
        AbstractC5019n6 abstractC5019n6 = priorityPassConfirmFragment.binding;
        AbstractC5019n6 abstractC5019n7 = null;
        if (abstractC5019n6 == null) {
            C4448t.w("binding");
            abstractC5019n6 = null;
        }
        TextView textView = abstractC5019n6.f53810G;
        int i10 = R$string.label_priority_pass_time_format;
        Date startAt = it.getStartAt();
        String string = priorityPassConfirmFragment.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        String strA = O.a(startAt, string);
        Date endAt = it.getEndAt();
        String string2 = priorityPassConfirmFragment.getString(R$string.label_time);
        C4448t.e(string2, "getString(...)");
        textView.setText(priorityPassConfirmFragment.getString(i10, strA, O.a(endAt, string2)));
        if (it.getHasOfferChanged()) {
            AbstractC5019n6 abstractC5019n8 = priorityPassConfirmFragment.binding;
            if (abstractC5019n8 == null) {
                C4448t.w("binding");
                abstractC5019n8 = null;
            }
            TextView useTimeCaption = abstractC5019n8.f53811H;
            C4448t.e(useTimeCaption, "useTimeCaption");
            useTimeCaption.setVisibility(0);
            AbstractC5019n6 abstractC5019n9 = priorityPassConfirmFragment.binding;
            if (abstractC5019n9 == null) {
                C4448t.w("binding");
                abstractC5019n9 = null;
            }
            TextView useTimeTitle = abstractC5019n9.f53813J;
            C4448t.e(useTimeTitle, "useTimeTitle");
            f1.c(useTimeTitle, R$style.S1O2);
            AbstractC5019n6 abstractC5019n10 = priorityPassConfirmFragment.binding;
            if (abstractC5019n10 == null) {
                C4448t.w("binding");
                abstractC5019n10 = null;
            }
            TextView useTime = abstractC5019n10.f53810G;
            C4448t.e(useTime, "useTime");
            f1.c(useTime, R$style.B2O2);
            AbstractC5019n6 abstractC5019n11 = priorityPassConfirmFragment.binding;
            if (abstractC5019n11 == null) {
                C4448t.w("binding");
            } else {
                abstractC5019n7 = abstractC5019n11;
            }
            TextView useTimeCaption2 = abstractC5019n7.f53811H;
            C4448t.e(useTimeCaption2, "useTimeCaption");
            f1.c(useTimeCaption2, R$style.C2O2);
        } else {
            AbstractC5019n6 abstractC5019n12 = priorityPassConfirmFragment.binding;
            if (abstractC5019n12 == null) {
                C4448t.w("binding");
                abstractC5019n12 = null;
            }
            TextView useTimeCaption3 = abstractC5019n12.f53811H;
            C4448t.e(useTimeCaption3, "useTimeCaption");
            useTimeCaption3.setVisibility(8);
            AbstractC5019n6 abstractC5019n13 = priorityPassConfirmFragment.binding;
            if (abstractC5019n13 == null) {
                C4448t.w("binding");
                abstractC5019n13 = null;
            }
            TextView useTimeTitle2 = abstractC5019n13.f53813J;
            C4448t.e(useTimeTitle2, "useTimeTitle");
            f1.c(useTimeTitle2, R$style.S1B4);
            AbstractC5019n6 abstractC5019n14 = priorityPassConfirmFragment.binding;
            if (abstractC5019n14 == null) {
                C4448t.w("binding");
            } else {
                abstractC5019n7 = abstractC5019n14;
            }
            TextView useTime2 = abstractC5019n7.f53810G;
            C4448t.e(useTime2, "useTime");
            f1.c(useTime2, R$style.B2B4);
        }
        LiveData<Boolean> liveDataX0 = priorityPassConfirmFragment.M().x0();
        InterfaceC2340m viewLifecycleOwner = priorityPassConfirmFragment.getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataX0, viewLifecycleOwner, new l() { // from class: ia.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.Y(this.f34501a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<A8.b> liveDataA = priorityPassConfirmFragment.M().a();
        InterfaceC2340m viewLifecycleOwner2 = priorityPassConfirmFragment.getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner2, new l() { // from class: ia.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.T(this.f34502a, (b) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(final PriorityPassConfirmFragment priorityPassConfirmFragment, final A8.b actionError) {
        C4448t.f(actionError, "actionError");
        if (C5742s.F0(actionError.getError())) {
            Throwable error = actionError.getError();
            Context contextRequireContext = priorityPassConfirmFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.S(C5742s.h(error, contextRequireContext, false, null, 6, null));
        } else {
            Ka.a aVar = new Ka.a() { // from class: ia.m
                @Override // Ka.a
                public final Object invoke() {
                    return PriorityPassConfirmFragment.V(this.f34493a, actionError);
                }
            };
            Context contextRequireContext2 = priorityPassConfirmFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            Throwable error2 = actionError.getError();
            Ka.a aVar2 = new Ka.a() { // from class: ia.n
                @Override // Ka.a
                public final Object invoke() {
                    return PriorityPassConfirmFragment.W();
                }
            };
            N n10 = N.DIALOG;
            String string = priorityPassConfirmFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(contextRequireContext2, error2, aVar2, aVar, n10, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(PriorityPassConfirmFragment priorityPassConfirmFragment, A8.b bVar) {
        d dVarK = priorityPassConfirmFragment.K();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarK, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(PriorityPassConfirmFragment priorityPassConfirmFragment, boolean z10) {
        AbstractC5019n6 abstractC5019n6 = priorityPassConfirmFragment.binding;
        if (abstractC5019n6 == null) {
            C4448t.w("binding");
            abstractC5019n6 = null;
        }
        abstractC5019n6.f53817z.setEnabled(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(final PriorityPassConfirmFragment priorityPassConfirmFragment, List it) {
        C4448t.f(it, "it");
        AbstractC5019n6 abstractC5019n6 = priorityPassConfirmFragment.binding;
        AbstractC5019n6 abstractC5019n7 = null;
        if (abstractC5019n6 == null) {
            C4448t.w("binding");
            abstractC5019n6 = null;
        }
        ReservationExplanationItemView.e(abstractC5019n6.f53807D, R$string.label_priority_pass_confirm_quantity_title, priorityPassConfirmFragment.getString(R$string.label_priority_pass_use_ticket_num, Integer.valueOf(it.size())), false, 4, null);
        AbstractC5019n6 abstractC5019n8 = priorityPassConfirmFragment.binding;
        if (abstractC5019n8 == null) {
            C4448t.w("binding");
        } else {
            abstractC5019n7 = abstractC5019n8;
        }
        LinearLayout ticketListContainer = abstractC5019n7.f53804A;
        C4448t.e(ticketListContainer, "ticketListContainer");
        C5738p0.A(it, ticketListContainer, new l() { // from class: ia.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.b0(this.f34503a, (PriorityPassTicket) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 b0(PriorityPassConfirmFragment priorityPassConfirmFragment, PriorityPassTicket it) {
        C4448t.f(it, "it");
        Context contextRequireContext = priorityPassConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        i0 i0Var = new i0(contextRequireContext, null, 0, 6, null);
        i0Var.setFastPassTicket(it);
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(PriorityPassConfirmFragment priorityPassConfirmFragment, N8.c it) {
        C4448t.f(it, "it");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = priorityPassConfirmFragment.M().c().e();
        if (bVarE == null) {
            bVarE = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g;
        }
        AbstractC5019n6 abstractC5019n6 = priorityPassConfirmFragment.binding;
        AbstractC5019n6 abstractC5019n7 = null;
        if (abstractC5019n6 == null) {
            C4448t.w("binding");
            abstractC5019n6 = null;
        }
        abstractC5019n6.f53814w.K(it.getFacility().Hh(), it.getFacility().getParkType(), bVarE.getSelectedIconRes());
        AbstractC5019n6 abstractC5019n8 = priorityPassConfirmFragment.binding;
        if (abstractC5019n8 == null) {
            C4448t.w("binding");
            abstractC5019n8 = null;
        }
        abstractC5019n8.f53815x.setText(it.getFacility().getName());
        AbstractC5019n6 abstractC5019n9 = priorityPassConfirmFragment.binding;
        if (abstractC5019n9 == null) {
            C4448t.w("binding");
        } else {
            abstractC5019n7 = abstractC5019n9;
        }
        abstractC5019n7.f53816y.scrollTo(0, 0);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(PriorityPassConfirmFragment priorityPassConfirmFragment) {
        priorityPassConfirmFragment.back.invoke();
        return G.f62060a;
    }

    private final void e0() {
        h0();
        long millis = (this.startTimeMillis + TimeUnit.MINUTES.toMillis(3L)) - System.currentTimeMillis();
        if (millis <= 0) {
            N();
            return;
        }
        Tb.c<Long> cVarO = Tb.c.y(millis, TimeUnit.MILLISECONDS).o(Vb.a.b());
        final l lVar = new l() { // from class: ia.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.f0(this.f34498a, (Long) obj);
            }
        };
        this.timerSubscription = cVarO.v(new Xb.b() { // from class: ia.s
            @Override // Xb.b
            public final void a(Object obj) {
                PriorityPassConfirmFragment.g0(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(PriorityPassConfirmFragment priorityPassConfirmFragment, Long l10) {
        priorityPassConfirmFragment.N();
        return G.f62060a;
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

    public final Q3 J() {
        Q3 q10 = this.actionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d K() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U L() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PriorityPassScreenStore M() {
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
        LiveData<List<PriorityPassTicket>> liveDataB = M().b();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataB, viewLifecycleOwner, new l() { // from class: ia.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.Z(this.f34495a, (List) obj);
            }
        });
        LiveData<N8.c> liveDataE = M().e();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataE, viewLifecycleOwner2, new l() { // from class: ia.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.c0(this.f34496a, (c) obj);
            }
        });
        LiveData<PriorityPassOffer> liveDataW0 = M().w0();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataW0, viewLifecycleOwner3, new l() { // from class: ia.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassConfirmFragment.R(this.f34497a, (PriorityPassOffer) obj);
            }
        });
        U.x1(L(), "PriorityPass_Confirmation", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PRIORITY_PASS_CONFIRMATION);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC5019n6 abstractC5019n6D = AbstractC5019n6.D(inflater);
        this.binding = abstractC5019n6D;
        if (abstractC5019n6D == null) {
            C4448t.w("binding");
            abstractC5019n6D = null;
        }
        View viewO = abstractC5019n6D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        h0();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        h0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isTimedOut) {
            return;
        }
        e0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        C4448t.f(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putLong("key_priority_pass_start_time", this.startTimeMillis);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Q(savedInstanceState);
        AbstractC5019n6 abstractC5019n6 = this.binding;
        AbstractC5019n6 abstractC5019n7 = null;
        if (abstractC5019n6 == null) {
            C4448t.w("binding");
            abstractC5019n6 = null;
        }
        OlcToolbar toolbar = abstractC5019n6.f53809F;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        H.a(this, new Ka.a() { // from class: ia.t
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassConfirmFragment.d0(this.f34500a);
            }
        });
        AbstractC5019n6 abstractC5019n8 = this.binding;
        if (abstractC5019n8 == null) {
            C4448t.w("binding");
        } else {
            abstractC5019n7 = abstractC5019n8;
        }
        TextView nextStepText = abstractC5019n7.f53817z;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.a
    public void r0(m mVar, Q3 q10, PriorityPassScreenStore priorityPassScreenStore, d dVar, Date date) {
        a.C0424a.a(this, mVar, q10, priorityPassScreenStore, dVar, date);
    }
}
