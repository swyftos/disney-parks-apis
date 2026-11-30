package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class CMSContent implements Serializable {
    private BlockoutConfigurationCMSContent blockoutConfiguration;
    private ThemeParkCMSContent themeParkCmsContent;
    private TicketConfigurationCMSContent ticketConfiguration;
    private TicketConfirmPurchaseCMSContent ticketConfirmPurchase;
    private TicketConfirmationCMSContent ticketConfirmation;
    private TicketCustomizationCMSContent ticketCustomization;
    private TicketListingCMSContent ticketListing;
    private TicketLowestPriceCMSContent ticketLowestPrice;

    public CMSContent(TicketListingCMSContent ticketListingCMSContent, TicketConfigurationCMSContent ticketConfigurationCMSContent, TicketCustomizationCMSContent ticketCustomizationCMSContent, TicketLowestPriceCMSContent ticketLowestPriceCMSContent, TicketConfirmPurchaseCMSContent ticketConfirmPurchaseCMSContent, TicketConfirmationCMSContent ticketConfirmationCMSContent, BlockoutConfigurationCMSContent blockoutConfigurationCMSContent, ThemeParkCMSContent themeParkCMSContent) {
        this.ticketConfiguration = ticketConfigurationCMSContent;
        this.ticketListing = ticketListingCMSContent;
        this.ticketCustomization = ticketCustomizationCMSContent;
        this.ticketLowestPrice = ticketLowestPriceCMSContent;
        this.ticketConfirmPurchase = ticketConfirmPurchaseCMSContent;
        this.ticketConfirmation = ticketConfirmationCMSContent;
        this.blockoutConfiguration = blockoutConfigurationCMSContent;
        this.themeParkCmsContent = themeParkCMSContent;
    }

    private static void checkCMSContent(com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.CMSContent cMSContent) throws Exception {
        com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.CMSContent.TicketListing ticketListing = cMSContent.getTicketListing();
        com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.CMSContent.TicketConfiguration ticketConfiguration = cMSContent.getTicketConfiguration();
        com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.CMSContent.TicketCustomization ticketCustomization = cMSContent.getTicketCustomization();
        com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.CMSContent.TicketConfirmPurchase ticketConfirmPurchase = cMSContent.getTicketConfirmPurchase();
        com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.CMSContent.TicketConfirmation ticketConfirmation = cMSContent.getTicketConfirmation();
        com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.CMSContent.TicketLowestPrice ticketLowestPrice = cMSContent.getTicketLowestPrice();
        if (y.b(ticketListing.getTitle()) || !ticketListing.getDescriptions().d() || com.disney.wdpro.commons.utils.d.a((Collection) ticketListing.getDescriptions().c()) || y.b(ticketConfiguration.getTitle()) || y.b(ticketConfiguration.getButton()) || y.b(ticketCustomization.getTitle()) || y.b(ticketCustomization.getButton()) || y.b(ticketConfirmPurchase.getTitle()) || y.b(ticketConfirmPurchase.getButton()) || y.b(ticketConfirmation.getTitle()) || y.b(ticketLowestPrice.getTitle())) {
            throw new StreamCorruptedException("Missing CMS content");
        }
    }

    public static CMSContent parseCMSContent(com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.CMSContent cMSContent, DescriptionInteractor descriptionInteractor) throws Exception {
        checkCMSContent(cMSContent);
        return new CMSContent(new TicketListingCMSContent(cMSContent.getTicketListing().getTitle(), descriptionInteractor.buildListingDescription((List) cMSContent.getTicketListing().getDescriptions().c())), new TicketConfigurationCMSContent(cMSContent.getTicketConfiguration().getTitle(), cMSContent.getTicketConfiguration().getButton(), cMSContent.getTicketConfiguration().getValidityDatesDisclaimer()), new TicketCustomizationCMSContent(cMSContent.getTicketCustomization().getTitle(), cMSContent.getTicketCustomization().getButton(), cMSContent.getTicketCustomization().getFlexCurrentSelection(), cMSContent.getTicketCustomization().getZeroPriceFlexDescriptions() != null ? cMSContent.getTicketCustomization().getZeroPriceFlexDescriptions().getDescriptionsList() : q1.i()), new TicketLowestPriceCMSContent(cMSContent.getTicketLowestPrice().getTitle(), cMSContent.getTicketLowestPrice().getDescription()), new TicketConfirmPurchaseCMSContent(cMSContent.getTicketConfirmPurchase().getTitle(), cMSContent.getTicketConfirmPurchase().getButton()), new TicketConfirmationCMSContent(cMSContent.getTicketConfirmation().getTitle()), cMSContent.getBlockoutConfiguration() != null ? new BlockoutConfigurationCMSContent(cMSContent.getBlockoutConfiguration().getBlockoutNotificationTitle(), cMSContent.getBlockoutConfiguration().getBlockoutNotificationDescription(), cMSContent.getBlockoutConfiguration().getBlockoutNotificationUrl(), cMSContent.getBlockoutConfiguration().getBlockoutNotificationButtonText(), cMSContent.getBlockoutConfiguration().getBlockoutCalendarDatesNotAvailableNotice(), cMSContent.getBlockoutConfiguration().getBlockoutCalendarDatesNotAvailableMessage(), cMSContent.getBlockoutConfiguration().getBlockoutCalendarDatesNotAvailableHeader()) : null, cMSContent.getThemeParkSelection() != null ? new ThemeParkCMSContent(cMSContent.getThemeParkSelection().getTitle(), cMSContent.getThemeParkSelection().getSubTitle()) : null);
    }

    public BlockoutConfigurationCMSContent getBlockoutConfiguration() {
        return this.blockoutConfiguration;
    }

    public ThemeParkCMSContent getThemeParkCmsContent() {
        return this.themeParkCmsContent;
    }

    public TicketConfigurationCMSContent getTicketConfiguration() {
        return this.ticketConfiguration;
    }

    public TicketConfirmPurchaseCMSContent getTicketConfirmPurchase() {
        return this.ticketConfirmPurchase;
    }

    public TicketConfirmationCMSContent getTicketConfirmation() {
        return this.ticketConfirmation;
    }

    public TicketCustomizationCMSContent getTicketCustomization() {
        return this.ticketCustomization;
    }

    public TicketListingCMSContent getTicketListing() {
        return this.ticketListing;
    }

    public TicketLowestPriceCMSContent getTicketLowestPrice() {
        return this.ticketLowestPrice;
    }
}
