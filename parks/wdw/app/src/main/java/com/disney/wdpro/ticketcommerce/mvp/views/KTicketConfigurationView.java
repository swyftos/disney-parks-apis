package com.disney.wdpro.ticketcommerce.mvp.views;

import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarErrorDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ContinueButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.CurrentSelectionSubtotalItem;
import com.disney.wdpro.ticketcommerce.ui.model.DisplayAlertTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderImageItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantDetailsTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KCalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.ProductType;
import com.disney.wdpro.ticketcommerce.ui.model.SubtotalItem;
import com.disney.wdpro.ticketcommerce.ui.model.TaxItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ChangeParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectTicketTypeItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeWithParksItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0012\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\nH&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-H&J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u000200H&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u000203H&J\b\u00104\u001a\u00020\u0003H&J\b\u00105\u001a\u00020\u0003H&J\b\u00106\u001a\u00020\u0003H&J\b\u00107\u001a\u00020\u0003H&J\u0010\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020:H&J\u0010\u0010;\u001a\u00020\u00032\u0006\u00109\u001a\u00020:H&J\u0018\u0010<\u001a\u00020\u00032\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH&J\b\u0010=\u001a\u00020\u0003H&J\b\u0010>\u001a\u00020\u0003H&J\b\u0010?\u001a\u00020\u0003H&J\b\u0010@\u001a\u00020\u0003H&J\b\u0010A\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\u0016\u0010C\u001a\u00020\u00032\f\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\fH&J\u0018\u0010F\u001a\u00020\u00032\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\fH&J\b\u0010G\u001a\u00020\u0003H&J\u0010\u0010H\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010I\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010J\u001a\u00020\u0003H&J\u0012\u0010K\u001a\u00020\u00032\b\u0010L\u001a\u0004\u0018\u000103H&J\u0018\u0010M\u001a\u00020\u00032\u0006\u0010/\u001a\u0002002\u0006\u0010N\u001a\u00020OH&J\u0010\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020RH&J\n\u0010S\u001a\u0004\u0018\u000103H&J\u0010\u0010T\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH&J\u0010\u0010U\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\fH&J\n\u0010V\u001a\u0004\u0018\u00010)H&J\n\u0010W\u001a\u0004\u0018\u000100H&J\n\u0010X\u001a\u0004\u0018\u000103H&J\n\u0010Y\u001a\u0004\u0018\u00010RH&J\n\u0010Z\u001a\u0004\u0018\u00010\nH&J\n\u0010[\u001a\u0004\u0018\u00010\\H&J\n\u0010]\u001a\u0004\u0018\u00010^H&J\n\u0010_\u001a\u0004\u0018\u00010\u0012H&J\u0018\u0010`\u001a\u00020\u00032\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020OH&J\u0010\u0010d\u001a\u00020\u00032\u0006\u0010e\u001a\u00020fH&J\u0010\u0010g\u001a\u00020\u00032\u0006\u0010h\u001a\u00020\\H&J\u0010\u0010i\u001a\u00020\u00032\u0006\u0010j\u001a\u00020^H&J\u0010\u0010k\u001a\u00020\u00032\u0006\u0010l\u001a\u00020mH&J\u0018\u0010n\u001a\u00020\u00032\u0006\u0010o\u001a\u00020\u00122\u0006\u0010p\u001a\u00020\u0012H&J\b\u0010q\u001a\u00020\u0003H&J\b\u0010r\u001a\u00020\u0003H&J\b\u0010s\u001a\u00020\u0003H&J\u0010\u0010t\u001a\u00020\u00032\u0006\u0010u\u001a\u00020vH&J\n\u0010w\u001a\u0004\u0018\u00010:H&J\n\u0010x\u001a\u0004\u0018\u00010yH&J\n\u0010z\u001a\u0004\u0018\u00010{H&J\b\u0010|\u001a\u00020OH&J\n\u0010}\u001a\u0004\u0018\u00010\nH&J\n\u0010~\u001a\u0004\u0018\u00010\nH&J\n\u0010\u007f\u001a\u0004\u0018\u00010vH&J\u000b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001bH&J)\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00122\b\u0010\u0082\u0001\u001a\u00030\u0083\u00012\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\b\u0010\u0085\u0001\u001a\u00030\u0083\u0001H&J-\u0010\u0086\u0001\u001a\u00020\u00032\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\b\u0010\u0088\u0001\u001a\u00030\u0083\u00012\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0012H&J\u0013\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0013\u0010\u008b\u0001\u001a\u00020\u00032\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H&J\f\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H&J\u0013\u0010\u008f\u0001\u001a\u00020\u00032\b\u0010\u0090\u0001\u001a\u00030\u0091\u0001H&J\t\u0010\u0092\u0001\u001a\u00020\u0003H&J\t\u0010\u0093\u0001\u001a\u00020\u0003H&J\t\u0010\u0094\u0001\u001a\u00020\u0003H&J\t\u0010\u0095\u0001\u001a\u00020\u0003H&J\t\u0010\u0096\u0001\u001a\u00020\u0003H&J\t\u0010\u0097\u0001\u001a\u00020\u0003H&J\t\u0010\u0098\u0001\u001a\u00020\u0003H&J\t\u0010\u0099\u0001\u001a\u00020\u0003H&J\f\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0091\u0001H&J\t\u0010\u009b\u0001\u001a\u00020\u0003H&J\t\u0010\u009c\u0001\u001a\u00020\u0003H&J\t\u0010\u009d\u0001\u001a\u00020\u0003H&J\t\u0010\u009e\u0001\u001a\u00020\u0003H&J\t\u0010\u009f\u0001\u001a\u00020\u0003H&J\t\u0010 \u0001\u001a\u00020\u0003H&J\t\u0010¡\u0001\u001a\u00020\u0003H&J\t\u0010¢\u0001\u001a\u00020\u0003H&J\t\u0010£\u0001\u001a\u00020OH&J\u000b\u0010¤\u0001\u001a\u0004\u0018\u00010\nH&J\u0014\u0010¥\u0001\u001a\u0004\u0018\u00010\u00122\u0007\u0010¦\u0001\u001a\u00020\u0012H&J\"\u0010§\u0001\u001a\u00020\u00032\u0007\u0010¨\u0001\u001a\u00020\u00122\u000e\u0010©\u0001\u001a\t\u0012\u0005\u0012\u00030ª\u00010\fH&J\t\u0010«\u0001\u001a\u00020\u0003H&J\t\u0010¬\u0001\u001a\u00020\u0003H&J\u0013\u0010\u00ad\u0001\u001a\u00020\u00032\b\u0010®\u0001\u001a\u00030¯\u0001H&J\t\u0010°\u0001\u001a\u00020\u0003H&J\t\u0010±\u0001\u001a\u00020\u0003H&J\t\u0010²\u0001\u001a\u00020\u0003H&J\t\u0010³\u0001\u001a\u00020\u0003H&J\n\u0010´\u0001\u001a\u00030\u0083\u0001H&J\t\u0010µ\u0001\u001a\u00020\u0003H&J\t\u0010¶\u0001\u001a\u00020\u0003H&J\u000b\u0010·\u0001\u001a\u0004\u0018\u00010\u0012H&J\u0015\u0010¸\u0001\u001a\u00020\u00032\n\u0010¹\u0001\u001a\u0005\u0018\u00010º\u0001H&J\t\u0010»\u0001\u001a\u00020\u0003H&J\t\u0010¼\u0001\u001a\u00020OH&¨\u0006½\u0001À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/views/KTicketConfigurationView;", "Lcom/disney/wdpro/ticketcommerce/mvp/views/BaseView;", "setSelectedProductType", "", "productType", "Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;", TicketCommerceConstants.AGE_GROUP_OPTION_TYPE, "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", "setPartyMix", "titleAndDescriptionItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;", "partyMixItems", "", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "navigateToSalesDownScreen", "navigateToUpdateAppScreen", "navigateToBrowser", "url", "", "setCalendarTitle", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarTitleAndDescriptionItem;", "removeCalendarTitle", "clearViews", "setTitleAndDescription", "headerTitleAndDescriptionItem", "setImportantInformation", "importantInformation", "Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantInformationSectionItem;", "setNumberOfDays", "numberOfDaysItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/NumberOfDaysItem;", "addParkSelection", "changeParkItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ChangeParkItem;", "addChangeParkDividingLine", "removeViewsAfterParkSelection", "removeChangePark", "addDividingLine", "addNoMarginDividingLine", "addCalendar", "calendarItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;", "addSelectTicketTypeTitleAndDescription", "addSelectTicketTypeInfo", "textItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;", "addSelectTicketTypeWithParks", "ticketTypeWithParks", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;", "addTicketTypes", "selectionTicketTypeItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;", "removeSelectTicketTypeTitleAndDescription", "removeSelectTicketTypeInfo", "removeSelectTicketTypeWithParks", "removeSelectTicketType", "addSubtotal", "subtotalItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/SubtotalItem;", "updateSubtotal", "updatePartyMix", "scrollToCalendarHeader", "scrollToCalendar", "scrollToParkSelectionHeader", "scrollToPartyMix", "scrollToTicketNameAndValidDate", "scrollToSelectTicketType", "setSelectedTicketPricePerCount", "pricePerCountItems", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerCountItem;", "updateSelectedTicketPricePerCount", "updateSelectedTicketNameAndValidDate", "setSelectedTicketNameAndValidDate", "setSelectedTicketTitle", "updateCalendar", "updateTicketTypes", "selectTicketTypeItem", "updateTicketTypeWithParks", "hasParkSelected", "", "addContinueButton", "continueButtonItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/ContinueButtonItem;", "getSelectTicketType", "getPartyMixItems", "getPricePerCountItems", "getCalendarItem", "getTicketTypeWithParks", "getTicketTypes", "getContinueButtonItem", "getCurrentSelectedTitle", "getCalendarDrawerItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;", "getCalendarErrorDrawerItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarErrorDrawerItem;", "getSubtotalDisclaimers", "displayAlertPartyMixMaxTicket", "displayAlertTitleItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/DisplayAlertTitleItem;", "displayAlert", "navigateToConfirmPurchaseScreen", "body", "", "addCalendarDrawer", "calendarDrawerItem", "addCalendarErrorDrawer", "calendarErrorDrawerItem", "showErrorBanner", "throwable", "", "showErrorBannerWithCustomMessage", "title", CouchbaseResourceConstants.MESSAGE, "hideErrorBanner", "updateCalendarDrawer", "updateCalendarErrorDrawer", "addImportantDetailsTitle", "importantDetailsTitleItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantDetailsTitleItem;", "getSubtotalItem", "getSelectedDayItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;", "getSelectedParkItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "keepGuestSelection", "getNumberOfDaysTitleAndDescription", "getChangeParkTitleAndDescription", "getImportantDetailsTitle", "getImportantInformationSectionItem", "getAccessibilitySelectNumberOfDays", "dayListSize", "", "floorDay", "ceilingDay", "showLowestPriceMonthsScreen", "lowestPrices", "numberOfDays", DescriptionInteractorImpl.TYPE_LINK, "getAgeGroupName", "addCurrentSelectionSubtotal", "currentSelectionSubtotalItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/CurrentSelectionSubtotalItem;", "getCurrentSelectionSubtotalItem", "addTax", "taxItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/TaxItem;", "updateCurrentSelectionSubtotal", "updateTax", "removeTax", "removeLastNoMarginDividingLine", "removeCurrentSelectedTitle", "removeSelectedTicketNameAndValidDate", "removeSelectedTicketPricePerCount", "removeContinueButtonItem", "getTaxItem", "removeCurrentSelectionSubtotal", "removeLastDividingLine", "removeCalendarDrawer", "removeCalendarErrorDrawer", "removeViewsBelowNumberOfDays", "removeViewsBelowCalendar", "removeViewsBelowTicketTypes", "removeAllViews", "isSelectedTicketPricePerCountAdded", "getSelectedTicketNameAndValidDate", "getAccessibilityAgeGroupText", "ageGroupText", "navigateToImportantDetails", com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants.HEADER, "importantDetailsList", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ImportantDetails;", "showLoader", "hideLoader", "displayImageHeader", "headerImageItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderImageItem;", "showGeneralLoader", "showDefaultLoader", "hideGeneralLoader", "scrollToTop", "getHeaderPlaceholderResource", "showHeader", "setScreenTitle", "getResolution", "setTicketSalesContentData", "ticketSalesContentData", "Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;", "initializeQueueIt", "isAccessibilityOn", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KTicketConfigurationView extends BaseView {
    void addCalendar(@NotNull CalendarItem calendarItem);

    void addCalendarDrawer(@NotNull KCalendarDrawerItem calendarDrawerItem);

    void addCalendarErrorDrawer(@NotNull CalendarErrorDrawerItem calendarErrorDrawerItem);

    void addChangeParkDividingLine();

    void addContinueButton(@NotNull ContinueButtonItem continueButtonItem);

    void addCurrentSelectionSubtotal(@NotNull CurrentSelectionSubtotalItem currentSelectionSubtotalItem);

    void addDividingLine();

    void addImportantDetailsTitle(@NotNull ImportantDetailsTitleItem importantDetailsTitleItem);

    void addNoMarginDividingLine();

    void addParkSelection(@Nullable ChangeParkItem changeParkItem);

    void addSelectTicketTypeInfo(@NotNull TextItem textItem);

    void addSelectTicketTypeTitleAndDescription(@NotNull HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

    void addSelectTicketTypeWithParks(@NotNull TicketTypeWithParksItem ticketTypeWithParks);

    void addSubtotal(@NotNull SubtotalItem subtotalItem);

    void addTax(@NotNull TaxItem taxItem);

    void addTicketTypes(@NotNull SelectTicketTypeItem selectionTicketTypeItem);

    void clearViews();

    void displayAlertPartyMixMaxTicket(@NotNull DisplayAlertTitleItem displayAlertTitleItem, boolean displayAlert);

    void displayImageHeader(@NotNull HeaderImageItem headerImageItem);

    @Nullable
    String getAccessibilityAgeGroupText(@NotNull String ageGroupText);

    @Nullable
    String getAccessibilitySelectNumberOfDays(int dayListSize, int floorDay, int ceilingDay);

    @Nullable
    String getAgeGroupName(@NotNull AgeGroup ageGroup);

    @Nullable
    KCalendarDrawerItem getCalendarDrawerItem();

    @Nullable
    CalendarErrorDrawerItem getCalendarErrorDrawerItem();

    @Nullable
    CalendarItem getCalendarItem();

    @Nullable
    HeaderTitleAndDescriptionItem getChangeParkTitleAndDescription();

    @Nullable
    ContinueButtonItem getContinueButtonItem();

    @Nullable
    HeaderTitleAndDescriptionItem getCurrentSelectedTitle();

    @Nullable
    CurrentSelectionSubtotalItem getCurrentSelectionSubtotalItem();

    int getHeaderPlaceholderResource();

    @Nullable
    ImportantDetailsTitleItem getImportantDetailsTitle();

    @Nullable
    ImportantInformationSectionItem getImportantInformationSectionItem();

    @Nullable
    HeaderTitleAndDescriptionItem getNumberOfDaysTitleAndDescription();

    @Nullable
    List<PartyMixItem> getPartyMixItems();

    @Nullable
    List<PricePerCountItem> getPricePerCountItems();

    @Nullable
    String getResolution();

    @Nullable
    SelectTicketTypeItem getSelectTicketType();

    @Nullable
    DayItem getSelectedDayItem();

    @Nullable
    ParkItem getSelectedParkItem();

    @Nullable
    HeaderTitleAndDescriptionItem getSelectedTicketNameAndValidDate();

    @Nullable
    String getSubtotalDisclaimers();

    @Nullable
    SubtotalItem getSubtotalItem();

    @Nullable
    TaxItem getTaxItem();

    @Nullable
    TicketTypeWithParksItem getTicketTypeWithParks();

    @Nullable
    SelectTicketTypeItem getTicketTypes();

    void hideErrorBanner();

    void hideGeneralLoader();

    void hideLoader();

    void initializeQueueIt();

    boolean isAccessibilityOn();

    boolean isSelectedTicketPricePerCountAdded();

    /* JADX INFO: renamed from: keepGuestSelection */
    boolean getKeepGuestSelection();

    void navigateToBrowser(@Nullable String url);

    void navigateToConfirmPurchaseScreen(@NotNull Object body);

    void navigateToImportantDetails(@NotNull String header, @NotNull List<? extends ImportantDetails> importantDetailsList);

    void navigateToSalesDownScreen();

    void navigateToUpdateAppScreen();

    void removeAllViews();

    void removeCalendarDrawer();

    void removeCalendarErrorDrawer();

    void removeCalendarTitle();

    void removeChangePark();

    void removeContinueButtonItem();

    void removeCurrentSelectedTitle();

    void removeCurrentSelectionSubtotal();

    void removeLastDividingLine();

    void removeLastNoMarginDividingLine();

    void removeSelectTicketType();

    void removeSelectTicketTypeInfo();

    void removeSelectTicketTypeTitleAndDescription();

    void removeSelectTicketTypeWithParks();

    void removeSelectedTicketNameAndValidDate();

    void removeSelectedTicketPricePerCount();

    void removeTax();

    void removeViewsAfterParkSelection();

    void removeViewsBelowCalendar();

    void removeViewsBelowNumberOfDays();

    void removeViewsBelowTicketTypes();

    void scrollToCalendar();

    void scrollToCalendarHeader();

    void scrollToParkSelectionHeader();

    void scrollToPartyMix();

    void scrollToSelectTicketType();

    void scrollToTicketNameAndValidDate();

    void scrollToTop();

    void setCalendarTitle(@NotNull CalendarTitleAndDescriptionItem titleAndDescriptionItem);

    void setImportantInformation(@NotNull ImportantInformationSectionItem importantInformation);

    void setNumberOfDays(@NotNull NumberOfDaysItem numberOfDaysItem);

    void setPartyMix(@NotNull HeaderTitleAndDescriptionItem titleAndDescriptionItem, @NotNull List<? extends PartyMixItem> partyMixItems);

    void setScreenTitle();

    void setSelectedProductType(@NotNull ProductType productType, @NotNull AgeGroup ageGroup);

    void setSelectedTicketNameAndValidDate(@NotNull HeaderTitleAndDescriptionItem titleAndDescriptionItem);

    void setSelectedTicketPricePerCount(@NotNull List<? extends PricePerCountItem> pricePerCountItems);

    void setSelectedTicketTitle(@NotNull HeaderTitleAndDescriptionItem titleAndDescriptionItem);

    void setTicketSalesContentData(@Nullable TicketSalesContentData ticketSalesContentData);

    void setTitleAndDescription(@Nullable HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

    void showDefaultLoader();

    void showErrorBanner(@NotNull Throwable throwable);

    void showErrorBannerWithCustomMessage(@NotNull String title, @NotNull String message);

    void showGeneralLoader();

    void showHeader();

    void showLoader();

    void showLowestPriceMonthsScreen(@NotNull List<String> lowestPrices, int numberOfDays, @Nullable String link);

    void updateCalendar();

    void updateCalendarDrawer();

    void updateCalendarErrorDrawer();

    void updateCurrentSelectionSubtotal();

    void updatePartyMix(@Nullable List<? extends PartyMixItem> partyMixItems);

    void updateSelectedTicketNameAndValidDate();

    void updateSelectedTicketPricePerCount(@Nullable List<? extends PricePerCountItem> pricePerCountItems);

    void updateSubtotal(@NotNull SubtotalItem subtotalItem);

    void updateTax();

    void updateTicketTypeWithParks(@NotNull TicketTypeWithParksItem ticketTypeWithParks, boolean hasParkSelected);

    void updateTicketTypes(@Nullable SelectTicketTypeItem selectTicketTypeItem);
}
