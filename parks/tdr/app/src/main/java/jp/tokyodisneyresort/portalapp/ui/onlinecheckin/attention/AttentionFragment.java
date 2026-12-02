package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attention;

import C9.OnlineCheckInUiState;
import F9.AttentionFragmentArgs;
import Ka.l;
import O1.g;
import U7.C1960z0;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attention.AttentionFragment;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p058ta.c;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.X2;
import p079za.G;
import p079za.q;
import w7.U;
import x7.x4;

/* JADX INFO: compiled from: AttentionFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attention/AttentionFragment;", "Le7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Lx7/x4;", "b", "Lx7/x4;", "w", "()Lx7/x4;", "D", "(Lx7/x4;)V", "binding", "Lw7/U;", "c", "Lw7/U;", "getGaTracker", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lw8/d;", "d", "Lw8/d;", "x", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "A", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lx8/X2;", "f", "Lx8/X2;", "y", "()Lx8/X2;", "setSharedActionCreator", "(Lx8/X2;)V", "sharedActionCreator", "LF9/c;", "g", "LO1/g;", "v", "()LF9/c;", "args", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class AttentionFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public x4 binding;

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
    private final g args = new g(O.b(AttentionFragmentArgs.class), new b(this));

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            u activity = AttentionFragment.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class b extends AbstractC1348v implements Ka.a<Bundle> {
        final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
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
    public static final G B(AttentionFragment attentionFragment) {
        u activity = attentionFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(AttentionFragment attentionFragment, q qVar) {
        C1346t.f(qVar, "<destruct>");
        OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        OnlineCheckInVideoView onlineCheckInVideoView = attentionFragment.w().x;
        onlineCheckInVideoView.setSmartKey(onlineCheckInUiState.getSmartKey());
        OnlineCheckInVideoView.q0(onlineCheckInVideoView, c.ATTENTION, true, null, 4, null);
        return G.a;
    }

    private final AttentionFragmentArgs v() {
        return (AttentionFragmentArgs) this.args.getValue();
    }

    public final OnlineCheckInScreenStore A() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void D(x4 x4Var) {
        C1346t.f(x4Var, "<set-?>");
        this.binding = x4Var;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        D(x4.D(inflater, container, false));
        View viewO = w().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onStart() {
        super/*androidx.fragment.app.Fragment*/.onStart();
        d.c(x(), new ActionCreate[]{y().l(v().getId())}, null, null, 6, null);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        U7.G.a(this, new Ka.a() { // from class: F9.a
            @Override // Ka.a
            public final Object invoke() {
                return AttentionFragment.B(this.a);
            }
        });
        OlcToolbar toolbar = w().A;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = A().X();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX, viewLifecycleOwner, new l() { // from class: F9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AttentionFragment.C(this.a, (q) obj);
            }
        });
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.x2);
    }

    public final x4 w() {
        x4 x4Var = this.binding;
        if (x4Var != null) {
            return x4Var;
        }
        C1346t.w("binding");
        return null;
    }

    public final d x() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final X2 y() {
        X2 x2 = this.sharedActionCreator;
        if (x2 != null) {
            return x2;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }
}
