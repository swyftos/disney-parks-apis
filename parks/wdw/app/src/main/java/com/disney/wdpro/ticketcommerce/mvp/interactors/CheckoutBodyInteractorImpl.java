package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInfoHelper;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketSalesDataManagerImpl;
import com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import com.google.common.collect.q1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class CheckoutBodyInteractorImpl extends TicketSalesDataManagerImpl implements CheckoutBodyInteractor {
    private CommerceHybridConfiguration commerceHybridConfiguration;
    private SimpleDateFormat dateParser;
    protected DescriptionInteractor descriptionInteractor;
    protected ImportantDetailsInteractor importantDetailsInteractor;
    protected ProductInfoHelper productInfoHelper;
    private RemoteConfiguration remoteConfiguration;

    public CheckoutBodyInteractorImpl(TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, LexvasApiClient lexvasApiClient, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, ImportantDetailsInteractor importantDetailsInteractor, DescriptionInteractor descriptionInteractor, o oVar, RemoteConfiguration remoteConfiguration, CommerceHybridConfiguration commerceHybridConfiguration) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, lexvasApiClient, ticketSalesScriptletApiClient, oVar);
        this.descriptionInteractor = descriptionInteractor;
        this.importantDetailsInteractor = importantDetailsInteractor;
        this.remoteConfiguration = remoteConfiguration;
        this.commerceHybridConfiguration = commerceHybridConfiguration;
        this.dateParser = new SimpleDateFormat("yyyy-MM-dd");
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CheckoutBodyInteractor
    public TicketOrder buildUnifiedCheckoutBody(ConfigureTicketSelection configureTicketSelection) {
        String str;
        TicketOrder.Item.Configuration configuration;
        ProductInfoHelper productInfoHelper = configureTicketSelection.getProductInfoHelper();
        this.productInfoHelper = productInfoHelper;
        Integer num = null;
        if (productInfoHelper == null) {
            return null;
        }
        String disneyStoreId = this.ticketCommerceConfiguration.getThemePark().getDisneyStoreId();
        new SimpleDateFormat("yyyy-MM-dd");
        ArrayList arrayListI = q1.i();
        String validityStartDate = this.productInfoHelper.getValidityStartDate();
        int i = 1;
        for (PartyMixItem partyMixItem : configureTicketSelection.getPartyMixItemList()) {
            ArrayList arrayListI2 = q1.i();
            String str2 = this.productInfoHelper.isFlex() ? this.productInfoHelper.getProductInstanceMap().get(this.productInfoHelper.getProductInstanceMap().get(partyMixItem.getProductInstanceId())) : this.productInfoHelper.getProductInstanceMap().get(partyMixItem.getProductInstanceId());
            arrayListI2.add(new TicketOrder.Item.PartyMix(partyMixItem.getAgeGroup().getName().toUpperCase(), partyMixItem.getValue(), (List) null, this.productInfoHelper.isPeachEnabled() ? Integer.valueOf(i) : num, this.productInfoHelper.isPeachEnabled() ? new TicketOrder.Item.UnitPrice(partyMixItem.getProductPricing().getTotal().toString(), partyMixItem.getProductPricing().getSubtotal().toString(), partyMixItem.getProductPricing().getTax().toString()) : num));
            i++;
            String validityEndDate = this.productInfoHelper.getValidityEndDate();
            if (this.commerceHybridConfiguration.getUseMock().booleanValue()) {
                str = str2;
                configuration = new TicketOrder.Item.Configuration(validityStartDate, validityEndDate, configureTicketSelection.getSellableProduct().getAffiliationKey(), "theme-park", this.productInfoHelper.getProductName(), Integer.valueOf(configureTicketSelection.getNumberOfDays()), Boolean.valueOf(this.productInfoHelper.isFlex()));
            } else {
                str = str2;
                configuration = new TicketOrder.Item.Configuration(validityStartDate, validityEndDate, configureTicketSelection.getSellableProduct().getAffiliationKey());
            }
            arrayListI.add(new TicketOrder.Item("TICKET", new TicketOrder.Item.ProductId(str), partyMixItem.getValue(), arrayListI2, configuration));
            num = null;
        }
        return new TicketOrder(disneyStoreId, "/cart", true, arrayListI, this.commerceHybridConfiguration.getUseMock().booleanValue() ? new TicketOrder.PaymentSessionInfo(this.profile.getEmail()) : null, this.commerceHybridConfiguration.getBypassPayment(), this.commerceHybridConfiguration.getUseMock(), (String) null, (TicketOrder.Analytics) null, true, "admission/tickets/theme-parks/", this.productInfoHelper.isPeachEnabled() ? new TicketOrder.PriceChangeResolutionDetails(new TicketOrder.PriceChangeResolutionAction[]{new TicketOrder.PriceChangeResolutionAction("redirect", "admission/tickets/theme-parks/")}, (TicketOrder.PriceChangeResolutionAction[]) null) : null);
    }
}
