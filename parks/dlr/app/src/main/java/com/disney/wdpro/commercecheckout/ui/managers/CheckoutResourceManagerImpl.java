package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.bookingservices.WebStoreId;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.PhotopassCheckoutBody;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.ui.couchbase.CommerceCheckout;
import com.disney.wdpro.commercecheckout.ui.couchbase.CommerceCheckoutRepository;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.dash.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManagerImpl;", "Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;", "commerceGlobalRepository", "Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommerceCheckoutRepository;", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommerceCheckoutRepository;)V", "getAnnualPasses", "", "key", "getPhotoPass", "getDisneyMemory", "getCheckoutDefault", "getString", "checkoutBody", "Lcom/disney/wdpro/bookingservices/model/CheckoutBody;", "getConfirmationPageImageUrl", "getConfirmation", "Companion", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckoutResourceManagerImpl implements CheckoutResourceManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private static final String SRC = "src";

    @NotNull
    private final CommerceCheckoutRepository commerceGlobalRepository;

    public CheckoutResourceManagerImpl(@NotNull CommerceCheckoutRepository commerceCheckoutRepository) {
        Intrinsics.checkNotNullParameter(commerceCheckoutRepository, "commerceGlobalRepository");
        this.commerceGlobalRepository = commerceCheckoutRepository;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager
    @NotNull
    public String getAnnualPasses(@NotNull String key) {
        CommerceCheckout.Strings strings;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceCheckout> commerceCheckout = this.commerceGlobalRepository.getCommerceCheckout();
        Intrinsics.checkNotNullExpressionValue(commerceCheckout, "getCommerceCheckout(...)");
        CommerceCheckout commerceCheckout2 = (CommerceCheckout) CollectionsKt.firstOrNull(commerceCheckout);
        Map<String, String> annualPasses = (commerceCheckout2 == null || (strings = commerceCheckout2.getStrings()) == null) ? null : strings.getAnnualPasses();
        if (annualPasses == null || !annualPasses.containsKey(key)) {
            return getCheckoutDefault(key);
        }
        String orDefault = annualPasses.getOrDefault(key, "");
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        return orDefault;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager
    @NotNull
    public String getCheckoutDefault(@NotNull String key) {
        CommerceCheckout.Strings strings;
        Map<String, String> checkoutDefault;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceCheckout> commerceCheckout = this.commerceGlobalRepository.getCommerceCheckout();
        Intrinsics.checkNotNullExpressionValue(commerceCheckout, "getCommerceCheckout(...)");
        CommerceCheckout commerceCheckout2 = (CommerceCheckout) CollectionsKt.firstOrNull(commerceCheckout);
        return (commerceCheckout2 == null || (strings = commerceCheckout2.getStrings()) == null || (checkoutDefault = strings.getCheckoutDefault()) == null || (orDefault = checkoutDefault.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager
    @NotNull
    public String getConfirmation(@NotNull String key) {
        CommerceCheckout.Strings strings;
        Map<String, String> confirmation;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceCheckout> commerceCheckout = this.commerceGlobalRepository.getCommerceCheckout();
        Intrinsics.checkNotNullExpressionValue(commerceCheckout, "getCommerceCheckout(...)");
        CommerceCheckout commerceCheckout2 = (CommerceCheckout) CollectionsKt.firstOrNull(commerceCheckout);
        return (commerceCheckout2 == null || (strings = commerceCheckout2.getStrings()) == null || (confirmation = strings.getConfirmation()) == null || (orDefault = confirmation.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager
    @NotNull
    public String getConfirmationPageImageUrl() {
        CommerceCheckout.Strings strings;
        Map<String, Object> confirmationPageImageUrl;
        g<CommerceCheckout> commerceCheckout = this.commerceGlobalRepository.getCommerceCheckout();
        Intrinsics.checkNotNullExpressionValue(commerceCheckout, "getCommerceCheckout(...)");
        CommerceCheckout commerceCheckout2 = (CommerceCheckout) CollectionsKt.firstOrNull(commerceCheckout);
        Object orDefault = (commerceCheckout2 == null || (strings = commerceCheckout2.getStrings()) == null || (confirmationPageImageUrl = strings.getConfirmationPageImageUrl()) == null) ? null : confirmationPageImageUrl.getOrDefault(SRC, "");
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager
    @NotNull
    public String getDisneyMemory(@NotNull String key) {
        CommerceCheckout.Strings strings;
        Map<String, String> disneyMemory;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceCheckout> commerceCheckout = this.commerceGlobalRepository.getCommerceCheckout();
        Intrinsics.checkNotNullExpressionValue(commerceCheckout, "getCommerceCheckout(...)");
        CommerceCheckout commerceCheckout2 = (CommerceCheckout) CollectionsKt.firstOrNull(commerceCheckout);
        return (commerceCheckout2 == null || (strings = commerceCheckout2.getStrings()) == null || (disneyMemory = strings.getDisneyMemory()) == null || (orDefault = disneyMemory.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager
    @NotNull
    public String getPhotoPass(@NotNull String key) {
        CommerceCheckout.Strings strings;
        Map<String, String> photoPass;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceCheckout> commerceCheckout = this.commerceGlobalRepository.getCommerceCheckout();
        Intrinsics.checkNotNullExpressionValue(commerceCheckout, "getCommerceCheckout(...)");
        CommerceCheckout commerceCheckout2 = (CommerceCheckout) CollectionsKt.firstOrNull(commerceCheckout);
        return (commerceCheckout2 == null || (strings = commerceCheckout2.getStrings()) == null || (photoPass = strings.getPhotoPass()) == null || (orDefault = photoPass.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager
    @NotNull
    public String getString(@NotNull CheckoutBody checkoutBody, @NotNull String key) {
        Intrinsics.checkNotNullParameter(checkoutBody, "checkoutBody");
        Intrinsics.checkNotNullParameter(key, "key");
        String checkoutDefault = getCheckoutDefault(key);
        if (!(checkoutBody instanceof PhotopassCheckoutBody)) {
            return checkoutBody instanceof AnnualPassesCheckoutBody ? getAnnualPasses(key) : checkoutDefault;
        }
        PhotopassCheckoutBody photopassCheckoutBody = (PhotopassCheckoutBody) checkoutBody;
        String disneyMemory = (!d.a(photopassCheckoutBody.getTicketOrderItemList()) && Intrinsics.areEqual(AnalyticsContextData.PHOTO_PASS_LINK_CATEGORY, ((TicketOrderItem) photopassCheckoutBody.getTicketOrderItemList().get(0)).getProductTypeId()) && Intrinsics.areEqual(photopassCheckoutBody.getStoreId(), WebStoreId.WDW_MOBILE.getId())) ? getDisneyMemory(key) : getPhotoPass(key);
        return disneyMemory.length() == 0 ? getCheckoutDefault(key) : disneyMemory;
    }
}
