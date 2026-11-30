package com.disney.wdpro.dine.mvvm.common.adapter;

import android.widget.TextView;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiExpandableHeaderItemBinding;
import com.disney.wdpro.support.accessibility.d;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpandableHeaderAccessibilityDA implements com.disney.wdpro.commons.adapter.a<ExpandableHeaderDA.ViewHolder, ExpandableHeaderRecyclerModel> {
    @Inject
    public ExpandableHeaderAccessibilityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull ExpandableHeaderDA.ViewHolder holder, @NotNull ExpandableHeaderRecyclerModel item) {
        TextView textView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        DineUiExpandableHeaderItemBinding binding = holder.getBinding();
        if (binding == null || (textView = binding.headerText) == null) {
            return;
        }
        d dVar = new d(textView.getContext());
        dVar.m(item.getHeaderText());
        dVar.k(R.string.accessibility_button_suffix);
        if (item.getIsExpanded()) {
            dVar.k(R.string.dine_accessibility_add_on_new_expanded);
        } else {
            dVar.k(R.string.dine_accessibility_add_on_collapsed);
        }
        textView.setContentDescription(dVar.toString());
        if (item.getFocusOnAccessibility()) {
            item.setFocusOnAccessibility(false);
            ViewExtensionsKt.sendAccessibilityFocusDelayed$default(textView, 0L, 1, null);
        }
        ViewExtensionsKt.setAccessibilityDelegateActions(textView, true, TuplesKt.to(16, ""));
    }
}
