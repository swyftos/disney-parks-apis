package com.disney.wdpro.commerce_hybrid_ui.annual_passes.di;

import com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments.APHybridDownFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/di/APHybridComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity;", "fragment", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface APHybridComponent {
    void inject(@NotNull APHybridActivity activity);

    void inject(@NotNull APHybridDownFragment fragment);
}
