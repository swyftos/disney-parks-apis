package com.disney.wdpro.commerce_hybrid_ui.common.config;

import com.disney.wdpro.commerce_hybrid_ui.common.models.CommerceHybridCustomHeader;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "", "customHeaderEnabled", "", "getCustomHeaderEnabled", "()Z", "setCustomHeaderEnabled", "(Z)V", "commerceHybridCustomHeaders", "", "Lcom/disney/wdpro/commerce_hybrid_ui/common/models/CommerceHybridCustomHeader;", "getCommerceHybridCustomHeaders", "()Ljava/util/List;", "setCommerceHybridCustomHeaders", "(Ljava/util/List;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CommerceHybridSecretConfig {
    @NotNull
    List<CommerceHybridCustomHeader> getCommerceHybridCustomHeaders();

    boolean getCustomHeaderEnabled();

    void setCommerceHybridCustomHeaders(@NotNull List<CommerceHybridCustomHeader> list);

    void setCustomHeaderEnabled(boolean z);
}
