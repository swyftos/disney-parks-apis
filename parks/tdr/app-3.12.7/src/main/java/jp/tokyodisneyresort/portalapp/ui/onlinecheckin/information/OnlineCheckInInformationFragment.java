package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information;

import B9.OnlineCheckInUiState;
import H9.OnlineCheckInGuideFragmentArgs;
import I9.OnlineCheckInInformationFragmentArgs;
import K9.OnlineCheckInNoticeFragmentArgs;
import Ka.l;
import Ka.p;
import L7.C;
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
import com.google.android.material.tabs.TabLayout;
import io.realm.W;
import java.util.ArrayList;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTabLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information.OnlineCheckInInformationFragment;
import kotlin.g;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.B5;
import p283v8.ActionCreate;
import p296w8.C5617x3;
import p311xa.A0;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: OnlineCheckInInformationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/information/OnlineCheckInInformationFragment;", "La7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onDestroyView", "Lt7/B5;", "b", "Lt7/B5;", "binding", "Lv8/d;", "c", "Lv8/d;", "C", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "E", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lw8/x3;", "e", "Lw8/x3;", "D", "()Lw8/x3;", "setSharedActionCreator", "(Lw8/x3;)V", "sharedActionCreator", "LI9/e;", "f", "LN1/g;", "A", "()LI9/e;", "args", "", "g", "I", "lastSelectedPosition", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInInformationFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private B5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5617x3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final g args = new g(O.b(OnlineCheckInInformationFragmentArgs.class), new d(this));

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int lastSelectedPosition = a.TAB_NOTICE.getTabPosition();

    /* JADX INFO: compiled from: OnlineCheckInInformationFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\n¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/information/OnlineCheckInInformationFragment$a;", "", "", "tabPosition", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum a {
        TAB_NOTICE(0),
        TAB_GUIDE(1);


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f45603e = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int tabPosition;

        a(int i10) {
            this.tabPosition = i10;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getTabPosition() {
            return this.tabPosition;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            ActivityC2321u activity = OnlineCheckInInformationFragment.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/information/OnlineCheckInInformationFragment$c", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements TabLayout.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OlcTabLayout f45607b;

        public c(OlcTabLayout olcTabLayout) {
            this.f45607b = olcTabLayout;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g tab) {
            C4448t.f(tab, "tab");
            OnlineCheckInInformationFragment.this.lastSelectedPosition = this.f45607b.getSelectedTabPosition();
            B5 b10 = OnlineCheckInInformationFragment.this.binding;
            if (b10 == null) {
                C4448t.w("binding");
                b10 = null;
            }
            b10.f51953x.J(OnlineCheckInInformationFragment.this.lastSelectedPosition);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {2, 1, 0})
    public static final class d extends AbstractC4450v implements Ka.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f45608a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.f45608a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f45608a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f45608a + " has null arguments");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final OnlineCheckInInformationFragmentArgs A() {
        return (OnlineCheckInInformationFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(OnlineCheckInInformationFragment onlineCheckInInformationFragment, int i10, C c10) {
        O1.d.a(onlineCheckInInformationFragment).M(c10 == C.ROOM_KEY ? R$id.action_onlineCheckInInformation_to_unLockTutorialFragment : R$id.action_onlineCheckInInformation_to_onlineCheckInGuideFragment, new OnlineCheckInGuideFragmentArgs(null, null, i10, c10, null, 19, null).f());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(final OnlineCheckInInformationFragment onlineCheckInInformationFragment, q qVar) {
        C4448t.f(qVar, "<destruct>");
        final OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        B5 b10 = onlineCheckInInformationFragment.binding;
        B5 b11 = null;
        if (b10 == null) {
            C4448t.w("binding");
            b10 = null;
        }
        OlcTabLayout olcTabLayout = b10.f51954y;
        TabLayout.g gVarX = olcTabLayout.x(onlineCheckInInformationFragment.lastSelectedPosition);
        if (gVarX != null) {
            gVarX.l();
        }
        C4448t.c(olcTabLayout);
        olcTabLayout.d(onlineCheckInInformationFragment.new c(olcTabLayout));
        B5 b12 = onlineCheckInInformationFragment.binding;
        if (b12 == null) {
            C4448t.w("binding");
            b12 = null;
        }
        OnlineCheckInInformationListView onlineCheckInInformationListView = b12.f51953x;
        onlineCheckInInformationListView.setOnlineCheckInInformationListData(onlineCheckInUiState.getSmartKey());
        onlineCheckInInformationListView.setOnRefreshListener(new Ka.a() { // from class: I9.c
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInInformationFragment.H(onlineCheckInUiState, onlineCheckInInformationFragment);
            }
        });
        onlineCheckInInformationListView.J(onlineCheckInInformationFragment.lastSelectedPosition);
        B5 b13 = onlineCheckInInformationFragment.binding;
        if (b13 == null) {
            C4448t.w("binding");
        } else {
            b11 = b13;
        }
        b11.f51953x.getOnlineCheckInNoticeAdapter().u(new l() { // from class: I9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInInformationFragment.I(this.f2999a, onlineCheckInUiState, ((Integer) obj).intValue());
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(OnlineCheckInUiState onlineCheckInUiState, OnlineCheckInInformationFragment onlineCheckInInformationFragment) {
        W<OnlineCheckInNoticeInfo> wYn = onlineCheckInUiState.getSmartKey().Yn();
        ArrayList arrayList = new ArrayList(C4423q.v(wYn, 10));
        Iterator<OnlineCheckInNoticeInfo> it = wYn.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().Fn()));
        }
        p283v8.d.c(onlineCheckInInformationFragment.C(), new ActionCreate[]{onlineCheckInInformationFragment.D().t(onlineCheckInInformationFragment.A().getId(), arrayList), onlineCheckInInformationFragment.D().l(onlineCheckInInformationFragment.A().getId())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(OnlineCheckInInformationFragment onlineCheckInInformationFragment, OnlineCheckInUiState onlineCheckInUiState, int i10) {
        O1.d.a(onlineCheckInInformationFragment).M(R$id.action_onlineCheckInInformation_to_onlineCheckInNotice, new OnlineCheckInNoticeFragmentArgs(onlineCheckInUiState.getSmartKey().getId(), i10).c());
        return G.f62060a;
    }

    public final p283v8.d C() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5617x3 D() {
        C5617x3 c5617x3 = this.sharedActionCreator;
        if (c5617x3 != null) {
            return c5617x3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore E() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        B5 b5D = B5.D(inflater, container, false);
        this.binding = b5D;
        if (b5D == null) {
            C4448t.w("binding");
            b5D = null;
        }
        View viewO = b5D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        p283v8.d.c(C(), new ActionCreate[]{D().q(A().getId())}, null, null, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        p283v8.d.c(C(), new ActionCreate[]{D().l(A().getId())}, null, null, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        B5 b10 = this.binding;
        B5 b11 = null;
        if (b10 == null) {
            C4448t.w("binding");
            b10 = null;
        }
        OlcToolbar toolbar = b10.f51955z;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        B5 b12 = this.binding;
        if (b12 == null) {
            C4448t.w("binding");
        } else {
            b11 = b12;
        }
        b11.f51953x.getOnlineCheckInGuideAdapter().t(new p() { // from class: I9.a
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInInformationFragment.F(this.f2995a, ((Integer) obj).intValue(), (C) obj2);
            }
        });
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = E().X();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataX, viewLifecycleOwner, new l() { // from class: I9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInInformationFragment.G(this.f2996a, (q) obj);
            }
        });
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ONLINE_CHECK_IN_INFORMATION);
    }
}
