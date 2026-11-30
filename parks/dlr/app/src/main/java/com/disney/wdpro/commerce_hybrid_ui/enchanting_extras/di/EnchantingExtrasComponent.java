package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.di;

import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities.EnchantingExtrasActivity;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/di/EnchantingExtrasComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/activities/EnchantingExtrasActivity;", "fragment", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasDownScreenFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EnchantingExtrasComponent {
    void inject(@Nullable EnchantingExtrasActivity activity);

    void inject(@Nullable EnchantingExtrasDownScreenFragment fragment);

    void inject(@Nullable EnchantingExtrasFragment fragment);
}
