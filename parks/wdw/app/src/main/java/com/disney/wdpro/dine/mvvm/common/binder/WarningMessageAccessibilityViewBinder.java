package com.disney.wdpro.dine.mvvm.common.binder;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/WarningMessageAccessibilityViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredAccessibilityViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/WarningMessageViewBinder$Model;", "<init>", "()V", "onBindViewHolderAccessibility", "", "holder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "item", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WarningMessageAccessibilityViewBinder extends WiredAccessibilityViewBinder<WarningMessageViewBinder.Model> {
    @Inject
    public WarningMessageAccessibilityViewBinder() {
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredAccessibilityViewBinder
    public void onBindViewHolderAccessibility(@NotNull CacheViewHolder holder, @NotNull WarningMessageViewBinder.Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        ViewExtensionsKt.setAccessibilityDelegateActions(view, true, new Pair[0]);
        if (item.getFocusOnAccessibility()) {
            item.setFocusOnAccessibility(false);
            View view2 = ((RecyclerView.g0) holder).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            ViewExtensionsKt.sendAccessibilityFocusDelayed$default(view2, 0L, 1, null);
            ((TextView) ((RecyclerView.g0) holder).itemView.findViewById(R.id.dineWarningTitle)).setContentDescription(item.getPrefix() + APCommerceConstants.BLANK_SPACE + item.getText());
        }
    }
}
