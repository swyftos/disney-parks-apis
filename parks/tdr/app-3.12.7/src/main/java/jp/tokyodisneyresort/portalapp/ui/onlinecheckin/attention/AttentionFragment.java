package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attention;

import B9.OnlineCheckInUiState;
import E9.AttentionFragmentArgs;
import Ka.l;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.Fragment;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.view.OnBackPressedDispatcher;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attention.AttentionFragment;
import kotlin.g;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.c;
import p256t7.AbstractC5088v4;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.C5617x3;
import p311xa.A0;
import p311xa.H;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: AttentionFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attention/AttentionFragment;", "La7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Lt7/v4;", "b", "Lt7/v4;", "w", "()Lt7/v4;", "D", "(Lt7/v4;)V", "binding", "Ls7/U;", "c", "Ls7/U;", "getGaTracker", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lv8/d;", "d", "Lv8/d;", "x", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "z", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lw8/x3;", "f", "Lw8/x3;", "y", "()Lw8/x3;", "setSharedActionCreator", "(Lw8/x3;)V", "sharedActionCreator", "LE9/c;", "g", "LN1/g;", "v", "()LE9/c;", "args", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttentionFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public AbstractC5088v4 binding;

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
    private final g args = new g(O.b(AttentionFragmentArgs.class), new b(this));

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            ActivityC2321u activity = AttentionFragment.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {2, 1, 0})
    public static final class b extends AbstractC4450v implements Ka.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f45544a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.f45544a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f45544a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f45544a + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A(AttentionFragment attentionFragment) {
        ActivityC2321u activity = attentionFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(AttentionFragment attentionFragment, q qVar) {
        C4448t.f(qVar, "<destruct>");
        OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        OnlineCheckInVideoView onlineCheckInVideoView = attentionFragment.w().f54218x;
        onlineCheckInVideoView.setSmartKey(onlineCheckInUiState.getSmartKey());
        OnlineCheckInVideoView.r0(onlineCheckInVideoView, c.ATTENTION, true, null, 4, null);
        return G.f62060a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final AttentionFragmentArgs v() {
        return (AttentionFragmentArgs) this.args.getValue();
    }

    public final void D(AbstractC5088v4 abstractC5088v4) {
        C4448t.f(abstractC5088v4, "<set-?>");
        this.binding = abstractC5088v4;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        D(AbstractC5088v4.D(inflater, container, false));
        View viewO = w().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        d.c(x(), new ActionCreate[]{y().l(v().getId())}, null, null, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        H.a(this, new Ka.a() { // from class: E9.a
            @Override // Ka.a
            public final Object invoke() {
                return AttentionFragment.A(this.f1873a);
            }
        });
        OlcToolbar toolbar = w().f54216A;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = z().X();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataX, viewLifecycleOwner, new l() { // from class: E9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttentionFragment.C(this.f1874a, (q) obj);
            }
        });
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ONLINE_CHECK_IN_ATTENTION);
    }

    public final AbstractC5088v4 w() {
        AbstractC5088v4 abstractC5088v4 = this.binding;
        if (abstractC5088v4 != null) {
            return abstractC5088v4;
        }
        C4448t.w("binding");
        return null;
    }

    public final d x() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5617x3 y() {
        C5617x3 c5617x3 = this.sharedActionCreator;
        if (c5617x3 != null) {
            return c5617x3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore z() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }
}
