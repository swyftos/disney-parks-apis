package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.commercecheckout.ui.mvp.model.PriceModalType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/managers/PricingModalResourceManager;", "", "getNativeDefaultItemBody", "", "flowTypeKey", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/PriceModalType;", "key", "getNativeModalBody", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PricingModalResourceManager {
    @NotNull
    String getNativeDefaultItemBody(@Nullable PriceModalType flowTypeKey, @Nullable String key);

    @NotNull
    String getNativeModalBody(@Nullable PriceModalType flowTypeKey, @Nullable String key);
}
