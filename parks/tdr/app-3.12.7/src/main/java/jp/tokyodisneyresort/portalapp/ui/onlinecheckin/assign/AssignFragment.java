package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.assign;

import B9.OnlineCheckInUiState;
import C9.AssignFragmentArgs;
import Ka.l;
import L7.EnumC1461v;
import L9.HowToUseOnlineCheckInFragmentArgs;
import X8.ShowSnackbarEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.Fragment;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.view.OnBackPressedDispatcher;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.assign.AssignFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import kotlin.g;
import p128j9.x;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC5070t4;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.C5617x3;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.a1;
import p311xa.s1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: AssignFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0004R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020\t0A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I¨\u0006K"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/assign/AssignFragment;", "La7/b;", "Lj9/x;", "<init>", "()V", "LL7/v;", "hotelCode", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "Lza/G;", "F", "(LL7/v;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Lt7/t4;", "b", "Lt7/t4;", "I", "()Lt7/t4;", "Z", "(Lt7/t4;)V", "binding", "Ls7/U;", "c", "Ls7/U;", "K", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lv8/d;", "d", "Lv8/d;", "J", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "M", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lw8/x3;", "f", "Lw8/x3;", "L", "()Lw8/x3;", "setSharedActionCreator", "(Lw8/x3;)V", "sharedActionCreator", "Lkotlin/Function0;", "g", "LKa/a;", "buttonShareOnClicks", "LC9/i;", "h", "LN1/g;", "H", "()LC9/i;", "args", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AssignFragment extends p008a7.b implements x {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public AbstractC5070t4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5617x3 sharedActionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> buttonShareOnClicks = new Ka.a() { // from class: C9.a
        @Override // Ka.a
        public final Object invoke() {
            return AssignFragment.D();
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final g args = new g(O.b(AssignFragmentArgs.class), new c(this));

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AssignFragment f45465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EnumC1461v f45466c;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.assign.AssignFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0403a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45467a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f45468b;

            public C0403a(View view, a aVar) {
                this.f45467a = view;
                this.f45468b = aVar;
            }

            public final void a(Long l10) {
                this.f45467a.setOnClickListener(this.f45468b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public a(View view, AssignFragment assignFragment, EnumC1461v enumC1461v) {
            this.f45464a = view;
            this.f45465b = assignFragment;
            this.f45466c = enumC1461v;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45464a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45464a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0403a(this.f45464a, this)));
            this.f45465b.K().V0("tapKeyAssignButton", "before_checkIn", "OnlineCheckIn_Before_CheckIn_", this.f45466c);
            this.f45465b.buttonShareOnClicks.invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnlineCheckInUiState f45470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AssignFragment f45471c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45472a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f45473b;

            public a(View view, b bVar) {
                this.f45472a = view;
                this.f45473b = bVar;
            }

            public final void a(Long l10) {
                this.f45472a.setOnClickListener(this.f45473b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, OnlineCheckInUiState onlineCheckInUiState, AssignFragment assignFragment) {
            this.f45469a = view;
            this.f45470b = onlineCheckInUiState;
            this.f45471c = assignFragment;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x004f  */
        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            boolean z10;
            OnlineCheckinGroup onlineCheckInGroup;
            this.f45469a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45469a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45469a, this)));
            if (this.f45470b.getSmartKey().getOwner() && (onlineCheckInGroup = this.f45470b.getOnlineCheckInGroup()) != null) {
                z10 = this.f45471c.E(onlineCheckInGroup);
            }
            O1.d.a(this.f45471c).M(R$id.action_assignFragment_to_howToUseFragment, new HowToUseOnlineCheckInFragmentArgs(z10, this.f45470b.getSmartKey().Nn()).b());
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {2, 1, 0})
    public static final class c extends AbstractC4450v implements Ka.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f45474a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f45474a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f45474a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f45474a + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D() {
        return G.f62060a;
    }

    private final void F(EnumC1461v hotelCode, OnlineCheckinGroup onlineCheckInGroup) {
        if (onlineCheckInGroup == null || !E(onlineCheckInGroup)) {
            I().f54112A.J();
            Button buttonShare = I().f54113w;
            C4448t.e(buttonShare, "buttonShare");
            buttonShare.setVisibility(8);
            TextView textNotes = I().f54116z;
            C4448t.e(textNotes, "textNotes");
            textNotes.setVisibility(8);
            return;
        }
        I().f54112A.setKeyAssignList(onlineCheckInGroup);
        TextView textNotes2 = I().f54116z;
        C4448t.e(textNotes2, "textNotes");
        textNotes2.setVisibility(0);
        Button buttonShare2 = I().f54113w;
        C4448t.e(buttonShare2, "buttonShare");
        buttonShare2.setVisibility(0);
        Button buttonShare3 = I().f54113w;
        C4448t.e(buttonShare3, "buttonShare");
        buttonShare3.setOnClickListener(new a(buttonShare3, this, hotelCode));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final AssignFragmentArgs H() {
        return (AssignFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(AssignFragment assignFragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        ActivityC2321u activity = assignFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(final AssignFragment assignFragment, q qVar) {
        C4448t.f(qVar, "<destruct>");
        final OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        assignFragment.I().f54114x.setBackgroundResource(a1.i(onlineCheckInUiState.getSmartKey()));
        assignFragment.I().f54112A.setOnOnlineCheckInGroupAssignListener(new Ka.a() { // from class: C9.h
            @Override // Ka.a
            public final Object invoke() {
                return AssignFragment.R(this.f1397a, onlineCheckInUiState);
            }
        });
        TextView textHowToUse = assignFragment.I().f54115y;
        C4448t.e(textHowToUse, "textHowToUse");
        textHowToUse.setOnClickListener(new b(textHowToUse, onlineCheckInUiState, assignFragment));
        assignFragment.F(onlineCheckInUiState.getSmartKey().Nn(), onlineCheckInUiState.getOnlineCheckInGroup());
        List<PartyGroup> listB = onlineCheckInUiState.b();
        SmartKeyRealmObject smartKey = onlineCheckInUiState.getSmartKey();
        Date selectDate = assignFragment.H().getSelectDate();
        OnlineCheckinGroup onlineCheckInGroup = onlineCheckInUiState.getOnlineCheckInGroup();
        assignFragment.buttonShareOnClicks = assignFragment.G(assignFragment, listB, smartKey, selectDate, onlineCheckInGroup != null ? assignFragment.N(onlineCheckInGroup) : false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(AssignFragment assignFragment, OnlineCheckInUiState onlineCheckInUiState) {
        assignFragment.buttonShareOnClicks.invoke();
        assignFragment.K().V0("key_assignIconList", "before_checkIn", "OnlineCheckIn_Before_CheckIn_", onlineCheckInUiState.getSmartKey().Nn());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(final AssignFragment assignFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (C5742s.g0(it.getError()) || C5742s.f0(it.getError()) || C5742s.h0(it.getError())) {
            String string = assignFragment.getString(R$string.label_snack_bar_title_error);
            C4448t.e(string, "getString(...)");
            Throwable error = it.getError();
            Context contextRequireContext = assignFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, C5742s.h(error, contextRequireContext, false, null, 6, null), new Ka.a() { // from class: C9.e
                @Override // Ka.a
                public final Object invoke() {
                    return AssignFragment.V();
                }
            }, null)));
        } else {
            Ka.a aVar = new Ka.a() { // from class: C9.f
                @Override // Ka.a
                public final Object invoke() {
                    return AssignFragment.W(this.f1395a, it);
                }
            };
            Context contextRequireContext2 = assignFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: C9.g
                @Override // Ka.a
                public final Object invoke() {
                    return AssignFragment.Y();
                }
            }, aVar, null, null, false, 112, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(AssignFragment assignFragment, A8.b bVar) {
        d dVarJ = assignFragment.J();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarJ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y() {
        return G.f62060a;
    }

    public boolean E(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.c(this, onlineCheckinGroup);
    }

    public Ka.a<G> G(Fragment fragment, List<? extends PartyGroup> list, SmartKeyRealmObject smartKeyRealmObject, Date date, boolean z10) {
        return x.b.d(this, fragment, list, smartKeyRealmObject, date, z10);
    }

    public final AbstractC5070t4 I() {
        AbstractC5070t4 abstractC5070t4 = this.binding;
        if (abstractC5070t4 != null) {
            return abstractC5070t4;
        }
        C4448t.w("binding");
        return null;
    }

    public final d J() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U K() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final C5617x3 L() {
        C5617x3 c5617x3 = this.sharedActionCreator;
        if (c5617x3 != null) {
            return c5617x3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore M() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public boolean N(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.h(this, onlineCheckinGroup);
    }

    public final void Z(AbstractC5070t4 abstractC5070t4) {
        C4448t.f(abstractC5070t4, "<set-?>");
        this.binding = abstractC5070t4;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        Z(AbstractC5070t4.D(inflater, container, false));
        View viewO = I().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        d.c(J(), new ActionCreate[]{L().l(H().getId()), L().x(H().getId())}, null, null, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        I().f54112A.setNavigationOnClickListener(new Ka.a() { // from class: C9.b
            @Override // Ka.a
            public final Object invoke() {
                return AssignFragment.O(this.f1392a);
            }
        });
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = M().X();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataX, viewLifecycleOwner, new l() { // from class: C9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AssignFragment.Q(this.f1393a, (q) obj);
            }
        });
        LiveData<A8.b> liveDataA = M().a();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner2, new l() { // from class: C9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AssignFragment.T(this.f1394a, (A8.b) obj);
            }
        });
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ONLINE_CHECK_IN_ASSIGN);
    }

    @Override // p128j9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }
}
