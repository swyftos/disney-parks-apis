package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridCommonEnvironment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/config/EnchantingExtrasEnvironment;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridCommonEnvironment;", "configPageUrl", "", "getConfigPageUrl", "()Ljava/lang/String;", "listPageUrl", "getListPageUrl", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EnchantingExtrasEnvironment extends CommerceHybridCommonEnvironment {
    @Nullable
    String getConfigPageUrl();

    @Nullable
    String getListPageUrl();
}
