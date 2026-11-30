package com.disney.wdpro.ticketcommerce.mvp.views;

import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ChangeParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ChangeParkView extends BaseView {
    void addChangeParkDescription(TextItem textItem);

    void addChangeParkItem(ChangeParkItem changeParkItem);

    void addCheckoutButton(ButtonItem buttonItem);

    void addDividingLine();

    void addMakeMoreChangesButton(ButtonItem buttonItem);

    void addNoMarginDividingLine();

    void addPrice(TotalModuleItem totalModuleItem);

    void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

    void addSelectedTicketPricePerCount(List<PricePerCountItem> list);

    HeaderTitleAndDescriptionItem getSelectedTicketNameAndValidDateItem();

    TotalModuleItem getTotalModuleItem();

    void hideLoader();

    void navigateBack();

    void navigateBackToHubFromParkFlow();

    void navigateToCheckout(Object obj);

    void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

    void removeLastDividingLine();

    void removeNoMarginDividingLine();

    void removePrice();

    void removeSelectedTicketNameAndValidDate();

    void removeSelectedTicketPricePerCount();

    void showErrorBanner(Throwable th);

    void showLoader();

    void updateCheckoutButton(boolean z, String str);

    void updateMakeMoreChangesButton(boolean z);

    void updatePrice(TotalModuleItem totalModuleItem);

    void updateSelectedTicketNameAndDescription();
}
