package com.disney.wdpro.ticketcommerce.mvp.views;

import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalListItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u001a\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\rH&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/views/KPricingModalView;", "Lcom/disney/wdpro/ticketcommerce/mvp/views/BaseView;", "addPricingModalDescription", "", "pricingModalDescriptionItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;", "addPricingModalListItem", "pricingModalItemList", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalListItem;", "addPricingModalInformation", "pricingModalInformationItem", "initButtonLayout", "acceptNewPriceText", "", "removeItemsText", "showLoader", "hideLoader", "navigateBack", "navigationLaunchedFrom", "priceChangeRejected", "", "getAgeGroupText", TicketCommerceConstants.AGE_GROUP_OPTION_TYPE, "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", "showToast", CouchbaseResourceConstants.MESSAGE, "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KPricingModalView extends BaseView {
    void addPricingModalDescription(@Nullable TextItem pricingModalDescriptionItem);

    void addPricingModalInformation(@Nullable TextItem pricingModalInformationItem);

    void addPricingModalListItem(@NotNull KPricingModalListItem pricingModalItemList);

    @Nullable
    String getAgeGroupText(@NotNull AgeGroup ageGroup);

    void hideLoader();

    void initButtonLayout(@Nullable String acceptNewPriceText, @Nullable String removeItemsText);

    void navigateBack(@Nullable String navigationLaunchedFrom, boolean priceChangeRejected);

    void showLoader();

    void showToast(@NotNull String message);
}
