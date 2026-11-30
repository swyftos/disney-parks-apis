package com.disney.wdpro.ticketcommerce.mvp.views;

import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarErrorDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.ChangeDatesCalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CheckboxOptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.DisclaimerItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantDetailsTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ChangeDatesView extends BaseView {
    void addCalendar(CalendarItem calendarItem);

    void addCalendarDrawer(ChangeDatesCalendarDrawerItem changeDatesCalendarDrawerItem);

    void addCalendarErrorDrawer(CalendarErrorDrawerItem calendarErrorDrawerItem);

    void addCheckoutButton(ButtonItem buttonItem);

    void addDisclaimer(DisclaimerItem disclaimerItem);

    void addDividingLine();

    void addFlexibleDatesOption(CheckboxOptionItem checkboxOptionItem);

    void addImportantDetailsTitle(ImportantDetailsTitleItem importantDetailsTitleItem);

    void addImportantInformation(ImportantInformationSectionItem importantInformationSectionItem);

    void addMakeMoreChangesButton(ButtonItem buttonItem);

    void addNoMarginDividingLine();

    void addPrice(TotalModuleItem totalModuleItem);

    void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

    void addSelectedTicketPricePerCount(List<PricePerCountItem> list);

    void addSubtitle(TextItem textItem);

    String getAccessibilityAgeGroupText(String str);

    ChangeDatesCalendarDrawerItem getCalendarDrawerItem();

    CalendarErrorDrawerItem getCalendarErrorDrawerItem();

    CalendarItem getCalendarItem();

    ChangeDatesCalendarDrawerItem getChangeDatesCalendarDrawerItem();

    Calendar getDateSelected();

    HeaderTitleAndDescriptionItem getSelectedTicketNameAndValidDateItem();

    TotalModuleItem getTotalModuleItem();

    void hideErrorBanner();

    boolean isFlexDateSelected();

    void navigateBackToHub();

    void navigateToChangeParkSpoke(ModsDataContainer modsDataContainer, String str);

    void navigateToCheckout(Object obj);

    void navigateToImportantDetails(String str, List<ImportantDetails> list);

    void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

    void openLinkOnBrowser(String str);

    void removeCalendarDrawer();

    void removeCalendarErrorDrawer();

    void removeLastDividingLine();

    void removeNoMarginDividingLine();

    void removePrice();

    void removeSelectedTicketNameAndValidDate();

    void removeSelectedTicketPricePerCount();

    void removeViewsBelowCalendar();

    void showCalendarLoading();

    void showErrorBanner(Throwable th);

    void showErrorBannerWithCustomMessage(String str, String str2);

    void updateCalendar();

    void updateCalendarDrawer();

    void updateCalendarErrorDrawer();

    void updateCheckoutButton(boolean z, String str);

    void updateMakeMoreChangesButton(boolean z);

    void updatePrice(TotalModuleItem totalModuleItem);

    void updateSelectedTicketNameAndValidDate();
}
