package com.disney.wdpro.opp.dine.review.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.PackagingOptionsRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsDA$PackagingOptionsViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsDA;", "Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;", "<init>", "()V", "holder", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsDA$PackagingOptionsViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PackagingOptionsAccessibilityDA implements com.disney.wdpro.commons.adapter.a<PackagingOptionsDA.PackagingOptionsViewHolder, PackagingOptionsRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull PackagingOptionsDA.PackagingOptionsViewHolder holder, @NotNull PackagingOptionsRecyclerModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.items().size() == 1) {
            ((RecyclerView.g0) holder).itemView.setClickable(false);
            ((RecyclerView.g0) holder).itemView.setContentDescription(model.title + ", " + model.currentSelection);
            return;
        }
        if (model.isExpanded) {
            AccessibilityUtil.setDescriptionToModifiers(holder.getExpandableSelector(), holder.getExpandableSelector().getChildCount(), R.id.selectorButton);
            return;
        }
        if (model.shouldAnnounceSectionForAccessibility) {
            model.shouldAnnounceSectionForAccessibility = false;
            AccessibilityUtil.sendAccessibilityFocusedEventDelayedWithMultipleText(((RecyclerView.g0) holder).itemView, new String[]{model.currentSelection, "Selected"});
            return;
        }
        ((RecyclerView.g0) holder).itemView.setContentDescription(model.title + ", " + model.currentSelection + " button.");
    }
}
