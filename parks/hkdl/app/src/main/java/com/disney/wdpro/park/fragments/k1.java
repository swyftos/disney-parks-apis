package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.hubcampaign.ScrollTabAction;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CardAdapter;
import com.disney.wdpro.support.dashboard.TabView;
import com.disney.wdpro.support.flex.BackgroundColors;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import w00.h6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001CB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J-\u0010,\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020*H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0006R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/disney/wdpro/park/fragments/k1;", "Lcp/b;", "Lcom/disney/wdpro/park/hubcampaign/z;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Ls70/b0;", "<init>", "()V", "", "x2", "", "isSmoothScroll", "C2", "(Z)V", "", "Landroidx/recyclerview/widget/RecyclerView;", "getInsetTargetViews", "()Ljava/util/List;", "Landroidx/lifecycle/u1$c;", "factory", "y2", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/park/hubcampaign/z;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "adapter", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$v;", "impressionTracker", "Landroidx/recyclerview/widget/RecyclerView$v;", "Lcom/disney/wdpro/park/hubcampaign/e0;", "hubItemDecoration", "Lcom/disney/wdpro/park/hubcampaign/e0;", "isDeeplinkingAway", "Z", "", "tabPosition", "I", "Lu10/m;", "binding", "Lu10/m;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class k1 extends cp.b<com.disney.wdpro.park.hubcampaign.z> implements ActionHandler, s70.b0 {
    private CardAdapter adapter;
    private u10.m binding;
    private com.disney.wdpro.park.hubcampaign.e0 hubItemDecoration;
    private RecyclerView.v impressionTracker;
    private boolean isDeeplinkingAway;
    private int tabPosition;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/park/fragments/k1$b", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b extends RecyclerView.v {
        b() {
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy2) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy2);
            if (dy2 != 0) {
                k1.this.x2();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(k1 k1Var, List list) {
        RecyclerView recyclerView;
        int i = k1Var.tabPosition;
        if (i < list.size()) {
            u10.m mVar = k1Var.binding;
            if (mVar != null && (recyclerView = mVar.listvw) != null) {
                recyclerView.Q0();
            }
            TabView tabView = (TabView) list.get(i);
            androidx.recyclerview.widget.r rVar = k1Var.adapter;
            if (rVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                rVar = null;
            }
            rVar.submitList(tabView.getCards());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(k1 k1Var, ScrollTabAction scrollTabAction) {
        String tabName = scrollTabAction.getTabName();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%d-", Arrays.copyOf(new Object[]{Integer.valueOf(k1Var.tabPosition)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (StringsKt.startsWith$default(tabName, str, false, 2, (Object) null)) {
            k1Var.C2(scrollTabAction.getIsSmoothScroll());
        }
    }

    private final void C2(boolean isSmoothScroll) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (this.isDeeplinkingAway) {
            return;
        }
        if (isSmoothScroll) {
            u10.m mVar = this.binding;
            if (mVar == null || (recyclerView2 = mVar.listvw) == null) {
                return;
            }
            recyclerView2.T1(0);
            return;
        }
        u10.m mVar2 = this.binding;
        if (mVar2 == null || (recyclerView = mVar2.listvw) == null) {
            return;
        }
        recyclerView.K1(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x2() {
        RecyclerView recyclerView;
        int i = this.tabPosition;
        u10.m mVar = this.binding;
        RecyclerView.q layoutManager = (mVar == null || (recyclerView = mVar.listvw) == null) ? null : recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1) {
                return;
            }
            ((com.disney.wdpro.park.hubcampaign.z) q2()).y0(i, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z2(k1 k1Var, BackgroundColors backgroundColors) {
        int color;
        RecyclerView recyclerView;
        ColorUI shadowColor;
        RecyclerView recyclerView2;
        int color2;
        ColorUI groutColor;
        u10.m mVar = k1Var.binding;
        com.disney.wdpro.park.hubcampaign.e0 e0Var = null;
        if (mVar != null && (recyclerView2 = mVar.listvw) != null) {
            if (backgroundColors == null || (groutColor = backgroundColors.getGroutColor()) == null) {
                color2 = androidx.core.content.a.getColor(k1Var.requireContext(), h6.white);
            } else {
                Context contextRequireContext = k1Var.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                color2 = ColorUI.getColor$default(groutColor, contextRequireContext, 0, 2, (Object) null);
            }
            recyclerView2.setBackgroundColor(color2);
        }
        com.disney.wdpro.park.hubcampaign.e0 e0Var2 = k1Var.hubItemDecoration;
        if (e0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hubItemDecoration");
        } else {
            e0Var = e0Var2;
        }
        if (backgroundColors == null || (shadowColor = backgroundColors.getShadowColor()) == null) {
            color = androidx.core.content.a.getColor(k1Var.requireContext(), h6.black);
        } else {
            Context contextRequireContext2 = k1Var.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            color = shadowColor.getColor(contextRequireContext2, h6.black);
        }
        e0Var.setShadowColor(Integer.valueOf(color));
        u10.m mVar2 = k1Var.binding;
        if (mVar2 == null || (recyclerView = mVar2.listvw) == null) {
            return;
        }
        recyclerView.Q0();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    public List<RecyclerView> getInsetTargetViews() {
        u10.m mVar = this.binding;
        return CollectionsKt.listOfNotNull(mVar != null ? mVar.listvw : null);
    }

    public /* bridge */ void handleAction(Action action, Map<String, String> map, Set<String> set) {
        super.handleAction(action, map, set);
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.tabPosition = arguments.getInt("tabPosition");
        }
        ((com.disney.wdpro.park.hubcampaign.z) q2()).u0().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.h1
            public final void onChanged(Object obj) {
                k1.z2(this.a, (BackgroundColors) obj);
            }
        });
        ((com.disney.wdpro.park.hubcampaign.z) q2()).f1().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.i1
            public final void onChanged(Object obj) {
                k1.A2(this.a, (List) obj);
            }
        });
        ((com.disney.wdpro.park.hubcampaign.z) q2()).Z0().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.j1
            public final void onChanged(Object obj) {
                k1.B2(this.a, (ScrollTabAction) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        RecyclerView root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        u10.m mVarC = u10.m.c(inflater, container, false);
        this.binding = mVarC;
        return (mVarC == null || (root = mVarC.getRoot()) == null) ? inflater.inflate(m6.fragment_hub_campaign_page, container, false) : root;
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this.binding = null;
    }

    public void onPause() {
        RecyclerView recyclerView;
        u10.m mVar = this.binding;
        if (mVar != null && (recyclerView = mVar.listvw) != null) {
            RecyclerView.v vVar = this.impressionTracker;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impressionTracker");
                vVar = null;
            }
            recyclerView.B1(vVar);
        }
        x2();
        super/*com.disney.wdpro.commons.f*/.onPause();
        ((com.disney.wdpro.park.hubcampaign.z) q2()).j1();
        ((com.disney.wdpro.park.hubcampaign.z) q2()).Y0();
    }

    public void onResume() {
        RecyclerView recyclerView;
        super/*com.disney.wdpro.commons.f*/.onResume();
        u10.m mVar = this.binding;
        if (mVar != null && (recyclerView = mVar.listvw) != null) {
            RecyclerView.v vVar = this.impressionTracker;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impressionTracker");
                vVar = null;
            }
            recyclerView.w(vVar);
        }
        this.isDeeplinkingAway = false;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        u10.m mVar = this.binding;
        if (mVar != null && (recyclerView3 = mVar.listvw) != null) {
            recyclerView3.setHasFixedSize(true);
            recyclerView3.setItemAnimator(new androidx.recyclerview.widget.g());
            recyclerView3.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            Context context = recyclerView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.disney.wdpro.park.hubcampaign.e0 e0Var = new com.disney.wdpro.park.hubcampaign.e0(context);
            this.hubItemDecoration = e0Var;
            recyclerView3.s(e0Var);
        }
        u10.m mVar2 = this.binding;
        RecyclerView.n itemAnimator = (mVar2 == null || (recyclerView2 = mVar2.listvw) == null) ? null : recyclerView2.getItemAnimator();
        androidx.recyclerview.widget.y yVar = itemAnimator instanceof androidx.recyclerview.widget.y ? (androidx.recyclerview.widget.y) itemAnimator : null;
        if (yVar != null) {
            yVar.setSupportsChangeAnimations(false);
        }
        CardAdapter cardAdapter = new CardAdapter(this, (com.squareup.picasso.j0) null, 2, (DefaultConstructorMarker) null);
        this.adapter = cardAdapter;
        u10.m mVar3 = this.binding;
        if (mVar3 != null && (recyclerView = mVar3.listvw) != null) {
            recyclerView.setAdapter(cardAdapter);
        }
        this.impressionTracker = new b();
    }

    /* JADX INFO: renamed from: y2, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.hubcampaign.z p2(androidx.lifecycle.u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (com.disney.wdpro.park.hubcampaign.z) androidx.lifecycle.v1.d(requireActivity(), factory).a(com.disney.wdpro.park.hubcampaign.z.class);
    }

    public void handleAction(Action action, Map<String, String> analytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof Action.DeepLink) {
            this.isDeeplinkingAway = true;
        }
        ((com.disney.wdpro.park.hubcampaign.z) q2()).I0(action, analytics);
    }
}
