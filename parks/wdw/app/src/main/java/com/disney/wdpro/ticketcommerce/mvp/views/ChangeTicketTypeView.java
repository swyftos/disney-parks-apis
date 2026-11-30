package com.disney.wdpro.ticketcommerce.mvp.views;

import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.NoAgeGroupAddonItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ChangeTicketTypeView extends BaseView {
    void addAddonItems(List<NoAgeGroupAddonItem> list);

    void addChangeTicketTypeDescription(TextItem textItem);

    void addCheckoutButton(boolean z, String str);

    void addDividingLine();

    void addMakeMoreChangesButton(boolean z, String str);

    void addNoMarginDividingLine();

    void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

    void addSelectedTicketPricePerCount(List<PricePerCountItem> list);

    String getAccessibilityAgeGroupText(String str);

    TotalModuleItem getTotalModuleItem();

    void hideErrorBanner();

    void hideLoader();

    void navigateBackToHub();

    void navigateToCheckout(Object obj);

    void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

    void removeDividingLine();

    void removeNoMarginDividingLine();

    void removePrice(boolean z, boolean z2);

    void removeSelectedTicketPricePerCount(List<PricePerCountItem> list);

    void removeSelectedTicketTitleAndDescription();

    void selectAddonSelection();

    void setPrice(TotalModuleItem totalModuleItem);

    void showErrorBanner(Throwable th);

    void showErrorBannerWithCustomMessage(String str, String str2);

    void showLoader();

    void updateCheckoutButton(boolean z, String str);

    void updateDaysRemainingStickyBar(boolean z);

    void updateMakeMoreChangesButton(boolean z, String str);

    void updatePrice(TotalModuleItem totalModuleItem);

    void updateSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);
}
