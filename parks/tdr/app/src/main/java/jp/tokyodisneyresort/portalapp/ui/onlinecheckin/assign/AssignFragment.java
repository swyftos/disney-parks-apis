package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.assign;

import C9.OnlineCheckInUiState;
import D9.AssignFragmentArgs;
import Ka.l;
import M9.HowToUseOnlineCheckInFragmentArgs;
import O1.g;
import O7.v;
import U7.C1913Y0;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import Y8.ShowSnackbarEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.assign.AssignFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.x;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.X2;
import p079za.G;
import p079za.q;
import w7.U;
import x7.v4;

/* JADX INFO: compiled from: AssignFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0004R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020\t0A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I¨\u0006K"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/assign/AssignFragment;", "Le7/b;", "Lk9/x;", "<init>", "()V", "LO7/v;", "hotelCode", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "Lza/G;", "G", "(LO7/v;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Lx7/v4;", "b", "Lx7/v4;", "K", "()Lx7/v4;", "a0", "(Lx7/v4;)V", "binding", "Lw7/U;", "c", "Lw7/U;", "M", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lw8/d;", "d", "Lw8/d;", "L", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "O", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lx8/X2;", "f", "Lx8/X2;", "N", "()Lx8/X2;", "setSharedActionCreator", "(Lx8/X2;)V", "sharedActionCreator", "Lkotlin/Function0;", "g", "LKa/a;", "buttonShareOnClicks", "LD9/i;", "h", "LO1/g;", "J", "()LD9/i;", "args", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class AssignFragment extends e7.b implements x {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public v4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public X2 sharedActionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Ka.a<G> buttonShareOnClicks = new Ka.a() { // from class: D9.a
        @Override // Ka.a
        public final Object invoke() {
            return AssignFragment.D();
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final g args = new g(O.b(AssignFragmentArgs.class), new c(this));

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ AssignFragment b;
        final /* synthetic */ v c;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.assign.AssignFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0134a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0134a(View view, a aVar) {
                this.a = view;
                this.b = aVar;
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

        public a(View view, AssignFragment assignFragment, v vVar) {
            this.a = view;
            this.b = assignFragment;
            this.c = vVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0134a(this.a, this)));
            this.b.M().V0("tapKeyAssignButton", "before_checkIn", "OnlineCheckIn_Before_CheckIn_", this.c);
            this.b.buttonShareOnClicks.invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ OnlineCheckInUiState b;
        final /* synthetic */ AssignFragment c;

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

        public b(View view, OnlineCheckInUiState onlineCheckInUiState, AssignFragment assignFragment) {
            this.a = view;
            this.b = onlineCheckInUiState;
            this.c = assignFragment;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x004f  */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            boolean z;
            OnlineCheckinGroup onlineCheckInGroup;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (this.b.getSmartKey().getOwner() && (onlineCheckInGroup = this.b.getOnlineCheckInGroup()) != null) {
                z = this.c.F(onlineCheckInGroup);
            }
            P1.d.a(this.c).M(R.id.action_assignFragment_to_howToUseFragment, new HowToUseOnlineCheckInFragmentArgs(z, this.b.getSmartKey().hn()).b());
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class c extends AbstractC1348v implements Ka.a<Bundle> {
        final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.a + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D() {
        return G.a;
    }

    private final void G(v hotelCode, OnlineCheckinGroup onlineCheckInGroup) {
        if (onlineCheckInGroup == null || !F(onlineCheckInGroup)) {
            K().A.I();
            Button buttonShare = K().w;
            C1346t.e(buttonShare, "buttonShare");
            buttonShare.setVisibility(8);
            TextView textNotes = K().z;
            C1346t.e(textNotes, "textNotes");
            textNotes.setVisibility(8);
            return;
        }
        K().A.setKeyAssignList(onlineCheckInGroup);
        TextView textNotes2 = K().z;
        C1346t.e(textNotes2, "textNotes");
        textNotes2.setVisibility(0);
        Button buttonShare2 = K().w;
        C1346t.e(buttonShare2, "buttonShare");
        buttonShare2.setVisibility(0);
        Button buttonShare3 = K().w;
        C1346t.e(buttonShare3, "buttonShare");
        buttonShare3.setOnClickListener(new a(buttonShare3, this, hotelCode));
    }

    private final AssignFragmentArgs J() {
        return (AssignFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(AssignFragment assignFragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        u activity = assignFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(final AssignFragment assignFragment, q qVar) {
        C1346t.f(qVar, "<destruct>");
        final OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        assignFragment.K().x.setBackgroundResource(C1913Y0.i(onlineCheckInUiState.getSmartKey()));
        assignFragment.K().A.setOnOnlineCheckInGroupAssignListener(new Ka.a() { // from class: D9.h
            @Override // Ka.a
            public final Object invoke() {
                return AssignFragment.S(this.a, onlineCheckInUiState);
            }
        });
        TextView textHowToUse = assignFragment.K().y;
        C1346t.e(textHowToUse, "textHowToUse");
        textHowToUse.setOnClickListener(new b(textHowToUse, onlineCheckInUiState, assignFragment));
        assignFragment.G(onlineCheckInUiState.getSmartKey().hn(), onlineCheckInUiState.getOnlineCheckInGroup());
        List<PartyGroup> listB = onlineCheckInUiState.b();
        SmartKeyRealmObject smartKey = onlineCheckInUiState.getSmartKey();
        Date selectDate = assignFragment.J().getSelectDate();
        OnlineCheckinGroup onlineCheckInGroup = onlineCheckInUiState.getOnlineCheckInGroup();
        assignFragment.buttonShareOnClicks = assignFragment.H(assignFragment, listB, smartKey, selectDate, onlineCheckInGroup != null ? assignFragment.P(onlineCheckInGroup) : false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(AssignFragment assignFragment, OnlineCheckInUiState onlineCheckInUiState) {
        assignFragment.buttonShareOnClicks.invoke();
        assignFragment.M().V0("key_assignIconList", "before_checkIn", "OnlineCheckIn_Before_CheckIn_", onlineCheckInUiState.getSmartKey().hn());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(final AssignFragment assignFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (C1946s.h0(it.getError()) || C1946s.g0(it.getError()) || C1946s.i0(it.getError())) {
            String string = assignFragment.getString(R.string.label_snack_bar_title_error);
            C1346t.e(string, "getString(...)");
            Throwable error = it.getError();
            Context contextRequireContext = assignFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, C1946s.h(error, contextRequireContext, false, null, 6, null), new Ka.a() { // from class: D9.e
                @Override // Ka.a
                public final Object invoke() {
                    return AssignFragment.X();
                }
            }, null)));
        } else {
            Ka.a aVar = new Ka.a() { // from class: D9.f
                @Override // Ka.a
                public final Object invoke() {
                    return AssignFragment.Y(this.a, it);
                }
            };
            Context contextRequireContext2 = assignFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: D9.g
                @Override // Ka.a
                public final Object invoke() {
                    return AssignFragment.Z();
                }
            }, aVar, null, null, false, 112, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(AssignFragment assignFragment, B8.b bVar) {
        d dVarL = assignFragment.L();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarL, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z() {
        return G.a;
    }

    public boolean F(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.c(this, onlineCheckinGroup);
    }

    public Ka.a<G> H(Fragment fragment, List<? extends PartyGroup> list, SmartKeyRealmObject smartKeyRealmObject, Date date, boolean z) {
        return x.b.d(this, fragment, list, smartKeyRealmObject, date, z);
    }

    public final v4 K() {
        v4 v4Var = this.binding;
        if (v4Var != null) {
            return v4Var;
        }
        C1346t.w("binding");
        return null;
    }

    public final d L() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U M() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final X2 N() {
        X2 x2 = this.sharedActionCreator;
        if (x2 != null) {
            return x2;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore O() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public boolean P(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.h(this, onlineCheckinGroup);
    }

    public final void a0(v4 v4Var) {
        C1346t.f(v4Var, "<set-?>");
        this.binding = v4Var;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        a0(v4.D(inflater, container, false));
        View viewO = K().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onStart() {
        super/*androidx.fragment.app.Fragment*/.onStart();
        d.c(L(), new ActionCreate[]{N().l(J().getId()), N().x(J().getId())}, null, null, 6, null);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        K().A.setNavigationOnClickListener(new Ka.a() { // from class: D9.b
            @Override // Ka.a
            public final Object invoke() {
                return AssignFragment.Q(this.a);
            }
        });
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = O().X();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX, viewLifecycleOwner, new l() { // from class: D9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AssignFragment.R(this.a, (q) obj);
            }
        });
        LiveData<B8.b> liveDataA = O().a();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner2, new l() { // from class: D9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AssignFragment.V(this.a, (B8.b) obj);
            }
        });
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.y2);
    }

    @Override // p029k9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }
}
