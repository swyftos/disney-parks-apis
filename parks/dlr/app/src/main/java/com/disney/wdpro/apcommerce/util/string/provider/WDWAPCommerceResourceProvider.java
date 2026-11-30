package com.disney.wdpro.apcommerce.util.string.provider;

import android.content.Context;
import com.disney.wdpro.apcommerce.R;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class WDWAPCommerceResourceProvider extends BaseAPCommerceResourceProvider {
    public WDWAPCommerceResourceProvider(Context context) {
        super(context);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideAnnualPassIconResId() {
        return R.drawable.buy_annual_pass_wdw;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public String provideBlockoutTermsAndConditionsText() {
        return this.context.getString(R.string.wdw_blockout_calendar_tv_disclaimer);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideChangePassHeaderTitleTextResId() {
        return R.string.wdw_ap_change_pass_screen_title;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideChangePassUpgradeHeaderTitleTextResId() {
        return R.string.wdw_ap_upgrade_change_pass_screen_title;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideEligiblePassesTitleResId() {
        return R.string.ap_commerce_eligible_passes;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public String provideEmptyStateText() {
        return this.context.getString(R.string.wdw_ap_renew_landing_empty_state_description);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public String provideFullPaymentDescriptionText() {
        return this.context.getString(R.string.ap_label_total_excl_tax);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public String provideLinkPassButtonText() {
        return this.context.getString(R.string.wdw_button_add_a_pass);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideLinkPassButtonTextResId() {
        return R.string.wdw_button_add_a_pass;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideMonthlyPaymentResidentCheckBoxTextResId() {
        return R.string.ap_florida_resident;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideNumberOfPassesDescpription() {
        return R.string.label_child_under_three_dont_need_pass;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideNumberOfPassesTitle() {
        return R.string.title_select_pass_number;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public String providePassHeaderDescription() {
        return this.context.getString(R.string.ap_sales_select_pass_header_description_wdw);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int providePassesPurchaseTitleResId() {
        return R.string.ap_commerce_passes_purchase;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public String provideRenewLandingHeaderDescription() {
        return this.context.getString(R.string.wdw_ap_renew_landing_loading_header_description);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public String provideRenewLaterDescriptionText() {
        return this.context.getString(R.string.wdw_ap_renew_landing_passes_to_renew_later_description);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideRenewLaterSectionTextResId() {
        return R.plurals.wdw_ap_renew_landing_passes_to_renew_later;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public String provideSavingsDisclaimer() {
        return this.context.getString(R.string.ap_commerce_savings_disclaimer_wdw);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public String provideSelectPaymentOptionHeaderTitle() {
        return this.context.getString(R.string.ap_pass_details_title);
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideSelectedSectionTextResId() {
        return R.plurals.wdw_ap_renew_landing_selected_passes_section;
    }

    @Override // com.disney.wdpro.apcommerce.util.string.provider.BaseAPCommerceResourceProvider, com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider
    public int provideUnselectedSectionTextResId() {
        return R.string.wdw_ap_renew_landing_unselected_passes_section;
    }
}
