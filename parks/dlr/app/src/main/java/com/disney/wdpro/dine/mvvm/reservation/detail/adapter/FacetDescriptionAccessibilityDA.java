package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.widget.LinearLayout;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FacetDescriptionAccessibilityDA implements com.disney.wdpro.commons.adapter.a<FacetDescriptionDA.ViewHolder, FacetDescriptionRecyclerModel> {
    @Inject
    public FacetDescriptionAccessibilityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull FacetDescriptionDA.ViewHolder holder, @NotNull FacetDescriptionRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        LinearLayout root = holder.getBinding().getRoot();
        String accessibilityDescription = item.getAccessibilityDescription();
        if (accessibilityDescription != null) {
            root.setContentDescription(accessibilityDescription);
        }
        if (item.getFocusOnAccessibility()) {
            Intrinsics.checkNotNull(root);
            ViewExtensionsKt.sendAccessibilityFocusDelayed$default(root, 0L, 1, null);
        }
    }
}
