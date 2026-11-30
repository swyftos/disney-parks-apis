package com.disney.wdpro.commerce_hybrid_ui.dine.di;

import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/di/DineHybridComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity;", "fragment", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment;", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridDownScreenFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineHybridComponent {
    void inject(@NotNull DineHybridActivity activity);

    void inject(@NotNull DineHybridDownScreenFragment fragment);

    void inject(@NotNull DineHybridFragment fragment);
}
