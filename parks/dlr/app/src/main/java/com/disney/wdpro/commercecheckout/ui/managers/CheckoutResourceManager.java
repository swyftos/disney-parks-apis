package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;", "", "getAnnualPasses", "", "key", "getPhotoPass", "getDisneyMemory", "getCheckoutDefault", "getString", "checkoutBody", "Lcom/disney/wdpro/bookingservices/model/CheckoutBody;", "getConfirmationPageImageUrl", "getConfirmation", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckoutResourceManager {
    @NotNull
    String getAnnualPasses(@NotNull String key);

    @NotNull
    String getCheckoutDefault(@NotNull String key);

    @NotNull
    String getConfirmation(@NotNull String key);

    @NotNull
    String getConfirmationPageImageUrl();

    @NotNull
    String getDisneyMemory(@NotNull String key);

    @NotNull
    String getPhotoPass(@NotNull String key);

    @NotNull
    String getString(@NotNull CheckoutBody checkoutBody, @NotNull String key);
}
