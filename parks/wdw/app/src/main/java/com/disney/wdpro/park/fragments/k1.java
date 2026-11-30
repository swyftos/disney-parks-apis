package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.hubcampaign.ScrollTabAction;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CardAdapter;
import com.disney.wdpro.support.dashboard.TabView;
import com.disney.wdpro.support.flex.BackgroundColors;
import com.disney.wdpro.support.flex.ColorUI;
import com.squareup.picasso.Transformation;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001CB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J-\u0010,\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020*H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0006R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/disney/wdpro/park/fragments/k1;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/park/hubcampaign/a0;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", "", "m0", "", "isSmoothScroll", "s0", "(Z)V", "", "Landroidx/recyclerview/widget/RecyclerView;", "getInsetTargetViews", "()Ljava/util/List;", "Landroidx/lifecycle/u1$c;", "factory", "o0", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/park/hubcampaign/a0;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "adapter", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$v;", "impressionTracker", "Landroidx/recyclerview/widget/RecyclerView$v;", "Lcom/disney/wdpro/park/hubcampaign/f0;", "hubItemDecoration", "Lcom/disney/wdpro/park/hubcampaign/f0;", "isDeeplinkingAway", "Z", "", com.disney.wdpro.park.hubcampaign.i.TAB_POSITION, "I", "Lg40/m;", "binding", "Lg40/m;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k1 extends com.disney.wdpro.commons.viewmodels.b<com.disney.wdpro.park.hubcampaign.a0> implements ActionHandler, com.disney.wdpro.support.bottombar.b0 {
    public static final int INDEX_ZERO = 0;

    @NotNull
    public static final String SCROLL_TRIGGER_PREFIX_TEMPLATE = "%d-";
    private CardAdapter adapter;

    @Nullable
    private g40.m binding;
    private com.disney.wdpro.park.hubcampaign.f0 hubItemDecoration;
    private RecyclerView.v impressionTracker;
    private boolean isDeeplinkingAway;
    private int tabPosition;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/park/fragments/k1$b", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends RecyclerView.v {
        b() {
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
            if (dy != 0) {
                k1.this.m0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0() {
        RecyclerView recyclerView;
        int i = this.tabPosition;
        g40.m mVar = this.binding;
        RecyclerView.q layoutManager = (mVar == null || (recyclerView = mVar.listvw) == null) ? null : recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1) {
                return;
            }
            ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).m0(i, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(k1 k1Var, BackgroundColors backgroundColors) {
        int color;
        RecyclerView recyclerView;
        ColorUI shadowColor;
        RecyclerView recyclerView2;
        int color2;
        ColorUI groutColor;
        g40.m mVar = k1Var.binding;
        com.disney.wdpro.park.hubcampaign.f0 f0Var = null;
        if (mVar != null && (recyclerView2 = mVar.listvw) != null) {
            if (backgroundColors == null || (groutColor = backgroundColors.getGroutColor()) == null) {
                color2 = androidx.core.content.a.getColor(k1Var.requireContext(), s6.white);
            } else {
                Context contextRequireContext = k1Var.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                color2 = ColorUI.getColor$default(groutColor, contextRequireContext, 0, 2, (Object) null);
            }
            recyclerView2.setBackgroundColor(color2);
        }
        com.disney.wdpro.park.hubcampaign.f0 f0Var2 = k1Var.hubItemDecoration;
        if (f0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hubItemDecoration");
        } else {
            f0Var = f0Var2;
        }
        if (backgroundColors == null || (shadowColor = backgroundColors.getShadowColor()) == null) {
            color = androidx.core.content.a.getColor(k1Var.requireContext(), s6.black);
        } else {
            Context contextRequireContext2 = k1Var.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            color = shadowColor.getColor(contextRequireContext2, s6.black);
        }
        f0Var.setShadowColor(Integer.valueOf(color));
        g40.m mVar2 = k1Var.binding;
        if (mVar2 == null || (recyclerView = mVar2.listvw) == null) {
            return;
        }
        recyclerView.invalidateItemDecorations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(k1 k1Var, List list) {
        RecyclerView recyclerView;
        int i = k1Var.tabPosition;
        if (i < list.size()) {
            g40.m mVar = k1Var.binding;
            if (mVar != null && (recyclerView = mVar.listvw) != null) {
                recyclerView.invalidateItemDecorations();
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
    public static final void r0(k1 k1Var, ScrollTabAction scrollTabAction) {
        String tabName = scrollTabAction.getTabName();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(SCROLL_TRIGGER_PREFIX_TEMPLATE, Arrays.copyOf(new Object[]{Integer.valueOf(k1Var.tabPosition)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (StringsKt.startsWith$default(tabName, str, false, 2, (Object) null)) {
            k1Var.s0(scrollTabAction.getIsSmoothScroll());
        }
    }

    private final void s0(boolean isSmoothScroll) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (this.isDeeplinkingAway) {
            return;
        }
        if (isSmoothScroll) {
            g40.m mVar = this.binding;
            if (mVar == null || (recyclerView2 = mVar.listvw) == null) {
                return;
            }
            recyclerView2.smoothScrollToPosition(0);
            return;
        }
        g40.m mVar2 = this.binding;
        if (mVar2 == null || (recyclerView = mVar2.listvw) == null) {
            return;
        }
        recyclerView.scrollToPosition(0);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    @NotNull
    public List<RecyclerView> getInsetTargetViews() {
        g40.m mVar = this.binding;
        return CollectionsKt.listOfNotNull(mVar != null ? mVar.listvw : null);
    }

    public /* bridge */ void handleAction(@NotNull Action action, @Nullable Map<String, String> map, @NotNull Set<String> set) {
        super.handleAction(action, map, set);
    }

    @NotNull
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.hubcampaign.a0 getOrCreateViewModel(@NotNull androidx.lifecycle.u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (com.disney.wdpro.park.hubcampaign.a0) androidx.lifecycle.v1.f(requireActivity(), factory).a(com.disney.wdpro.park.hubcampaign.a0.class);
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.tabPosition = arguments.getInt(com.disney.wdpro.park.hubcampaign.i.TAB_POSITION);
        }
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).i0().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.h1
            public final void onChanged(Object obj) {
                k1.p0(this.a, (BackgroundColors) obj);
            }
        });
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).T0().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.i1
            public final void onChanged(Object obj) {
                k1.q0(this.a, (List) obj);
            }
        });
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).N0().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.j1
            public final void onChanged(Object obj) {
                k1.r0(this.a, (ScrollTabAction) obj);
            }
        });
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        RecyclerView root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        g40.m mVarC = g40.m.c(inflater, container, false);
        this.binding = mVarC;
        return (mVarC == null || (root = mVarC.getRoot()) == null) ? inflater.inflate(x6.fragment_hub_campaign_page, container, false) : root;
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this.binding = null;
    }

    public void onPause() {
        RecyclerView recyclerView;
        g40.m mVar = this.binding;
        if (mVar != null && (recyclerView = mVar.listvw) != null) {
            RecyclerView.v vVar = this.impressionTracker;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impressionTracker");
                vVar = null;
            }
            recyclerView.removeOnScrollListener(vVar);
        }
        m0();
        super/*com.disney.wdpro.commons.f*/.onPause();
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).X0();
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).M0();
    }

    public void onResume() {
        RecyclerView recyclerView;
        super/*com.disney.wdpro.commons.f*/.onResume();
        g40.m mVar = this.binding;
        if (mVar != null && (recyclerView = mVar.listvw) != null) {
            RecyclerView.v vVar = this.impressionTracker;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impressionTracker");
                vVar = null;
            }
            recyclerView.addOnScrollListener(vVar);
        }
        this.isDeeplinkingAway = false;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        g40.m mVar = this.binding;
        if (mVar != null && (recyclerView3 = mVar.listvw) != null) {
            recyclerView3.setHasFixedSize(true);
            recyclerView3.setItemAnimator(new androidx.recyclerview.widget.g());
            recyclerView3.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            Context context = recyclerView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.disney.wdpro.park.hubcampaign.f0 f0Var = new com.disney.wdpro.park.hubcampaign.f0(context);
            this.hubItemDecoration = f0Var;
            recyclerView3.addItemDecoration(f0Var);
        }
        g40.m mVar2 = this.binding;
        RecyclerView.n itemAnimator = (mVar2 == null || (recyclerView2 = mVar2.listvw) == null) ? null : recyclerView2.getItemAnimator();
        androidx.recyclerview.widget.y yVar = itemAnimator instanceof androidx.recyclerview.widget.y ? (androidx.recyclerview.widget.y) itemAnimator : null;
        if (yVar != null) {
            yVar.setSupportsChangeAnimations(false);
        }
        CardAdapter cardAdapter = new CardAdapter(this, (Transformation) null, 2, (DefaultConstructorMarker) null);
        this.adapter = cardAdapter;
        g40.m mVar3 = this.binding;
        if (mVar3 != null && (recyclerView = mVar3.listvw) != null) {
            recyclerView.setAdapter(cardAdapter);
        }
        this.impressionTracker = new b();
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof Action.DeepLink) {
            this.isDeeplinkingAway = true;
        }
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).w0(action, analytics);
    }
}
