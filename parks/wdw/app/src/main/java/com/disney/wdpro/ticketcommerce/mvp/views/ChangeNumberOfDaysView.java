package com.disney.wdpro.ticketcommerce.mvp.views;

import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ChangeNumberOfDaysView extends BaseView {
    void addCheckoutButton(ButtonItem buttonItem);

    void addDividingLine();

    void addMakeMoreChangesButton(ButtonItem buttonItem);

    void addNoMarginDividingLine();

    void addNumberOfDays(NumberOfDaysItem numberOfDaysItem);

    void addNumberOfDaysDescription(TextItem textItem);

    void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

    void addSelectedTicketPricePerCount(List<PricePerCountItem> list);

    void addTotalModule(TotalModuleItem totalModuleItem);

    String getAccessibilityAgeGroupText(String str);

    ButtonItem getCheckOutButtonItem();

    TotalModuleItem getModificationsTotalItem();

    DayItem getSelectedDayItem();

    void hideButtonLayout();

    void hideErrorBanner();

    void hideLoader();

    void initButtonLayout(String str, String str2);

    void navigateBackToHub();

    void navigateToCheckout(Object obj);

    void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

    void removeCheckoutButton();

    void removeDividingLine();

    void removeMakeMoreChangesButton();

    void removeNoMarginDividingLine();

    void removeSelectedTicketNameAndValidDate();

    void removeSelectedTicketPricePerCount(List<PricePerCountItem> list);

    void removeTotalModule();

    void showButtonLayout(boolean z);

    void showErrorBanner(Throwable th);

    void showErrorBannerWithCustomMessage(String str, String str2);

    void showLoader();

    void updateCheckoutButton(boolean z, String str);

    void updateCheckoutButtonText(String str);

    void updateDaysRemainingStickyBar(int i, boolean z);

    void updateMakeMoreChangesButton(boolean z);

    void updateSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

    void updateSelectedTicketPricePerCount(List<PricePerCountItem> list);

    void updateTotalModule(TotalModuleItem totalModuleItem);
}
