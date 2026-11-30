package com.disney.wdpro.ticketcommerce.ui.managers;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b \bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00100\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00101\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00102\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00103\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u00064À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "", "getImportantInfoAlert", "", "key", "getPriceSummaryString", "getSelectDateString", "getSelectNumberOfDaysString", "getSelectPartyString", "getSelectTicketTypeString", "getServiceErrorsString", "getTicketDetailsString", "getTicketTypeDetailsMapString", "getTicketTypeTitleMapString", "getUrlsString", "getStopSaleMessageString", "getUnavailableString", "getLowestRateString", "getPartySelectString", "isTicketUpgrade", "", "getHubString", "getChangeDateString", "getChangeNumOfDaysString", "getChangeTicketTypeString", "getChangeTicketTypeViewDetailsModelString", "getChangeGeniePlusString", "getChangeGeniePlusViewDetailsModelString", "getChangeThemeParkString", "getConfirmPurchaseString", "getConfirmationString", "getValidityDatesString", "getBlockoutConfigurationString", "getWillCallString", "getDaysRemainingString", "getIconString", "getNewPriceString", "getNewPriceTemplateString", "getOldPriceString", "getOldPriceTemplateString", "getValidOnSingleDayTemplateString", "getValidOnMultipleDayTemplateString", "getMainTitleString", "getMainDescriptionString", "getSecondaryDescriptionString", "getValidOnSingleDayString", "getValidOnMultiDayString", "getDownPaymentTemplateString", "getMonthlyPaymentTemplateString", "getDeclinePriceChangesString", "getAcceptPriceChangesString", "getBackButtonMessage", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CouchbaseResourceManager {
    @NotNull
    String getAcceptPriceChangesString(@NotNull String key);

    @NotNull
    String getBackButtonMessage(@NotNull String key);

    @NotNull
    String getBlockoutConfigurationString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getChangeDateString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getChangeGeniePlusString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getChangeGeniePlusViewDetailsModelString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getChangeNumOfDaysString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getChangeThemeParkString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getChangeTicketTypeString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getChangeTicketTypeViewDetailsModelString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getConfirmPurchaseString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getConfirmationString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getDaysRemainingString(@NotNull String key);

    @NotNull
    String getDeclinePriceChangesString(@NotNull String key);

    @NotNull
    String getDownPaymentTemplateString(@NotNull String key);

    @NotNull
    String getHubString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getIconString(@NotNull String key);

    @NotNull
    String getImportantInfoAlert(@NotNull String key);

    @NotNull
    String getLowestRateString(@NotNull String key);

    @NotNull
    String getMainDescriptionString(@NotNull String key);

    @NotNull
    String getMainTitleString(@NotNull String key);

    @NotNull
    String getMonthlyPaymentTemplateString(@NotNull String key);

    @NotNull
    String getNewPriceString(@NotNull String key);

    @NotNull
    String getNewPriceTemplateString(@NotNull String key);

    @NotNull
    String getOldPriceString(@NotNull String key);

    @NotNull
    String getOldPriceTemplateString(@NotNull String key);

    @NotNull
    String getPartySelectString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getPriceSummaryString(@NotNull String key);

    @NotNull
    String getSecondaryDescriptionString(@NotNull String key);

    @NotNull
    String getSelectDateString(@NotNull String key);

    @NotNull
    String getSelectNumberOfDaysString(@NotNull String key);

    @NotNull
    String getSelectPartyString(@NotNull String key);

    @NotNull
    String getSelectTicketTypeString(@NotNull String key);

    @NotNull
    String getServiceErrorsString(@NotNull String key);

    @NotNull
    String getStopSaleMessageString(@NotNull String key);

    @NotNull
    String getTicketDetailsString(@NotNull String key);

    @NotNull
    String getTicketTypeDetailsMapString(@NotNull String key);

    @NotNull
    String getTicketTypeTitleMapString(@NotNull String key);

    @NotNull
    String getUnavailableString(@NotNull String key);

    @NotNull
    String getUrlsString(@NotNull String key);

    @NotNull
    String getValidOnMultiDayString(@NotNull String key);

    @NotNull
    String getValidOnMultipleDayTemplateString(@NotNull String key);

    @NotNull
    String getValidOnSingleDayString(@NotNull String key);

    @NotNull
    String getValidOnSingleDayTemplateString(@NotNull String key);

    @NotNull
    String getValidityDatesString(@NotNull String key, boolean isTicketUpgrade);

    @NotNull
    String getWillCallString(@NotNull String key);
}
