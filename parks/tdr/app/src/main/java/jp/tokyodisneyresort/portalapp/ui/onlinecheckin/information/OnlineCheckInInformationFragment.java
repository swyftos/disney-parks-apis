package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information;

import C9.OnlineCheckInUiState;
import I9.OnlineCheckInGuideFragmentArgs;
import J9.OnlineCheckInInformationFragmentArgs;
import Ka.l;
import Ka.p;
import L9.OnlineCheckInNoticeFragmentArgs;
import O1.g;
import O7.C;
import U7.C1960z0;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import com.google.android.material.tabs.TabLayout;
import io.realm.W;
import java.util.ArrayList;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTabLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information.OnlineCheckInInformationFragment;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p066w8.ActionCreate;
import p070x8.X2;
import p079za.G;
import p079za.q;
import x7.D5;

/* JADX INFO: compiled from: OnlineCheckInInformationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/information/OnlineCheckInInformationFragment;", "Le7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onDestroyView", "Lx7/D5;", "b", "Lx7/D5;", "binding", "Lw8/d;", "c", "Lw8/d;", "C", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "F", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lx8/X2;", "e", "Lx8/X2;", "D", "()Lx8/X2;", "setSharedActionCreator", "(Lx8/X2;)V", "sharedActionCreator", "LJ9/e;", "f", "LO1/g;", "B", "()LJ9/e;", "args", "", "g", "I", "lastSelectedPosition", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInInformationFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private D5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public X2 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final g args = new g(O.b(OnlineCheckInInformationFragmentArgs.class), new d(this));

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int lastSelectedPosition = a.TAB_NOTICE.getTabPosition();

    /* JADX INFO: compiled from: OnlineCheckInInformationFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\n¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/information/OnlineCheckInInformationFragment$a;", "", "", "tabPosition", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum a {
        TAB_NOTICE(0),
        TAB_GUIDE(1);

        private static final /* synthetic */ Ea.a e = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int tabPosition;

        a(int i) {
            this.tabPosition = i;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getTabPosition() {
            return this.tabPosition;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            u activity = OnlineCheckInInformationFragment.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/information/OnlineCheckInInformationFragment$c", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements TabLayout.d {
        final /* synthetic */ OlcTabLayout b;

        public c(OlcTabLayout olcTabLayout) {
            this.b = olcTabLayout;
        }

        public void a(TabLayout.g tab) {
            C1346t.f(tab, "tab");
            OnlineCheckInInformationFragment.this.lastSelectedPosition = this.b.getSelectedTabPosition();
            D5 d5 = OnlineCheckInInformationFragment.this.binding;
            if (d5 == null) {
                C1346t.w("binding");
                d5 = null;
            }
            d5.x.I(OnlineCheckInInformationFragment.this.lastSelectedPosition);
        }

        public void b(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }

        public void c(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class d extends AbstractC1348v implements Ka.a<Bundle> {
        final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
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

    private final OnlineCheckInInformationFragmentArgs B() {
        return (OnlineCheckInInformationFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(OnlineCheckInInformationFragment onlineCheckInInformationFragment, int i, C c2) {
        P1.d.a(onlineCheckInInformationFragment).M(c2 == C.g ? R.id.action_onlineCheckInInformation_to_unLockTutorialFragment : R.id.action_onlineCheckInInformation_to_onlineCheckInGuideFragment, new OnlineCheckInGuideFragmentArgs(null, null, i, c2, null, 19, null).f());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(final OnlineCheckInInformationFragment onlineCheckInInformationFragment, q qVar) {
        C1346t.f(qVar, "<destruct>");
        final OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        D5 d5 = onlineCheckInInformationFragment.binding;
        D5 d6 = null;
        if (d5 == null) {
            C1346t.w("binding");
            d5 = null;
        }
        OlcTabLayout olcTabLayout = d5.y;
        TabLayout.g gVarX = olcTabLayout.x(onlineCheckInInformationFragment.lastSelectedPosition);
        if (gVarX != null) {
            gVarX.l();
        }
        C1346t.c(olcTabLayout);
        olcTabLayout.d(onlineCheckInInformationFragment.new c(olcTabLayout));
        D5 d7 = onlineCheckInInformationFragment.binding;
        if (d7 == null) {
            C1346t.w("binding");
            d7 = null;
        }
        OnlineCheckInInformationListView onlineCheckInInformationListView = d7.x;
        onlineCheckInInformationListView.setOnlineCheckInInformationListData(onlineCheckInUiState.getSmartKey());
        onlineCheckInInformationListView.setOnRefreshListener(new Ka.a() { // from class: J9.c
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInInformationFragment.J(onlineCheckInUiState, onlineCheckInInformationFragment);
            }
        });
        onlineCheckInInformationListView.I(onlineCheckInInformationFragment.lastSelectedPosition);
        D5 d8 = onlineCheckInInformationFragment.binding;
        if (d8 == null) {
            C1346t.w("binding");
        } else {
            d6 = d8;
        }
        d6.x.getOnlineCheckInNoticeAdapter().u(new l() { // from class: J9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInInformationFragment.K(this.a, onlineCheckInUiState, ((Integer) obj).intValue());
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(OnlineCheckInUiState onlineCheckInUiState, OnlineCheckInInformationFragment onlineCheckInInformationFragment) {
        W wSn = onlineCheckInUiState.getSmartKey().sn();
        ArrayList arrayList = new ArrayList(C1321q.v(wSn, 10));
        Iterator it = wSn.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((OnlineCheckInNoticeInfo) it.next()).Zm()));
        }
        p066w8.d.c(onlineCheckInInformationFragment.C(), new ActionCreate[]{onlineCheckInInformationFragment.D().t(onlineCheckInInformationFragment.B().getId(), arrayList), onlineCheckInInformationFragment.D().l(onlineCheckInInformationFragment.B().getId())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(OnlineCheckInInformationFragment onlineCheckInInformationFragment, OnlineCheckInUiState onlineCheckInUiState, int i) {
        P1.d.a(onlineCheckInInformationFragment).M(R.id.action_onlineCheckInInformation_to_onlineCheckInNotice, new OnlineCheckInNoticeFragmentArgs(onlineCheckInUiState.getSmartKey().getId(), i).c());
        return G.a;
    }

    public final p066w8.d C() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final X2 D() {
        X2 x2 = this.sharedActionCreator;
        if (x2 != null) {
            return x2;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore F() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = D5.D(inflater, container, false);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        p066w8.d.c(C(), new ActionCreate[]{D().q(B().getId())}, null, null, 6, null);
    }

    public void onStart() {
        super/*androidx.fragment.app.Fragment*/.onStart();
        p066w8.d.c(C(), new ActionCreate[]{D().l(B().getId())}, null, null, 6, null);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        D5 d5 = this.binding;
        D5 d6 = null;
        if (d5 == null) {
            C1346t.w("binding");
            d5 = null;
        }
        OlcToolbar toolbar = d5.z;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        D5 d7 = this.binding;
        if (d7 == null) {
            C1346t.w("binding");
        } else {
            d6 = d7;
        }
        d6.x.getOnlineCheckInGuideAdapter().t(new p() { // from class: J9.a
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInInformationFragment.G(this.a, ((Integer) obj).intValue(), (C) obj2);
            }
        });
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = F().X();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX, viewLifecycleOwner, new l() { // from class: J9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInInformationFragment.H(this.a, (q) obj);
            }
        });
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.u2);
    }
}
