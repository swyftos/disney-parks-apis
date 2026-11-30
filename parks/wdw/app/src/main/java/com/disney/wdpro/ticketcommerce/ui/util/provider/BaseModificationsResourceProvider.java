package com.disney.wdpro.ticketcommerce.ui.util.provider;

import android.content.Context;
import com.disney.wdpro.ticketcommerce.R;

/* JADX INFO: loaded from: classes28.dex */
public abstract class BaseModificationsResourceProvider implements ModificationsResourceProvider {
    protected Context context;

    protected BaseModificationsResourceProvider(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getAnnualPassesHubIcon() {
        return this.context.getString(R.string.icon_wdw_annual_passes);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeDateHubIcon() {
        return this.context.getString(R.string.icon_calendar_month);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeDatesDescription() {
        return this.context.getString(R.string.modifications_change_dates_description);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeDatesFlexibleCurrentSelectionsDescription(String str) {
        return this.context.getString(R.string.modifications_change_dates_flexible_current_selections_description, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeDatesFlexibleDatesOptionDescription(String str) {
        return this.context.getString(R.string.modifications_change_dates_flexible_dates_option_description, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeDatesFlexibleDatesOptionTitle() {
        return this.context.getString(R.string.modifications_change_dates_flexible_dates_option_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeDaysHubIcon() {
        return this.context.getString(R.string.modifications_hub_module_change_days_icon);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeNumberOfDaysDescription() {
        return this.context.getString(R.string.modifications_change_number_of_days_description);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeParkHubIcon() {
        return this.context.getString(R.string.icon_disney_park_generic_castle);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeParkModuleTitle() {
        return this.context.getString(R.string.change_park_module_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getChangeTicketTypeHubIcon() {
        return this.context.getString(R.string.icon_tickets);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getContinueButtonText() {
        return this.context.getString(R.string.ticket_sales_label_continue);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getDaysRemainingForSingleDay() {
        return this.context.getString(R.string.upgrades_admission_single_day);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getDaysRemainingMultiDayFormatter() {
        return this.context.getString(R.string.upgrades_admission_multi_day);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getEditTicketTypeTitle() {
        return this.context.getString(R.string.modifications_edit_ticket_type_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getGamma2020ErrorMessage(String str, int i) {
        return this.context.getString(R.string.gamma_2020_error_message, str, String.valueOf(i));
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getGamma2020ErrorTitle() {
        return this.context.getString(R.string.calendar_error_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getHubCurrentProductPrefix() {
        return this.context.getString(R.string.modifications_hub_screen_current_product_prefix);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getHubNumberOfDaysModifiedText(int i) {
        return this.context.getString(R.string.modifications_hub_module_days_modified, Integer.valueOf(i));
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getHubOneDayTicketDateText(String str) {
        return this.context.getString(R.string.modifications_hub_valid_one_day_ticket_date, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getHubPreviousProductPrefix() {
        return this.context.getString(R.string.modifications_hub_screen_previous_product_prefix);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getHubScreenTitle() {
        return this.context.getString(R.string.modifications_hub_screen_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getHubWarningText() {
        return this.context.getString(R.string.modifications_hub_screen_warning);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getMaxPartySizeExceededText(int i) {
        return this.context.getString(R.string.party_select_party_size_disclaimer, Integer.valueOf(i));
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getNoTicketSelectedText() {
        return this.context.getString(R.string.party_select_no_ticket_selected);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getNoTicketSelectedTitle() {
        return this.context.getString(R.string.party_select_no_ticket_selected_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getNumberOfDaysModuleTitle() {
        return this.context.getString(R.string.modifications_hub_module_number_of_days_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getOriginalTicketSelectedText() {
        return this.context.getString(R.string.modifications_change_dates_original_ticket);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getParkDescription() {
        return this.context.getString(R.string.modifications_park_description);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getPartySelectScreenTitle() {
        return this.context.getString(R.string.modifications_party_select_screen_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getPartySelectTicketName() {
        return this.context.getString(R.string.party_select_ticket_name);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getPartySelectValidDate() {
        return this.context.getString(R.string.party_select_ticket_valid_dates);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getPencilDisabledIcon() {
        return this.context.getString(R.string.icon_guest_entered_schedule_item);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getPencilEnabledIcon() {
        return this.context.getString(R.string.icon_guest_entered_schedule_item);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getPreviousNumberOfDaysSelectionText(String str) {
        return this.context.getString(R.string.modifications_hub_module_previous_selection, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getRemainingAfterPurchaseText() {
        return this.context.getString(R.string.upgrades_remaining_after_purchase);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getRemainingBeforePurchaseText() {
        return this.context.getString(R.string.upgrades_remaining);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getRemoveButtonIcon() {
        return this.context.getString(R.string.icon_close_button);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getRequestedChangeText() {
        return this.context.getString(R.string.modifications_change_dates_requested_change);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getTicketSelectedTitle(int i) {
        return this.context.getString(R.string.party_select_ticket_selected_title, Integer.valueOf(i));
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getTicketTypeModuleTitle() {
        return this.context.getString(R.string.modifications_hub_module_ticket_type_title);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getTicketValidDate(int i, String str, String str2, boolean z) {
        return (i != 1 || (!z && str.equals(str2))) ? this.context.getResources().getQuantityString(R.plurals.modifications_ticket_valid_date, i, str, str2, Integer.valueOf(i)) : this.context.getResources().getString(R.string.modifications_ticket_single_day_php_valid_dates, str, str2);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public int getUnselectedGuestSectionTextResId() {
        return R.string.party_select_unselected_guest_section;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider
    public String getValidTicketModuleTitle() {
        return this.context.getString(R.string.modifications_hub_module_valid_ticket_dates_title);
    }
}
