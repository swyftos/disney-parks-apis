package com.disney.wdpro.ticketcommerce.ui.util.provider;

import android.content.Context;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;

/* JADX INFO: loaded from: classes28.dex */
public abstract class BaseTicketCommerceResourceProvider implements TicketCommerceResourceProvider {
    protected Context context;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketcommerce.ui.util.provider.BaseTicketCommerceResourceProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            $SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup = iArr;
            try {
                iArr[AgeGroup.CHILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup[AgeGroup.ADULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    protected BaseTicketCommerceResourceProvider(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideAccessibilitySubtotalDisclaimerText() {
        return this.context.getString(R.string.accessibility_subtotal_disclaimer);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideAddOptionsTitle() {
        return this.context.getString(R.string.ticket_sales_add_options_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideAgeGroupText(AgeGroup ageGroup) {
        return AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup[ageGroup.ordinal()] != 1 ? this.context.getString(R.string.adult_age_group_text) : this.context.getString(R.string.child_age_group_text);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideBuyTicketUrl() {
        return this.context.getString(R.string.ticket_commerce_update_buy_ticket_link);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideCalendarDrawerPricePerDay(String str, String str2) {
        return this.context.getString(R.string.ticket_configure_calendar_drawer_price_per_day, str, str2);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideCalendarDrawerPricePerTicket(String str, AgeGroup ageGroup) {
        return this.context.getString(R.string.ticket_configure_calendar_drawer_price_per_ticket, str, provideAgeGroupText(ageGroup));
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideCalendarDrawerTicketDates(int i, String str, String str2) {
        return (str2 == null || str.compareTo(str2) == 0) ? provideCurrentSelectionValidDateCustomizationScreen(str) : provideCurrentSelectionValidDatesCustomizationScreen(i, str, str2);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideCurrentSelectionCountAccessibilityText(int i, String str) {
        return this.context.getResources().getQuantityString(R.plurals.accessibility_tickets_for_copy, i, Integer.valueOf(i), str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideCurrentSelectionPricePerCountAccessibilityText(int i, String str, String str2) {
        return this.context.getResources().getQuantityString(R.plurals.accessibility_ticket_sales_current_selections, i, Integer.valueOf(i), str, str2);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideCurrentSelectionValidDateCustomizationScreen(String str) {
        return this.context.getResources().getString(R.string.ticket_sales_current_selections_valid_date_customization_screen, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideCurrentSelectionValidDatesCustomizationScreen(int i, String str, String str2) {
        return this.context.getResources().getString(i > 1 ? R.string.ticket_sales_current_selections_valid_dates_customization_screen : R.string.ticket_sales_current_selections_valid_date_customization_screen_1_day, Integer.valueOf(i), str, str2);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideDisplayAlertPartyMixMaxTicketTitle(int i) {
        return this.context.getString(R.string.display_alert_party_mix_max_ticket_title, Integer.valueOf(i));
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideFromText() {
        return this.context.getString(R.string.ticket_sales_from_text);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideImportantDetailsScreenTitle() {
        return this.context.getString(R.string.ticket_sales_important_details_screen_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideLabelSeparator() {
        return this.context.getString(R.string.accessibility_label_separator);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideLineSeparator() {
        return this.context.getString(R.string.accessibility_line_separator);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String providePartyMixSectionDescription() {
        return this.context.getString(R.string.ticket_sales_configure_tickets_party_mix_description);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String providePartyMixSectionTitle() {
        return this.context.getString(R.string.ticket_sales_configure_tickets_party_mix_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideSalesAffiliationCTADetail() {
        return this.context.getString(R.string.ticket_sales_affiliation_cta_additional_tickets);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideSalesAffiliationCTAResidence() {
        return this.context.getString(R.string.ticket_sales_affiliation_cta_florida_resident);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideSeeImportantDetailsText() {
        return this.context.getString(R.string.see_important_details);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideSelectNumberOfDays(int i, int i2, int i3) {
        return this.context.getResources().getQuantityString(R.plurals.accessibility_select_number_of_days, i, Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideSelectedDateText(String str) {
        return this.context.getString(R.string.ticket_configure_selected_date_text, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideStartFromPriceForParkSelection(String str) {
        return this.context.getString(R.string.ticket_sales_park_selection_starting_from_price, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideSubtotalAccessibilityText(String str, String str2) {
        return this.context.getString(R.string.accessibility_current_selection_subtotal, str, str2);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideSubtotalDisclaimers() {
        return this.context.getString(R.string.subtotal_disclaimer);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideTicketAgeGroupText(AgeGroup ageGroup) {
        return this.context.getString(R.string.ticket_sales_age_group_from_label, provideAgeGroupText(ageGroup));
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideUpdateButtonUrl() {
        return this.context.getString(R.string.ticket_commerce_updat_button_link);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideUpgradeYourTicketTitle() {
        return this.context.getString(R.string.ticket_sales_upgrade_your_ticket_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider
    public String provideUpsellPricingDescription(String str) {
        return this.context.getString(R.string.ticket_sales_upsell_pricing_description, str);
    }
}
