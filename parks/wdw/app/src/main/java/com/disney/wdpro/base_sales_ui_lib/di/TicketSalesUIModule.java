package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.ProgressDialogFragment;
import com.disney.wdpro.base_sales_ui_lib.manager.CMSTicketSalesManager;
import com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager;
import com.disney.wdpro.base_sales_ui_lib.manager.ProfileManagerImpl;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManagerImpl;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesAboutFragmentDataManager;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesAboutFragmentDataManagerImpl;
import com.disney.wdpro.base_sales_ui_lib.message_controller.BannerMessageControllerBuilder;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageControllerBuilder;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageControllerBuilderFactory;
import com.disney.wdpro.base_sales_ui_lib.model.cms.CMSTicketSalesManagerImpl;
import com.disney.wdpro.base_sales_ui_lib.model.cms.TicketSalesCMSApiClient;
import com.disney.wdpro.base_sales_ui_lib.model.cms.TicketSalesCMSApiClientImpl;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManagerImpl;
import com.disney.wdpro.base_sales_ui_lib.utils.AdobeTargetUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes34.dex */
public class TicketSalesUIModule {
    @Singleton
    AdobeTargetUtils getAdobeTargetUtils() {
        return new AdobeTargetUtils();
    }

    @Singleton
    protected CMSTicketSalesManager provideCMSTicketSalesManager(ProxyFactory proxyFactory, CMSTicketSalesManagerImpl cMSTicketSalesManagerImpl) {
        return (CMSTicketSalesManager) proxyFactory.createProxy(cMSTicketSalesManagerImpl);
    }

    @Singleton
    MessageControllerBuilderFactory provideMessageControllerBuilderFactory() {
        return new MessageControllerBuilderFactory() { // from class: com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIModule.1
            @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageControllerBuilderFactory
            public MessageControllerBuilder getMessageControllerBuilder() {
                return new BannerMessageControllerBuilder();
            }
        };
    }

    @Singleton
    ProfileManager provideProfileManager(ProxyFactory proxyFactory, ProfileManagerImpl profileManagerImpl) {
        return (ProfileManager) proxyFactory.createProxy(profileManagerImpl);
    }

    ProgressDialogFragment.ProgressDialogManager provideProgressDialogManager() {
        return new ProgressDialogFragment.ProgressDialogManager();
    }

    @Singleton
    ResidentOfferManager provideResidentOfferManager(com.disney.wdpro.profile_ui.manager.ProfileManager profileManager, AuthenticationManager authenticationManager, RemoteConfiguration remoteConfiguration, a aVar) {
        return new ResidentOfferManagerImpl(profileManager, authenticationManager, remoteConfiguration, aVar);
    }

    @Singleton
    TicketSalesAboutFragmentDataManager provideTicketSalesAboutFragmentManager(ProxyFactory proxyFactory, TicketSalesAboutFragmentDataManagerImpl ticketSalesAboutFragmentDataManagerImpl) {
        return (TicketSalesAboutFragmentDataManager) proxyFactory.createProxy(ticketSalesAboutFragmentDataManagerImpl);
    }

    TicketSalesCMSApiClient provideTicketSalesCMSApiClient(ProxyFactory proxyFactory, TicketSalesCMSApiClientImpl ticketSalesCMSApiClientImpl) {
        return (TicketSalesCMSApiClient) proxyFactory.createProxy(ticketSalesCMSApiClientImpl);
    }

    @Singleton
    TicketSalesConfigManager provideTicketSalesConfigManager(TicketSalesConfigManagerImpl ticketSalesConfigManagerImpl) {
        return ticketSalesConfigManagerImpl;
    }
}
