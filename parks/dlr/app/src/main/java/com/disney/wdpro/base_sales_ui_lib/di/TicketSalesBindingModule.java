package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity;
import com.disney.wdpro.base_sales_ui_lib.activities.TicketSalesActivity;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BasePartyMixFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.ProgressDialogFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesAboutFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesDownFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesPartyMixFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesSpannableAboutFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesTermsAndConditionsFragment;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule {
    abstract BaseConfirmationFragment contributeBaseConfirmationFragment();

    abstract BaseOrderSummaryFragment contributeBaseOrderSummaryFragment();

    abstract BasePartyMixFragment contributeBasePartyMixFragment();

    abstract BaseSalesDownFragment contributeBaseSalesDownFragment();

    abstract BaseSelectionFragment contributeBaseSelectionFragment();

    abstract ProgressDialogFragment contributeProgressDialogFragment();

    abstract SalesActivity contributeSalesActivity();

    abstract SalesBaseActivity contributeSalesBaseActivity();

    abstract SalesBaseFragment contributeSalesBaseFragment();

    abstract TicketSalesAboutFragment contributeTicketSalesAboutFragment();

    abstract TicketSalesActivity contributeTicketSalesActivity();

    abstract TicketSalesDownFragment contributeTicketSalesDownFragment();

    abstract TicketSalesPartyMixFragment contributeTicketSalesPartyMixFragment();

    abstract TicketSalesSpannableAboutFragment contributeTicketSalesSpannableAboutFragment();

    abstract TicketSalesTermsAndConditionsFragment contributeTicketSalesTermsAndConditionsFragment();
}
