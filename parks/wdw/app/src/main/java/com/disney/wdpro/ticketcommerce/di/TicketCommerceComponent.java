package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.commercecheckout.ui.fragments.ImportantDetailsFragment;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CreateTicketOrderInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor;
import com.disney.wdpro.ticketcommerce.mvp.presenters.BlockoutCalendarPresenter;
import com.disney.wdpro.ticketcommerce.mvp.presenters.ChangeParkPresenter;
import com.disney.wdpro.ticketcommerce.mvp.presenters.ChangeTicketTypePresenter;
import com.disney.wdpro.ticketcommerce.mvp.presenters.HubPresenter;
import com.disney.wdpro.ticketcommerce.mvp.presenters.InformationPresenter;
import com.disney.wdpro.ticketcommerce.mvp.presenters.KConfigureTicketsPresenter;
import com.disney.wdpro.ticketcommerce.mvp.presenters.KPricingModalPresenter;
import com.disney.wdpro.ticketcommerce.mvp.presenters.PartySelectPresenter;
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
import com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceUpdateFragment;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;

/* JADX INFO: loaded from: classes28.dex */
public interface TicketCommerceComponent {
    CalendarInteractor getCalendarInteractor();

    ConfigureTicketsInteractor getConfigureTicketsInteractor();

    CreateTicketOrderInteractor getCreateTicketOrderInteractor();

    KConfigureTicketsInteractor getKConfigureTicketsInteractor();

    ModificationsResourceProvider getModificationsResourceProvider();

    TicketCommerceResourceProvider getTicketCommerceResourceProvider();

    TicketSalesInteractor getTicketSalesDataManager();

    void inject(ImportantDetailsFragment importantDetailsFragment);

    void inject(BlockoutCalendarPresenter blockoutCalendarPresenter);

    void inject(ChangeParkPresenter changeParkPresenter);

    void inject(ChangeTicketTypePresenter changeTicketTypePresenter);

    void inject(HubPresenter hubPresenter);

    void inject(InformationPresenter informationPresenter);

    void inject(KConfigureTicketsPresenter kConfigureTicketsPresenter);

    void inject(KPricingModalPresenter kPricingModalPresenter);

    void inject(PartySelectPresenter partySelectPresenter);

    void inject(ModificationsActivity modificationsActivity);

    void inject(TicketSalesActivity ticketSalesActivity);

    void inject(BlockoutCalendarFragment blockoutCalendarFragment);

    void inject(ChangeDatesFragment changeDatesFragment);

    void inject(ChangeNumberOfDaysFragment changeNumberOfDaysFragment);

    void inject(ChangeParkFragment changeParkFragment);

    void inject(ChangeTicketTypeFragment changeTicketTypeFragment);

    void inject(HubFragment hubFragment);

    void inject(InformationFragment informationFragment);

    void inject(KPricingModalFragment kPricingModalFragment);

    void inject(KTicketConfigurationFragment kTicketConfigurationFragment);

    void inject(PartySelectFragment partySelectFragment);

    void inject(TicketCommerceBaseFragment ticketCommerceBaseFragment);

    void inject(TicketCommerceDownFragment ticketCommerceDownFragment);

    void inject(TicketCommerceUpdateFragment ticketCommerceUpdateFragment);
}
