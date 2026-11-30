package com.disney.wdpro.dine.mvvm.common.actions;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.util.RecyclerViewDiffUtil;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.recyclerview.fade.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 &2\u00020\u0001:\u0001&B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u001a\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenActionHandler;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/disney/wdpro/commons/adapter/e;", "adapter", "<init>", "(Landroidx/fragment/app/Fragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/disney/wdpro/commons/adapter/e;)V", "", "onHideErrorBanner", "()V", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "action", "post", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;)V", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ScrollScreenToPosition;", "onScrollScreenToPosition", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ScrollScreenToPosition;)V", "onScrollToTop", "onScrollToBottom", "onEnableScreen", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$DisableScreen;", "onDisableScreen", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$DisableScreen;)V", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$UpdateModels;", "onUpdateModels", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$UpdateModels;)V", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ErrorBannerShow;", "onShowErrorBanner", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ErrorBannerShow;)V", "Landroidx/fragment/app/Fragment;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "fadeRecyclerViewItems", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ScreenActionHandler {

    @NotNull
    private static final String ERROR_BANNER_TAG = "DineBannerAlertDialog";

    @Nullable
    private final e<?> adapter;

    @NotNull
    private final c fadeRecyclerViewItems;

    @NotNull
    private final Fragment fragment;

    @Nullable
    private final RecyclerView recyclerView;

    public ScreenActionHandler(@NotNull Fragment fragment, @Nullable RecyclerView recyclerView, @Nullable e<?> eVar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.recyclerView = recyclerView;
        this.adapter = eVar;
        this.fadeRecyclerViewItems = new c(recyclerView, eVar);
        if (recyclerView != null) {
            if ((eVar != null ? eVar.getItems() : null) == null) {
                throw new IllegalStateException("The Adapter list is not mutable so not able to manipulate the items");
            }
        }
    }

    private final void onHideErrorBanner() {
        Banner.dismissCurrentBanner();
    }

    protected void onDisableScreen(@NotNull ScreenAction.DisableScreen action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.fadeRecyclerViewItems.a(action.getPositionsToExclude(), true, true);
    }

    protected void onEnableScreen() {
        this.fadeRecyclerViewItems.b();
    }

    protected void onScrollScreenToPosition(@NotNull ScreenAction.ScrollScreenToPosition action) {
        Intrinsics.checkNotNullParameter(action, "action");
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(action.getPosition());
        }
    }

    protected void onScrollToBottom() {
        e<?> eVar = this.adapter;
        int itemCount = eVar != null ? eVar.getItemCount() : 0;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(itemCount - 1);
        }
    }

    protected void onScrollToTop() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(0);
        }
    }

    protected void onShowErrorBanner(@NotNull ScreenAction.ErrorBannerShow action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Banner.dismissCurrentBannerSilently();
        Banner.b bVarC = new Banner.b(action.getMessage(), ERROR_BANNER_TAG, this.fragment.getActivity()).g().C(action.getTitle());
        p.d listener = action.getListener();
        if (listener != null) {
            bVarC.c(listener);
        }
        if (action.getIsTransactional()) {
            bVarC.z();
        } else if (action.getRetry()) {
            bVarC.B();
        }
        Banner.showBanner(bVarC, this.fragment.getFragmentManager(), ERROR_BANNER_TAG);
    }

    protected void onUpdateModels(@NotNull ScreenAction.UpdateModels action) {
        Intrinsics.checkNotNullParameter(action, "action");
        List<g> models = action.getModels();
        e<?> eVar = this.adapter;
        List items = eVar != null ? eVar.getItems() : null;
        Intrinsics.checkNotNull(items, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.commons.adapter.RecyclerViewType>");
        List listAsMutableList = TypeIntrinsics.asMutableList(items);
        if (listAsMutableList.isEmpty()) {
            listAsMutableList.addAll(models);
            this.adapter.notifyDataSetChanged();
            return;
        }
        h.e eVarB = h.b(new RecyclerViewDiffUtil(listAsMutableList, models));
        Intrinsics.checkNotNullExpressionValue(eVarB, "calculateDiff(...)");
        listAsMutableList.clear();
        listAsMutableList.addAll(models);
        eVarB.c(this.adapter);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void post(@NotNull ScreenAction action) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof ScreenAction.UpdateModels) {
            onUpdateModels((ScreenAction.UpdateModels) action);
            return;
        }
        if (action instanceof ScreenAction.EnableScreen) {
            onEnableScreen();
            return;
        }
        if (action instanceof ScreenAction.DisableScreen) {
            onDisableScreen((ScreenAction.DisableScreen) action);
            return;
        }
        if (action instanceof ScreenAction.ScrollScreenToPosition) {
            onScrollScreenToPosition((ScreenAction.ScrollScreenToPosition) action);
            return;
        }
        if (action instanceof ScreenAction.ScrollScreenToTop) {
            onScrollToTop();
            return;
        }
        if (action instanceof ScreenAction.ScrollScreenToBottom) {
            onScrollToBottom();
        } else if (action instanceof ScreenAction.ErrorBannerShow) {
            onShowErrorBanner((ScreenAction.ErrorBannerShow) action);
        } else {
            if (!(action instanceof ScreenAction.ErrorBannerHide)) {
                throw new NoWhenBranchMatchedException();
            }
            onHideErrorBanner();
        }
    }
}
