package com.disney.wdpro.ticketcommerce.mvp.views;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.HubModuleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItemList;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;

/* JADX INFO: loaded from: classes28.dex */
public interface HubView extends BaseView {
    void addAnnualPassesModule(HubModuleItem hubModuleItem);

    void addChangeForPartyModule(PartyMemberItemList partyMemberItemList);

    void addChangeParkDividingLine();

    void addChangeParkModule(HubModuleItem hubModuleItem);

    void addCheckoutButton(ButtonItem buttonItem);

    void addDividingLine();

    void addDividingLineSubTotalModule();

    void addImportantInformation(ImportantInformationSectionItem importantInformationSectionItem);

    void addNoMarginDividingLine();

    void addNumberOfDaysModule(HubModuleItem hubModuleItem);

    void addTicketTypeModule(HubModuleItem hubModuleItem);

    void addTotalModule(TotalModuleItem totalModuleItem);

    void addUndoChangesButton(ButtonItem buttonItem);

    void addValidTicketDatesModule(HubModuleItem hubModuleItem);

    void addWarningText(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

    HubModuleItem getChangeParkModule();

    void hideLoader();

    void navigateToAnnualPasses(IntentNavigationEntry intentNavigationEntry);

    void navigateToChangeDates(ModsDataContainer modsDataContainer, boolean z);

    void navigateToChangeNumberOfDays(ModsDataContainer modsDataContainer);

    void navigateToChangePark(ModsDataContainer modsDataContainer, String str);

    void navigateToCheckout(Object obj);

    void navigateToEditTicketType(ModsDataContainer modsDataContainer);

    void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

    void removeChangeParkDividingLine();

    void removeChangeParkModule();

    void scrollToLastPosition();

    void showErrorBanner(Throwable th);

    void showErrorBannerWithCustomMessage(String str, String str2);

    void showLoader();

    void updateCheckoutButton(boolean z);

    void updateDaysRemainingStickyBar(boolean z);

    void updateUndoChangesButton(boolean z);
}
