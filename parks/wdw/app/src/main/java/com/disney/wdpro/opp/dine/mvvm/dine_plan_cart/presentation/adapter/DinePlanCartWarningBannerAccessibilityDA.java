package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartWarningBannerCopyModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartWarningRecyclerModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$CartWarningBannerViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "<init>", "()V", "viewHolder", "recyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$CartWarningBannerViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartWarningBannerAccessibilityDA implements com.disney.wdpro.commons.adapter.a<DinePlanCartWarningBannerDA.CartWarningBannerViewHolder, DinePlanCartWarningRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull DinePlanCartWarningBannerDA.CartWarningBannerViewHolder viewHolder, @Nullable DinePlanCartWarningRecyclerModel recyclerModel) {
        DinePlanCartWarningBannerCopyModel copyModel;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) viewHolder).itemView.getContext());
        String title = (recyclerModel == null || (copyModel = recyclerModel.getCopyModel()) == null) ? null : copyModel.getTitle();
        if (title == null) {
            title = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        dVar.f(title).a(R.string.accessibility_hint_separator).f(viewHolder.getBannerDescriptionText());
        viewHolder.setContentDescription(dVar.p());
    }
}
