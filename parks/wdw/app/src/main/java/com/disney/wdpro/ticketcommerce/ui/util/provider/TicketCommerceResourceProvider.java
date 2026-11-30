package com.disney.wdpro.ticketcommerce.ui.util.provider;

import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;

/* JADX INFO: loaded from: classes28.dex */
public interface TicketCommerceResourceProvider {
    String provideAccessibilitySubtotalDisclaimerText();

    String provideAddOptionsTitle();

    String provideAgeGroupText(AgeGroup ageGroup);

    String provideBuyTicketUrl();

    String provideCalendarDrawerPricePerDay(String str, String str2);

    String provideCalendarDrawerPricePerTicket(String str, AgeGroup ageGroup);

    String provideCalendarDrawerTicketDates(int i, String str, String str2);

    String provideCurrentSelectionCountAccessibilityText(int i, String str);

    String provideCurrentSelectionPricePerCountAccessibilityText(int i, String str, String str2);

    String provideCurrentSelectionValidDateCustomizationScreen(String str);

    String provideCurrentSelectionValidDatesCustomizationScreen(int i, String str, String str2);

    String provideDisplayAlertPartyMixMaxTicketTitle(int i);

    String provideFromText();

    String provideImportantDetailsScreenTitle();

    String provideLabelSeparator();

    String provideLineSeparator();

    String providePartyMixSectionDescription();

    String providePartyMixSectionTitle();

    String provideSalesAffiliationCTADetail();

    String provideSalesAffiliationCTAResidence();

    String provideSeeImportantDetailsText();

    String provideSelectNumberOfDays(int i, int i2, int i3);

    String provideSelectedDateText(String str);

    String provideStartFromPriceForParkSelection(String str);

    String provideSubtotalAccessibilityText(String str, String str2);

    String provideSubtotalDisclaimers();

    String provideTicketAgeGroupText(AgeGroup ageGroup);

    String provideUpdateButtonUrl();

    String provideUpgradeYourTicketTitle();

    String provideUpsellPricingDescription(String str);
}
