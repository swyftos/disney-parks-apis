package com.disney.wdpro.commercecheckout.ui.mvp.views;

import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.ui.model.KPricingModalListItem;
import com.disney.wdpro.commercecheckout.ui.model.TextItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ModalAgeGroup;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\rH&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/views/KPricingModalView;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/views/BaseView;", "addPricingModalDescription", "", "pricingModalDescriptionItem", "Lcom/disney/wdpro/commercecheckout/ui/model/TextItem;", "addPricingModalListItem", "pricingModalItemList", "Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalListItem;", "addPricingModalInformation", "pricingModalInformationItem", "initButtonLayout", "acceptNewPriceText", "", "removeItemsText", "showLoader", "hideLoader", "handleAcceptNewPrice", "validationCreateOrderModel", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "handleRemoveItems", "getAgeGroupText", "modalAgeGroup", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ModalAgeGroup;", "showToast", "message", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KPricingModalView extends BaseView {
    void addPricingModalDescription(@Nullable TextItem pricingModalDescriptionItem);

    void addPricingModalInformation(@Nullable TextItem pricingModalInformationItem);

    void addPricingModalListItem(@NotNull KPricingModalListItem pricingModalItemList);

    @Nullable
    String getAgeGroupText(@NotNull ModalAgeGroup modalAgeGroup);

    void handleAcceptNewPrice(@Nullable CreateOrderModel validationCreateOrderModel);

    void handleRemoveItems();

    void hideLoader();

    void initButtonLayout(@Nullable String acceptNewPriceText, @Nullable String removeItemsText);

    void showLoader();

    void showToast(@NotNull String message);
}
