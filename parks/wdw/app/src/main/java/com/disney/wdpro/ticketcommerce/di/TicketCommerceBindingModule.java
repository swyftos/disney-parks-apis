package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.activities.ModificationsActivity;
import com.disney.wdpro.ticketcommerce.ui.activities.TicketSalesActivity;
import com.disney.wdpro.ticketcommerce.ui.fragments.BlockoutCalendarFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeNumberOfDaysFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeParkFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.InformationFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.KPricingModalFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.ModificationsBaseFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceUpdateFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketModsDownFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketModsUpdateFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketSalesDownFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketSalesUpdateFragment;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule {
    abstract BlockoutCalendarFragment contributeBlockoutCalendarFragment();

    abstract ChangeDatesFragment contributeChangeDatesFragment();

    abstract ChangeNumberOfDaysFragment contributeChangeNumberOfDaysFragment();

    abstract ChangeParkFragment contributeChangeParkFragment();

    abstract ChangeTicketTypeFragment contributeChangeTicketTypeFragment();

    abstract HubFragment contributeHubFragment();

    abstract InformationFragment contributeInformationFragment();

    abstract KPricingModalFragment contributeKPricingModalFragment();

    abstract KTicketConfigurationFragment contributeKTicketConfigurationFragment();

    abstract ModificationsActivity contributeModificationsActivity();

    abstract ModificationsBaseFragment contributeModificationsBaseFragment();

    abstract PartySelectFragment contributePartySelectFragment();

    abstract SalesFragment contributeSalesFragment();

    abstract TicketCommerceBaseFragment contributeTicketCommerceBaseFragment();

    abstract TicketCommerceDownFragment contributeTicketCommerceDownFragment();

    abstract TicketCommerceUpdateFragment contributeTicketCommerceUpdateFragment();

    abstract TicketModsDownFragment contributeTicketModsDownFragment();

    abstract TicketModsUpdateFragment contributeTicketModsUpdateFragment();

    abstract TicketSalesActivity contributeTicketSalesActivity();

    abstract TicketSalesDownFragment contributeTicketSalesDownFragment();

    abstract TicketSalesUpdateFragment contributeTicketSalesUpdateFragment();
}
