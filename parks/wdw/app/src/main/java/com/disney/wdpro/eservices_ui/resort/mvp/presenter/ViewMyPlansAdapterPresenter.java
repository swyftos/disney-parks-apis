package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.disney.wdpro.eservices_ui.resort.mvp.view.ViewMyPlansView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ViewMyPlansAdapter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tR\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ViewMyPlansAdapterPresenter;", "", "<init>", "()V", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ViewMyPlansView;", "setViewAndModel", "", "holder", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$FacilityViewMyPlansInfoViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter;", "onViewMyPlansCTAClicked", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ViewMyPlansAdapterPresenter {
    private ViewMyPlansView view;

    @Inject
    public ViewMyPlansAdapterPresenter() {
    }

    public final void onViewMyPlansCTAClicked() {
        ViewMyPlansView viewMyPlansView = this.view;
        if (viewMyPlansView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            viewMyPlansView = null;
        }
        viewMyPlansView.onViewMyPlansClick("magicaccess/mygenieday?tab=day");
    }

    public final void setViewAndModel(@NotNull ViewMyPlansAdapter.FacilityViewMyPlansInfoViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.view = holder;
    }
}
