package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastTitleViewBinder$Model;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastTitleViewBinder$Model;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnNotSoFastAccessibilityDA implements com.disney.wdpro.commons.adapter.a<CacheViewHolder, AddOnNotSoFastTitleViewBinder.Model> {
    @Inject
    public AddOnNotSoFastAccessibilityDA() {
    }

    public void onBindViewHolderAccessibility(@NotNull CacheViewHolder holder, @NotNull AddOnNotSoFastTitleViewBinder.Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNull(view);
        ViewExtensionsKt.setAccessibilityDelegateActions(view, true, new Pair[0]);
        View view2 = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        ViewExtensionsKt.sendAccessibilityFocusDelayed$default(view2, 0L, 1, null);
        ((TextView) ((RecyclerView.g0) holder).itemView.findViewById(R.id.dineNotSoFastTitle)).setContentDescription(item.getPrefix() + APCommerceConstants.BLANK_SPACE + item.getText());
    }
}
