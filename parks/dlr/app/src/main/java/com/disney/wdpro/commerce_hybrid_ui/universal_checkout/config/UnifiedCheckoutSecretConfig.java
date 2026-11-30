package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config;

import com.disney.wdpro.commons.settings.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0004\"\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0015\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "", "Lcom/disney/wdpro/commons/settings/f$b;", "getUnifiedCheckoutTicketSalesState", "()Lcom/disney/wdpro/commons/settings/f$b;", "setUnifiedCheckoutTicketSalesState", "(Lcom/disney/wdpro/commons/settings/f$b;)V", "unifiedCheckoutTicketSalesState", "getUnifiedCheckoutTicketModsState", "setUnifiedCheckoutTicketModsState", "unifiedCheckoutTicketModsState", "getUnifiedCheckoutTicketUpgradesState", "setUnifiedCheckoutTicketUpgradesState", "unifiedCheckoutTicketUpgradesState", "getUnifiedCheckoutSpecialEventsState", "setUnifiedCheckoutSpecialEventsState", "unifiedCheckoutSpecialEventsState", "getUnifiedCheckoutMemoryMakerState", "setUnifiedCheckoutMemoryMakerState", "unifiedCheckoutMemoryMakerState", "", "isUnifiedCheckoutUseMockEnabled", "()Z", "setUnifiedCheckoutUseMockEnabled", "(Z)V", "isUnifiedCheckoutBypassPaymentEnabled", "setUnifiedCheckoutBypassPaymentEnabled", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UnifiedCheckoutSecretConfig {
    @NotNull
    f.b getUnifiedCheckoutMemoryMakerState();

    @NotNull
    f.b getUnifiedCheckoutSpecialEventsState();

    @NotNull
    f.b getUnifiedCheckoutTicketModsState();

    @NotNull
    f.b getUnifiedCheckoutTicketSalesState();

    @NotNull
    f.b getUnifiedCheckoutTicketUpgradesState();

    boolean isUnifiedCheckoutBypassPaymentEnabled();

    boolean isUnifiedCheckoutUseMockEnabled();

    void setUnifiedCheckoutBypassPaymentEnabled(boolean z);

    void setUnifiedCheckoutMemoryMakerState(@NotNull f.b bVar);

    void setUnifiedCheckoutSpecialEventsState(@NotNull f.b bVar);

    void setUnifiedCheckoutTicketModsState(@NotNull f.b bVar);

    void setUnifiedCheckoutTicketSalesState(@NotNull f.b bVar);

    void setUnifiedCheckoutTicketUpgradesState(@NotNull f.b bVar);

    void setUnifiedCheckoutUseMockEnabled(boolean z);
}
